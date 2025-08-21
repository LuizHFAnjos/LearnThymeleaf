package LuizHFAnjos.com.github.LearnThymeleaf.service;

import LuizHFAnjos.com.github.LearnThymeleaf.model.UsuarioEntity;
import LuizHFAnjos.com.github.LearnThymeleaf.repository.UsuarioRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioEntity salvar(UsuarioEntity usuario){
        return usuarioRepository.save(usuario);
    }

    public List<UsuarioEntity> listarTodos(){
        return usuarioRepository.findAll();
    }

    public void deletar(Integer id){
        usuarioRepository.deleteById(id);
    }
}
