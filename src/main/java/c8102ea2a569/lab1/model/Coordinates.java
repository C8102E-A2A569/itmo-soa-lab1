package c8102ea2a569.lab1.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Coordinates {

    @NotNull(message = "Поле x не может быть null")
    private Long x;

    @Max(value = 566, message = "Максимальное значение поля y: 566")
    private double y;
}