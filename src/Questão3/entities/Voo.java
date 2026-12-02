package Questão3.entities;
import Questão2.entities.Data;

public class Voo {
    private int numero;
    private Data data;
    private boolean[] ocupadas = new boolean[100]; // índice 0 = cadeira 1

    public Voo(int numero, Data data) {
        this.numero = numero;
        this.data = data.clone();
    }

    /** Número da primeira cadeira livre, ou 0 se o voo estiver lotado. */
    public int proximoLivre() {
        for (int i = 0; i < ocupadas.length; i++) {
            if (!ocupadas[i]) {
                return i + 1;
            }
        }
        return 0;
    }

    /** Retorna true se a cadeira estiver ocupada (false se livre ou inexistente). */
    public boolean verifica(int cadeira) {
        if (cadeira < 1 || cadeira > ocupadas.length) {
            return false;
        }
        return ocupadas[cadeira - 1];
    }

    /** Ocupa a cadeira. Retorna false se ela não existir ou já estiver ocupada. */
    public boolean ocupa(int cadeira) {
        if (cadeira < 1 || cadeira > ocupadas.length || ocupadas[cadeira - 1]) {
            return false;
        }
        ocupadas[cadeira - 1] = true;
        return true;
    }

    /** Quantidade de cadeiras livres. */
    public int vagas() {
        int livres = 0;
        for (boolean o : ocupadas) {
            if (!o) {
                livres++;
            }
        }
        return livres;
    }

    public int getVoo() { return numero; }

    public Data getData() {return data.clone(); }

    public Voo clone(){
        Voo copia = new Voo(this.numero, this.data);
        copia.ocupadas = this.ocupadas.clone();
        return copia;
    }
}
