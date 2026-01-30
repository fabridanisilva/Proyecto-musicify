package Practica.musicify.servicio;

import Practica.musicify.modelo.PlayList;

import java.util.List;

public interface IPlayListServicio {
    String agregarPlayList(PlayList playList);

    List<PlayList> listarPlayList();

    String agregarCancionAPlaylist(Integer idPlayList,Integer idCancion);

    PlayList buscarPlayListporId(Integer idPlayList);
}
