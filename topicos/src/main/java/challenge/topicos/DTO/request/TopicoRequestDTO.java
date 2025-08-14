package challenge.topicos.DTO.request;


import jakarta.validation.constraints.NotBlank;

public record TopicoRequestDTO(
      @NotBlank String titulo,
      @NotBlank String mensaje,
      @NotBlank String status

) {
}
