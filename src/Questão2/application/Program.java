import Questão2.entities.Data;


void main() {
    Data d1 = new Data(10, 5, 2020);
    Data d2 = new Data(31, 2, 2024);
    Data d3 = new Data(15, 13, 2020);

    System.out.println("d1: " + d1.getDia() + "/" + d1.getMes() + "/" + d1.getAno());
    System.out.println("d2: " + d2.getDia() + "/" + d2.getMes() + "/" + d2.getAno());
    System.out.println("d3: " + d3.getDia() + "/" + d3.getMes() + "/" + d3.getAno());

    // Mês por extenso
    System.out.println("Mês por extenso de d1: " + d1.getMesExtenso());


    System.out.println("2024 é bissexto? " + d1.bissexto(2024));
    System.out.println("1900 é bissexto? " + d1.bissexto(1900));
    System.out.println("2000 é bissexto? " + d1.bissexto(2000));


    Data igual = new Data(10, 5, 2020);
    Data maior = new Data(11, 5, 2020);
    Data menor = new Data(9, 5, 2020);

    System.out.println("Iguais: " + d1.comparar(igual));
    System.out.println("Corrente maior: " + d1.comparar(menor));
    System.out.println("Corrente menor: " + d1.comparar(maior));


    Data copia = d1.clone();
    System.out.println("Cópia: " + copia.getDia() + "/" + copia.getMes() + "/" + copia.getAno());
    System.out.println("Mesmo objeto? " + (d1 == copia));

}