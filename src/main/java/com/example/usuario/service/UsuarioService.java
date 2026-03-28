package com.example.usuario.service;

import com.example.usuario.model.Usuario;
import com.example.usuario.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;


/**
 * @Service indica que esta clase contiene la lógica de negocio
 */

@Service
public class UsuarioService {

    //Traemos el repositorio para poder "hablar" con la base de datos
    private final UsuarioRepository usuarioRepository;

    // Constructor para que el servicio pueda usar el repositorio
    public UsuarioService(UsuarioRepository usuarioRepository) { 
        this.usuarioRepository = usuarioRepository;
    }


    //  CREAR: Recibe los datos de un usuario y los guarda
    // Usamos .save para meter el usuario a la base de datos
    public Usuario guardarUsuario(Usuario usuario){
        return usuarioRepository.save(usuario);
    }
    // LEER TODOS: Nos da una lista de toda la gente que está guardada
    // .findAll es como decirle "tráeme a todos los que encuentres"
    public List<Usuario> obtenerTodos(){
        return usuarioRepository.findAll();
    }
    //  LEER POR ID: Busca a alguien específico usando su número de ID
    // El Optional está por si buscamos a alguien que no existe
    public Optional<Usuario> obtenerPorId(Long id){
        return usuarioRepository.findById(id);
    }
   // ACTUALIZAR: Cambia los datos de un usuario que ya estaba guardado
   //  Primero buscamos si el usuario de verdad existe en la base
    public Usuario actualizarUsuario(Long id, Usuario detallesUsuario){
        Optional<Usuario> usuarioExistente = usuarioRepository.findById(id);

        // Si lo encontramos, le cambiamos sus datos antiguos por los nuevos
        if(usuarioExistente.isPresent()){
            Usuario usuarioAActualizar = usuarioExistente.get();
            usuarioAActualizar.setRut(detallesUsuario.getRut());
            usuarioAActualizar.setNombreCompleto(detallesUsuario.getNombreCompleto());
            usuarioAActualizar.setCorreo(detallesUsuario.getCorreo());

            // Guardamos los cambios finales
            // Si el ID no existe, mandamos un nulo para avisar que no hubo suerte
            return usuarioRepository.save(usuarioAActualizar);
        }else{
            return null;
        }
    }

   // ELIMINAR: Borra a un usuario usando su número de ID.
   //  Revisamos si el ID existe antes de intentar borrar nada.
    public boolean eliminarUsuario(Long id){
        if (usuarioRepository.existsById(id)){
            usuarioRepository.deleteById(id);
            return true;
        }

        return false; // Avisamos que no se pudo porque no lo pillamos.
    }
}
