package Practica.musicify.servicio;

import Practica.musicify.modelo.Artista;

import java.util.List;

public interface IArtistaServicio {
    String agregarArtista(Artista artista);

    List<Artista> listarArtistas();


}
