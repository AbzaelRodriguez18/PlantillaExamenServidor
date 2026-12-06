package daw2.dwes.examen.controller;

import daw2.dwes.examen.model.DTOS.EquipoDTO;
import daw2.dwes.examen.model.Equipo;
import daw2.dwes.examen.model.Jugador;
import daw2.dwes.examen.service.EquipoService;
import daw2.dwes.examen.service.JugadorService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/equipo")
public class EquipoControlador {

    private final JugadorService jugadorService;
    private final EquipoService equipoService;

    public EquipoControlador(JugadorService jugadorService, EquipoService equipoService) {
        this.jugadorService = jugadorService;
        this.equipoService = equipoService;
    }
    @GetMapping
    public String list(Model model) {
        model.addAttribute("equipo", equipoService.findAll());
        return "equipo/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("equipo", equipoService.findById(id));
        return "equipo/detail";
    }

    @GetMapping("/delete/{id}")
    public String borrarEquipo(@PathVariable Long id) {
        equipoService.borrarEquipo(id);
        return "redirect:/equipo";
    }

    @GetMapping("/create")
    public String mostrarFormulario(Model model) {

        model.addAttribute("EquipoDTO", new EquipoDTO());
        cargarJugadores(model);

        return "equipo/form";
    }

    // GUARDAR
    @PostMapping("/guardar")
    public String guardarFormulario(
            @Valid @ModelAttribute("EquipoDTO") EquipoDTO dto,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            cargarJugadores(model);
            return "equipo/form";
        }

        equipoService.guardarDTO(dto);

        return "redirect:/equipo";
    }

    // FORMULARIO EDITAR
    @GetMapping("/edit/{id}")
    public String editarEquipo(@PathVariable Long id, Model model) {

        Equipo equipo = equipoService.findById(id);

        if (equipo == null) {
            return "redirect:/equipo";
        }

        EquipoDTO dto = new EquipoDTO();

        dto.setId(equipo.getId());
        dto.setNombre(equipo.getNombre());
        dto.setFechaFundacion(equipo.getFechaFundacion());
        dto.setLiga(equipo.getLiga());


        model.addAttribute("EquipoDTO", dto);
        cargarJugadores(model);

        return "equipo/form";
    }

    private void cargarJugadores(Model model) {
        model.addAttribute("jugadores", jugadorService.findAll());
    }
    @PostMapping("/{id}/capitan")
    public String actualizarCapitan(@PathVariable Long id, @RequestParam String capitanDni,
                                RedirectAttributes redirectAttributes) {
        if (!equipoService.actualizarCapitan(id, capitanDni)) {
            redirectAttributes.addFlashAttribute("captainError", "Selecciona un jugador de este equipo.");
        }

        return "redirect:/equipo/{id}";
    }
}
