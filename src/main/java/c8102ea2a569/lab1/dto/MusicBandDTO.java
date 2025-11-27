package c8102ea2a569.lab1.dto;

import c8102ea2a569.lab1.model.Coordinates;
import c8102ea2a569.lab1.model.MusicGenre;
import c8102ea2a569.lab1.model.Studio;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class MusicBandDTO {

    @NotBlank(message = "Поле name не может быть null или пустым")
    private String name;

    @NotNull(message = "Поле coordinates не может быть null")
    @Valid
    private Coordinates coordinates;

    @Positive(message = "Поле numberOfParticipants должно быть больше 0")
    private long numberOfParticipants;

    @Positive(message = "Поле albumsCount должно быть больше 0")
    private int albumsCount;

    @NotNull(message = "Поле genre не может быть null")
    private MusicGenre genre;

    @NotNull(message = "Поле studio не может быть null")
    @Valid
    private Studio studio;
}
