package Practica.musicify.servicio;

import Practica.musicify.modelo.Cancion;

import java.util.List;

public interface ICancionServicio {
    String agregarCancion(Cancion cancion);

    List<Cancion> listarCanciones();

    Cancion buscarCancionPorId(Integer idCancion);
}
