package challenge.topicos.DTO.response;

import challenge.topicos.models.Topico;

import java.util.Date;

public record TopicosResponseDTO(

        String titulo,
        String mensaje,
        Date fechaCreacion,
        String autor
) {
    public TopicosResponseDTO(Topico topico) {
        this(
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaCreacion(),
                topico.getAutor().getNombre()
        );
    }
}
