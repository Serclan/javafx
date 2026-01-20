/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javafx;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class NotaData {
    public static class Asignatura {
        String nombre;
        double nota;
        int peso;

        public Asignatura(String nombre, double nota, int peso) {
            this.nombre = nombre;
            this.nota = nota;
            this.peso = peso;
        }
    }

    public static ObservableList<Asignatura> listaNotas = FXCollections.observableArrayList();

    public static double calcularPromedioPonderado() {
        if (listaNotas.isEmpty()) return 0.0;
        double sumaPonderada = 0.0;
        int sumaPesos = 0;
        for (Asignatura a : listaNotas) {
            sumaPonderada += a.nota * a.peso;
            sumaPesos += a.peso;
        }
        return (sumaPesos > 0) ? sumaPonderada / sumaPesos : 0.0;
    }

    public static void limpiar() {
        listaNotas.clear();
    }
}