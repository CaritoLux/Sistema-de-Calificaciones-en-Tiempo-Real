/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.unidad2.listas;
import java.util.Scanner;

/**
 * 
 * @author Cesar
 * Grupo: 4C
 * Matricula: 20251035
 * 
 */
public class Calificaciones {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ListaCalificaciones lista = new ListaCalificaciones();
        int opcion;

        do {
            System.out.println("\n===== CALIFICACIONES DEL EXAMEN =====");
            System.out.println("1. Registrar calificacion");
            System.out.println("2. Ver lista ordenada");
            System.out.println("3. Consultar por posicion");
            System.out.println("4. Ver minima, maxima y mediana");
            System.out.println("5. Corregir calificacion");
            System.out.println("6. Eliminar calificacion");
            System.out.println("7. Buscar calificacion");
            System.out.println("8. Total de estudiantes que entregaron");
            System.out.println("0. Salir");
            opcion = leerEntero(scanner, "Elige una opcion: ");

            switch (opcion) {
                case 1 -> {
                    int cal = leerEntero(scanner, "Calificacion (0 a 100): ");
                    if (ListaCalificaciones.esValida(cal)) {
                        lista.insertarOrdenado(cal);
                        System.out.println("Registrada. " + lista);
                    } else {
                        System.out.println("Calificacion invalida, debe estar entre 0 y 100.");
                    }
                }
                case 2 -> System.out.println(lista.estaVacia() ? "Aun no hay calificaciones." : lista.toString());
                case 3 -> {
                    if (hayDatos(lista)) {
                        int pos = leerEntero(scanner, "Posicion (1 a " + lista.getTamanio() + "): ");
                        if (pos >= 1 && pos <= lista.getTamanio()) {
                            System.out.println("Calificacion en la posicion " + pos + ": " + lista.obtener(pos));
                        } else {
                            System.out.println("Posicion invalida.");
                        }
                    }
                }
                case 4 -> {
                    if (hayDatos(lista)) {
                        System.out.println("Minima: " + lista.minima());
                        System.out.println("Maxima: " + lista.maxima());
                        System.out.println("Mediana: " + lista.mediana());
                    }
                }
                case 5 -> {
                    if (hayDatos(lista)) {
                        System.out.println(lista);
                        int pos = leerEntero(scanner, "Posicion a corregir (1 a " + lista.getTamanio() + "): ");
                        int nueva = leerEntero(scanner, "Nueva calificacion (0 a 100): ");
                        if (pos < 1 || pos > lista.getTamanio()) {
                            System.out.println("Posicion invalida.");
                        } else if (!ListaCalificaciones.esValida(nueva)) {
                            System.out.println("Calificacion invalida, debe estar entre 0 y 100.");
                        } else {
                            int anterior = lista.corregir(pos, nueva);
                            System.out.println("Se corrigio " + anterior + " por " + nueva + ". " + lista);
                        }
                    }
                }
                case 6 -> {
                    if (hayDatos(lista)) {
                        int cal = leerEntero(scanner, "Calificacion a eliminar: ");
                        if (lista.eliminar(cal)) {
                            System.out.println("Eliminada. " + lista);
                        } else {
                            System.out.println("No existe esa calificacion en la lista.");
                        }
                    }
                }
                case 7 -> {
                    int cal = leerEntero(scanner, "Calificacion a buscar: ");
                    if (lista.buscar(cal)) {
                        System.out.println("Si, alguien saco " + cal + ".");
                    } else {
                        System.out.println("Nadie saco " + cal + ".");
                    }
                }
                case 8 -> System.out.println("Estudiantes que entregaron: " + lista.getTamanio());
                case 0 -> System.out.println("Fin del programa.");
                default -> System.out.println("Opcion invalida.");
            }
        } while (opcion != 0);
    }

    // Lee un numero entero; si el usuario escribe otra cosa lo vuelve a pedir
    private static int leerEntero(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = scanner.nextLine().trim();
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                System.out.println("Escribe un numero entero.");
            }
        }
    }

    // Avisa si la lista esta vacia para no consultar sobre nada
    private static boolean hayDatos(ListaCalificaciones lista) {
        if (lista.estaVacia()) {
            System.out.println("Aun no hay calificaciones.");
            return false;
        }
        return true;
    }
}


//Nodo de la lista: guarda una calificacion y la referencia al siguiente nodo.
class NodoCalificacion {
    private int dato;
    private NodoCalificacion siguiente;

    public NodoCalificacion(int dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    public int getDato() {
        return dato;
    }

    public NodoCalificacion getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoCalificacion siguiente) {
        this.siguiente = siguiente;
    }
}

/**
 * Lista ligada simple que siempre se mantiene ordenada de menor a mayor.
 */
class ListaCalificaciones {
    private NodoCalificacion cabeza;
    private int tamanio;

    public ListaCalificaciones() {
        cabeza = null;
        tamanio = 0;
    }

    // Una calificacion solo es valida si esta entre 0 y 100
    public static boolean esValida(int calificacion) {
        return calificacion >= 0 && calificacion <= 100;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    // Total de estudiantes que ya entregaron
    public int getTamanio() {
        return tamanio;
    }

    public void insertarAlInicio(int dato) {
        NodoCalificacion nuevo = new NodoCalificacion(dato);
        nuevo.setSiguiente(cabeza);
        cabeza = nuevo;
        tamanio++;
    }

    /**
     * Inserta la calificacion en su lugar para que la lista siga ordenada.
     * Complejidad: O(n) en el peor caso.
     */
    public void insertarOrdenado(int dato) {
        // Lista vacia o dato menor o igual que la cabeza: va al inicio
        if (estaVacia() || dato <= cabeza.getDato()) {
            insertarAlInicio(dato);
            return;
        }
        // Se detiene en el nodo ANTERIOR a donde va el nuevo
        NodoCalificacion actual = cabeza;
        while (actual.getSiguiente() != null && actual.getSiguiente().getDato() < dato) {
            actual = actual.getSiguiente();
        }
        NodoCalificacion nuevo = new NodoCalificacion(dato);
        nuevo.setSiguiente(actual.getSiguiente()); // 1. el nuevo apunta al resto
        actual.setSiguiente(nuevo);                // 2. el anterior apunta al nuevo
        tamanio++;
    }

    // Regresa la calificacion en la posicion indicada (la primera es la 1)
    public int obtener(int posicion) {
        if (posicion < 1 || posicion > tamanio) {
            throw new IndexOutOfBoundsException("Posicion invalida: " + posicion);
        }
        NodoCalificacion actual = cabeza;
        for (int i = 1; i < posicion; i++) {
            actual = actual.getSiguiente();
        }
        return actual.getDato();
    }

    // Como la lista esta ordenada, la minima es la primera
    public int minima() {
        return obtener(1);
    }

    // Como la lista esta ordenada, la maxima es la ultima
    public int maxima() {
        return obtener(tamanio);
    }

    // Valor de en medio; si hay cantidad par se promedian los dos centrales
    public double mediana() {
        if (tamanio % 2 == 1) {
            return obtener(tamanio / 2 + 1);
        }
        return (obtener(tamanio / 2) + obtener(tamanio / 2 + 1)) / 2.0;
    }

    // Indica si alguien saco esa calificacion
    public boolean buscar(int calificacion) {
        NodoCalificacion actual = cabeza;
        // Como esta ordenada, se puede dejar de buscar al pasar el valor
        while (actual != null && actual.getDato() <= calificacion) {
            if (actual.getDato() == calificacion) {
                return true;
            }
            actual = actual.getSiguiente();
        }
        return false;
    }

    // Elimina una aparicion de la calificacion; regresa false si no existe
    public boolean eliminar(int calificacion) {
        if (estaVacia()) {
            return false;
        }
        if (cabeza.getDato() == calificacion) {
            cabeza = cabeza.getSiguiente();
            tamanio--;
            return true;
        }
        NodoCalificacion actual = cabeza;
        while (actual.getSiguiente() != null) {
            if (actual.getSiguiente().getDato() == calificacion) {
                // El anterior se salta al nodo eliminado
                actual.setSiguiente(actual.getSiguiente().getSiguiente());
                tamanio--;
                return true;
            }
            actual = actual.getSiguiente();
        }
        return false;
    }

    /**
     * Corrige la calificacion de una posicion. No se cambia el dato en su
     * lugar porque la lista podria quedar desordenada: se elimina la anterior
     * y se inserta la nueva en su posicion correcta. Regresa la anterior.
     */
    public int corregir(int posicion, int nueva) {
        int anterior = obtener(posicion);
        eliminar(anterior);
        insertarOrdenado(nueva);
        return anterior;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        NodoCalificacion actual = cabeza;
        while (actual != null) {
            sb.append(actual.getDato());
            if (actual.getSiguiente() != null) {
                sb.append(" -> ");
            }
            actual = actual.getSiguiente();
        }
        return sb.append("]  Total: ").append(tamanio).toString();
    }
}
