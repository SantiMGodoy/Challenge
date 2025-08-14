package challenge.topicos.service;

import challenge.topicos.DTO.request.TopicoActualizarRequestDTO;
import challenge.topicos.DTO.request.TopicoRequestDTO;
import challenge.topicos.DTO.response.TopicosResponseDTO;
import challenge.topicos.models.Topico;
import challenge.topicos.models.UserEntity;
import challenge.topicos.respository.ITopicoRepository;
import challenge.topicos.respository.IUserEntityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TopicoService {

    private final ITopicoRepository topicoRepository;
    private final IUserEntityRepository userEntityRepository;

    // Crear un nuevo tópico

    @Transactional
    public Topico crearTopico(TopicoRequestDTO dto, String email){
        Topico topico = new Topico(dto);
        topico.setAutor(userEntityRepository.buscarPorEmail(email));
        return topicoRepository.save(topico);
    }

    // Obtener todos los tópicos
    public List<TopicosResponseDTO> verTodosLosTopicos(){
        List<TopicosResponseDTO> response = topicoRepository.findAll().stream()
                .map(TopicosResponseDTO::new)
                .toList();
        return response;
    }

    // Obtener un tópico por su ID
    public TopicosResponseDTO verTopicoPorID(Long id){
        Topico topico = topicoRepository.findById(id).orElseThrow(
                ()-> new RuntimeException("Error al encontrar topico"));
        return new TopicosResponseDTO(topico);
    }

    // Actualizar un tópico existente
    @Transactional
    public TopicosResponseDTO actualizarTopico(TopicoActualizarRequestDTO dto, String email){
        UserEntity user = userEntityRepository.buscarPorEmail(email);

        if (topicoRepository.findByIdAndAutor(dto.id(), user).isEmpty()){
            throw new RuntimeException("Usted no creo este topico");
        }

        Topico topico = topicoRepository.getReferenceById(dto.id());
        if (!dto.titulo().isBlank() && dto.titulo() != null){
            topico.setTitulo(dto.titulo());
        }
        if (!dto.mensaje().isBlank() && dto.mensaje() != null){
            topico.setMensaje(dto.mensaje());
        }
        if (!dto.status().isBlank() && dto.status() != null){
            topico.setStatus(dto.status());
        }

        return new TopicosResponseDTO(topico);
    }

    // Eliminar un tópico
    @Transactional
    public void eliminarTopico(Long id, String email ) {
        UserEntity user = userEntityRepository.buscarPorEmail(email);

        Topico topico = topicoRepository.findByIdAndAutor(id, user)
                .orElseThrow(() -> new RuntimeException("Usted no creó este tópico"));

        topicoRepository.deleteById(topico.getId());
    }
}

