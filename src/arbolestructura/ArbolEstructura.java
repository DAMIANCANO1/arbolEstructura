package arbolestructura;

import javax.swing.JOptionPane;

public class ArbolEstructura extends javax.swing.JFrame {

    String[] gente = new String[100];
    boolean[] ocupado = new boolean[100];
    int total = 0;

    public ArbolEstructura() {
        initComponents();
    }

    String quitarEspacios(String n) {
        n = n.trim();
        while (n.indexOf("  ") != -1) {
            n = n.replace("  ", " ");
        }
        return n;
    }

    String paterno(String n) {
        n = quitarEspacios(n);
        int ultimo = n.lastIndexOf(" ");
        if (ultimo == -1) {
            return "";
        }
        String antes = n.substring(0, ultimo);
        int penultimo = antes.lastIndexOf(" ");
        if (penultimo == -1) {
            return n.substring(ultimo + 1);
        }
        return antes.substring(penultimo + 1);
    }

    String materno(String n) {
        n = quitarEspacios(n);
        int ultimo = n.lastIndexOf(" ");
        if (ultimo == -1) {
            return "";
        }
        String antes = n.substring(0, ultimo);
        if (antes.lastIndexOf(" ") == -1) {
            return "";
        }
        return n.substring(ultimo + 1);
    }

    int arriba(int i) {
        String ap = materno(gente[i]);
        if (ap.equals("")) {
            return 0;
        }
        int resultado = 0;
        for (int j = 0; j < total; j++) {
            if (j != i && ocupado[j] == false && paterno(gente[j]).equalsIgnoreCase(ap)) {
                resultado = 1;
                String ap2 = materno(gente[j]);
                if (!ap2.equals("")) {
                    for (int k = 0; k < total; k++) {
                        if (k != i && k != j && ocupado[k] == false && paterno(gente[k]).equalsIgnoreCase(ap2)) {
                            return 2;
                        }
                    }
                }
            }
        }
        return resultado;
    }

    String sacar(String apellido, int nivel) {
        if (apellido.equals("")) {
            return "Sin registro";
        }
        int n = nivel;
        while (n >= 0) {
            for (int i = 0; i < total; i++) {
                if (ocupado[i] == false && paterno(gente[i]).equalsIgnoreCase(apellido) && arriba(i) >= n) {
                    ocupado[i] = true;
                    return gente[i];
                }
            }
            n = n - 1;
        }
        return "Sin registro";
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelFondo = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        lblColYo = new javax.swing.JLabel();
        lblColPadres = new javax.swing.JLabel();
        lblColAbuelos = new javax.swing.JLabel();
        lblColBisabuelos = new javax.swing.JLabel();
        lblColLista = new javax.swing.JLabel();
        lblResumen = new javax.swing.JLabel();
        lblYo = new javax.swing.JLabel();
        lblPapa = new javax.swing.JLabel();
        lblMama = new javax.swing.JLabel();
        lblAbueloP = new javax.swing.JLabel();
        lblAbuelaP = new javax.swing.JLabel();
        lblAbueloM = new javax.swing.JLabel();
        lblAbuelaM = new javax.swing.JLabel();
        lblBis1 = new javax.swing.JLabel();
        lblBis2 = new javax.swing.JLabel();
        lblBis3 = new javax.swing.JLabel();
        lblBis4 = new javax.swing.JLabel();
        lblBis5 = new javax.swing.JLabel();
        lblBis6 = new javax.swing.JLabel();
        lblBis7 = new javax.swing.JLabel();
        lblBis8 = new javax.swing.JLabel();
        scrollLista = new javax.swing.JScrollPane();
        txtNombres = new javax.swing.JTextArea();
        btnEjecutar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Estructura Familiar");
        setResizable(false);

        panelFondo.setBackground(new java.awt.Color(34, 40, 49));
        panelFondo.setPreferredSize(new java.awt.Dimension(1100, 575));
        panelFondo.setLayout(null);

        lblTitulo.setFont(new java.awt.Font("Verdana", 1, 26)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(238, 238, 238));
        lblTitulo.setText("ESTRUCTURA FAMILIAR");
        panelFondo.add(lblTitulo);
        lblTitulo.setBounds(20, 12, 600, 40);

        lblColYo.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        lblColYo.setForeground(new java.awt.Color(238, 238, 238));
        lblColYo.setText("Yo");
        panelFondo.add(lblColYo);
        lblColYo.setBounds(20, 68, 160, 22);

        lblColPadres.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        lblColPadres.setForeground(new java.awt.Color(238, 238, 238));
        lblColPadres.setText("Padres");
        panelFondo.add(lblColPadres);
        lblColPadres.setBounds(205, 68, 180, 22);

        lblColAbuelos.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        lblColAbuelos.setForeground(new java.awt.Color(238, 238, 238));
        lblColAbuelos.setText("Abuelos");
        panelFondo.add(lblColAbuelos);
        lblColAbuelos.setBounds(410, 68, 180, 22);

        lblColBisabuelos.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        lblColBisabuelos.setForeground(new java.awt.Color(238, 238, 238));
        lblColBisabuelos.setText("Bisabuelos");
        panelFondo.add(lblColBisabuelos);
        lblColBisabuelos.setBounds(615, 68, 200, 22);

        lblColLista.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        lblColLista.setForeground(new java.awt.Color(238, 238, 238));
        lblColLista.setText("Nombres (1ra línea = principal)");
        panelFondo.add(lblColLista);
        lblColLista.setBounds(840, 68, 240, 22);

        lblResumen.setFont(new java.awt.Font("Verdana", 1, 13)); // NOI18N
        lblResumen.setForeground(new java.awt.Color(238, 238, 238));
        lblResumen.setText("Escribe un nombre por renglón y presiona Ejecutar");
        panelFondo.add(lblResumen);
        lblResumen.setBounds(20, 525, 800, 32);

        lblYo.setBackground(new java.awt.Color(255, 193, 7));
        lblYo.setBorder(javax.swing.BorderFactory.createTitledBorder("YO"));
        lblYo.setForeground(new java.awt.Color(34, 40, 49));
        lblYo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblYo.setText("-");
        lblYo.setOpaque(true);
        panelFondo.add(lblYo);
        lblYo.setBounds(20, 282, 160, 44);

        lblPapa.setBackground(new java.awt.Color(0, 173, 181));
        lblPapa.setBorder(javax.swing.BorderFactory.createTitledBorder("PAPÁ"));
        lblPapa.setForeground(new java.awt.Color(34, 40, 49));
        lblPapa.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPapa.setText("-");
        lblPapa.setOpaque(true);
        panelFondo.add(lblPapa);
        lblPapa.setBounds(205, 178, 180, 44);

        lblMama.setBackground(new java.awt.Color(0, 173, 181));
        lblMama.setBorder(javax.swing.BorderFactory.createTitledBorder("MAMÁ"));
        lblMama.setForeground(new java.awt.Color(34, 40, 49));
        lblMama.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblMama.setText("-");
        lblMama.setOpaque(true);
        panelFondo.add(lblMama);
        lblMama.setBounds(205, 386, 180, 44);

        lblAbueloP.setBackground(new java.awt.Color(129, 199, 132));
        lblAbueloP.setBorder(javax.swing.BorderFactory.createTitledBorder("ABUELO PATERNO"));
        lblAbueloP.setForeground(new java.awt.Color(34, 40, 49));
        lblAbueloP.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAbueloP.setText("-");
        lblAbueloP.setOpaque(true);
        panelFondo.add(lblAbueloP);
        lblAbueloP.setBounds(410, 126, 180, 44);

        lblAbuelaP.setBackground(new java.awt.Color(129, 199, 132));
        lblAbuelaP.setBorder(javax.swing.BorderFactory.createTitledBorder("ABUELA PATERNA"));
        lblAbuelaP.setForeground(new java.awt.Color(34, 40, 49));
        lblAbuelaP.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAbuelaP.setText("-");
        lblAbuelaP.setOpaque(true);
        panelFondo.add(lblAbuelaP);
        lblAbuelaP.setBounds(410, 230, 180, 44);

        lblAbueloM.setBackground(new java.awt.Color(129, 199, 132));
        lblAbueloM.setBorder(javax.swing.BorderFactory.createTitledBorder("ABUELO MATERNO"));
        lblAbueloM.setForeground(new java.awt.Color(34, 40, 49));
        lblAbueloM.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAbueloM.setText("-");
        lblAbueloM.setOpaque(true);
        panelFondo.add(lblAbueloM);
        lblAbueloM.setBounds(410, 334, 180, 44);

        lblAbuelaM.setBackground(new java.awt.Color(129, 199, 132));
        lblAbuelaM.setBorder(javax.swing.BorderFactory.createTitledBorder("ABUELA MATERNA"));
        lblAbuelaM.setForeground(new java.awt.Color(34, 40, 49));
        lblAbuelaM.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAbuelaM.setText("-");
        lblAbuelaM.setOpaque(true);
        panelFondo.add(lblAbuelaM);
        lblAbuelaM.setBounds(410, 438, 180, 44);

        lblBis1.setBackground(new java.awt.Color(240, 98, 146));
        lblBis1.setBorder(javax.swing.BorderFactory.createTitledBorder("BISABUELO"));
        lblBis1.setForeground(new java.awt.Color(34, 40, 49));
        lblBis1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblBis1.setText("-");
        lblBis1.setOpaque(true);
        panelFondo.add(lblBis1);
        lblBis1.setBounds(615, 100, 200, 44);

        lblBis2.setBackground(new java.awt.Color(240, 98, 146));
        lblBis2.setBorder(javax.swing.BorderFactory.createTitledBorder("BISABUELA"));
        lblBis2.setForeground(new java.awt.Color(34, 40, 49));
        lblBis2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblBis2.setText("-");
        lblBis2.setOpaque(true);
        panelFondo.add(lblBis2);
        lblBis2.setBounds(615, 152, 200, 44);

        lblBis3.setBackground(new java.awt.Color(240, 98, 146));
        lblBis3.setBorder(javax.swing.BorderFactory.createTitledBorder("BISABUELO"));
        lblBis3.setForeground(new java.awt.Color(34, 40, 49));
        lblBis3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblBis3.setText("-");
        lblBis3.setOpaque(true);
        panelFondo.add(lblBis3);
        lblBis3.setBounds(615, 204, 200, 44);

        lblBis4.setBackground(new java.awt.Color(240, 98, 146));
        lblBis4.setBorder(javax.swing.BorderFactory.createTitledBorder("BISABUELA"));
        lblBis4.setForeground(new java.awt.Color(34, 40, 49));
        lblBis4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblBis4.setText("-");
        lblBis4.setOpaque(true);
        panelFondo.add(lblBis4);
        lblBis4.setBounds(615, 256, 200, 44);

        lblBis5.setBackground(new java.awt.Color(240, 98, 146));
        lblBis5.setBorder(javax.swing.BorderFactory.createTitledBorder("BISABUELO"));
        lblBis5.setForeground(new java.awt.Color(34, 40, 49));
        lblBis5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblBis5.setText("-");
        lblBis5.setOpaque(true);
        panelFondo.add(lblBis5);
        lblBis5.setBounds(615, 308, 200, 44);

        lblBis6.setBackground(new java.awt.Color(240, 98, 146));
        lblBis6.setBorder(javax.swing.BorderFactory.createTitledBorder("BISABUELA"));
        lblBis6.setForeground(new java.awt.Color(34, 40, 49));
        lblBis6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblBis6.setText("-");
        lblBis6.setOpaque(true);
        panelFondo.add(lblBis6);
        lblBis6.setBounds(615, 360, 200, 44);

        lblBis7.setBackground(new java.awt.Color(240, 98, 146));
        lblBis7.setBorder(javax.swing.BorderFactory.createTitledBorder("BISABUELO"));
        lblBis7.setForeground(new java.awt.Color(34, 40, 49));
        lblBis7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblBis7.setText("-");
        lblBis7.setOpaque(true);
        panelFondo.add(lblBis7);
        lblBis7.setBounds(615, 412, 200, 44);

        lblBis8.setBackground(new java.awt.Color(240, 98, 146));
        lblBis8.setBorder(javax.swing.BorderFactory.createTitledBorder("BISABUELA"));
        lblBis8.setForeground(new java.awt.Color(34, 40, 49));
        lblBis8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblBis8.setText("-");
        lblBis8.setOpaque(true);
        panelFondo.add(lblBis8);
        lblBis8.setBounds(615, 464, 200, 44);

        txtNombres.setColumns(20);
        txtNombres.setRows(5);
        scrollLista.setViewportView(txtNombres);

        panelFondo.add(scrollLista);
        scrollLista.setBounds(840, 100, 240, 408);

        btnEjecutar.setText("Ejecutar");
        btnEjecutar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEjecutarActionPerformed(evt);
            }
        });
        panelFondo.add(btnEjecutar);
        btnEjecutar.setBounds(840, 525, 240, 32);

        getContentPane().add(panelFondo, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnEjecutarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEjecutarActionPerformed
        String texto = txtNombres.getText() + "\n";
        String yo = "";
        total = 0;
        for (int i = 0; i < 100; i++) {
            gente[i] = "";
            ocupado[i] = false;
        }

        String renglon = "";
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c == '\n') {
                renglon = quitarEspacios(renglon);
                if (renglon.length() > 0) {
                    if (yo.equals("")) {
                        yo = renglon;
                    } else if (total < 100) {
                        gente[total] = renglon;
                        total = total + 1;
                    }
                }
                renglon = "";
            } else {
                renglon = renglon + c;
            }
        }

        if (yo.equals("")) {
            JOptionPane.showMessageDialog(this, "Escribe en el primer renglón el nombre de la persona principal.");
            return;
        }

        String papa = sacar(paterno(yo), 2);
        String mama = sacar(materno(yo), 2);

        String abueloP = "Sin registro";
        String abuelaP = "Sin registro";
        if (!papa.equals("Sin registro")) {
            abueloP = sacar(paterno(papa), 1);
            abuelaP = sacar(materno(papa), 1);
        }
        String abueloM = "Sin registro";
        String abuelaM = "Sin registro";
        if (!mama.equals("Sin registro")) {
            abueloM = sacar(paterno(mama), 1);
            abuelaM = sacar(materno(mama), 1);
        }

        String b1 = "Sin registro";
        String b2 = "Sin registro";
        String b3 = "Sin registro";
        String b4 = "Sin registro";
        String b5 = "Sin registro";
        String b6 = "Sin registro";
        String b7 = "Sin registro";
        String b8 = "Sin registro";
        if (!abueloP.equals("Sin registro")) {
            b1 = sacar(paterno(abueloP), 0);
            b2 = sacar(materno(abueloP), 0);
        }
        if (!abuelaP.equals("Sin registro")) {
            b3 = sacar(paterno(abuelaP), 0);
            b4 = sacar(materno(abuelaP), 0);
        }
        if (!abueloM.equals("Sin registro")) {
            b5 = sacar(paterno(abueloM), 0);
            b6 = sacar(materno(abueloM), 0);
        }
        if (!abuelaM.equals("Sin registro")) {
            b7 = sacar(paterno(abuelaM), 0);
            b8 = sacar(materno(abuelaM), 0);
        }

        lblYo.setText(yo);
        lblPapa.setText(papa);
        lblMama.setText(mama);
        lblAbueloP.setText(abueloP);
        lblAbuelaP.setText(abuelaP);
        lblAbueloM.setText(abueloM);
        lblAbuelaM.setText(abuelaM);
        lblBis1.setText(b1);
        lblBis2.setText(b2);
        lblBis3.setText(b3);
        lblBis4.setText(b4);
        lblBis5.setText(b5);
        lblBis6.setText(b6);
        lblBis7.setText(b7);
        lblBis8.setText(b8);

        int acomodados = 0;
        String sobran = "";
        for (int i = 0; i < total; i++) {
            if (ocupado[i] == true) {
                acomodados = acomodados + 1;
            } else {
                if (sobran.equals("")) {
                    sobran = gente[i];
                } else {
                    sobran = sobran + ", " + gente[i];
                }
            }
        }
        if (sobran.equals("")) {
            sobran = "ninguno";
        }
        lblResumen.setText("Familiares: " + total + "   Acomodados: " + acomodados + "   Sin lugar: " + sobran);
    }//GEN-LAST:event_btnEjecutarActionPerformed

    public static void main(String args[]) {
        new ArbolEstructura().setVisible(true);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEjecutar;
    private javax.swing.JLabel lblAbuelaM;
    private javax.swing.JLabel lblAbuelaP;
    private javax.swing.JLabel lblAbueloM;
    private javax.swing.JLabel lblAbueloP;
    private javax.swing.JLabel lblBis1;
    private javax.swing.JLabel lblBis2;
    private javax.swing.JLabel lblBis3;
    private javax.swing.JLabel lblBis4;
    private javax.swing.JLabel lblBis5;
    private javax.swing.JLabel lblBis6;
    private javax.swing.JLabel lblBis7;
    private javax.swing.JLabel lblBis8;
    private javax.swing.JLabel lblColAbuelos;
    private javax.swing.JLabel lblColBisabuelos;
    private javax.swing.JLabel lblColLista;
    private javax.swing.JLabel lblColPadres;
    private javax.swing.JLabel lblColYo;
    private javax.swing.JLabel lblMama;
    private javax.swing.JLabel lblPapa;
    private javax.swing.JLabel lblResumen;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblYo;
    private javax.swing.JPanel panelFondo;
    private javax.swing.JScrollPane scrollLista;
    private javax.swing.JTextArea txtNombres;
    // End of variables declaration//GEN-END:variables
}
