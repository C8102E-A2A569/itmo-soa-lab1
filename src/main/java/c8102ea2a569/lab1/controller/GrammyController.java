package c8102ea2a569.lab1.controller;

import c8102ea2a569.lab1.dto.ErrorResponse;
import c8102ea2a569.lab1.dto.RewardResponse;
import c8102ea2a569.lab1.exception.ResourceNotFoundException;
import c8102ea2a569.lab1.exception.ValidationException;
import c8102ea2a569.lab1.service.MusicBandService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/grammy")
@Tag(name = "Grammy Awards")
public class GrammyController {

    private final MusicBandService musicBandService;

    public GrammyController(MusicBandService musicBandService) {
        this.musicBandService = musicBandService;
    }

    @DeleteMapping("/band/{band-id}/participants/remove")
    @Operation(
            summary = "Удалить участника из группы",
            description = "Удаляет одного участника из музыкальной группы. " +
                    "Если участников больше нет, операция невозможна"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Участник успешно удалён"),
            @ApiResponse(responseCode = "404", description = "Группа не найдена",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "422", description = "Невозможно удалить участника (например, если их количество уже минимально)",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<Void> removeParticipant(@PathVariable("band-id") Integer bandId) {
        if (bandId <= 0)
            throw new ValidationException("ID должен быть больше 0");

        var band = musicBandService.getMusicBandById(bandId)
                .orElseThrow(() -> new ResourceNotFoundException("Группа с ID " + bandId + " не найдена"));

        if (band.getNumberOfParticipants() <= 0)
            throw new ValidationException("Невозможно удалить участника — в группе никого не осталось");

        musicBandService.removeParticipant(bandId);
        return ResponseEntity.noContent().build();
    }





    @PostMapping("/band/{band-id}/reward/{genre}")
    @Operation(
            summary = "Наградить группу Grammy",
            description = "Награждает музыкальную группу как лучшую в указанном жанре"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Группа успешно награждена",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = RewardResponse.class))),
            @ApiResponse(responseCode = "404", description = "Группа не найдена",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "422", description = "Жанр группы не соответствует указанному жанру награды",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<RewardResponse> rewardBand(
            @Parameter(description = "ID музыкальной группы", required = true)
            @PathVariable("band-id") Integer bandId,

            @Parameter(description = "Жанр музыки для награждения (может быть любым)", required = true)
//            @Parameter(description = "Жанр музыки для награждения", required = true,
//                    schema = @Schema(allowableValues = {"PROGRESSIVE_ROCK", "HIP_HOP", "PSYCHEDELIC_CLOUD_RAP"}),
//                    example = "HIP_HOP")
            @PathVariable String genre) {

        if (bandId <= 0) {
            throw new ValidationException("ID группы должен быть больше 0");
        }

        if (genre == null || genre.isBlank()) {
            throw new ValidationException("Жанр не может быть пустым");
        }

        var band = musicBandService.getMusicBandById(bandId)
                .orElseThrow(() -> new ResourceNotFoundException("Группа с ID " + bandId + " не найдена"));

        if (band.getGenre() == null || !band.getGenre().name().equalsIgnoreCase(genre)) {
            throw new ValidationException("Жанр группы (" +
                    (band.getGenre() == null ? "не указан" : band.getGenre().name()) +
                    ") не соответствует жанру награды: " + genre);
        }

        musicBandService.rewardBand(bandId, genre);
        RewardResponse response = new RewardResponse(
                bandId,
                genre,
                "Группа была награждена Grammy в жанре " + genre
        );
        return ResponseEntity.status(201).body(response);
    }
}
