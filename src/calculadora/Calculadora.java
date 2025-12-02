package calculadora;

public class Calculadora {
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new JCalculadora().setVisible(true));
    }
}
