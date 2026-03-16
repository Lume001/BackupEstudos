package Exercicios.chatgpt.LivroCrud;

public class Livro {
    Integer id;
    String titulo;
    String autor;
    boolean emprestado;

    public Livro() {

    }

    public Livro(Integer id, String titulo, String autor, boolean emprestado) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.emprestado = false;
    }

    public Integer getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public boolean isEmprestado() {
        return emprestado;
    }

    public void setEmprestado(boolean emprestado) {
        this.emprestado = emprestado;
    }

    @Override
    public String toString() {
            return id + " - " + titulo + " | " + autor + " | " + (emprestado? "Disponível": "Indisponível");

    }
}
