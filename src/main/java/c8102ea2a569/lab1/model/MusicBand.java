package c8102ea2a569.lab1.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter

public class MusicBand {

    @Positive(message = "Значение поля id должно быть больше 0")
    @NotNull
    private Integer id;

    @NotBlank(message = "Поле name не может быть null или пустым")
    private String name;

    @NotNull(message = "Поле coordinates не может быть null")
    @Valid
    private Coordinates coordinates;

    @NotNull(message = "Поле creationDate не может быть null")
    private Date creationDate;

    @Positive(message = "Значение поля numberOfParticipants должно быть больше 0")
    private long numberOfParticipants;

    @Positive(message = "Значение поля albumsCount должно быть больше 0")
    private int albumsCount;

    @NotNull(message = "Поле genre не может быть null")
    private MusicGenre genre;

    @NotNull(message = "Поле studio не может быть null")
    @Valid
    private Studio studio;

}
