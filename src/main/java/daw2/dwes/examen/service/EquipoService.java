package daw2.dwes.examen.service;


import daw2.dwes.examen.model.DTOS.EquipoDTO;
import daw2.dwes.examen.model.Equipo;
import daw2.dwes.examen.model.Jugador;
import daw2.dwes.examen.repository.EquipoRepository;
import daw2.dwes.examen.repository.JugadorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class EquipoService {
    private final EquipoRepository repository;
    private final JugadorRepository  JugadorRepository;

    public EquipoService(JugadorRepository repository, EquipoRepository equipoRepository, EquipoRepository repository1, JugadorRepository jugadorRepository) {
        this.repository = repository1;
        JugadorRepository = jugadorRepository;
    }

    public List<Equipo> findAll() {
        return repository.findAll();
    }

    public Equipo findById(Long id) {
        return repository.findById(id).orElse(null);
    }
    public void crearEquipo(Equipo equipo) {
        repository.save(equipo);
    }
    public void borrarEquipo(Long id) {
        repository.deleteById(id);
    }

    public void guardarDTO(EquipoDTO dto) {

        Equipo equipo = new Equipo();

        equipo.setId(dto.getId());
        equipo.setNombre(dto.getNombre());
        equipo.setFechaFundacion(dto.getFechaFundacion());
        equipo.setLiga(dto.getLiga());
        equipo.setJugadores(null);

        repository.save(equipo);
    }
    @Transactional
    public boolean actualizarCapitan(Long idEquipo, String captainDni) {
        Equipo equipo = findById(idEquipo);
        if (equipo == null) {
            return false;
        }

        if (captainDni.isEmpty()) {
            equipo.setCapitan(null);
            return true;
        }

        Jugador capitan = JugadorRepository.findById(captainDni).orElse(null);
        if (capitan == null || !idEquipo.equals(capitan.getEquipo().getId())) {
            return false;
        }

        equipo.setCapitan(capitan);
        return true;
    }

}
