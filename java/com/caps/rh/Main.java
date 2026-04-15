package com.caps.rh;

public class Main {
    public static void main(String[] args) {
        Funcionario pam = new Funcionario("Pam Beesly", "123", 2000);
        Gerente michael = new Gerente("Michael Scott", "456", 5000, 2000);

        System.out.println("Funcionária: " + pam.getNome());
        System.out.println("Salário: " + pam.getSalario());

        System.out.println("\nGerente: " + michael.getNome());
        System.out.println("Remuneração total: " + michael.calcularRemuneracaoTotal());

        pam.aplicarAumento(10);
        System.out.println("\nNovo salário da Pam: " + pam.getSalario());
    }
}
