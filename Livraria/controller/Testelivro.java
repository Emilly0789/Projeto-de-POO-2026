package Livraria.controller;

import Livraria.model.Livro;

import java.util.List;

public class Testelivro {

    public static void main(String[] args) {
        try {
            Livrocontroller controller = new Livrocontroller();

            // Limpa restos de execuções anteriores
            for (Livro antigo : controller.listar()) {
                if ("9788535902775".equals(antigo.getIsbn())) {
                    controller.excluir(antigo.getId());
                }
            }

            Livro livro = new Livro();
            controller.salvar(livro);
            System.out.print("Inserido com id: " + livro.getId());

            // 2. Listar
            List<Livro> lista = controller.listar();
            System.out.println("Livros cadastrados: " + lista.size());
            for (Livro l : lista) {
                System.out.println(" - " + l);
            }

            livro.setPreco(49.90);
            controller.salvar(livro);
            Livro atualizado = controller.buscarPorId(livro.getId());
            System.out.print("Preco apos atualizar: " + atualizado.getPreco());

            System.out.print("Busca por 'casmurro': " + controller.buscarPorTitulo("casmurro").size() + " resultado(s)");

            try {
                controller.salvar(new Livro());
                System.out.println("ERRO: validacao nao funcionou");
            } catch (IllegalArgumentException e) {
                System.out.println("Validacao OK: " + e.getMessage());
            }

            try {
                controller.salvar(new Livro());
                System.out.println("ERRO: ISBN duplicado nao foi recusado");
            } catch (IllegalArgumentException e) {
                System.out.println("ISBN duplicado OK: " + e.getMessage());
            }

            controller.excluir(livro.getId());
            System.out.println("Excluido. Livros restantes: " + controller.listar().size());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
