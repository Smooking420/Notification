package com.sistemaNotificaciones;

public class Notificacion {

    String tipo = "";

    public Notificacion(String tipo){
        this.tipo=tipo;

    }

    public void alerta(String destinatario, String mensaje){
        System.out.println(tipo+" notificacion enviada al " 
        + destinatario + " con el mensaje " + mensaje);
    }


}
