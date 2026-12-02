package Questão1.application;

import Questão1.entities.Aluno;

public class Program {

    public static void main(String[] args) {
        Aluno aluno = new Aluno(001,"Vitor", 5,7,7);
        System.out.printf("Media = %.2f%n", aluno.media());
        System.out.printf("Final necessaria %.2f%n = ", aluno.finalNecessaria());

    }
}