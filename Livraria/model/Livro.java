package Livraria.model;

public class Livro {

    private int id;
    private String titulo;
    private String autor;
    private String isbn;
    private String editora;
    private String categoria;
    private String sinopse;
    private int paginas;
    private double preco;
    private int estoque;

    public Livro() {}

    public Livro(String titulo, String autor, String isbn, String editora,
                 String categoria, String sinopse, int paginas,
                 double preco, int estoque) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.editora = editora;
        this.categoria = categoria;
        this.sinopse = sinopse;
        this.paginas = paginas;
        this.preco = preco;
        this.estoque = estoque;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getEditora() { return editora; }
    public void setEditora(String editora) { this.editora = editora; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getSinopse() { return sinopse; }
    public void setSinopse(String sinopse) { this.sinopse = sinopse; }

    public int getPaginas() { return paginas; }
    public void setPaginas(int paginas) { this.paginas = paginas; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    public int getEstoque() { return estoque; }
    public void setEstoque(int estoque) { this.estoque = estoque; }

    @Override
    public String toString() {
        return titulo + " (" + autor + ")";
    }
}
