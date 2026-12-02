package Questão3.entities;

import Questão2.entities.Data;

public class VooFumante extends Voo {

    private int cadeirasFumantes;

    public VooFumante(int numero, Data data, int maxVagas, int cadeirasFumantes) {
        super(numero, data, maxVagas);

        if (cadeirasFumantes < 0 || cadeirasFumantes > maxVagas) {
            throw new IllegalArgumentException("Quantidade de cadeiras fumantes inválida");
        }

        this.cadeirasFumantes = cadeirasFumantes;
    }

    public char tipo(int cadeira) {

        if (cadeira < 1 || cadeira > getMaxVagas()) {
            throw new IllegalArgumentException("Cadeira inexistente");
        }

        int inicioFumantes = getMaxVagas() - cadeirasFumantes + 1;

        if (cadeira >= inicioFumantes) {
            return 'F';
        } else {
            return 'N';
        }
    }

    @Override
    public VooFumante clone() {
        Voo copia = super.clone();

        VooFumante copiaFumante = new VooFumante(
                copia.getVoo(),
                copia.getData(),
                copia.getMaxVagas(),
                this.cadeirasFumantes
        );

        for (int i = 1; i <= getMaxVagas(); i++) {
            if (copia.verifica(i)) {
                copiaFumante.ocupa(i);
            }
        }

        return copiaFumante;
    }
}