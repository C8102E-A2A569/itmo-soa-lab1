package c8102ea2a569.lab1.model;


import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Studio {

    @NotBlank(message = "Поле name не может быть null или пустым")
    private String name;

    private String address;

}
