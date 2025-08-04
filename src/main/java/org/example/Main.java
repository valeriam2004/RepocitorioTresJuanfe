package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String verde="\u001b[32m";
        String rojo="\u001b[31m";
        String amarillo="\u001b[33m";
        String azul="\u001b[34m";
        String purpura= "\u001b[35m";
        String negro="\u001b[30m";
        System.out.println(amarillo+"*** FABRICA DE LICORES \uD83C\uDF79 ***");
        System.out.println("*********************");

        Scanner leerDato = new Scanner(System.in);

        System.out.println("Bienvenido:");
        System.out.println("Ingresa tu usuario");
        String nombreUsuario=leerDato.nextLine();

        System.out.println("ingresa tu contraseña\uD83D\uDD10\uD83D\uDD11");
        String contraseñaUsuario=leerDato.nextLine();

        System.out.println("El usuario ingresado fue:"+nombreUsuario);
        System.out.println("La contraseña ingresada fue:"+contraseñaUsuario);

    }

    }
