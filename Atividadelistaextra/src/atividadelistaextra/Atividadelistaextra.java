package atividadelistaextra;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import model.ContaSalario;

public class Atividadelistaextra {
    public static void main(String[] args) {
        // Cria uma lista de objetos ContaSalario
        List<ContaSalario> contasSalario = new ArrayList<>();
        contasSalario.add(new ContaSalario("Ana Paula", "Financeiro", 4500.00));
        contasSalario.add(new ContaSalario("Carlos Alberto", "TI", 6200.00));
        contasSalario.add(new ContaSalario("Mariana Silva", "Recursos Humanos", 3800.00));
        contasSalario.add(new ContaSalario("João Victor", "Financeiro", 4800.00));
        contasSalario.add(new ContaSalario("Fernanda Costa", "Marketing", 5500.00));
        contasSalario.add(new ContaSalario("Pedro Henrique", "TI", 7500.00));
        contasSalario.add(new ContaSalario("Luciana Santos", "Recursos Humanos", 4100.00));
        contasSalario.add(new ContaSalario("Rafael Oliveira", "Financeiro", 5100.00));
        contasSalario.add(new ContaSalario("Beatriz Lima", "Marketing", 5900.00));
        contasSalario.add(new ContaSalario("Gustavo Pereira", "TI", 6800.00));
        contasSalario.add(new ContaSalario("Patricia Souza", "Recursos Humanos", 4000.00));
        contasSalario.add(new ContaSalario("Felipe Martins", "Financeiro", 4900.00));
        contasSalario.add(new ContaSalario("Camila Rodrigues", "Marketing", 6100.00));
        contasSalario.add(new ContaSalario("Ricardo Santos", "TI", 7100.00));
        contasSalario.add(new ContaSalario("Vanessa Almeida", "Recursos Humanos", 4200.00));

        // Mapas para armazenar a soma dos salários e a contagem de funcionários por setor
        Map<String, Double> somaSalariosPorSetor = new HashMap<>();
        Map<String, Integer> contagemFuncionariosPorSetor = new HashMap<>();
        double somaTotalSalarios = 0.0;

        // Itera sobre a lista para calcular os totais
        for (ContaSalario conta : contasSalario) {
            String setor = conta.getSetor();
            double salario = conta.getSalario();

            // Soma dos salários por setor
            somaSalariosPorSetor.put(setor, somaSalariosPorSetor.getOrDefault(setor, 0.0) + salario);

            // Contagem de funcionários por setor
            contagemFuncionariosPorSetor.put(setor, contagemFuncionariosPorSetor.getOrDefault(setor, 0) + 1);

            // Soma total dos salários
            somaTotalSalarios += salario;
        }

        // Exibe os resultados
        System.out.println("--- Soma de Salários por Setor ---");
        for (Map.Entry<String, Double> entry : somaSalariosPorSetor.entrySet()) {
            System.out.printf("Setor %s: R$ %.2f%n", entry.getKey(), entry.getValue());
        }

        System.out.println("\n--- Média de Salários por Setor ---");
        for (Map.Entry<String, Double> entry : somaSalariosPorSetor.entrySet()) {
            String setor = entry.getKey();
            double soma = entry.getValue();
            int contagem = contagemFuncionariosPorSetor.get(setor);
            double media = soma / contagem;
            System.out.printf("Setor %s: R$ %.2f%n", setor, media);
        }

        System.out.println("\n--- Soma Total de Salários ---");
        System.out.printf("Soma de todos os salários: R$ %.2f%n", somaTotalSalarios);
    }
}