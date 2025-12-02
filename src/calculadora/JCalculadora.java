package calculadora;

public class JCalculadora extends javax.swing.JFrame {

    private double res;
    private double ent;

    public JCalculadora() {
        initComponents();
        res = 0;
        ent = 0;
        resultado.setText("0.0");
        entrada.setText("");
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        painel = new javax.swing.JPanel();
        resultado = new javax.swing.JTextField();
        entrada = new javax.swing.JTextField();

        but1 = new javax.swing.JButton();
        but2 = new javax.swing.JButton();
        but3 = new javax.swing.JButton();
        but4 = new javax.swing.JButton();
        but5 = new javax.swing.JButton();
        but6 = new javax.swing.JButton();
        but7 = new javax.swing.JButton();
        but8 = new javax.swing.JButton();
        but9 = new javax.swing.JButton();
        but0 = new javax.swing.JButton();
        butPonto = new javax.swing.JButton();

        butSomar = new javax.swing.JButton();
        butSub = new javax.swing.JButton();
        butMul = new javax.swing.JButton();
        butDiv = new javax.swing.JButton();
        butIgual = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("JCalc");

        resultado.setEditable(false);
        resultado.setHorizontalAlignment(javax.swing.JTextField.RIGHT);

        entrada.setHorizontalAlignment(javax.swing.JTextField.RIGHT);

        painel.setLayout(new java.awt.GridLayout(4, 4, 5, 5));

        painel.add(but7); painel.add(but8); painel.add(but9); painel.add(butDiv);
        painel.add(but4); painel.add(but5); painel.add(but6); painel.add(butMul);
        painel.add(but1); painel.add(but2); painel.add(but3); painel.add(butSub);
        painel.add(but0); painel.add(butPonto); painel.add(butIgual); painel.add(butSomar);

        but1.setText("1");
        but2.setText("2");
        but3.setText("3");
        but4.setText("4");
        but5.setText("5");
        but6.setText("6");
        but7.setText("7");
        but8.setText("8");
        but9.setText("9");
        but0.setText("0");
        butPonto.setText(".");

        butSomar.setText("+");
        butSub.setText("-");
        butMul.setText("*");
        butDiv.setText("/");
        butIgual.setText("=");

        but1.addActionListener(e -> entrada.setText(entrada.getText() + "1"));
        but2.addActionListener(e -> entrada.setText(entrada.getText() + "2"));
        but3.addActionListener(e -> entrada.setText(entrada.getText() + "3"));
        but4.addActionListener(e -> entrada.setText(entrada.getText() + "4"));
        but5.addActionListener(e -> entrada.setText(entrada.getText() + "5"));
        but6.addActionListener(e -> entrada.setText(entrada.getText() + "6"));
        but7.addActionListener(e -> entrada.setText(entrada.getText() + "7"));
        but8.addActionListener(e -> entrada.setText(entrada.getText() + "8"));
        but9.addActionListener(e -> entrada.setText(entrada.getText() + "9"));

        but0.addActionListener(e -> {
            if (!entrada.getText().isEmpty()) {
                entrada.setText(entrada.getText() + "0");
            }
        });

        butPonto.addActionListener(e -> {
            String t = entrada.getText();
            if (t.isEmpty()) entrada.setText("0.");
            else if (!t.contains(".")) entrada.setText(t + ".");
        });

        butSomar.addActionListener(e -> operacao('+'));
        butSub.addActionListener(e -> operacao('-'));
        butMul.addActionListener(e -> operacao('*'));
        butDiv.addActionListener(e -> operacao('/'));

        butIgual.addActionListener(e -> {
            try {
                ent = Double.parseDouble(entrada.getText());
                res = ent;
                entrada.setText("");
                resultado.setText(Double.toString(res));
            } catch (Exception ex) {}
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(resultado)
                .addComponent(entrada)
                .addComponent(painel, javax.swing.GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(resultado, 35, 35, 35)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addComponent(entrada, 35, 35, 35)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addComponent(painel, 200, 200, 200))
        );

        pack();
        setLocationRelativeTo(null);
    }

    private void operacao(char op) {
        try {
            ent = Double.parseDouble(entrada.getText());

            switch (op) {
                case '+': res = res + ent; break;
                case '-': res = res - ent; break;
                case '*': res = res * ent; break;
                case '/':
                    if (ent != 0) res = res / ent;
                    else res = 0;
                    break;
            }

            entrada.setText("");
            resultado.setText(Double.toString(res));

        } catch (Exception e) {}
    }

    private javax.swing.JTextField resultado;
    private javax.swing.JTextField entrada;
    private javax.swing.JPanel painel;

    private javax.swing.JButton but1, but2, but3, but4, but5, but6, but7, but8, but9;
    private javax.swing.JButton but0, butPonto, butSomar, butSub, butMul, butDiv, butIgual;
}
