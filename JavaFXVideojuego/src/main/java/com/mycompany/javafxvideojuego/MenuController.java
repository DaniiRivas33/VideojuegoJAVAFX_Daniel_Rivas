/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javafxvideojuego;

/**
 *
 * @author danie
 */

import javafx.event.ActionEvent;
import javafx.application.Platform;
import java.io.IOException;

public class MenuController {

    public void onJugar(ActionEvent event) throws IOException {
        App.setRoot("juego");
    }

    public void onSalir(ActionEvent event) {
        Platform.exit();
    }
}
