import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class vendasVIEW extends javax.swing.JFrame {

    private JTable tabelaVendas;
    private JButton btnVoltar;

    public vendasVIEW() {
        montarTela();
        listarProdutosVendidos();
    }

    private void montarTela() {
        setTitle("Produtos Vendidos");
        setSize(550, 360);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setLayout(null);

        JLabel lblTitulo = new JLabel("Produtos Vendidos");
        lblTitulo.setFont(new java.awt.Font("Lucida Fax", 0, 18));
        lblTitulo.setBounds(190, 20, 220, 30);
        add(lblTitulo);

        tabelaVendas = new JTable(new DefaultTableModel(
                new Object[][]{},
                new String[]{"ID", "Nome", "Valor", "Status"}
        ));
        JScrollPane scroll = new JScrollPane(tabelaVendas);
        scroll.setBounds(45, 65, 450, 190);
        add(scroll);

        btnVoltar = new JButton("Voltar");
        btnVoltar.setBounds(415, 270, 80, 30);
        btnVoltar.addActionListener(e -> dispose());
        add(btnVoltar);
    }

    private void listarProdutosVendidos() {
        try {
            ProdutosDAO produtosdao = new ProdutosDAO();
            DefaultTableModel model = (DefaultTableModel) tabelaVendas.getModel();
            model.setNumRows(0);

            ArrayList<ProdutosDTO> listagem = produtosdao.listarProdutosVendidos();

            for (ProdutosDTO p : listagem) {
                model.addRow(new Object[]{
                    p.getId(),
                    p.getNome(),
                    p.getValor(),
                    p.getStatus()
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao exibir produtos vendidos: " + e.getMessage());
        }
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new vendasVIEW().setVisible(true));
    }
}
