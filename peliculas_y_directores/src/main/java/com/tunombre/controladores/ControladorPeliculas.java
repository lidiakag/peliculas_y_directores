package com.tunombre.controladores;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class ControladorPeliculas {

    private static HashMap<String, String> listaPeliculas = new HashMap<>();

    public ControladorPeliculas() {
        listaPeliculas.put("Winnie the Pooh", "Don Hall");
        listaPeliculas.put("El zorro y el sabueso", "Ted Berman");
        listaPeliculas.put("Tarzán", "Kevin Lima");
        listaPeliculas.put("Mulán", "Barry Cook");
        listaPeliculas.put("Oliver", "Kevin Lima");
        listaPeliculas.put("Big Hero 6", "Don Hall");
    }

    @GetMapping("/peliculas")
    public String obtenerTodasLasPeliculas() {
        StringBuilder sb = new StringBuilder();
        sb.append("Lista de películas:\n");
        for (Map.Entry<String, String> entry : listaPeliculas.entrySet()) {
            sb.append("- ")
              .append(entry.getKey())
              .append(" (Director: ")
              .append(entry.getValue())
              .append(")\n");
        }
        return sb.toString();
    }

    @GetMapping("/peliculas/{nombre}")
    public String obtenerPeliculaPorNombre(@PathVariable String nombre) {
        for (Map.Entry<String, String> entry : listaPeliculas.entrySet()) {
            if (entry.getKey().equalsIgnoreCase(nombre)) {
                return "Película: " + entry.getKey()
                     + " | Director: " + entry.getValue();
            }
        }
        return "La película no se encuentra en nuestra lista.";
    }

    @GetMapping("/peliculas/director/{nombre}")
    public String obtenerPeliculasPorDirector(@PathVariable String nombre) {
        StringBuilder sb = new StringBuilder();
        sb.append("Películas del director ").append(nombre).append(":\n");
        int contador = 0;
        for (Map.Entry<String, String> entry : listaPeliculas.entrySet()) {
            if (entry.getValue().equalsIgnoreCase(nombre)) {
                sb.append("- ").append(entry.getKey()).append("\n");
                contador++;
            }
        }
        if (contador == 0) {
            return "No contamos con películas con ese director en nuestra lista.";
        }
        return sb.toString();
    }
}