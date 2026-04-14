package controller;

/**
 * @author Kalidsa Oliveira
 * Teste Prático de Programação -> Classe FuncionarioController
 * Data: 14/04/2026
 */

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import model.Funcionario;

public class FuncionarioController {
    private final List<Funcionario> funcionarios = new ArrayList<>();
    private static final DateTimeFormatter DATA_FORMATADA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    // 3.1 – Inserir todos os funcionários
    public void carregarDadosIniciais() {
        funcionarios.add(new Funcionario("Maria", LocalDate.parse("2000-10-18"), new BigDecimal("2009.44"), "Operador"));
        funcionarios.add(new Funcionario("João", LocalDate.parse("1990-05-12"), new BigDecimal("2284.38"), "Operador"));
        funcionarios.add(new Funcionario("Caio", LocalDate.parse("1961-05-02"), new BigDecimal("9836.14"), "Coordenador"));
        funcionarios.add(new Funcionario("Miguel", LocalDate.parse("1988-10-14"), new BigDecimal("19119.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice", LocalDate.parse("1995-01-05"), new BigDecimal("2234.68"), "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor", LocalDate.parse("1999-11-19"), new BigDecimal("1582.72"), "Operador"));
        funcionarios.add(new Funcionario("Arthur", LocalDate.parse("1993-03-31"), new BigDecimal("4071.84"), "Contador"));
        funcionarios.add(new Funcionario("Laura", LocalDate.parse("1994-07-08"), new BigDecimal("3017.45"), "Gerente"));
        funcionarios.add(new Funcionario("Heloísa", LocalDate.parse("2003-05-24"), new BigDecimal("1606.85"), "Eletricista"));
        funcionarios.add(new Funcionario("Helena", LocalDate.parse("1996-09-02"), new BigDecimal("2799.93"), "Gerente"));
    }

    public List<Funcionario> getFuncionarios() {
        return funcionarios;
    }

    public void removerPorNome(String nome) {
        funcionarios.removeIf(f -> f.getNome().equalsIgnoreCase(nome));
    }

    public void aplicarAumento(BigDecimal percentual) {
        for (Funcionario f : funcionarios) {
            BigDecimal aumento = f.getSalario().multiply(percentual);
            f.setSalario(f.getSalario().add(aumento));
        }
    }

    public Map<String, List<Funcionario>> agruparPorFuncao() {
        Map<String, List<Funcionario>> mapa = new HashMap<>();
        for (Funcionario f : funcionarios) {
            mapa.computeIfAbsent(f.getFuncao(), k -> new ArrayList<>()).add(f);
        }
        return mapa;
    }

    public List<Funcionario> getAniversariantes(int... meses) {
        List<Funcionario> niver = new ArrayList<>();
        for (Funcionario f : funcionarios) {
            for (int mes : meses) {
                if (f.getDataNascimento().getMonthValue() == mes) niver.add(f);
            }
        }
        return niver;
    }

    public Funcionario getMaisVelho() {
        return Collections.min(funcionarios, Comparator.comparing(Funcionario::getDataNascimento));
    }

    public List<Funcionario> getOrdemAlfabetica() {
        List<Funcionario> lista = new ArrayList<>(funcionarios);
        lista.sort(Comparator.comparing(Funcionario::getNome));
        return lista;
    }

    public BigDecimal getTotalSalarios() {
        return funcionarios.stream()
                .map(Funcionario::getSalario)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    // Métodos Utilitários de Formatação
    public String formatarData(LocalDate data) {
        return data.format(DATA_FORMATADA);
    }

    public String formatarDinheiro(BigDecimal valor) {
        java.text.DecimalFormat df = (java.text.DecimalFormat) java.text.NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        java.text.DecimalFormatSymbols symbols = df.getDecimalFormatSymbols();
        df.setDecimalFormatSymbols(symbols);
        return df.format(valor).trim();
    }
}