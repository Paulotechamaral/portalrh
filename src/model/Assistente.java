package model;

public class Assistente extends Funcionario{
    public Assistente(int id, String nome){
        super(id,nome,TipoFuncionario.Assistente);
    }

    @Override
    public boolean podeBaterPonto(){
        return false;
    }

    @Override
    public int limiteHorasExtras(){
        return 2;
    }
}
