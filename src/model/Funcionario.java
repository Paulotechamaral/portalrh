package model;
import java.util.ArrayList;
import java.util.List;

public abstract class Funcionario {
    protected int id;
    protected String nome;
    protected TipoFuncionario tipo;
    protected List<RegistroPonto> registros = new ArrayList<>();

    public void adicionarRegistro(RegistroPonto registro) {
        registros.add(registro);
    }

    public void listarRegistros() {
        if (registros.isEmpty()) {
            System.out.println("Nenhum registro encontrado.");
            return;
        }

        for (RegistroPonto r : registros) {
            System.out.println(r);
        }
    }

    public Funcionario(int id, String nome, TipoFuncionario tipo){
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public TipoFuncionario getTipo() {
        return tipo;
    }
    public abstract boolean podeBaterPonto();
    public abstract int limiteHorasExtras();

    @Override
    public String toString(){
        return "ID " + id + "Nome: " + nome + "Tipo: " + tipo;
    }

}
