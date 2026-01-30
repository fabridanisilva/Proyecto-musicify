package Practica.musicify.servicio;

import Practica.musicify.modelo.Artista;
import Practica.musicify.repositorio.ArtistaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ArtistasServicio implements IArtistaServicio{
    @Autowired
    ArtistaRepositorio artistaRepositorio;
    @Override
    public String agregarArtista(Artista artista) {
        artistaRepositorio.save(artista);
        return "se guardo correctamente";
    }

    @Override
    public List<Artista> listarArtistas() {
        return artistaRepositorio.findAll();
    }
}
