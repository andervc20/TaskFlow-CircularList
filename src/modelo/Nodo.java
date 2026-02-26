package modelo;

public class Nodo {
    private Tarea tarea;
    private Nodo siguiente;
    
    public Nodo(Tarea tarea) {
        validarTarea(tarea);
        this.tarea = tarea;
        this.siguiente = null;
    }
    
    private void validarTarea(Tarea tarea) {
        if (tarea == null) {
            throw new IllegalArgumentException("La tarea no puede ser nula");
        }
    }
    
    // Getters y Setters
    public Tarea getTarea() {
        return tarea;
    }
    
    public void setTarea(Tarea tarea) {
        validarTarea(tarea);
        this.tarea = tarea;
    }
    
    public Nodo getSiguiente() {
        return siguiente;
    }
    
    public void setSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }
}
