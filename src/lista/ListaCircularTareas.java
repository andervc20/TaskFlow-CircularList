package lista;

import modelo.Tarea;
import modelo.Nodo;
import java.util.ArrayList;
import java.util.List;

public class ListaCircularTareas {
    private Nodo ultimo;
    private int tamaño;
    
    public ListaCircularTareas() {
        this.ultimo = null;
        this.tamaño = 0;
    }
    
    // 1. Agregar una nueva tarea
    public void agregarTarea(Tarea tarea) {
        if (tarea == null) {
            throw new IllegalArgumentException("La tarea no puede ser nula");
        }
        
        // Validar ID único
        if (buscarNodoPorId(tarea.getId()) != null) {
            throw new IllegalArgumentException("Ya existe una tarea con el ID: " + tarea.getId());
        }
        
        Nodo nuevoNodo = new Nodo(tarea);
        
        if (estaVacia()) {
            nuevoNodo.setSiguiente(nuevoNodo);
            ultimo = nuevoNodo;
        } else {
            nuevoNodo.setSiguiente(ultimo.getSiguiente());
            ultimo.setSiguiente(nuevoNodo);
            ultimo = nuevoNodo;
        }
        
        tamaño++;
    }
    
    // 2. Eliminar una tarea por ID
    public boolean eliminarTareaPorId(int id) {
        if (estaVacia()) {
            return false;
        }
        
        Nodo actual = ultimo.getSiguiente();
        Nodo anterior = ultimo;
        
        do {
            if (actual.getTarea().getId() == id) {
                if (actual == ultimo && actual == ultimo.getSiguiente()) {
                    // Único elemento
                    ultimo = null;
                } else {
                    anterior.setSiguiente(actual.getSiguiente());
                    if (actual == ultimo) {
                        ultimo = anterior;
                    }
                }
                tamaño--;
                return true;
            }
            anterior = actual;
            actual = actual.getSiguiente();
        } while (actual != ultimo.getSiguiente());
        
        return false;
    }
    
    // 3. Buscar una tarea por ID
    public Tarea buscarTareaPorId(int id) {
        Nodo nodo = buscarNodoPorId(id);
        return nodo != null ? nodo.getTarea() : null;
    }
    
    private Nodo buscarNodoPorId(int id) {
        if (estaVacia()) {
            return null;
        }
        
        Nodo actual = ultimo.getSiguiente();
        do {
            if (actual.getTarea().getId() == id) {
                return actual;
            }
            actual = actual.getSiguiente();
        } while (actual != ultimo.getSiguiente());
        
        return null;
    }
    
    // 4. Mostrar todas las tareas
    public List<Tarea> obtenerTodasLasTareas() {
        List<Tarea> tareas = new ArrayList<>();
        
        if (!estaVacia()) {
            Nodo actual = ultimo.getSiguiente();
            do {
                tareas.add(actual.getTarea());
                actual = actual.getSiguiente();
            } while (actual != ultimo.getSiguiente());
        }
        
        return tareas;
    }
    
    // 5. Mostrar tareas de prioridad alta
    public List<Tarea> obtenerTareasPrioridadAlta() {
        List<Tarea> tareas = new ArrayList<>();
        
        if (!estaVacia()) {
            Nodo actual = ultimo.getSiguiente();
            do {
                if (actual.getTarea().getPrioridad() == Tarea.Prioridad.ALTA) {
                    tareas.add(actual.getTarea());
                }
                actual = actual.getSiguiente();
            } while (actual != ultimo.getSiguiente());
        }
        
        return tareas;
    }
    
    public boolean estaVacia() {
        return ultimo == null;
    }
    
    public int getTamaño() {
        return tamaño;
    }
    
    public void limpiar() {
        ultimo = null;
        tamaño = 0;
    }
}
