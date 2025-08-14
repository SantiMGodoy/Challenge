package challenge.topicos.SecurityConfig.Security;


import challenge.topicos.DTO.request.UserRegisterRequestDTO;
import challenge.topicos.DTO.response.DatosAutentication;
import challenge.topicos.DTO.response.DatosTokenJWT;
import challenge.topicos.models.UserEntity;
import challenge.topicos.service.UserEntityService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AutenticationController {

    @Autowired
    private TokenService tokenService;

    @Autowired
    private AuthenticationManager manager;

    @Autowired
    private UserEntityService userEntityService;

    @PostMapping("/login")
    public ResponseEntity iniciarSesion(@RequestBody @Valid DatosAutentication datos){
        var authenticationTokentoken = new UsernamePasswordAuthenticationToken(datos.email(),datos.contrasena());
        var autentication = manager.authenticate(authenticationTokentoken);

        var tokenJWT =tokenService.generarToken((UserEntity) autentication.getPrincipal());
        return ResponseEntity.ok(new DatosTokenJWT(tokenJWT));
    }

    @PostMapping("/registrar")
    public ResponseEntity registrar(@RequestBody @Valid UserRegisterRequestDTO dto){

        userEntityService.registrarUsuario(dto);

        return ResponseEntity.accepted().body("usuario registrado con exito");
    }
}
