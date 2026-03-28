package com.example.usuario.controller;

import com.example.usuario.model.Usuario;
import com.example.usuario.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;


/**
 * @RestController indica que esta clase responderá peticiones web y devolverá datos (como JSON), no pantallas HTML
 * @RequestMapping("/api/libros") define la URL base para todos los métodos de esta clase
 */

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
    private final UsuarioService usuarioService;

    // Constructor para conectar el controlador con el servicio
    public UsuarioController(UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    }

    // POST Se usa para crear un usuario nuevo
    @PostMapping
    public Usuario crearUsuario(@RequestBody Usuario usuario) {
        return usuarioService.guardarUsuario(usuario);
    }

    // GET Se usa para pedir la lista de todos los usuarios
    @GetMapping
    public List<Usuario> listarTodos(){
        return usuarioService.obtenerTodos();
    }
    
    // GET con ID Busca a una sola persona por su número
    // Si lo encuentra manda un 200 OK, si no un 404 No encontrado
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> obtenerUsuarioPorId(@PathVariable Long id) {
        Optional<Usuario> usuario = usuarioService.obtenerPorId(id);
        if (usuario.isPresent()){
            return ResponseEntity.ok(usuario.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // PUT Se usa para actualizar los datos de alguien que ya existe
    @PutMapping("/{id}")
    public ResponseEntity<Usuario> actualizarUsuario(@PathVariable Long id, @RequestBody Usuario detalleUsuario) {
        Usuario usuarioActualizado = usuarioService.actualizarUsuario(id, detalleUsuario);
        if (usuarioActualizado != null){
            return ResponseEntity.ok(usuarioActualizado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE: Se usa para borrar a alguien de la base de datos
    // Si se borró bien manda un 204 No Content
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarUsuario(@PathVariable Long id){
        boolean eliminado = usuarioService.eliminarUsuario(id);
        if (eliminado){
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    

    
}