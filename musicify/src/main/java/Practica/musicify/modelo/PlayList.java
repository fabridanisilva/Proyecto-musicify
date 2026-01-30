package Practica.musicify.modelo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.List;

@Entity
//@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class PlayList {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nombre;


    //// Una Playlist -> Muchas Canciones (y una canción puede estar en muchas playlists)
    @ManyToMany
    @JoinTable(
            name = "playlist_canciones",
            joinColumns = @JoinColumn(name = "id_playlits"),
            inverseJoinColumns = @JoinColumn(name = "id_cancion")
    )
    private List<Cancion> listaCanciones;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Cancion> getListaCanciones() {
        return listaCanciones;
    }

    public void setListaCanciones(List<Cancion> listaCanciones) {
        this.listaCanciones = listaCanciones;
    }
}
