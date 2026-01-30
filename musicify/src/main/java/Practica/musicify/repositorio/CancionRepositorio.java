package Practica.musicify.repositorio;

import Practica.musicify.modelo.Cancion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CancionRepositorio extends JpaRepository<Cancion,Integer> {
}
