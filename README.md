# 🎵 API de Reproductor de Música (Spotify Clone)

Backend para una plataforma de streaming de música que permite gestionar artistas, álbumes, canciones y listas de reproducción personalizadas.

## 🚀 Tecnologías
* **Java 17** & **Spring Boot**
* **Spring Data JPA** (Hibernate)
* **MySQL**

## ⚙️ Funcionalidades y Modelo de Datos

* **Gestión de Catálogo:**
    * **Artistas y Álbumes:** Relación Uno a Muchos (`@OneToMany`).
    * **Canciones:** Vinculadas a álbumes y géneros.
* **Listas de Reproducción (Playlists):**
    * Los usuarios pueden crear playlists personalizadas.
    * **Relación Muchos a Muchos (`@ManyToMany`):** Una implementación técnica clave donde una canción puede pertenecer a múltiples playlists y viceversa.
* **Buscador:** Filtrado de canciones por título, género o artista.

## 📡 Endpoints Principales

* `GET /canciones`: Listar catálogo completo.
* `POST /playlists`: Crear nueva lista.
* `POST /playlists/{id}/agregar`: Agregar canción a una lista.
* `GET /artistas/{id}/albumes`: Ver discografía de un artista.

---
*Desarrollado por [Fabricio Daniel Silva] - Backend Java Developer*
