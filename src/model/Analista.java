package model;

public class Analista extends Funcionario{
    public Analista(int id, String nome){
        super(id,nome,TipoFuncionario.Analista);
    }

    @Override
    public boolean podeBaterPonto(){
        return false;
    }

    @Override
    public int limiteHorasExtras(){
        return 3;
    }
}
