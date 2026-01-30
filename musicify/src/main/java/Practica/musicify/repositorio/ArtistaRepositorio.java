package Practica.musicify.repositorio;

import Practica.musicify.modelo.Artista;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArtistaRepositorio extends JpaRepository<Artista,Integer> {
}
