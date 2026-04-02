package in.akash.springbootmvcvalication.model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class User {

    @NotBlank
    private String username;
    @NotEmpty
    @Email
    private String email;
    @Pattern(regexp ="\\d{10}")
    private String mobile;
    @NotEmpty
    private String gender;
    @Past
    private LocalDate dob;
}
