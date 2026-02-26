package modelo;

import java.io.Serializable;

public class Tarea implements Serializable {
    private int id;
    private String descripcion;
    private Prioridad prioridad;
    
    public enum Prioridad {
        ALTA("Alta"),
        MEDIA("Media"),
        BAJA("Baja");
        
        private String valor;
        
        Prioridad(String valor) {
            this.valor = valor;
        }
        
        public String getValor() {
            return valor;
        }
        
        public static Prioridad fromString(String texto) {
            for (Prioridad p : Prioridad.values()) {
                if (p.valor.equalsIgnoreCase(texto) || p.name().equalsIgnoreCase(texto)) {
                    return p;
                }
            }
            return null;
        }
    }
    
    public Tarea(int id, String descripcion, Prioridad prioridad) {
        validarCampos(id, descripcion, prioridad);
        this.id = id;
        this.descripcion = descripcion.trim();
        this.prioridad = prioridad;
    }
    
    private void validarCampos(int id, String descripcion, Prioridad prioridad) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser un número positivo");
        }
        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException("La descripción no puede estar vacía");
        }
        if (prioridad == null) {
            throw new IllegalArgumentException("La prioridad es obligatoria");
        }
    }
    
    // Getters y Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser un número positivo");
        }
        this.id = id;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public void setDescripcion(String descripcion) {
        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException("La descripción no puede estar vacía");
        }
        this.descripcion = descripcion.trim();
    }
    
    public Prioridad getPrioridad() {
        return prioridad;
    }
    
    public void setPrioridad(Prioridad prioridad) {
        if (prioridad == null) {
            throw new IllegalArgumentException("La prioridad es obligatoria");
        }
        this.prioridad = prioridad;
    }
    
    @Override
    public String toString() {
        return String.format("ID: %d | Prioridad: %s | Descripción: %s", 
                           id, prioridad.getValor(), descripcion);
    }
    
    public String[] toRowData() {
        return new String[]{
            String.valueOf(id),
            descripcion,
            prioridad.getValor()
        };
    }
}