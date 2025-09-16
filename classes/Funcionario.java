package classes;

import java.math.BigDecimal;
import java.time.LocalDate;

import utils.Utils;

public class Funcionario extends Pessoa{
    private BigDecimal salario;
    private String funcao;

    public Funcionario(String nome, LocalDate dataNascimento, BigDecimal salario, String funcao){
        super(nome, dataNascimento);
        this.salario = salario;
        this.funcao = funcao;
    }

    public BigDecimal getSalario(){
        return this.salario;
    }  

    public void setSalario(BigDecimal novoSalario){
        this.salario = novoSalario;
    }

    public String getFuncao (){
        return this.funcao;
    }

    public void setFuncao(String novaFuncao){
        this.funcao = novaFuncao;
    }

    public String toString(){
        String dataFormatada = Utils.formatarData(getDataNascimento());
        String salarioFormatado = Utils.formatarMoeda(getSalario());

        return String.format("Nome: %s\tData de Nascimento: %s\tSalário: R$ %s\tFunçao: %s",  getNome(), dataFormatada, salarioFormatado, getFuncao()); 
    }
    


}