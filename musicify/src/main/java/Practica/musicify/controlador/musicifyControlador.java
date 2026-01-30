package Practica.musicify.controlador;

import Practica.musicify.modelo.Artista;
import Practica.musicify.modelo.PlayList;
import Practica.musicify.servicio.ArtistasServicio;
import Practica.musicify.servicio.PlayListServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/musicify")
public class musicifyControlador {
    @Autowired
    ArtistasServicio artistasServicio;
    @Autowired
    PlayListServicio playListServicio;


    @PostMapping("/artista")
    public String guardarArtista(@RequestBody Artista artista){
        artistasServicio.agregarArtista(artista);
        return "se guardo el artista";
    }


    @PostMapping("/playList")
    public String crearPlayList(@RequestBody PlayList playList){
        playListServicio.agregarPlayList(playList);
        return "se creo la playlist";
    }


    @PutMapping("playlists/{idPlaylist}/canciones/{idCancion}")
    public String agregarCancionAPlayList(@PathVariable Integer idPlaylist,
                                          @PathVariable Integer idCancion){

        return playListServicio.agregarCancionAPlaylist(idPlaylist,idCancion);
    }

}
