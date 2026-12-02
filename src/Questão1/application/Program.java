import Questão2.entities.Aluno;

void main() {
    Aluno aluno = new Aluno(001,"Vitor", 5,7,7);
    System.out.printf("Media = %.2f%n", aluno.media());
    System.out.printf("Final necessaria %.2f%n = ", aluno.finalNecessaria());
}
