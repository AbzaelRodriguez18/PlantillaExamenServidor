package daw2.dwes.examen.service;


import daw2.dwes.examen.model.DTOS.EquipoDTO;
import daw2.dwes.examen.model.DTOS.JugadorDTO;
import daw2.dwes.examen.model.Equipo;
import daw2.dwes.examen.model.Jugador;
import daw2.dwes.examen.repository.EquipoRepository;
import daw2.dwes.examen.repository.JugadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JugadorService {

    private final JugadorRepository repository;
    private final EquipoRepository equipoRepository;

    public JugadorService(JugadorRepository repository, EquipoRepository equipoRepository) {
        this.repository = repository;
        this.equipoRepository = equipoRepository;
    }

    public List<Jugador> findAll() {
        return repository.findAll();
    }

    public Jugador findByDni(String dni) {
        return repository.findById(dni).orElse(null);
    }

    public void crearJugador(Jugador jugador) {
        repository.save(jugador);
    }
    public void borrarJugador(String dni) {
        repository.deleteById(dni);
    }
    public void guardarDTO(JugadorDTO dto) {

        Jugador jugador = new Jugador();

        jugador.setDni(dto.getDni());
        jugador.setNombre(dto.getNombre());
        jugador.setDorsal(dto.getDorsal());
        jugador.setSalario(dto.getSalario());
        Equipo equipo = equipoRepository.findById(dto.getEquipoId()).orElse(null);

        if (equipo == null) {
            throw new IllegalArgumentException("El equipo no existe");
        }
        jugador.setEquipo(equipo);

        repository.save(jugador);
    }
    public List<Jugador> buscarJugador(String busqueda) {
        return repository.encontrarpornombreoequipo(busqueda);
    }
}
