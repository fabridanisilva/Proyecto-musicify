package Practica.musicify.servicio;

import Practica.musicify.modelo.Cancion;
import Practica.musicify.repositorio.CancionRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CancionServicio implements ICancionServicio{
    @Autowired
    CancionRepositorio cancionRepositorio;

    @Override
    public String agregarCancion(Cancion cancion) {
        cancionRepositorio.save(cancion);
        return "se agrego la cancion";
    }

    @Override
    public List<Cancion> listarCanciones() {
        return cancionRepositorio.findAll();
    }

    @Override
    public Cancion buscarCancionPorId(Integer idCancion) {
        return cancionRepositorio.findById(idCancion).orElse(null);
    }
}
