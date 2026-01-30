package Practica.musicify.repositorio;

import Practica.musicify.modelo.PlayList;
import org.hibernate.boot.models.JpaAnnotations;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayListRepositorio extends JpaRepository<PlayList,Integer> {
}
