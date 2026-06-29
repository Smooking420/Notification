package com.sistemaNotificaciones;

public class Notificador {

    private Notificacion metodos[];
    private int indice = 0;

    public Notificador(){
        metodos=new Notificacion[3];
    }
    public void agregarNotificacion(Notificacion metodo){
        if(indice<metodos.length){
            metodos[indice]=metodo;
            indice++;
        }else{
            System.out.println("No se puede agregar mas notificaciones");
        }
    }
    public void enviarNotificacion(String destinatario, String mensaje){
        for(int i=0;i<indice;i++){
            metodos[i].alerta(destinatario, mensaje);
        }
    }

}
