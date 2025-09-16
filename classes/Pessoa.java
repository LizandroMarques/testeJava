package classes;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Pessoa{
    private String nome;
    private LocalDate dataNascimento;

    public Pessoa(String nome, LocalDate dataNascimento){
        this.nome = nome;
        this.dataNascimento = dataNascimento;
    }

    public String getNome(){
        return this.nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public LocalDate getDataNascimento(){
        return this.dataNascimento;
    }

    public void setDataNascimento(LocalDate novaData){
        this.dataNascimento = novaData;
    }

    public String mostrarPessoa(){
        DateTimeFormatter dtFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String dataFormatada = this.dataNascimento.format(dtFormatter);
        return String.format("Sou %s, nascido em %s.",  getNome(), dataFormatada);
    }
}
