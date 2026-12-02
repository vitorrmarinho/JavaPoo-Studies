package Questão3.application;

import Questão2.entities.Data;
import Questão3.entities.Voo;
import Questão3.entities.VooFumante;

public class Program {
    public static void main(String[] args) {

        // Criando o voo
        Data data = new Data(10, 12, 2026);
        Voo voo1 = new Voo(101, data);

        // Testando os dados do voo
        System.out.println("Número: " + voo1.getVoo());
        System.out.println("Data: " + voo1.getData());

        // Testando a próxima cadeira livre
        System.out.println("\nPróxima cadeira livre: " + voo1.proximoLivre());

        // Ocupando cadeiras
        System.out.println("\nOcupando cadeira 1: " + voo1.ocupa(1));
        System.out.println("Ocupando cadeira 2: " + voo1.ocupa(2));
        System.out.println("Ocupando cadeira 3: " + voo1.ocupa(3));

        // Tentando ocupar uma cadeira já ocupada
        System.out.println("\nOcupando cadeira 2 novamente: " + voo1.ocupa(2));

        // Testando cadeiras inválidas
        System.out.println("Ocupando cadeira 0: " + voo1.ocupa(0));
        System.out.println("Ocupando cadeira 101: " + voo1.ocupa(101));

        // Verificando cadeiras
        System.out.println("\nCadeira 1 ocupada? " + voo1.verifica(1));
        System.out.println("Cadeira 5 ocupada? " + voo1.verifica(5));

        // Verificando vagas
        System.out.println("\nVagas disponíveis: " + voo1.vagas());

        // Clonando o voo
        Voo voo2 = voo1.clone();

        System.out.println("\nVagas no voo original: " + voo1.vagas());
        System.out.println("Vagas no voo clonado: " + voo2.vagas());

        // Testando a independência dos objetos
        voo2.ocupa(4);

        System.out.println("\nApós ocupar cadeira 4 no clone:");
        System.out.println("Vagas no original: " + voo1.vagas());
        System.out.println("Vagas no clone: " + voo2.vagas());

        System.out.println("Cadeira 4 no original: " + voo1.verifica(4));
        System.out.println("Cadeira 4 no clone: " + voo2.verifica(4));

        // Alterando o objeto original
        voo1.ocupa(5);

        System.out.println("\nApós ocupar cadeira 5 no original:");
        System.out.println("Cadeira 5 no original: " + voo1.verifica(5));
        System.out.println("Cadeira 5 no clone: " + voo2.verifica(5));

        // testa VooFumante
        VooFumante voo = new VooFumante(101, new Data(2,12,2026),100,20);
    }
}