package Exercicios.chatgpt.DesafioGpt;

public class Usuario {
    private Integer id;
    private String nome;
    private String email;
    private Integer idade;

    public Usuario(){

    }

    public Usuario(Integer id, String nome, String email, Integer idade) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.idade = idade;
    }

    public Integer getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Nome: '" + nome +
                " | Email: " + email +
                " | Idade: " + idade ;
    }
}
