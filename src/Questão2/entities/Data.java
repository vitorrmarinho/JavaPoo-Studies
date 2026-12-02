package Questão2.entities;
public class Data {
    private int dia;
    private int mes;
    private int ano;

    // O construtor com o metodo de validar para ver se os parametros são permitidos
    public Data(int dia, int mes, int ano) {
        if(validarData(dia, mes, ano)){
            this.dia = dia;
            this.mes = mes;
            this.ano = ano;
        }else{
            //Se nao exister a data inserida ele vai igualar tudo a um = 1/1/1

            this.dia = 1;
            this.mes = 1;
            this.ano = 1;

        }

    }

    private boolean validarData(int dia, int mes, int ano){
        //Valida a data para ver se ela pode existir
        if(ano < 1) return false;
        if(mes < 1 || mes > 12) return false;
        //Usa a função conferirData para se o mes tem os dias permitidos para que possa ser inserido
        if(dia < 1 || dia > conferirData(mes, ano)) return false;
        // Se tudo ocorrer bem ele retorna true
        return true;

    }

    public boolean bissexto(int ano){
        //Verifica se o ano eh bissexto
        if((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0)){
            return true;

        }
        return false;

    }

    private int conferirData(int mes, int ano){
        // Confere o mes para saber quantos dias ele vai ter
        switch (mes) {
            case 2:
                return (bissexto(ano)) ? 29 : 28;

            case 4: case 6: case 9: case 11:
                return 30;

            default:
                return 31;

        }
    }

    //Mostra o valor que esta guardado no objeto
    public int getDia() {
        return dia;
    }

    public int getMes() {
        return mes;
    }

    public int getAno() {
        return ano;
    }

    // Ja o set muda o valor do objeto para o que foi recebisdo

    //Vai voltar o nome dependendo do espaço que foi inserido
    public String getMesExtenso(){
        String[] nomes = {"Janeiro", "Fevereiro", "Marco", "Abril",
                "Maio", "Junho", "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"};

        // Retorna o valor do mes inserido voltando o nome do mes
        return nomes[mes - 1];

    }

    //Verifica se o mes eh igual ao outro e retorna um numero
    public int comparar(Data data){
        if(this.ano > data.ano){
            return 1;

        }else{
            if(this.ano < data.ano){
                return -1;

            }else{
                if(this.mes > data.mes){
                    return 1;

                }else{
                    if(this.mes < data.mes){
                        return -1;

                    }else{
                        if(this.dia > data.dia){
                            return 1;

                        }else{
                            if(this.dia < data.dia){
                                return -1;

                            }else{
                                return 0;

                            }
                        }
                    }
                }
            }
        }
    }

    //Clona os valores
    public Data clone(){
        return new Data(this.dia, this.mes, this.ano);

    }
}
