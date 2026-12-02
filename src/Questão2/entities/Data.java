package Questão2.entities;
public class Data {
    private int dia;
    private int mes;
    private int ano;

    private static final String[] MESES = {
            "janeiro" , "fevereiro", "março", "abril", "maio" , "junho", "julho", "agosto",
            "setembro", "outubro" , "novembro", "dezembro"
    };
    public Data(int dia, int mes, int ano){
        if (dataValida(dia, mes, ano)){
            this.dia = dia;
            this.mes = mes;
            this.ano = ano;
        }
        else{
            this.dia = 1;
            this.mes = 1;
            this.ano = 1;
        }
    }

    private static boolean anoBissexto(int ano){
        return (ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0);
    }
    private static int diasDoMes(int mes, int ano){
        switch (mes){
            case 2:
                return anoBissexto(ano) ? 29 : 28;
            case 4: case 6: case 9: case 11:
                return 30;
            default:
                return 31;
        }
    }
    private static boolean dataValida(int dia, int mes,int ano){
        if (ano < 1) return false;
        if (mes < 1 || mes > 12) return false;
        return dia >= 1 && dia <= diasDoMes(mes, ano);
    }
    public int compara(Data outra){
        if(this.ano != outra.ano) return this.ano > outra.ano ? 1 : -1;
        if (this.mes != outra.mes) return this.mes > outra.mes ? 1 : -1;
        if (this.dia != outra.dia) return this.dia > outra.dia ? 1 : -1;
        return 0;
    }
    public int getDia(){
        return dia;
    }
    public int getMes(){
        return mes;
    }
    public String getMesExtenso(){
        return MESES[mes - 1];
    }
    public int getAno(){
        return ano;
    }
    public boolean isBissexto(){
        return anoBissexto(ano);
    }
    @Override
    public Data clone(){
        return new Data(dia, mes, ano);
    }
    @Override
    public String toString(){
        return String.format("%02d/%02d/%04d", dia, mes, ano);
    }
}
