package co.sena.cimm.adso.vacunacion.controller;

import co.sena.cimm.adso.vacunacion.model.Paciente;
import co.sena.cimm.adso.vacunacion.service.PacienteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

// @Controller equivale a @WebServlet del proyecto de Servlets
// @RequestMapping define el prefijo base de todas las rutas
@Controller
@RequestMapping("/pacientes")
public class PacienteController {

    // Spring inyecta PacienteService automáticamente — sin "new"
    private final PacienteService pacienteService;

    public PacienteController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

    // GET /pacientes → muestra la lista de todos los pacientes
    // Model es el equivalente de request.setAttribute() en Servlets
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("pacientes", pacienteService.listarTodos());
        return "pacientes/lista"; // → busca templates/pacientes/lista.html
    }

    // GET /pacientes/nuevo → muestra formulario vacío
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("paciente", new Paciente());
        return "pacientes/formulario";
    }

    // POST /pacientes → guarda el nuevo paciente
    // @ModelAttribute enlaza automáticamente los campos del form a Paciente
    // Equivale a: request.getParameter("nombres") + setNombres() manual
    @PostMapping
    public String guardar(@ModelAttribute Paciente paciente,
                          RedirectAttributes redirectAttr) {
        pacienteService.guardar(paciente);
        redirectAttr.addFlashAttribute("mensaje", 
                "Paciente guardado correctamente");
        // Patrón POST/Redirect/GET — evita doble envío del formulario
        return "redirect:/pacientes";
    }

    // GET /pacientes/{id}/editar → formulario con datos del paciente
    @GetMapping("/{id}/editar")
    public String mostrarFormularioEditar(@PathVariable Integer id, 
                                          Model model) {
        model.addAttribute("paciente", pacienteService.buscarPorId(id));
        return "pacientes/formulario";
    }

    // POST /pacientes/{id} → actualiza el paciente existente
    @PostMapping("/{id}")
    public String actualizar(@PathVariable Integer id,
                             @ModelAttribute Paciente paciente,
                             RedirectAttributes redirectAttr) {
        paciente.setId(id);
        pacienteService.guardar(paciente);
        redirectAttr.addFlashAttribute("mensaje", "Paciente actualizado");
        return "redirect:/pacientes";
    }

    // GET /pacientes/{id}/eliminar → elimina el paciente
    @GetMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Integer id,
                           RedirectAttributes redirectAttr) {
        pacienteService.eliminar(id);
        redirectAttr.addFlashAttribute("mensaje", "Paciente eliminado");
        return "redirect:/pacientes";
    }
}