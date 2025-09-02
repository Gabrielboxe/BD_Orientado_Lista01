package Questao01;
import java.util.*;


public class Passageiro {
    private String nome;
    private Date DataNascimento;
    private Sexo sexo;
    private final String email;

    public Passageiro(String email, Sexo sexo, Date dataNascimento, String nome) {
        this.email = email;
        this.sexo = sexo;
        DataNascimento = dataNascimento;
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Date getDataNascimento() {
        return DataNascimento;
    }

    public void setDataNascimento(Date dataNascimento) {
        DataNascimento = dataNascimento;
    }

    public Sexo getSexo() {
        return sexo;
    }

    public void setSexo(Sexo sexo) {
        this.sexo = sexo;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return this.nome;
    }
}
