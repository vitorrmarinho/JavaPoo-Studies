package Questão1.entities;

public class Aluno {
    private int matricula;
    private String nome;
    private double n1;
    private double n2;
    private double notaTrabalho;
    public Aluno(int matricula, String nome, double n1, double n2, double notaTrabalho){
        this.matricula = matricula;
        this.nome = nome;
        this.n1 = n1;
        this.n2 = n2;
        this.notaTrabalho = notaTrabalho;
    }

    public int matricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public double notaTrabalho() {
        return notaTrabalho;
    }

    public void setNotaTrabalho(double notaTrabalho) {
        this.notaTrabalho = notaTrabalho;
    }

    public String nome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double n2() {
        return n2;
    }

    public void setN2(double n2) {
        this.n2 = n2;
    }

    public double n1() {
        return n1;
    }

    public void setN1(double n1) {
        this.n1 = n1;
    }

    public double media(){
        return (n1 * 2.5 + n2 * 2.5 + notaTrabalho * 2)/7;
    }

    public double finalNecessaria(){
        if(media() >=7){
            return 0;
        }
        else {
            return 10 - media();
        }
    }
}

