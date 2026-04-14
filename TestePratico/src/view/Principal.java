package view;

/**
 * @author Kalidsa Oliveira
 * Teste Prático de Programação -> Classe Principal
 * Data: 14/04/2026
 */

import controller.FuncionarioController;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;
import model.Funcionario;

public class Principal {

    public static void main(String[] args) {
        FuncionarioController controller = new FuncionarioController();
        BigDecimal salarioMinimo = new BigDecimal("1212.00");

        // 3.1 - Inserir todos os funcionários, na mesma ordem e informações da tabela
        controller.carregarDadosIniciais();

        // 3.2 - Remover o funcionário “João” da lista
        controller.removerPorNome("João");

        // 3.3 - Imprimir todos os funcionários com todas suas informações, sendo que:
        // • informação de data deve ser exibido no formato dd/mm/aaaa;
        // • informação de valor numérico deve ser exibida no formatado com separador de milhar como ponto e decimal como vírgula.
        System.out.println("--- 3.3: Funcionários cadastrados ---");
        imprimirLista(controller.getFuncionarios(), controller);

        // 3.4 - Os funcionários receberam 10% de aumento de salário, atualizar a lista de funcionários com novo valor.
        controller.aplicarAumento(new BigDecimal("0.10"));

        // 3.5 - Agrupar os funcionários por função em um MAP, sendo a chave a “função” e o valor a “lista de funcionários”.
        // 3.6 - Imprimir os funcionários, agrupados por função.
        System.out.println("\n--- 3.6: Agrupados por Função ---");
        Map<String, List<Funcionario>> agrupados = controller.agruparPorFuncao();
        agrupados.forEach((funcao, lista) -> {
            System.out.println("\n=== FUNÇÃO: " + funcao + " ===");
            imprimirLista(lista, controller);
            System.out.println("\n");
            
        });

        // 3.8 - Imprimir os funcionários que fazem aniversário no mês 10 e 12.
        System.out.println("\n--- 3.8: Aniversariantes Outubro (10) e Dezembro (12) ---");
        imprimirLista(controller.getAniversariantes(10, 12), controller);

        // 3.9 - Imprimir o funcionário com a maior idade, exibir os atributos: nome e idade.
        Funcionario maisVelho = controller.getMaisVelho();
        long idade = java.time.Period.between(maisVelho.getDataNascimento(), java.time.LocalDate.now()).getYears();
        System.out.println("\n--- 3.9: Mais Velho ---\nNome: " + maisVelho.getNome() + " | Idade: " + idade);

        // 3.10 - Imprimir a lista de funcionários por ordem alfabética.
        System.out.println("\n--- 3.10: Ordem Alfabética ---");
        imprimirLista(controller.getOrdemAlfabetica(), controller);

        // 3.11 - Imprimir o total dos salários dos funcionários.
        System.out.println("\n--- 3.11: Total Salários: R$ " + controller.formatarDinheiro(controller.getTotalSalarios()));

        // 3.12 - Imprimir quantos salários mínimos ganha cada funcionário, considerando que o salário mínimo é R$1212.00.
        System.out.println("\n--- 3.12: Quantidade de Salários Mínimos ---");
        for (Funcionario f : controller.getFuncionarios()) {
            BigDecimal qtdMinimos = f.getSalario().divide(salarioMinimo, 2, RoundingMode.HALF_UP);
            System.out.println(f.getNome() + " ganha " + qtdMinimos + " salários mínimos.");
        }
    }

    // Método auxiliar na View para evitar repetição de código de impressão
    private static void imprimirLista(List<Funcionario> lista, FuncionarioController controller) {
        for (Funcionario f : lista) {
            System.out.println(String.format("Nome: %s | Data: %s | Salário: %s | Cargo: %s",
                    f.getNome(), 
                    controller.formatarData(f.getDataNascimento()), 
                    controller.formatarDinheiro(f.getSalario()), 
                    f.getFuncao()));
        }
    }
}