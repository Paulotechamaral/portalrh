package model;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

public class PortalRHService {
    private Map<Integer, Funcionario> funcionarios = new HashMap<>();

    //criar funcionario

    public void adicionarFuncionario(Funcionario funcionario){
        funcionarios.put(funcionario.getId(), funcionario);
        System.out.println("Funcionario cadastrado com sucesso!");
    }

    //Buscar funcionario

    public Funcionario buscarFuncionario(int id){
        return funcionarios.get(id);
    }

    //remover funcionario

    public void removerFuncionario(int id){
        if (funcionarios.remove(id) != null){
            System.out.println("Funcionario removido.");
        }else {
            System.out.println("Funcionario não encontrado.");
        }
    }

    //listar funcionarios cadastradoss

    public void listarFuncionarios(){
        if (funcionarios.isEmpty()){
            System.out.println("Nenhum funcionario cadastrado.");
            return;
        }
        funcionarios.values().forEach(System.out::println);
    }


    //registrar ponto

    public void registrarPonto(int id, LocalDate data, LocalTime entrada, LocalTime saida){
        Funcionario funcionario = buscarFuncionario(id);

        if (funcionario == null){
            System.out.println("Funcionario não encontrador.");
            return;
        }
        if (!funcionario.podeBaterPonto()) {
            System.out.println("Este funcionario nao bate ponto.");
            return;
        }

        //validação de horario
        if (saida.isBefore(entrada) || saida.equals(entrada)){
            System.out.println("Horario de saida invalido.");
            return;
        }

        if (entrada.isBefore(LocalTime.of(6, 0))){
            System.out.println("Este funcionario nao pode entrar antes das 06:00");
            return;
        }

        if (saida.isAfter(LocalTime.of(22, 0))){
            System.out.println("A saida nao pode ser apos as 22:00");
            return;
        }

        RegistroPonto registro = new RegistroPonto(data, entrada, saida);

        double horasExtras = registro.getHorasTrabalhadas() - 8;

        if (horasExtras > funcionario.limiteHorasExtras()){
            System.out.println("Limite de horas extras excedido.");
            return;
        }

        funcionario.adicionarRegistro(registro);

        System.out.println("Registro realizado com sucesso.");
    }

}
