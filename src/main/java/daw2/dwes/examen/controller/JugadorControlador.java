package daw2.dwes.examen.controller;

import daw2.dwes.examen.model.DTOS.EquipoDTO;
import daw2.dwes.examen.model.DTOS.JugadorDTO;
import daw2.dwes.examen.model.DTOS.JugadorFiltroDTO;
import daw2.dwes.examen.model.Equipo;
import daw2.dwes.examen.model.Jugador;
import daw2.dwes.examen.service.EquipoService;
import daw2.dwes.examen.service.JugadorService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/jugador")
public class JugadorControlador {

    private final JugadorService jugadorService;
    private final EquipoService equipoService;

    public JugadorControlador(JugadorService jugadorService, EquipoService equipoService) {
        this.jugadorService = jugadorService;
        this.equipoService = equipoService;
    }

    @GetMapping
    public String list(@ModelAttribute("filtro") JugadorFiltroDTO filtro, Model model) {
        model.addAttribute("jugador", jugadorService.buscarJugador(filtro.getBusqueda()));
        return "jugador/list";
    }

    @GetMapping("/{dni}")
    public String detail(@PathVariable String dni, Model model) {

        Jugador jugador = jugadorService.findByDni(dni);

        if (jugador == null) {
            return "redirect:/jugador";
        }

        model.addAttribute("jugador", jugador);
        model.addAttribute("equipo", jugador.getEquipo());

        return "jugador/detail";
    }

    @GetMapping("/delete/{dni}")
    public String borrarEquipo(@PathVariable String dni) {
        jugadorService.borrarJugador(dni);
        return "redirect:/jugador";
    }

    @GetMapping("/create")
    public String mostrarFormulario(Model model) {

        model.addAttribute("JugadorDTO", new JugadorDTO());
        model.addAttribute("equipos", equipoService.findAll());
        cargarEquipos(model);

        return "jugador/form";
    }

    // GUARDAR
    @PostMapping("/guardar")
    public String guardarFormulario(
            @Valid @ModelAttribute("JugadorDTO") JugadorDTO dto,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            cargarEquipos(model);
            return "jugador/form";
        }

        jugadorService.guardarDTO(dto);

        return "redirect:/jugador";
    }

    // FORMULARIO EDITAR
    @GetMapping("/edit/{dni}")
    public String editarJugador(@PathVariable String dni, Model model) {

        Jugador jugador = jugadorService.findByDni(dni);

        if (jugador == null) {
            return "redirect:/jugador";
        }

        JugadorDTO dto = new JugadorDTO();

        dto.setDni(jugador.getDni());
        dto.setNombre(jugador.getNombre());
        dto.setDorsal(jugador.getDorsal());
        dto.setSalario(jugador.getSalario());
        dto.setEquipoId(jugador.getEquipo().getId());
        model.addAttribute("JugadorDTO", dto);
        cargarEquipos(model);

        return "jugador/form";
    }

    private void cargarEquipos(Model model) {
        model.addAttribute("equipos", equipoService.findAll());
    }
}
