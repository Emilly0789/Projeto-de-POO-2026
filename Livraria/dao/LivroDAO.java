package Livraria.dao;

import Livraria.model.Livro;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class LivroDAO {

    private static final Path ARQUIVO = Paths.get("livros.txt");
    private static final String SEP = "\t";

    public void inserir(Livro l) throws IOException {
        List<Livro> livros = listar();
        verificarIsbn(livros, l);

        int proximoId = 1;
        for (Livro x : livros) {
            if (x.getId() >= proximoId) {
                proximoId = x.getId() + 1;
            }
        }
        l.setId(proximoId);

        livros.add(l);
        gravar(livros);
    }

    public List<Livro> listar() throws IOException {
        List<Livro> livros = new ArrayList<>();
        if (!Files.exists(ARQUIVO)) {
            return livros;
        }
        for (String linha : Files.readAllLines(ARQUIVO, StandardCharsets.UTF_8)) {
            if (linha.isBlank()) {
                continue;
            }
            String[] c = linha.split(SEP, -1);
            if (c.length < 10) {
                continue;
            }
            Livro l = new Livro();
            l.setId(Integer.parseInt(c[0]));
            l.setTitulo(c[1]);
            l.setAutor(c[2]);
            l.setIsbn(c[3]);
            l.setEditora(c[4]);
            l.setCategoria(c[5]);
            l.setSinopse(c[6]);
            l.setPaginas(Integer.parseInt(c[7]));
            l.setPreco(Double.parseDouble(c[8]));
            l.setEstoque(Integer.parseInt(c[9]));
            livros.add(l);
        }
        livros.sort(Comparator.comparing(Livro::getTitulo, String.CASE_INSENSITIVE_ORDER));
        return livros;
    }

    public List<Livro> buscarPorTitulo(String termo) throws IOException {
        List<Livro> resultado = new ArrayList<>();
        for (Livro l : listar()) {
            if (l.getTitulo().toLowerCase().contains(termo.toLowerCase())) {
                resultado.add(l);
            }
        }
        return resultado;
    }

    public Livro buscarPorId(int id) throws IOException {
        for (Livro l : listar()) {
            if (l.getId() == id) {
                return l;
            }
        }
        return null;
    }

    public void atualizar(Livro l) throws IOException {
        List<Livro> livros = listar();
        verificarIsbn(livros, l);
        for (int i = 0; i < livros.size(); i++) {
            if (livros.get(i).getId() == l.getId()) {
                livros.set(i, l);
            }
        }
        gravar(livros);
    }

    public void excluir(int id) throws IOException {
        List<Livro> livros = listar();
        livros.removeIf(l -> l.getId() == id);
        gravar(livros);
    }


    private void verificarIsbn(List<Livro> livros, Livro novo) {
        for (Livro x : livros) {
            if (x.getId() != novo.getId() && x.getIsbn().equals(novo.getIsbn())) {
                throw new IllegalArgumentException("Já existe um livro com esse ISBN.");
            }
        }
    }

    private void gravar(List<Livro> livros) throws IOException {
        List<String> linhas = new ArrayList<>();
        for (Livro l : livros) {
            linhas.add(l.getId() + SEP
                    + limpar(l.getTitulo()) + SEP
                    + limpar(l.getAutor()) + SEP
                    + limpar(l.getIsbn()) + SEP
                    + limpar(l.getEditora()) + SEP
                    + limpar(l.getCategoria()) + SEP
                    + limpar(l.getSinopse()) + SEP
                    + l.getPaginas() + SEP
                    + l.getPreco() + SEP
                    + l.getEstoque());
        }
        Files.write(ARQUIVO, linhas, StandardCharsets.UTF_8);
    }

    private String limpar(String s) {
        if (s == null) {
            return "";
        }
        return s.replace("\t", " ").replace("\r", " ").replace("\n", " ");
    }
}
