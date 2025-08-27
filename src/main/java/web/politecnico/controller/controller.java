package web.politecnico.controller;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class controller {


    private static final List<Map<String, String>> mensajes = new ArrayList<>();
    static {
        Map<String, String> m1 = new HashMap<>();
        m1.put("mensaje", "¡Hola Mundo!");
        mensajes.add(m1);
        Map<String, String> m2 = new HashMap<>();
        m2.put("mensaje", "¡Bienvenido!");
        mensajes.add(m2);
    }

    @GetMapping("/api/v1")
    public List<Map<String, String>> obtenerMensajes() {
        org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(controller.class);
        logger.info("GET /api/v1");
        logger.debug("Mensajes: {}", mensajes);
        return mensajes;
    }

    @PostMapping("/api/v1")
    public Map<String, String> agregarMensaje(@RequestBody Map<String, String> nuevoMensaje) {
        org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(controller.class);
        logger.info("POST /api/v1");
        if (!nuevoMensaje.containsKey("mensaje") || nuevoMensaje.get("mensaje") == null || nuevoMensaje.get("mensaje").trim().isEmpty()) {
            logger.warn("El campo 'mensaje' es obligatorio");
            throw new IllegalArgumentException("El campo 'mensaje' es obligatorio");
        }
        mensajes.add(nuevoMensaje);
        logger.debug("Mensaje agregado: {}", nuevoMensaje);
        return nuevoMensaje;
    }

    @PutMapping("/api/v1/{index}")
    public Map<String, String> actualizarMensaje(@PathVariable int index, @RequestBody Map<String, String> mensajeActualizado) {
        org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(controller.class);
        logger.info("PUT /api/v1/{}", index);
        if (!mensajeActualizado.containsKey("mensaje") || mensajeActualizado.get("mensaje") == null || mensajeActualizado.get("mensaje").trim().isEmpty()) {
            logger.warn("El campo 'mensaje' es obligatorio");
            throw new IllegalArgumentException("El campo 'mensaje' es obligatorio");
        }
        if (index >= 0 && index < mensajes.size()) {
            mensajes.set(index, mensajeActualizado);
            logger.debug("Mensaje actualizado en {}: {}", index, mensajeActualizado);
            return mensajeActualizado;
        } else {
            logger.warn("Índice fuera de rango: {}", index);
            throw new IllegalArgumentException("Índice fuera de rango");
        }
    }

    @DeleteMapping("/api/v1/{index}")
    public Map<String, String> eliminarMensaje(@PathVariable int index) {
        org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(controller.class);
        logger.info("DELETE /api/v1/{}", index);
        if (index >= 0 && index < mensajes.size()) {
            Map<String, String> mensajeEliminado = mensajes.remove(index);
            logger.debug("Mensaje eliminado en {}: {}", index, mensajeEliminado);
            return mensajeEliminado;
        } else {
            logger.warn("Índice fuera de rango: {}", index);
            throw new IllegalArgumentException("Índice fuera de rango");
        }
    }
@ExceptionHandler(IllegalArgumentException.class)
public Map<String, String> handleIllegalArgumentException(IllegalArgumentException ex) {
    Map<String, String> error = new HashMap<>();
    error.put("error", ex.getMessage());
    return error;
}
}


