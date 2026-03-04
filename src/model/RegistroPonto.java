package model;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;

public class RegistroPonto {

    private LocalDate data;
    private LocalTime entrada;
    private LocalTime saida;
    private double horasTrabalhadas;

    public RegistroPonto(LocalDate data,LocalTime entrada,LocalTime saida){
        this.data = data;
        this.entrada = entrada;
        this.saida = saida;
            calcularHoras();
    }

    public void calcularHoras(){
        long horas = Duration.between(entrada, saida).toHours();
        this.horasTrabalhadas = horas - 1; //desconto de 1 hora de almoço
    }

    public double getHorasTrabalhadas() {
        return horasTrabalhadas;
    }

    public LocalDate getData() {
        return data;
    }

    @Override
    public String toString(){
        return "Data: " + data + "Entrada: " + entrada + "Saida: " + saida + "Horas trabalhadas: " + horasTrabalhadas;
    }
}
