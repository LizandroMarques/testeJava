package utils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDate;
import java.time.Month;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import classes.Funcionario;

public class Utils {

    public static void removerFuncionario(List<Funcionario> lstFuncionarios, String nomeFuncionario){
        for(int i=0; i<=lstFuncionarios.size()-1; i++){
            if (lstFuncionarios.get(i).getNome() == nomeFuncionario){
                lstFuncionarios.remove(i);
            }
        }
    };

    public static void imprimirFuncionarios(List<Funcionario> lstFuncionarios){
        for (Funcionario funcionario : lstFuncionarios){
           System.out.println(funcionario.toString());
        }
    }

    public static void atualiarSalario(List<Funcionario> lstFuncionarios, BigDecimal porcentagem){
         for (Funcionario funcionario : lstFuncionarios){
            BigDecimal valorPercentagem = funcionario.getSalario().multiply(porcentagem);
            funcionario.setSalario(funcionario.getSalario().add(valorPercentagem));
        }       
    }

    public static Map<String, List<Funcionario>> agruparFuncionariosPorFuncao(List<Funcionario> lstFuncionarios){
        Map<String, List<Funcionario>> agrupadoPorFuncao = new HashMap<>();

        for (Funcionario funcionario : lstFuncionarios){
            String funcao = funcionario.getFuncao();
            agrupadoPorFuncao.putIfAbsent(funcao, new ArrayList<>());
            agrupadoPorFuncao.get(funcao).add(funcionario);
        }
        return agrupadoPorFuncao;
    }

    public static void imprimirFuncionariosAgrupadosPorFuncao(Map<String, List<Funcionario>> agrupadoPorFuncao){
        for (Map.Entry<String, List<Funcionario>> entry : agrupadoPorFuncao.entrySet()) {
            System.out.println("Função: " + entry.getKey());
            for (Funcionario funcionario : entry.getValue()) {
                System.out.println("   - " + funcionario.toString()); // ou f.mostrarPessoa() se tiver método
            }
        }
    }

    public static void imprimirFuncionariosAniversarios10e12(List<Funcionario> lstFuncionarios){
        List<Funcionario> funcionariosOutubro = new ArrayList<>();
        List<Funcionario> funcionariosDezembro = new ArrayList<>();

        for (Funcionario funcionario : lstFuncionarios){
            LocalDate dtNascimento = funcionario.getDataNascimento();

            if ((dtNascimento.getMonth() == Month.OCTOBER)){
                funcionariosOutubro.add(funcionario);
            } else if (dtNascimento.getMonth() == Month.DECEMBER) {
                funcionariosDezembro.add(funcionario);
            }
        }

        System.out.println("Aniversariante do mês de Outubro: ");
        if (! funcionariosOutubro.isEmpty()){
        for (Funcionario funcionario : funcionariosOutubro){
                System.out.println(" - " + funcionario);
            }
        } else
            System.out.println("Não possui Funcionários de aniversário no mês de outubro.");

        System.out.println("Aniversariante do mês de Dezembro: ");
        if (! funcionariosDezembro.isEmpty()){
        for(Funcionario funcionario : funcionariosDezembro){            
                System.out.println(" - " + funcionario);
            }
        } else
            System.out.println("Não possui Funcionários de aniversário no mês de dezembro.");
    }

    public static Funcionario maiorIdade(List<Funcionario> lstFuncionarios){
        Funcionario funcionarioMaiorIdade = Collections.min(lstFuncionarios, (f1, f2) -> f1.getDataNascimento().compareTo(f2.getDataNascimento()));

        return funcionarioMaiorIdade;
    }

    public static void imprimirFuncionarioMaiorIdade(Funcionario funcionario){
        LocalDate dtAtual = LocalDate.now();
        int idade = Period.between(funcionario.getDataNascimento(), dtAtual).getYears();
        
        String msnRetorno = String.format("O funcionário %s é o mais velho com %d de idade.", funcionario.getNome(), idade); //nome e idade
        System.out.println(msnRetorno);
    }

    public static void imprimirFuncionarioOrdemAlfabetica(List<Funcionario> lstFuncionarios){
        lstFuncionarios.sort((f1, f2) -> f1.getNome().compareTo(f2.getNome()));
        imprimirFuncionarios(lstFuncionarios);
    }

    public static void imprimirTotalSalarios(List<Funcionario> lstFuncionarios){
        BigDecimal total = BigDecimal.ZERO;

        for (Funcionario funcionario : lstFuncionarios){
            total = total.add(funcionario.getSalario());
        }

        System.out.println("Maior salário: R$ " + formatarMoeda(total));
    }

    public static void imprimirSalarioMinimo(List<Funcionario> listfFuncionarios){
        for (Funcionario funcionario : listfFuncionarios){
            String msnSalarioMinimo = String.format("O funcionário %s ganha %s salários mínimos.", funcionario.getNome(), calcularSalarioMinimo(funcionario));
            System.out.println(msnSalarioMinimo);
        }
    }

    public static BigDecimal calcularSalarioMinimo(Funcionario funcionario){
        BigDecimal salarioMinimo = funcionario.getSalario().divide(Constantes.SALARIO_MINIMO,2, RoundingMode.HALF_UP);
        return salarioMinimo;
    }


    public static String formatarMoeda(BigDecimal valor){
        DecimalFormat df = new DecimalFormat("#,##0.00", new DecimalFormatSymbols(Locale.of("pt", "BR")));
        String salarioFormatado = df.format(valor);

        return salarioFormatado;
    }

    public static String formatarData(LocalDate date){
        DateTimeFormatter dtFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String dataFormatada = date.format(dtFormatter);
        return dataFormatada;
    }
}
