package c8102ea2a569.lab1.controller;

import c8102ea2a569.lab1.dto.AlbumsAverageResponse;
import c8102ea2a569.lab1.dto.ErrorResponse;
import c8102ea2a569.lab1.dto.MusicBandDTO;
import c8102ea2a569.lab1.exception.ResourceNotFoundException;
import c8102ea2a569.lab1.exception.ValidationException;
import c8102ea2a569.lab1.exception.BadRequestException;
import c8102ea2a569.lab1.model.MusicBand;
import c8102ea2a569.lab1.service.MusicBandService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bands")
@Tag(name = "Music Band")
public class MusicBandController {

    private final MusicBandService musicBandService;

    public MusicBandController(MusicBandService musicBandService) {
        this.musicBandService = musicBandService;
    }



    @PostMapping
    @Operation(summary = "Создать новую музыкальную группу",
            description = "Добавляет новую музыкальную группу в коллекцию")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Группа успешно создана",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = MusicBand.class))),
            @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "422", description = "Нарушение ограничений целостности данных",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<MusicBand> createMusicBand(@Valid @RequestBody MusicBandDTO musicBandDTO) {
        MusicBand created = musicBandService.createMusicBand(musicBandDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }




    @GetMapping("/{id}")
    @Operation(summary = "Получить группу по ID",
            description = "Возвращает музыкальную группу по ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Группа найдена",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = MusicBand.class))),
            @ApiResponse(responseCode = "400", description = "Некорректный формат ID",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Группа не найдена",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<MusicBand> getMusicBandById(@PathVariable Integer id) {
        if (id <= 0) throw new ValidationException("ID должен быть больше 0");
        return musicBandService.getMusicBandById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new ResourceNotFoundException("Группа с ID " + id + " не найдена"));
    }




    @PutMapping("/{id}")
    @Operation(summary = "Обновить группу",
            description = "Обновляет данные существующей музыкальной группы по ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Группа успешно обновлена",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = MusicBand.class))),
            @ApiResponse(responseCode = "400", description = "Некорректные данные запроса",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Группа не найдена",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "422", description = "Нарушение ограничений целостности данных",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<MusicBand> updateMusicBand(@PathVariable Integer id,
                                                     @Valid @RequestBody MusicBandDTO dto) {
        if (id <= 0) throw new ValidationException("ID должен быть больше 0");
        MusicBand updated = musicBandService.updateMusicBand(id, dto)
                .orElseThrow(() -> new ResourceNotFoundException("Группа с ID " + id + " не найдена"));
        return ResponseEntity.ok(updated);
    }




    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить группу",
            description = "Удаляет музыкальную группу из коллекции по её ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Группа успешно удалена"),
            @ApiResponse(responseCode = "400", description = "Некорректный формат ID",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Группа не найдена",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<Void> deleteMusicBand(
            @PathVariable Integer id) {
        if (id <= 0) throw new ValidationException("ID должен быть больше 0");
        musicBandService.getMusicBandById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Группа с ID " + id + " не найдена"));
        musicBandService.deleteMusicBand(id);
        return ResponseEntity.noContent().build();

    }




    @GetMapping
    @Operation(summary = "Получить список групп",
            description = "Возвращает массив музыкальных групп с поддержкой сортировки, фильтрации и постраничного вывода. " +
                    "Параметры фильтрации могут быть переданы для любого поля модели")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список групп успешно получен",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = MusicBand.class))),
            @ApiResponse(responseCode = "400", description = "Некорректные параметры запроса",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Группа не найдена",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<List<MusicBand>> getAllMusicBands(
            @Parameter(description = "Поле для сортировки (например: name, albumsCount, creationDate)")
            @RequestParam(required = false) String sortBy,

            @Parameter(description = "Фильтр по любому полю (формат: field=value)")
            @RequestParam(required = false) String filterBy,

            @Parameter(description = "Номер страницы")
            @RequestParam(required = false, defaultValue = "0") Integer page,

            @Parameter(description = "Размер страницы")
            @RequestParam(required = false, defaultValue = "10") Integer size) {

        if (page < 0 || size <= 0) {
            throw new BadRequestException("Некорректные параметры пагинации: page >= 0, size > 0");
        }

        List<String> validFields = List.of(
                "id", "name", "coordinates.x", "coordinates.y", "creationDate",
                "numberOfParticipants", "albumsCount", "genre", "studio.name", "studio.address"
        );

        if (sortBy != null && !validFields.contains(sortBy)) {
            throw new BadRequestException("Некорректное поле для сортировки: " + sortBy);
        }

        if (filterBy != null) {
            String[] parts = filterBy.split("=", 2);
            if (parts.length != 2 || !validFields.contains(parts[0])) {
                throw new BadRequestException("Некорректный фильтр: " + filterBy + ". Формат должен быть field=value");
            }
        }

        List<MusicBand> bands = musicBandService.getAllMusicBands(sortBy, filterBy, page, size);
        return ResponseEntity.ok(bands);
    }




    @GetMapping("/albums/average")
    @Operation(summary = "Рассчитать среднее количество альбомов",
            description = "Возвращает среднее значение поля albumsCount для всех музыкальных групп в коллекции")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Среднее значение успешно рассчитано",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = AlbumsAverageResponse.class))),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<AlbumsAverageResponse> getAverageAlbumsCount() {
        List<MusicBand> bands = musicBandService.getAllMusicBands(null, null, 0, Integer.MAX_VALUE);
        if (bands.isEmpty()) {
            throw new ResourceNotFoundException("Коллекция музыкальных групп пуста, среднее значение невозможно посчитать");
        }
        double average = musicBandService.getAverageAlbumsCount();
        return ResponseEntity.ok(new AlbumsAverageResponse(average));
    }





    @GetMapping("/max-creation-date")
    @Operation(summary = "Получить группу с максимальной датой создания",
            description = "Возвращает один объект музыкальной группы, у которого значение поля creationDate является максимальным")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Группа найдена",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = MusicBand.class))),
            @ApiResponse(responseCode = "404", description = "Коллекция пуста",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    //ну если уж коллекция пустая, значит, такого ресурса нет, логично вернуть 404 Not Found
    public ResponseEntity<MusicBand> getMusicBandWithMaxCreationDate() {
        return musicBandService.getMusicBandWithMaxCreationDate()
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new ResourceNotFoundException("Коллекция пуста"));
    }




    @GetMapping("/search/name-contains")
    @Operation(summary = "Поиск групп по подстроке в названии",
            description = "Возвращает массив музыкальных групп, значение поля name которых содержит заданную подстроку")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Поиск выполнен успешно",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = MusicBand.class))),
            @ApiResponse(responseCode = "400", description = "Параметр substring не указан",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<List<MusicBand>> getMusicBandsByNameSubstring(
            @Parameter(description = "Подстрока для поиска в названии группы", required = true)
            @RequestParam String substring) {
        if (substring == null || substring.isBlank()) throw new BadRequestException("Параметр substring обязателен");
        List<MusicBand> bands = musicBandService.getMusicBandsByNameSubstring(substring);
        return ResponseEntity.ok(bands);
    }
}
