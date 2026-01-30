package Practica.musicify.servicio;

import Practica.musicify.modelo.Cancion;
import Practica.musicify.modelo.PlayList;
import Practica.musicify.repositorio.CancionRepositorio;
import Practica.musicify.repositorio.PlayListRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class PlayListServicio implements IPlayListServicio{
    @Autowired
    CancionServicio cancionServicio;
    @Autowired
    PlayListRepositorio playListRepositorio;

    @Override
    public String agregarPlayList(PlayList playList) {
        playListRepositorio.save(playList);
        return "se creo la playlist";
    }

    @Override
    public List<PlayList> listarPlayList() {
        return playListRepositorio.findAll();
    }

    @Override
    public String agregarCancionAPlaylist(Integer idPlayList, Integer idCancion) {
        Cancion cancion = cancionServicio.buscarCancionPorId(idCancion);

        PlayList playList = buscarPlayListporId(idPlayList);

        if (cancion != null && playList != null){
            playList.getListaCanciones().add(cancion);

            playListRepositorio.save(playList);
            return "se agrego a la playlist";
        }

        return "Error: Playlist o Canción no encontrada";
    }

    @Override
    public PlayList buscarPlayListporId(Integer idPlayList) {
        return playListRepositorio.findById(idPlayList).orElse(null);
    }
}
