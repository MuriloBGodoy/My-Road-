import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.util.List;
import java.util.Optional;

public class ViagemGUI extends JFrame {
    private ViagemService viagemService;
    private JTable tabelaViagens;
    private DefaultTableModel tabelaModelo;
    private JTextField txtModelo, txtConsumo, txtVelocidade, txtDistancia, txtPrecoGasolina, txtPedagio;

    public ViagemGUI() {
        viagemService = new ViagemService();
        inicializarComponentes();
        carregarTabela();
    }

    private void inicializarComponentes() {
        setTitle("🚗 My Road - Gerenciador de Viagens");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        // Painel de Entrada de Dados (Norte)
        JPanel painelEntrada = new JPanel(new GridBagLayout());
        painelEntrada.setBorder(BorderFactory.createTitledBorder("Dados da Viagem"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Linha 1: Modelo e Consumo
        gbc.gridx = 0; gbc.gridy = 0;
        painelEntrada.add(new JLabel("Modelo do Veículo:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1.0;
        txtModelo = new JTextField(15);
        painelEntrada.add(txtModelo, gbc);

        gbc.gridx = 2; gbc.gridy = 0; gbc.weightx = 0;
        painelEntrada.add(new JLabel("Consumo (km/L):"), gbc);
        gbc.gridx = 3; gbc.gridy = 0; gbc.weightx = 1.0;
        txtConsumo = new JTextField(15);
        painelEntrada.add(txtConsumo, gbc);

        // Linha 2: Velocidade e Distância
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        painelEntrada.add(new JLabel("Velocidade Média (km/h):"), gbc);
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 1.0;
        txtVelocidade = new JTextField(15);
        painelEntrada.add(txtVelocidade, gbc);

        gbc.gridx = 2; gbc.gridy = 1; gbc.weightx = 0;
        painelEntrada.add(new JLabel("Distância (km):"), gbc);
        gbc.gridx = 3; gbc.gridy = 1; gbc.weightx = 1.0;
        txtDistancia = new JTextField(15);
        painelEntrada.add(txtDistancia, gbc);

        // Linha 3: Preço da Gasolina e Pedágio
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        painelEntrada.add(new JLabel("Preço da Gasolina:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 1.0;
        txtPrecoGasolina = new JTextField(15);
        painelEntrada.add(txtPrecoGasolina, gbc);

        gbc.gridx = 2; gbc.gridy = 2; gbc.weightx = 0;
        painelEntrada.add(new JLabel("Valor do Pedágio:"), gbc);
        gbc.gridx = 3; gbc.gridy = 2; gbc.weightx = 1.0;
        txtPedagio = new JTextField(15);
        painelEntrada.add(txtPedagio, gbc);

        add(painelEntrada, BorderLayout.NORTH);

        // Tabela para Listar Viagens (Centro)
        String[] colunas = {"ID", "Veículo", "Distância (km)", "Custo Total (R$)", "Tempo Estimado"};
        tabelaModelo = new DefaultTableModel(colunas, 0);
        tabelaViagens = new JTable(tabelaModelo);

        // Centraliza o conteúdo de todas as colunas
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < tabelaViagens.getColumnCount(); i++) {
            tabelaViagens.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        add(new JScrollPane(tabelaViagens), BorderLayout.CENTER);

        // Painel de Botões (Sul)
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        JButton btnCadastrar = new JButton("Cadastrar");
        JButton btnAtualizar = new JButton("Atualizar");
        JButton btnRemover = new JButton("Remover");

        painelBotoes.add(btnCadastrar);
        painelBotoes.add(btnAtualizar);
        painelBotoes.add(btnRemover);

        add(painelBotoes, BorderLayout.SOUTH);

        // Ações dos Botões
        btnCadastrar.addActionListener(e -> cadastrarViagem());
        btnAtualizar.addActionListener(e -> atualizarViagem());
        btnRemover.addActionListener(e -> removerViagem());
    }

    private void cadastrarViagem() {
        try {
            String modelo = txtModelo.getText();
            double consumo = Double.parseDouble(txtConsumo.getText().replace(",", "."));
            double velocidade = Double.parseDouble(txtVelocidade.getText().replace(",", "."));
            double distancia = Double.parseDouble(txtDistancia.getText().replace(",", "."));
            double precoGasolina = Double.parseDouble(txtPrecoGasolina.getText().replace(",", "."));
            double pedagio = Double.parseDouble(txtPedagio.getText().replace(",", "."));

            List<Viagem> viagensExistentes = viagemService.listarViagens();
            Optional<Integer> maxId = viagensExistentes.stream().map(Viagem::getId).max(Integer::compare);
            int id = maxId.orElse(0) + 1;

            Veiculo veiculo = new Veiculo(id, modelo, consumo, velocidade);
            Viagem viagem = new Viagem(id, distancia, precoGasolina, pedagio, veiculo);

            viagemService.adicionarViagem(viagem);
            JOptionPane.showMessageDialog(this, "Viagem cadastrada com sucesso!");
            limparCampos();
            carregarTabela();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Por favor, insira valores numéricos válidos.", "Erro de Entrada", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void atualizarViagem() {
        try {
            int linhaSelecionada = tabelaViagens.getSelectedRow();
            if (linhaSelecionada == -1) {
                JOptionPane.showMessageDialog(this, "Selecione uma viagem na tabela para atualizar.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int id = (int) tabelaModelo.getValueAt(linhaSelecionada, 0);

            String modelo = JOptionPane.showInputDialog(this, "Novo modelo do veículo:");
            double consumo = Double.parseDouble(JOptionPane.showInputDialog(this, "Novo consumo (km/L):").replace(",", "."));
            double velocidade = Double.parseDouble(JOptionPane.showInputDialog(this, "Nova velocidade média (km/h):").replace(",", "."));
            double distancia = Double.parseDouble(JOptionPane.showInputDialog(this, "Nova distância (km):").replace(",", "."));
            double precoGasolina = Double.parseDouble(JOptionPane.showInputDialog(this, "Novo preço da gasolina:").replace(",", "."));
            double pedagio = Double.parseDouble(JOptionPane.showInputDialog(this, "Novo valor do pedágio:").replace(",", "."));

            Veiculo veiculoNovo = new Veiculo(id, modelo, consumo, velocidade);
            Viagem novaViagem = new Viagem(id, distancia, precoGasolina, pedagio, veiculoNovo);

            viagemService.atualizarViagem(id, novaViagem);
            JOptionPane.showMessageDialog(this, "Viagem atualizada com sucesso!");
            carregarTabela();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Por favor, insira valores numéricos válidos.", "Erro de Entrada", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void removerViagem() {
        int linhaSelecionada = tabelaViagens.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma viagem na tabela para remover.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) tabelaModelo.getValueAt(linhaSelecionada, 0);

        int confirmacao = JOptionPane.showConfirmDialog(this, "Tem certeza que deseja remover esta viagem?", "Remover Viagem", JOptionPane.YES_NO_OPTION);
        if (confirmacao == JOptionPane.YES_OPTION) {
            viagemService.removerViagem(id);
            JOptionPane.showMessageDialog(this, "Viagem removida com sucesso!");
            carregarTabela();
        }
    }

    private void carregarTabela() {
        tabelaModelo.setRowCount(0);
        List<Viagem> viagens = viagemService.listarViagens();
        for (Viagem viagem : viagens) {
            // Formata a distância para remover o .0 se for um número inteiro
            String distanciaFormatada = String.format("%.2f", viagem.getDistanciaKm());
            if (viagem.getDistanciaKm() == (int) viagem.getDistanciaKm()) {
                distanciaFormatada = String.format("%d", (int) viagem.getDistanciaKm());
            }

            Object[] linha = {
                    viagem.getId(),
                    viagem.getVeiculo().getModelo(),
                    distanciaFormatada,
                    "R$ " + String.format("%.2f", viagem.calcularCustoTotal()),
                    formatarDuracao(viagem.calcularDuracaoHoras())
            };
            tabelaModelo.addRow(linha);
        }
    }

    private String formatarDuracao(double duracaoHoras) {
        int horas = (int) duracaoHoras;
        int minutos = (int) ((duracaoHoras - horas) * 60);
        return String.format("%d h %d min", horas, minutos);
    }

    private void limparCampos() {
        txtModelo.setText("");
        txtConsumo.setText("");
        txtVelocidade.setText("");
        txtDistancia.setText("");
        txtPrecoGasolina.setText("");
        txtPedagio.setText("");
    }
}