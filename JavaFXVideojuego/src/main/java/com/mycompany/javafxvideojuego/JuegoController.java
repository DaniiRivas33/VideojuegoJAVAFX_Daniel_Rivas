/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javafxvideojuego;

/**
 *
 * @author danie
 */

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.util.Duration;
import javafx.scene.input.TouchEvent;

import java.util.Random;

public class JuegoController {

    @FXML
    private Label colorObjetivoLabel;
    @FXML
    private Label puntuacionLabel;
    @FXML
    private Label tiempoLabel;
    @FXML
    private Label finJuegoLabel;

    private final String[] colores = {"ROJO", "AZUL", "VERDE", "AMARILLO"};
    private String colorActual;

    private int puntuacion = 0;
    private int tiempo = 60;

    private Timeline temporizador;
    private Random random = new Random();

    @FXML
    public void initialize() {
        finJuegoLabel.setVisible(false);
        nuevoColor();
        iniciarTemporizador();
    }

    private void iniciarTemporizador() {
        temporizador = new Timeline(
            new KeyFrame(Duration.seconds(1), e -> {
                tiempo--;
                if (tiempo < 0) tiempo = 0;

                tiempoLabel.setText("Tiempo: " + tiempo);

                if (tiempo <= 0) {
                    temporizador.stop();
                    finDelJuego();
                }
            })
        );
        temporizador.setCycleCount(Timeline.INDEFINITE);
        temporizador.play();
    }

    private void nuevoColor() {
        colorActual = colores[random.nextInt(colores.length)];
        colorObjetivoLabel.setText("Color: " + colorActual);
    }

    private void comprobar(String colorPulsado) {
        if (tiempo <= 0) return;

        if (colorPulsado.equals(colorActual)) {
            puntuacion++;
            puntuacionLabel.setText("Puntuación: " + puntuacion);
        } else {
            tiempo -= 3;
            if (tiempo < 0) tiempo = 0;
            tiempoLabel.setText("Tiempo: " + tiempo);

            if (tiempo == 0) {
                temporizador.stop();
                finDelJuego();
                return;
            }
        }
        nuevoColor();
    }

    @FXML
    private void pulsarRojo() { comprobar("ROJO"); }

    @FXML
    private void pulsarAzul() { comprobar("AZUL"); }

    @FXML
    private void pulsarVerde() { comprobar("VERDE"); }

    @FXML
    private void pulsarAmarillo() { comprobar("AMARILLO"); }

    // TOUCH
    @FXML
    private void tocarRojo(TouchEvent e) {
        e.consume();
        comprobar("ROJO");
    }

    @FXML
    private void tocarAzul(TouchEvent e) {
        e.consume();
        comprobar("AZUL");
    }

    @FXML
    private void tocarVerde(TouchEvent e) {
        e.consume();
        comprobar("VERDE");
    }

    @FXML
    private void tocarAmarillo(TouchEvent e) {
        e.consume();
        comprobar("AMARILLO");
    }

    private void finDelJuego() {
        finJuegoLabel.setText(
            "¡TIEMPO!Tu puntuación final es: " + puntuacion
        );
        finJuegoLabel.setVisible(true);
    }
}

