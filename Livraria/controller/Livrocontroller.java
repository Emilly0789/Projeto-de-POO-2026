package Livraria.controller;

import Livraria.dao.LivroDAO;
import Livraria.model.Livro;
import java.io.IOException;
import java.util.List;

public class Livrocontroller {

    private final LivroDAO dao = new LivroDAO();


    public void salvar(Livro l) throws IOException {
        validar(l);
        if (l.getId() == 0) {
            dao.inserir(l);
        } else {
            dao.atualizar(l);
        }
    }

    public List<Livro> listar() throws IOException {
        return dao.listar();
    }

    public List<Livro> buscarPorTitulo(String termo) throws IOException {
        if (termo == null || termo.isBlank()) {
            return dao.listar();
        }
        return dao.buscarPorTitulo(termo.trim());
    }

    public Livro buscarPorId(int id) throws IOException {
        return dao.buscarPorId(id);
    }

    public void excluir(int id) throws IOException {
        if (id <= 0) {
            throw new IllegalArgumentException("Selecione um livro para excluir.");
        }
        dao.excluir(id);
    }

    private void validar(Livro l) {
        if (l == null) {
            throw new IllegalArgumentException("Livro inválido.");
        }
        if (vazio(l.getTitulo())) {
            throw new IllegalArgumentException(
                    "O título é obrigatório. (recebido: [" + l.getTitulo() + "])");
        }
        if (vazio(l.getAutor())) {
            throw new IllegalArgumentException("O autor é obrigatório.");
        }

        String isbn = vazio(l.getIsbn()) ? "" : l.getIsbn().replaceAll("[-\\s]", "");
        if (!isbn.matches("\\d{13}")) {
            throw new IllegalArgumentException("O ISBN deve ter 13 dígitos (hífens são aceitos).");
        }
        l.setIsbn(isbn);

        if (l.getPaginas() <= 0) {
            throw new IllegalArgumentException("O número de páginas deve ser maior que zero.");
        }
        if (l.getPreco() <= 0) {
            throw new IllegalArgumentException("O preço deve ser maior que zero.");
        }
        if (l.getEstoque() < 0) {
            throw new IllegalArgumentException("O estoque não pode ser negativo.");
        }
    }

    private boolean vazio(String s) {
        return s == null || s.isBlank();
    }
}