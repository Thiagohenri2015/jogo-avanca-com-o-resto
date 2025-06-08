import avanca.backend.Avanca;
import avanca.backend.EndGameException;
import avanca.backend.Jogador;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Random;

public class TelaJogo extends JFrame {
    private Avanca avanca;
    private int dadoAtual;
    private JLabel lblMensagem, lblValorDado;
    private JButton btnJogarDado, btnConfirmarResto;
    private JTextField txtDiv, txtResto;
    private JPanel painelTabuleiro;

    public TelaJogo() {
        avanca = new Avanca();

        setTitle("Avança com o Resto");
        setSize(850, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel painelControle = new JPanel(new GridLayout(8, 1));
        lblMensagem = new JLabel("Vez do Jogador 1", SwingConstants.CENTER);
        lblMensagem.setFont(new Font("Arial", Font.BOLD, 16));

        btnJogarDado = new JButton("Jogar dado");
        lblValorDado = new JLabel("Valor do dado: -", SwingConstants.CENTER);
        lblValorDado.setFont(new Font("Arial", Font.BOLD, 18));
        lblValorDado.setForeground(Color.MAGENTA);

        txtDiv = new JTextField();
        txtResto = new JTextField();
        txtDiv.setEnabled(false);
        txtResto.setEnabled(false);

        btnConfirmarResto = new JButton("Confirmar resto");
        btnConfirmarResto.setEnabled(false);

        btnJogarDado.addActionListener(this::jogarDado);
        btnConfirmarResto.addActionListener(this::confirmarResto);

        painelControle.add(lblMensagem);
        painelControle.add(btnJogarDado);
        painelControle.add(lblValorDado);
        painelControle.add(new JLabel("Quociente (divisão inteira):", SwingConstants.CENTER));
        painelControle.add(txtDiv);
        painelControle.add(new JLabel("Resto da divisão:", SwingConstants.CENTER));
        painelControle.add(txtResto);
        painelControle.add(btnConfirmarResto);

        painelTabuleiro = new JPanel(new GridLayout(7, 7, 5, 5));
        desenharTabuleiro();

        add(painelControle, BorderLayout.NORTH);
        add(painelTabuleiro, BorderLayout.CENTER);

        setVisible(true);
    }

    private void desenharTabuleiro() {
        painelTabuleiro.removeAll();
        int tamanho = avanca.getTabuleiro().tamanho();

        for (int i = 0; i < tamanho; i++) {
            int valor = (int) avanca.getTabuleiro().pega(i);
            JLabel casa = new JLabel(String.valueOf(valor), SwingConstants.CENTER);
            casa.setOpaque(true);
            casa.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
            casa.setFont(new Font("Arial", Font.BOLD, 14));

            boolean j1 = avanca.getJ().getCasaPtr() == i;
            boolean j2 = avanca.getJ2().getCasaPtr() == i;

            if (j1 && j2) {
                casa.setBackground(Color.MAGENTA);
                casa.setText(valor + " [1&2]");
            } else if (j1) {
                casa.setBackground(Color.RED);
                casa.setText(valor + " [1]");
            } else if (j2) {
                casa.setBackground(Color.BLUE);
                casa.setText(valor + " [2]");
            } else {
                casa.setBackground(Color.LIGHT_GRAY);
            }

            if (i == tamanho - 1) {
                casa.setText(casa.getText() + " (FIM)");
                casa.setBackground(Color.ORANGE);
            }

            painelTabuleiro.add(casa);
        }

        painelTabuleiro.revalidate();
        painelTabuleiro.repaint();
    }

    private void jogarDado(ActionEvent e) {
        dadoAtual = new Random().nextInt(6) + 1;
        lblValorDado.setText("Valor do dado: " + dadoAtual);

        btnJogarDado.setEnabled(false);
        txtDiv.setEnabled(true);
        txtResto.setEnabled(true);
        btnConfirmarResto.setEnabled(true);

        String jogador = avanca.getJ().isJogada() ? "1" : "2";
        lblMensagem.setText("Jogador " + jogador + ": informe o quociente e o resto");
    }

    private void confirmarResto(ActionEvent e) {
        try {
            int div = Integer.parseInt(txtDiv.getText().trim());
            int resto = Integer.parseInt(txtResto.getText().trim());

            int posAntes = avanca.getJ().isJogada() ? avanca.getJ().getCasaPtr() : avanca.getJ2().getCasaPtr();
            int casa = (int) avanca.getTabuleiro().pega(posAntes);
            int calculado = dadoAtual * div + resto;

            if (calculado == casa) {
                int novaPos = posAntes + resto;

                if (novaPos < avanca.getTabuleiro().tamanho() - 1) {
                    if (avanca.getJ().isJogada()) {
                        avanca.getJ().mover(true, resto, avanca.getJ2());
                    } else {
                        avanca.getJ2().mover(true, resto, avanca.getJ());
                    }
                } else if (novaPos == avanca.getTabuleiro().tamanho() - 1) {
                    if (avanca.getJ().isJogada()) {
                        avanca.getJ().mover(true, resto, avanca.getJ2());
                    } else {
                        avanca.getJ2().mover(true, resto, avanca.getJ());
                    }

                    desenharTabuleiro();
                    JOptionPane.showMessageDialog(this, "Jogador " + (avanca.getJ().isJogada() ? "2" : "1") + " venceu!");
                    encerrarJogo();
                    return;
                } else {
                    lblMensagem.setText("Movimento ultrapassa o FIM. Perdeu a vez.");
                    avanca.getJ().setJogada(!avanca.getJ().isJogada(), avanca.getJ2());
                }
            } else {
                lblMensagem.setText("Cálculo incorreto! Jogador perdeu a vez.");
                avanca.getJ().setJogada(!avanca.getJ().isJogada(), avanca.getJ2());
            }

        } catch (NumberFormatException ex) {
            lblMensagem.setText("Digite valores válidos.");
        }

        txtDiv.setText("");
        txtResto.setText("");
        txtDiv.setEnabled(false);
        txtResto.setEnabled(false);
        btnConfirmarResto.setEnabled(false);
        btnJogarDado.setEnabled(true);

        desenharTabuleiro();
        lblMensagem.setText("Vez do Jogador " + (avanca.getJ().isJogada() ? "1" : "2"));
        lblValorDado.setText("Valor do dado: -");
    }

    private void encerrarJogo() {
        btnJogarDado.setEnabled(false);
        btnConfirmarResto.setEnabled(false);
        txtDiv.setEnabled(false);
        txtResto.setEnabled(false);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TelaJogo::new);
    }
}
