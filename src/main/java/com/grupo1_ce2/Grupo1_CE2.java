/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.grupo1_ce2;

import javax.swing.JOptionPane;

/**
 *
 * @author sheil
 */
public class Grupo1_CE2 {

    public static void main(String[] args) {
        ListaVuelos listaVuelos = new ListaVuelos();
        ListaPistaCircular pista = new ListaPistaCircular();

        while (true) {
            String menu = "Menú:\n"
                    + "1. Agregar vuelo\n"
                    + "2. Agregar pasajeros a un vuelo\n"
                    + "3. Mostrar vuelos y pasajeros\n"
                    + "4. Agregar vuelos a pista circular\n"
                    + "5. Mostrar vuelos en pista\n"
                    + "6. Despegar vuelo (eliminar de pista)\n"
                    + "7. Salir";

            int opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));

            switch (opcion) {
                case 1: {
                    int id = Integer.parseInt(JOptionPane.showInputDialog("Ingrese ID del vuelo"));
                    String hora = JOptionPane.showInputDialog("Ingrese hora de salida");
                    String destino = JOptionPane.showInputDialog("Ingrese destino");
                    listaVuelos.agregarVuelo(id, hora, destino);
                    JOptionPane.showMessageDialog(null, "Vuelo agregado");
                    break;
                }
                case 2: {
                    if (listaVuelos.getCabeza() == null) {
                        JOptionPane.showMessageDialog(null, "No hay vuelos registrados");
                        break;
                    }
                    int idVuelo = Integer.parseInt(JOptionPane.showInputDialog("Ingrese ID del vuelo para agregar pasajeros"));
                    NodoVuelo vuelo = listaVuelos.getCabeza();
                    boolean encontrado = false;
                    while (vuelo != null) {
                        if (vuelo.getIdVuelo() == idVuelo) {
                            encontrado = true;
                            int cantPasajeros = Integer.parseInt(JOptionPane.showInputDialog("¿Cuántos pasajeros desea agregar?"));
                            for (int i = 0; i < cantPasajeros; i++) {
                                String nombre = JOptionPane.showInputDialog("Nombre pasajero #" + (i + 1));
                                int idBoleto = Integer.parseInt(JOptionPane.showInputDialog("ID boleto pasajero #" + (i + 1)));
                                vuelo.getListaPasajeros().agregarPasajero(nombre, idBoleto, vuelo.getDestino());
                            }
                            JOptionPane.showMessageDialog(null, "Pasajeros agregados");
                            break;
                        }
                        vuelo = vuelo.getSiguiente();
                    }
                    if (!encontrado) {
                        JOptionPane.showMessageDialog(null, "Vuelo no encontrado");
                    }
                    break;
                }
                case 3: {
                    if (listaVuelos.getCabeza() == null) {
                        JOptionPane.showMessageDialog(null, "No hay vuelos registrados");
                        break;
                    }
                    NodoVuelo vuelo = listaVuelos.getCabeza();
                    String info = "";
                    while (vuelo != null) {
                        info += "Vuelo: " + vuelo.getIdVuelo() + ", Hora: " + vuelo.getHoraSalida() + ", Destino: " + vuelo.getDestino() + "\n";
                        NodoPasajero pasajero = vuelo.getListaPasajeros().getCabeza();
                        while (pasajero != null) {
                            info += "  Pasajero: " + pasajero.getNombre() + ", Boleto: " + pasajero.getIdBoleto() + "\n";
                            pasajero = pasajero.getSiguiente();
                        }
                        vuelo = vuelo.getSiguiente();
                    }
                    JOptionPane.showMessageDialog(null, info);
                    break;
                }
                case 4: {
                    NodoVuelo vuelo = listaVuelos.getCabeza();
                    pista = new ListaPistaCircular(); 
                    while (vuelo != null) {
                        pista.agregarVuelo(vuelo.getIdVuelo(), vuelo.getHoraSalida(), vuelo.getDestino());
                        vuelo = vuelo.getSiguiente();
                    }
                    JOptionPane.showMessageDialog(null, "Vuelos agregados a la pista circular");
                    break;
                }
                case 5: {
                    if (pista.getCabeza() == null) {
                        JOptionPane.showMessageDialog(null, "No hay vuelos en la pista.");
                        break;
                    }
                    NodoPistaCircular actual = pista.getCabeza();
                    String info = "";
                    do {
                        info += "Vuelo: " + actual.getIdVuelo() + ", Hora: " + actual.getHoraSalida() + ", Destino: " + actual.getDestino() + "\n";
                        actual = actual.getSiguiente();
                    } while (actual != pista.getCabeza());
                    JOptionPane.showMessageDialog(null, info);
                    break;
                }
                case 6: {
                    if (pista.getCabeza() == null) {
                        JOptionPane.showMessageDialog(null, "No hay vuelos en la pista.");
                        break;
                    }
                    int idDespegar = Integer.parseInt(JOptionPane.showInputDialog("Ingrese ID del vuelo que despega"));
                    NodoPistaCircular vueloDespegado = pista.extraer(idDespegar);
                    if (vueloDespegado != null) {
                        JOptionPane.showMessageDialog(null, "El vuelo " + idDespegar + " ha despegado.");
                    } else {
                        JOptionPane.showMessageDialog(null, "Vuelo no encontrado en la pista.");
                    }
                    break;
                }
                case 7: {
                    JOptionPane.showMessageDialog(null, "Saliendo del programa");
                    System.exit(0);
                }
                default:
                    JOptionPane.showMessageDialog(null, "Opción inválida");
            }
        }
    }
}
