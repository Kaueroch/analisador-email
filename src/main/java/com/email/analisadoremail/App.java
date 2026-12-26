package com.email.analisadoremail;

public class App {

    public static String saudacao(String nome) {
        return "Olá, " + nome + "!";
    }

    public static void main(String[] args) {
        System.out.println(saudacao("Maven"));
    }
}
