import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import classes.Funcionario;
import utils.Utils;

public class teste {
    public static void main(String[] args) {
        System.out.println(">>>>> Inicio Teste....");
        
        //1 Classe Pessoa com os atributos: nome (String) e data nascimento (LocalDate):
        System.out.println("\n1. Classe Pessoa criada.");

        //2 Classe Funcionário que estenda a classe Pessoa, com os atributos: salário (BigDecimal) e função (String):
        System.out.println("\n2. Classe Funcionario criada.");
        
        List<Funcionario> lstFuncionarios = new ArrayList<>();
        
        //3.1 Inserindo funcionários na mesma ordem solicitada
        lstFuncionarios.add(new Funcionario("Maria", LocalDate.of(2000,10,18), BigDecimal.valueOf(2009.44), "Operador"));
        lstFuncionarios.add(new Funcionario("João", LocalDate.of(1990,05,12), BigDecimal.valueOf(2284.38), "Operador"));
        lstFuncionarios.add(new Funcionario("Caio", LocalDate.of(1961, 05, 2), BigDecimal.valueOf(9836.14), "Coordenador"));
        lstFuncionarios.add(new Funcionario("Miguel", LocalDate.of(1988, 10, 14),BigDecimal.valueOf(19119.88), "Diretor"));
        lstFuncionarios.add(new Funcionario("Alice", LocalDate.of(1995, 01, 05), BigDecimal.valueOf(2234.68), "Recepcionista"));
        lstFuncionarios.add(new Funcionario("Heitor", LocalDate.of(1999, 11, 19), BigDecimal.valueOf(1582.72), "Operador"));
        lstFuncionarios.add(new Funcionario("Arthur", LocalDate.of(1993, 03, 31), BigDecimal.valueOf(4071.84), "Contador"));
        lstFuncionarios.add(new Funcionario("Laura", LocalDate.of(1994,07, 8), BigDecimal.valueOf(3017.45), "Gerente"));
        lstFuncionarios.add(new Funcionario("Heloísa", LocalDate.of(2003, 05, 24), BigDecimal.valueOf(1606.85), "Eletricista"));
        lstFuncionarios.add(new Funcionario("Helena", LocalDate.of(1996,9, 2), BigDecimal.valueOf(2799.93), "Gerente"));
        System.out.println("3.1 Funcionarios inseridos.");

        //3.2 Removendo funcionário João
        System.out.println("\n3.2 Removendo funcionário João ...");
        Utils.removerFuncionario(lstFuncionarios, "João");
        
        //3.3 Imprimir todos funcionários
        System.out.println("\n3.3 Imprimir todos funcionários");
        Utils.imprimirFuncionarios(lstFuncionarios);
   
        //3.4 Atualizar salário 10% para todos 
        System.out.println("\n3.4 Atualizar salário 10% para todos ...");
        Utils.atualiarSalario(lstFuncionarios, BigDecimal.valueOf(0.10));
        Utils.imprimirFuncionarios(lstFuncionarios);
        
        //3.5 Agrupar os funcionários por função em um MAP, sendo a chave a “função” e o valor a “lista de funcionários”.
        System.out.println("\n 3.5 Agrupar os funcionários por função em um MAP, sendo a chave a função e o valor a lista de funcionários ...");
        Map<String, List<Funcionario>> agrupadoPorFuncao = new HashMap<>();
        agrupadoPorFuncao = Utils.agruparFuncionariosPorFuncao(lstFuncionarios);
        System.out.println("Criado MAP com sucesso."); 
        
        //3.6 – Imprimir os funcionários, agrupados por função.
        System.out.println("\n3.6 Impressão por Função:");
        Utils.imprimirFuncionariosAgrupadosPorFuncao(agrupadoPorFuncao);

        //3.8 Imprimir os funcionários que fazem aniversário no mês 10 e 12.
        System.out.println("\n3.8 Imprimir os funcionários que fazem aniversário no mês 10 e 12:");
        Utils.imprimirFuncionariosAniversarios10e12(lstFuncionarios);

        //3.9 Imprimir o funcionário com a maior idade, exibir os atributos: nome e idade.
        System.out.println("\n3.9 Imprimir o funcionário com a maior idade, exibir os atributos: nome e idade:");
        Funcionario funcionarioMaiorIdade = Utils.maiorIdade(lstFuncionarios);
        Utils.imprimirFuncionarioMaiorIdade(funcionarioMaiorIdade);

        //3.10 Imprimir a lista de funcionários por ordem alfabética.
        System.out.println("\n3.10 Imprimir a lista de funcionários por ordem alfabética:");
        Utils.imprimirFuncionarioOrdemAlfabetica(lstFuncionarios);
        
        //3.11 Imprimir o total dos salários dos funcionários.
        System.out.println("\n3.11 Imprimir o total dos salários dos funcionários:");
        Utils.imprimirTotalSalarios(lstFuncionarios);
        
        //3.12 Imprimir quantos salários mínimos ganha cada funcionário, considerando que o salário mínimo é R$1212.00.
        System.out.println("\n3.12 Imprimir quantos salários mínimos ganha cada funcionário, considerando que o salário mínimo é R$1212.00:");
        Utils.imprimirSalarioMinimo(lstFuncionarios);

        System.out.println(".... Fim Teste <<<<<");
    }
}