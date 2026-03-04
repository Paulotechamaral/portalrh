package model;

public class Coordenador extends Funcionario{
    public Coordenador(int id, String nome){
        super(id,nome,TipoFuncionario.Coordenador);
    }

    @Override
    public boolean podeBaterPonto(){
        return false;
    }

    @Override
    public int limiteHorasExtras(){
        return 5;
    }
}
