package LuizHFAnjos.com.github.LearnThymeleaf.controller;

import LuizHFAnjos.com.github.LearnThymeleaf.model.UsuarioEntity;
import LuizHFAnjos.com.github.LearnThymeleaf.service.UsuarioService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @GetMapping("/cadastro") // abre o formulario
    public String mostrarFormulario(Model model){
        model.addAttribute("usuario", new UsuarioEntity());
        return "cadastro";
    }

    @PostMapping("/cadastro") //recebe os dados do formulario
    public String salvarUsuario(@ModelAttribute UsuarioEntity usuario, Model model){
        usuarioService.salvar(usuario);
        model.addAttribute("usuario", usuario);
        return "redirect:/usuarios";
    }

    @GetMapping("/usuarios")
    public String listarUsuarios(Model model){
        model.addAttribute("usuarios", usuarioService.listarTodos());
        return "lista";
    }

    @GetMapping("/usuarios/deletar/{id}")
    public String deletarUsuario(@PathVariable("id") Integer id ){
        usuarioService.deletar(id);
        return "redirect:/usuarios";
    }
}
