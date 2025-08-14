package challenge.topicos.controller;

import challenge.topicos.DTO.request.TopicoActualizarRequestDTO;
import challenge.topicos.DTO.request.TopicoRequestDTO;
import challenge.topicos.DTO.response.TopicosResponseDTO;
import challenge.topicos.models.Topico;
import challenge.topicos.service.TopicoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/topico")
public class TopicoController {

    private final TopicoService topicoService;

    // Crear un nuevo tópico
    @PostMapping("/crear")
    public ResponseEntity<TopicosResponseDTO> crearTopico(@RequestBody @Valid TopicoRequestDTO dto, UriComponentsBuilder uriComponentsBuilder, Authentication authentication){
        Topico topico = topicoService.crearTopico(dto, authentication.getName());
        URI uri = uriComponentsBuilder.path("/topico/{id}").buildAndExpand(topico.getId()).toUri();
        return ResponseEntity.created(uri).body(new TopicosResponseDTO(topico));
    }

    // Obtener todos los tópicos
    @GetMapping("/get")
    public ResponseEntity<List<TopicosResponseDTO>> buscarTodosLosTopicos(){
        return ResponseEntity.ok(topicoService.verTodosLosTopicos());
    }

    // Obtener un tópico por ID
    @GetMapping("/{id}")
    public ResponseEntity<TopicosResponseDTO> buscarTopicoPorID(@PathVariable Long id){
        return ResponseEntity.ok(topicoService.verTopicoPorID(id));
    }

    // Actualizar un tópico existente
    @PutMapping("/actualizar")
    public ResponseEntity<TopicosResponseDTO> actualizarTopico(@RequestBody @Valid TopicoActualizarRequestDTO dto, Authentication authentication){
        return ResponseEntity.ok(topicoService.actualizarTopico(dto, authentication.getName()));
    }

    // Eliminar un tópico por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTopico(@PathVariable Long id, Authentication authentication){
        topicoService.eliminarTopico(id, authentication.getName());
        return ResponseEntity.noContent().build();
    }
}


