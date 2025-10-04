import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Principal {
    private JTextField txtCodigo;
    private JTextField txtNombre;
    private JTextArea txtMensaje;
    private JButton btnConfirmar;
    private JTextArea txtResultados;
    private JPanel principal;

    private Pila stack = new Pila();
    public Principal() {

        btnConfirmar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int codigo = Integer.parseInt(txtCodigo.getText());
                String titulo = txtNombre.getText();
                String mensaje = txtMensaje.getText();

                Elemento obj= new Elemento(codigo, titulo, mensaje);
                stack.push(obj);

                txtResultados.setText(stack.toString());
            }
        });

    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Principal");
        frame.setContentPane(new Principal().principal);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
