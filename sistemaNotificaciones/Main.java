package com.sistemaNotificaciones;

public class Main {
    public static void main(String[] args) {
        Notificacion correo = new Correo("Correo");
        Notificacion sms = new SMS("SMS");
        Notificacion app = new App("App");

        Notificador notificador = new Notificador();
        notificador.agregarNotificacion(app);
        notificador.agregarNotificacion(sms);
        notificador.agregarNotificacion(correo);

        Notificacion notificacion = (Notificacion) sms;
        notificacion.alerta("usuario234",
         "Se ha realizado un retiro de $500");

        Notificacion notificacion2 = (Notificacion) app;
        notificacion2.alerta("ususario123",
        "Se ha realizado un retiro de $200");
    }

    public static void imprimirRespuesta(Notificacion correo){
        Correo correo1 = (Correo) correo;
        correo1.imprimirRespuesta();
    }
}
