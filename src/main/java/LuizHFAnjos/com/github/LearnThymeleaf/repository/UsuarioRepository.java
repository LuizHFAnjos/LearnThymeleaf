package LuizHFAnjos.com.github.LearnThymeleaf.repository;

import LuizHFAnjos.com.github.LearnThymeleaf.model.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<UsuarioEntity,Integer> {
}
