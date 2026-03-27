package Entidades;

public class Aluno {
    // Atributos
    private String matricula;
    private String nome;
    private double nota;

    // construtor

    public Aluno(String matricula, String nome, double nota) {
        this.setMatricula(matricula);
        this.setNome(nome);
        this.setNota(nota);
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        if(validaCampoTexto(matricula)) {
            this.matricula = matricula;
        } else {
            System.out.println("Matricula invalida, favor corrigir ");
        }

    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if(validaCampoTexto(nome)) {
            this.nome = nome;
        } else {
            System.out.println("Nome invalida, favor corrigir ");
        }
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        if(validaNumero(nota)){
            this.nota = nota;
        } else {
            System.out.println("Nota com valor negativo, favor corrigir");
        }

    }

    @Override
    public String toString() {
        String status = (nota>=7) ? "Aprovado" : "Reprovado";

        return "Aluno{" +
                "matricula='" + matricula + '\'' +
                ", nome='" + nome + '\'' +
                ", nota=" + nota +  " status= " + status +
                '}';
    }

    public  boolean validaCampoTexto(String campo) {
        if(campo != null && !campo.trim().isEmpty()) {
            return true;
        } else {
            return false;
        }

    }

    public  boolean validaNumero(double campo) {
        if(campo >= 0) {
            return true;
        } else {
            return false;
        }
    }

    public String verificarAprovação(double nota){
        if (nota >= 7){
            return "Aluno aprovado!";
        } else {
            return "aluno reprovado";
        }
    }

    public boolean isValido() {
        return validaCampoTexto(matricula) &&
                validaCampoTexto(nome) &&
                validaNumero(nota);
    }
}
