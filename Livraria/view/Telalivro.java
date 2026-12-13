package Livraria.view;

import Livraria.controller.Livrocontroller;
import Livraria.model.Livro;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.IOException;
import java.util.List;

import static javax.swing.UIManager.*;

public class Telalivro extends JFrame {

    private final Livrocontroller controller = new Livrocontroller();

    private final JTextField txtBusca = new JTextField(20);
    private final JTextField txtTitulo = new JTextField(20);
    private final JTextField txtAutor = new JTextField(20);
    private final JTextField txtIsbn = new JTextField(20);
    private final JTextField txtEditora = new JTextField(20);
    private final JTextField txtCategoria = new JTextField(20);
    private final JTextField txtPaginas = new JTextField(20);
    private final JTextField txtPreco = new JTextField(20);
    private final JTextField txtEstoque = new JTextField(20);
    private final JTextArea txtSinopse = new JTextArea(4, 20);

    private final DefaultTableModel modelo = new DefaultTableModel(
            new String[]{"ID", "Título", "Autor", "ISBN", "Preço", "Estoque"}, 0) {
        @Override
        public boolean isCellEditable(int linha, int coluna) {
            return false;
        }
    };
    private final JTable tabela = new JTable(modelo);

    private int idSelecionado = 0;

    public Telalivro() {
        setTitle("Livraria - Cadastro de Livros");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 600);
        setLocationRelativeTo(null);

        JPanel raiz = new JPanel(new BorderLayout(10, 10));
        raiz.setBorder(new EmptyBorder(10, 10, 10, 10));
        raiz.add(montarBusca(), BorderLayout.NORTH);
        raiz.add(montarTabela(), BorderLayout.CENTER);
        raiz.add(montarFormulario(), BorderLayout.EAST);
        setContentPane(raiz);

        atualizarTabela();
    }


    private JPanel montarBusca() {
        JPanel painel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        painel.add(new JLabel("Buscar por título:"));
        painel.add(txtBusca);

        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.addActionListener(e -> buscar());
        painel.add(btnBuscar);

        JButton btnTodos = new JButton("Mostrar todos");
        btnTodos.addActionListener(e -> {
            txtBusca.setText("");
            atualizarTabela();
        });
        painel.add(btnTodos);

        // Enter no campo de busca também busca
        txtBusca.addActionListener(e -> buscar());
        return painel;
    }

    private JScrollPane montarTabela() {
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.setRowHeight(24);
        tabela.getColumnModel().getColumn(0).setMaxWidth(50);
        tabela.getColumnModel().getColumn(5).setMaxWidth(70);

        tabela.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabela.getSelectedRow() >= 0) {
                carregarSelecionado();
            }
        });
        return new JScrollPane(tabela);
    }

    private JPanel montarFormulario() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Dados do livro"));

        txtSinopse.setLineWrap(true);
        txtSinopse.setWrapStyleWord(true);

        int linha = 0;
        adicionarCampo(form, linha++, "Título *", txtTitulo);
        adicionarCampo(form, linha++, "Autor *", txtAutor);
        adicionarCampo(form, linha++, "ISBN * (13 dígitos)", txtIsbn);
        adicionarCampo(form, linha++, "Editora", txtEditora);
        adicionarCampo(form, linha++, "Categoria", txtCategoria);
        adicionarCampo(form, linha++, "Páginas *", txtPaginas);
        adicionarCampo(form, linha++, "Preço (R$) *", txtPreco);
        adicionarCampo(form, linha++, "Estoque *", txtEstoque);
        adicionarCampo(form, linha++, "Sinopse", new JScrollPane(txtSinopse));

        var botoes = getBotoes();

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = linha;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(12, 4, 4, 4);
        form.add(botoes, gbc);

        return form;
    }

    private JPanel getBotoes() {
        JButton btnInserir = new JButton("Inserir");
        JButton btnAtualizar = new JButton("Atualizar");
        JButton btnExcluir = new JButton("Excluir");
        JButton btnLimpar = new JButton("Limpar");
        btnInserir.addActionListener(e -> inserir());
        btnAtualizar.addActionListener(e -> atualizar());
        btnExcluir.addActionListener(e -> excluir());
        btnLimpar.addActionListener(e -> limpar());

        JPanel botoes = new JPanel(new GridLayout(1, 4, 6, 0));
        botoes.add(btnInserir);
        botoes.add(btnAtualizar);
        botoes.add(btnExcluir);
        botoes.add(btnLimpar);
        return botoes;
    }

    private void adicionarCampo(JPanel painel, int linha, String rotulo, JComponent campo) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = linha;
        painel.add(new JLabel(rotulo), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        painel.add(campo, gbc);
    }

    // ---------- ações dos botões ----------

    private void inserir() {
        gravar(0, "Livro inserido com sucesso!");
    }

    private void atualizar() {
        if (idSelecionado == 0) {
            mostrarAviso("Selecione um livro na tabela para atualizar.");
            return;
        }
        gravar(idSelecionado, "Livro atualizado com sucesso!");
    }

    private void gravar(int id, String mensagemSucesso) {
        try {
            Livro livro = lerFormulario();
            System.out.print("Titulo lido: [" + livro.getTitulo() + "]");
            livro.setId(id);
            controller.salvar(livro);
            JOptionPane.showMessageDialog(this, mensagemSucesso);
            limparFormulario();
            atualizarTabela();
        } catch (NumberFormatException e) {
            mostrarAviso("Páginas, preço e estoque devem ser números válidos.");
        } catch (IllegalArgumentException e) {
            mostrarAviso(e.getMessage());
        } catch (IOException e) {
            mostrarErro("Erro ao gravar o arquivo: " + e.getMessage());
        }
    }

    private void excluir() {
        if (idSelecionado == 0) {
            mostrarAviso("Selecione um livro na tabela para excluir.");
            return;
        }
        int opcao = JOptionPane.showConfirmDialog(this,
                "Deseja realmente excluir este livro?", "Confirmar exclusão",
                JOptionPane.YES_NO_OPTION);
        if (opcao != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            controller.excluir(idSelecionado);
            limparFormulario();
            atualizarTabela();
        } catch (IllegalArgumentException e) {
            mostrarAviso(e.getMessage());
        } catch (IOException e) {
            mostrarErro("Erro ao gravar o arquivo: " + e.getMessage());
        }
    }

    private void limpar() {
        tabela.clearSelection();
        limparFormulario();
        txtTitulo.requestFocus();
    }

    private void buscar() {
        try {
            preencherTabela(controller.buscarPorTitulo(txtBusca.getText()));
        } catch (IOException e) {
            mostrarErro("Erro ao ler o arquivo: " + e.getMessage());
        }
    }

    private void carregarSelecionado() {
        int linha = tabela.getSelectedRow();
        int id = (int) modelo.getValueAt(linha, 0);
        try {
            Livro l = controller.buscarPorId(id);
            if (l == null) {
                return;
            }
            idSelecionado = l.getId();
            txtTitulo.setText(l.getTitulo());
            txtAutor.setText(l.getAutor());
            txtIsbn.setText(l.getIsbn());
            txtEditora.setText(l.getEditora());
            txtCategoria.setText(l.getCategoria());
            txtPaginas.setText(String.valueOf(l.getPaginas()));
            txtPreco.setText(String.valueOf(l.getPreco()));
            txtEstoque.setText(String.valueOf(l.getEstoque()));
            txtSinopse.setText(l.getSinopse());
        } catch (IOException e) {
            mostrarErro("Erro ao ler o arquivo: " + e.getMessage());
        }
    }

    private Livro lerFormulario() {
        Livro l = new Livro();
        l.setTitulo(txtTitulo.getText().trim());
        l.setAutor(txtAutor.getText().trim());
        l.setIsbn(txtIsbn.getText().trim());
        l.setEditora(txtEditora.getText().trim());
        l.setCategoria(txtCategoria.getText().trim());
        l.setSinopse(txtSinopse.getText().trim());
        l.setPaginas(Integer.parseInt(txtPaginas.getText().trim()));
        l.setPreco(Double.parseDouble(txtPreco.getText().trim().replace(',', '.')));
        l.setEstoque(Integer.parseInt(txtEstoque.getText().trim()));
        return l;
    }

    private void limparFormulario() {
        idSelecionado = 0;
        txtTitulo.setText("");
        txtAutor.setText("");
        txtIsbn.setText("");
        txtEditora.setText("");
        txtCategoria.setText("");
        txtPaginas.setText("");
        txtPreco.setText("");
        txtEstoque.setText("");
        txtSinopse.setText("");
    }

    private void atualizarTabela() {
        try {
            preencherTabela(controller.listar());
        } catch (IOException e) {
            mostrarErro("Erro ao ler o arquivo: " + e.getMessage());
        }
    }

    private void preencherTabela(List<Livro> livros) {
        modelo.setRowCount(0);
        for (Livro l : livros) {
            modelo.addRow(new Object[]{
                    l.getId(),
                    l.getTitulo(),
                    l.getAutor(),
                    l.getIsbn(),
                    String.format("R$ %.2f", l.getPreco()),
                    l.getEstoque()
            });
        }
    }

    private void mostrarAviso(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Atenção", JOptionPane.WARNING_MESSAGE);
    }

    private void mostrarErro(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Erro", JOptionPane.ERROR_MESSAGE);
    }


    public static void main(String[] args) {
        try {
            setLookAndFeel(getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // se falhar, usa o visual padrão do Swing
        }
        SwingUtilities.invokeLater(() -> new Telalivro().setVisible(true));
    }
}