/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.Timer;
import javax.swing.table.DefaultTableModel;
import java.util.PriorityQueue;

/**
 *
 * @author fernando
 */
public class Simulador extends JFrame implements Comparable<Simulador> {

    //Declaracion de componentes
    private boolean botonSRTpress = false;

    private JLabel lblNombre, lblTiempo, lblProcesos, lblLISTO, lblEJECUCION, lblTimer, lblSUSPLISTO, lblBLOQUEADO, lblSUSPBLOQUEADO, lblQuantum;

    private JButton btnAgregar, btnAleatorio, btnFIFO, btnEjecucion_listo, btnPausaPlay, btnSuspListo_listo, btnListo_bloqueado, btnSuspBloq_bloqueado, btnListo_suspListo,
            btnBloq_suspBloq, btnSuspListo_suspBloq, btnListo_ejec, btnBloq_ejec, btnSuspListo_ejec, btnSJN, btnRR, btnSRT;

    private JTextField txtNombre, txtTiempo, txtQuantum;

    private DefaultTableModel dtm = new DefaultTableModel();
    private final JTable miTabla = new JTable(dtm);

    private DefaultTableModel dtmListo = new DefaultTableModel();
    private JTable tablaListo = new JTable(dtmListo);

    private DefaultTableModel dtmEjecucion = new DefaultTableModel();
    private JTable tablaEjecucion = new JTable(dtmEjecucion);

    private DefaultTableModel dtmBloqueado = new DefaultTableModel();
    private JTable tablaBloqueado = new JTable(dtmBloqueado);

    private DefaultTableModel dtmSuspListo = new DefaultTableModel();
    private JTable tablaSuspListo = new JTable(dtmSuspListo);

    private DefaultTableModel dtmSuspBloq = new DefaultTableModel();
    private JTable tablaSuspBloq = new JTable(dtmSuspBloq);

    private Timer contador;

    private String proceso;
    private int tiempo;
    private boolean pausado = false;

    //Constructor
    public Simulador() {
        super("Simulador de un Procesador");

        Ventana();
        Componentes();
        TablaProcesos();
        TablaListo();
        TablaEjecucion();
        BotonPausa();
        TablaBloqueado();
        TablaSuspListo();
        TablaSuspBloq();

    }

    //Metodo de propiedades de ventana *NO MODIFICAR*
    public void Ventana() {
        this.setSize(1700, 700);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);
        this.setVisible(true);
    }

    //Boton de Pusa/Reanudar
    public void BotonPausa() {
        btnPausaPlay.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Verifica si el contador está pausado
                if (!pausado) {
                    // Detiene el contador y cambia el texto del botón a "Reanudar"
                    contador.stop();
                    btnPausaPlay.setText("Reanudar");
                } else {
                    // Inicia el contador y cambia el texto del botón a "Pausa"
                    contador.start();
                    btnPausaPlay.setText("Pausa");
                }
                // Cambia el estado de pausado
                pausado = !pausado;
            }
        });

        // Verifica si hay al menos una fila en el modelo de datos dtmEjecucion
        if (dtmEjecucion.getRowCount() > 0) {
            // Obtiene los segundos desde la primera fila y llama al método Contador
            int segundos = (int) dtmEjecucion.getValueAt(0, 1);
            Contador(segundos);
        }
    }

    //Declaracion de metodos de las Tablas (Una tabla por estado)
    public void TablaProcesos() {
        for (int columna = 0; columna < 2; columna++) {
            if (columna == 0) {
                dtm.addColumn("Nombre");
            } else if (columna == 1) {
                dtm.addColumn("Tiempo");
            }
        }

        JScrollPane scroll = new JScrollPane(miTabla);
        scroll.setBounds(50, 200, 150, 150);
        this.add(scroll);
    }

    public void TablaListo() {
        for (int columna = 0; columna < 2; columna++) {
            if (columna == 0) {
                dtmListo.addColumn("");
            } else if (columna == 1) {
                dtmListo.addColumn("");
            }
        }
        JScrollPane scroll = new JScrollPane(tablaListo);
        scroll.setBounds(345, 250, 150, 100);
        this.add(scroll);
    }

    public void TablaEjecucion() {
        for (int columna = 0; columna < 2; columna++) {
            if (columna == 0) {
                dtmEjecucion.addColumn("");
            } else if (columna == 1) {
                dtmEjecucion.addColumn("");
            }
        }
        JScrollPane scroll = new JScrollPane(tablaEjecucion);
        scroll.setBounds(760, 350, 150, 30);
        this.add(scroll);
    }

    public void TablaBloqueado() {
        for (int columna = 0; columna < 2; columna++) {
            if (columna == 0) {
                dtmBloqueado.addColumn("");
            } else if (columna == 1) {
                dtmBloqueado.addColumn("");
            }
        }
        JScrollPane scroll = new JScrollPane(tablaBloqueado);
        scroll.setBounds(345, 460, 150, 100);
        this.add(scroll);
    }

    public void TablaSuspListo() {
        for (int columna = 0; columna < 2; columna++) {
            if (columna == 0) {
                dtmSuspListo.addColumn("");
            } else if (columna == 1) {
                dtmSuspListo.addColumn("");
            }
        }
        JScrollPane scroll = new JScrollPane(tablaSuspListo);
        scroll.setBounds(1175, 250, 150, 100);
        this.add(scroll);
    }

    public void TablaSuspBloq() {
        for (int columna = 0; columna < 2; columna++) {
            if (columna == 0) {
                dtmSuspBloq.addColumn("");
            } else if (columna == 1) {
                dtmSuspBloq.addColumn("");
            }
        }
        JScrollPane scroll = new JScrollPane(tablaSuspBloq);
        scroll.setBounds(1175, 460, 150, 100);
        this.add(scroll);

    }

    //Metodo del Contador de tiempo
    public void Contador(final int segundos) {
        contador = new Timer(1000, new ActionListener() {
            // Inicializa el tiempo restante con la cantidad de segundos recibida como argumento
            private int tiempoRestante = segundos;
            // Obtiene el valor del campo de texto txtQuantum
            private String quantum = txtQuantum.getText();

            public void actionPerformed(ActionEvent e) {
                // Actualiza la etiqueta lblTimer con el tiempo restante y disminuye el contador
                lblTimer.setText("Tiempo Restante: " + tiempoRestante--);

                if (quantum.isEmpty()) {
                    // Si el campo quantum está vacío, verifica si el tiempo restante es menor que 0
                    if (tiempoRestante < 0) {
                        // Detiene el contador, muestra un mensaje en la consola y elimina la primera fila del modelo dtmEjecucion
                        ((Timer) e.getSource()).stop();
                        System.out.println("Termino");
                        dtmEjecucion.removeRow(0);
                    }
                } else if (!quantum.isEmpty()) {
                    // Si el campo quantum no está vacío, realiza una lógica adicional
                    if (tiempoRestante < 0) {
                        // Verifica si el tiempo restante es menor que 0
                        int qtm = Integer.parseInt(quantum);
                        int tiempoPros = (int) dtmEjecucion.getValueAt(0, 1);

                        if (qtm >= tiempoPros) {
                            // Si el valor de quantum es mayor o igual al tiempo programado,
                            // verifica nuevamente si el tiempo restante es menor que 0,
                            // detiene el contador y elimina la primera fila del modelo dtmEjecucion
                            if (tiempoRestante < 0) {
                                ((Timer) e.getSource()).stop();
                                dtmEjecucion.removeRow(0);
                            }
                        } else if (qtm < tiempoPros) {
                            // Si el valor de quantum es menor que el tiempo programado,
                            // verifica nuevamente si el tiempo restante es menor que 0,
                            // detiene el contador, actualiza el tiempo programado en dtmEjecucion y muestra un mensaje en la consola
                            if (tiempoRestante < 0) {
                                ((Timer) e.getSource()).stop();
                                int tiempoTotal = tiempoPros - qtm;
                                dtmEjecucion.setValueAt(tiempoTotal, 0, 1);
                                System.out.println("Termino");
                            }
                        }
                    }
                }
            }
        });

        // Inicia el contador
        contador.start();
    }

    //Metodo de componentes
    public void Componentes() {

        lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(50, 50, 100, 30);
        txtNombre = new JTextField();
        txtNombre.setBounds(120, 50, 100, 30);

        lblTiempo = new JLabel("Tiempo:");
        lblTiempo.setBounds(50, 80, 100, 30);
        txtTiempo = new JTextField();
        txtTiempo.setBounds(120, 80, 100, 30);

        btnAgregar = new JButton("Agregar");
        btnAgregar.setBounds(50, 120, 100, 50);
        btnAgregar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                proceso = txtNombre.getText();
                tiempo = Integer.parseInt(txtTiempo.getText());
                dtm.addRow(new Object[]{proceso, tiempo});
                txtNombre.setText("");
                txtTiempo.setText("");
                JOptionPane.showMessageDialog(null, "Proceso Agregado");
            }
        });

        btnAleatorio = new JButton("Aleatorio");
        btnAleatorio.setBounds(150, 120, 100, 50);
        btnAleatorio.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int rangoMinimo = 1;
                int rangoMaximo = 10;
                System.out.println(tiempo);

                int respuesta;
                respuesta = Integer.parseInt(JOptionPane.showInputDialog("¿Cuantos procesos desea generar?"));
                for (int i = 0; i < respuesta; i++) {
                    Random rnd = new Random();
                    tiempo = rnd.nextInt(rangoMaximo - rangoMinimo + 1) + rangoMinimo;

                    dtm.addRow(new Object[]{"Proceso " + i, tiempo});
                }
            }
        });

        lblLISTO = new JLabel("LISTO");
        lblLISTO.setBounds(400, 200, 100, 50);

        lblEJECUCION = new JLabel("EJECUCIÓN");
        lblEJECUCION.setBounds(800, 300, 100, 50);

        lblSUSPLISTO = new JLabel("SUSPENDIDO LISTO");
        lblSUSPLISTO.setBounds(1200, 200, 150, 50);

        lblBLOQUEADO = new JLabel("BLOQUEADO");
        lblBLOQUEADO.setBounds(380, 420, 100, 50);

        lblSUSPBLOQUEADO = new JLabel("SUSPENDIDO BLOQUEADO");
        lblSUSPBLOQUEADO.setBounds(1200, 420, 170, 50);

        btnFIFO = new JButton("FIFO");
        btnFIFO.setBounds(50, 380, 100, 50);
        btnFIFO.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                txtQuantum.setText("");
                dtm = (DefaultTableModel) miTabla.getModel();
                dtmListo = (DefaultTableModel) tablaListo.getModel();
                for (int fila = 0; fila < miTabla.getRowCount(); fila++) {
                    // Obtener los datos de la fila actual en tablaOrigen
                    Object[] filaDatos = new Object[miTabla.getColumnCount()];
                    for (int columna = 0; columna < miTabla.getColumnCount(); columna++) {
                        filaDatos[columna] = miTabla.getValueAt(fila, columna);
                    }

                    // Agregar los datos a tablaDestino
                    dtmListo.addRow(filaDatos);
                }
            }
        });
        btnSJN = new JButton("SJN");
        btnSJN.setBounds(50, 430, 100, 50);
        btnSJN.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                txtQuantum.setText("");

                dtm = (DefaultTableModel) miTabla.getModel();
                dtmListo = (DefaultTableModel) tablaListo.getModel();

                // Crear una lista para almacenar las filas de datos
                List<Object[]> filasDatos = new ArrayList<>();

                for (int fila = 0; fila < miTabla.getRowCount(); fila++) {
                    // Obtener los datos de la fila actual en tablaOrigen
                    Object[] filaDatos = new Object[miTabla.getColumnCount()];
                    for (int columna = 0; columna < miTabla.getColumnCount(); columna++) {
                        filaDatos[columna] = miTabla.getValueAt(fila, columna);
                    }

                    // Agregar la fila de datos a la lista
                    filasDatos.add(filaDatos);
                }

                // Ordenar la lista de filas de datos de menor a mayor
                Collections.sort(filasDatos, new Comparator<Object[]>() {
                    @Override
                    public int compare(Object[] fila1, Object[] fila2) {
                        Comparable valor1 = (Comparable) fila1[1];
                        Comparable valor2 = (Comparable) fila2[1];
                        return valor1.compareTo(valor2);
                    }
                });

                // Agregar los datos ordenados a tablaDestino
                for (Object[] filaDatos : filasDatos) {
                    dtmListo.addRow(filaDatos);
                }
            }
        });

        btnSRT = new JButton("SRT");
        btnSRT.setBounds(50, 530, 100, 50);
        btnSRT.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                botonSRTpress = true;
                dtm = (DefaultTableModel) miTabla.getModel();
                dtmListo = (DefaultTableModel) tablaListo.getModel();
                for (int fila = 0; fila < miTabla.getRowCount(); fila++) {
                    // Obtener los datos de la fila actual en tablaOrigen
                    Object[] filaDatos = new Object[miTabla.getColumnCount()];
                    for (int columna = 0; columna < miTabla.getColumnCount(); columna++) {
                        filaDatos[columna] = miTabla.getValueAt(fila, columna);
                    }

                    // Agregar los datos a tablaDestino
                    dtmListo.addRow(filaDatos);
                }
            }

        });

        btnRR = new JButton("RR");
        btnRR.setBounds(50, 480, 100, 50);
        btnRR.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String qtm = txtQuantum.getText();
                if (qtm.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Ingrese Un Quantum");
                } else {
                    dtm = (DefaultTableModel) miTabla.getModel();
                    dtmListo = (DefaultTableModel) tablaListo.getModel();
                    for (int fila = 0; fila < miTabla.getRowCount(); fila++) {
                        // Obtener los datos de la fila actual en tablaOrigen
                        Object[] filaDatos = new Object[miTabla.getColumnCount()];
                        for (int columna = 0; columna < miTabla.getColumnCount(); columna++) {
                            filaDatos[columna] = miTabla.getValueAt(fila, columna);
                        }

                        // Agregar los datos a tablaDestino
                        dtmListo.addRow(filaDatos);
                    }
                }

            }
        });

        //Declaracion de Botones de Cambio de estado *NO MOVER*
        btnEjecucion_listo = new JButton("Ejecución");
        btnEjecucion_listo.setBounds(345, 350, 100, 50);
        btnEjecucion_listo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dtmListo = (DefaultTableModel) tablaListo.getModel();
                dtmEjecucion = (DefaultTableModel) tablaEjecucion.getModel();

                if (botonSRTpress == false) {
                    if (tablaListo.getRowCount() > 0) {
                        Object[] filaDatos = new Object[tablaListo.getColumnCount()];
                        for (int columna = 0; columna < tablaListo.getColumnCount(); columna++) {
                            filaDatos[columna] = tablaListo.getValueAt(0, columna);
                        }
                        dtmEjecucion.addRow(filaDatos);
                        dtmListo.removeRow(0);
                    }
                    String qtm = txtQuantum.getText();
                    int tiempoPros = (int) dtmEjecucion.getValueAt(0, 1);

                    if (qtm.isEmpty()) {
                        int segundos = (int) dtmEjecucion.getValueAt(0, 1);
                        Contador(segundos);
                    } else {
                        if (tiempoPros <= Integer.parseInt(qtm)) {
                            int segundos = (int) dtmEjecucion.getValueAt(0, 1);
                            Contador(segundos);
                        } else {
                            if (tiempoPros > Integer.parseInt(qtm)) {
                                int segundos = Integer.parseInt(qtm);
                                Contador(segundos);
                            }
                        }

                    }
                } else {
                    if (botonSRTpress==true) {
                        int filaMenorTiempo = encontrarProcesoMenorTiempo(dtmListo);
                        if (filaMenorTiempo != -1) {
                            // Obtener los datos del proceso con el menor tiempo
                            Object[] filaDatos = new Object[dtmListo.getColumnCount()];
                            for (int columna = 0; columna < dtmListo.getColumnCount(); columna++) {
                                filaDatos[columna] = dtmListo.getValueAt(filaMenorTiempo, columna);
                            }
                            // Agregar los datos a la tabla dtmEjecucion
                            dtmEjecucion.addRow(filaDatos);

                            // Eliminar la fila del proceso con el menor tiempo de la tabla dtmListo
                            dtmListo.removeRow(filaMenorTiempo);
                            int segundos = (int) dtmEjecucion.getValueAt(0, 1);
                        Contador(segundos);
                        }
                    }

                }
            }

        });

        btnSuspListo_listo = new JButton("Suspendido Listo");
        btnSuspListo_listo.setBounds(450, 350, 140, 50);
        btnSuspListo_listo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dtmListo = (DefaultTableModel) tablaListo.getModel();
                dtmSuspListo = (DefaultTableModel) tablaSuspListo.getModel();
                if (tablaListo.getRowCount() > 0) {
                    Object[] filaDatos = new Object[tablaListo.getColumnCount()];
                    for (int columna = 0; columna < tablaListo.getColumnCount(); columna++) {
                        filaDatos[columna] = tablaListo.getValueAt(0, columna);
                    }
                    dtmSuspListo.addRow(filaDatos);
                    dtmListo.removeRow(0);
                }
            }
        });

        btnListo_bloqueado = new JButton("Listo");
        btnListo_bloqueado.setBounds(345, 560, 100, 50);
        btnListo_bloqueado.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dtmListo = (DefaultTableModel) tablaListo.getModel();
                dtmBloqueado = (DefaultTableModel) tablaBloqueado.getModel();
                if (tablaBloqueado.getRowCount() > 0) {
                    Object[] filaDatos = new Object[tablaBloqueado.getColumnCount()];
                    for (int columna = 0; columna < tablaBloqueado.getColumnCount(); columna++) {
                        filaDatos[columna] = tablaBloqueado.getValueAt(0, columna);
                    }
                    dtmListo.addRow(filaDatos);
                    dtmBloqueado.removeRow(0);
                }
            }
        });

        btnSuspBloq_bloqueado = new JButton("Suspendido Bloqueado");
        btnSuspBloq_bloqueado.setBounds(450, 560, 170, 50);
        btnSuspBloq_bloqueado.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dtmBloqueado = (DefaultTableModel) tablaBloqueado.getModel();
                dtmSuspBloq = (DefaultTableModel) tablaSuspBloq.getModel();
                if (tablaBloqueado.getRowCount() > 0) {
                    Object[] filaDatos = new Object[tablaBloqueado.getColumnCount()];
                    for (int columna = 0; columna < tablaBloqueado.getColumnCount(); columna++) {
                        filaDatos[columna] = tablaBloqueado.getValueAt(0, columna);
                    }
                    dtmSuspBloq.addRow(filaDatos);
                    dtmBloqueado.removeRow(0);
                }

            }
        });

        btnListo_suspListo = new JButton("Listo");
        btnListo_suspListo.setBounds(1170, 350, 100, 50);
        btnListo_suspListo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dtmListo = (DefaultTableModel) tablaListo.getModel();
                dtmSuspListo = (DefaultTableModel) tablaSuspListo.getModel();
                if (tablaSuspListo.getRowCount() > 0) {
                    Object[] filaDatos = new Object[tablaSuspListo.getColumnCount()];
                    for (int columna = 0; columna < tablaSuspListo.getColumnCount(); columna++) {
                        filaDatos[columna] = tablaSuspListo.getValueAt(0, columna);
                    }
                    dtmListo.addRow(filaDatos);
                    dtmSuspListo.removeRow(0);
                }
            }
        });

        btnBloq_suspBloq = new JButton("Bloqueado");
        btnBloq_suspBloq.setBounds(1150, 570, 100, 50);
        btnBloq_suspBloq.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dtmBloqueado = (DefaultTableModel) tablaBloqueado.getModel();
                dtmSuspBloq = (DefaultTableModel) tablaSuspBloq.getModel();
                if (tablaSuspBloq.getRowCount() > 0) {
                    Object[] filaDatos = new Object[tablaSuspBloq.getColumnCount()];
                    for (int columna = 0; columna < tablaSuspBloq.getColumnCount(); columna++) {
                        filaDatos[columna] = tablaSuspBloq.getValueAt(0, columna);
                    }
                    dtmBloqueado.addRow(filaDatos);
                    dtmSuspBloq.removeRow(0);
                }

            }
        });

        btnSuspListo_suspBloq = new JButton("Suspendido Listo");
        btnSuspListo_suspBloq.setBounds(1250, 570, 150, 50);
        btnSuspListo_suspBloq.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dtmSuspListo = (DefaultTableModel) tablaSuspListo.getModel();
                dtmSuspBloq = (DefaultTableModel) tablaSuspBloq.getModel();
                if (tablaSuspBloq.getRowCount() > 0) {
                    Object[] filaDatos = new Object[tablaSuspBloq.getColumnCount()];
                    for (int columna = 0; columna < tablaSuspBloq.getColumnCount(); columna++) {
                        filaDatos[columna] = tablaSuspBloq.getValueAt(0, columna);
                    }
                    dtmSuspListo.addRow(filaDatos);
                    dtmSuspBloq.removeRow(0);
                }
            }
        });

        btnListo_ejec = new JButton("Listo");
        btnListo_ejec.setBounds(700, 385, 100, 50);
        btnListo_ejec.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dtmListo = (DefaultTableModel) tablaListo.getModel();
                dtmEjecucion = (DefaultTableModel) tablaEjecucion.getModel();
                if (tablaEjecucion.getRowCount() > 0) {
                    Object[] filaDatos = new Object[tablaEjecucion.getColumnCount()];
                    for (int columna = 0; columna < tablaEjecucion.getColumnCount(); columna++) {
                        filaDatos[columna] = tablaEjecucion.getValueAt(0, columna);
                    }
                    dtmListo.addRow(filaDatos);
                    dtmEjecucion.removeRow(0);
                }
            }
        });

        btnBloq_ejec = new JButton("Bloqueado");
        btnBloq_ejec.setBounds(810, 385, 100, 50);
        btnBloq_ejec.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dtmBloqueado = (DefaultTableModel) tablaBloqueado.getModel();
                dtmEjecucion = (DefaultTableModel) tablaEjecucion.getModel();
                if (tablaEjecucion.getRowCount() > 0) {
                    Object[] filaDatos = new Object[tablaEjecucion.getColumnCount()];
                    for (int columna = 0; columna < tablaEjecucion.getColumnCount(); columna++) {
                        filaDatos[columna] = tablaEjecucion.getValueAt(0, columna);
                    }
                    dtmBloqueado.addRow(filaDatos);
                    dtmEjecucion.removeRow(0);
                }

            }
        });

        btnSuspListo_ejec = new JButton("Suspendido Listo");
        btnSuspListo_ejec.setBounds(910, 385, 150, 50);
        btnSuspListo_ejec.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dtmSuspListo = (DefaultTableModel) tablaSuspListo.getModel();
                dtmEjecucion = (DefaultTableModel) tablaEjecucion.getModel();
                if (tablaEjecucion.getRowCount() > 0) {
                    Object[] filaDatos = new Object[tablaEjecucion.getColumnCount()];
                    for (int columna = 0; columna < tablaEjecucion.getColumnCount(); columna++) {
                        filaDatos[columna] = tablaEjecucion.getValueAt(0, columna);
                    }
                    dtmSuspListo.addRow(filaDatos);
                    dtmEjecucion.removeRow(0);
                }
            }
        });

        lblQuantum = new JLabel("Quantum:");
        lblQuantum.setBounds(250, 50, 100, 30);
        txtQuantum = new JTextField();
        txtQuantum.setBounds(310, 50, 100, 30);

        lblTimer = new JLabel("Tiempo Restante: 0");
        lblTimer.setBounds(780, 260, 150, 50);

        btnPausaPlay = new JButton("Pausa / Reanudar");
        btnPausaPlay.setBounds(760, 200, 150, 50);

        //FIN DE LA DECLARACION DE BOTONES DE CAMBIO DE ESTADO
        //Añadir componentes
        this.add(lblNombre);
        this.add(lblTiempo);
        this.add(txtNombre);
        this.add(txtTiempo);
        this.add(btnAgregar);
        this.add(btnAleatorio);
        this.add(btnFIFO);
        this.add(lblLISTO);
        this.add(lblEJECUCION);
        this.add(btnEjecucion_listo);
        this.add(lblTimer);
        this.add(btnPausaPlay);
        this.add(lblSUSPLISTO);
        this.add(lblBLOQUEADO);
        this.add(lblSUSPBLOQUEADO);
        this.add(btnSuspListo_listo);
        this.add(btnListo_bloqueado);
        this.add(btnSuspBloq_bloqueado);
        this.add(btnListo_suspListo);
        this.add(btnBloq_suspBloq);
        this.add(btnSuspListo_suspBloq);
        this.add(btnListo_ejec);
        this.add(btnBloq_ejec);
        this.add(btnSuspListo_ejec);
        this.add(lblQuantum);
        this.add(txtQuantum);
        this.add(btnSJN);
        this.add(btnRR);
        this.add(btnSRT);

    }

    public static void main(String[] args) {
        Simulador sml = new Simulador();
    }

    private int encontrarProcesoMenorTiempo(DefaultTableModel dtm) {
        int filaMenorTiempo = -1;  // Inicializamos con un valor que indique que no se ha encontrado ningún proceso

        int menorTiempo = Integer.MAX_VALUE;  // Inicializamos con el valor máximo de enteros para encontrar el menor

        for (int fila = 0; fila < dtm.getRowCount(); fila++) {
            int tiempoProceso = (int) dtm.getValueAt(fila, 1);  // Suponiendo que la columna 1 contiene el tiempo de ejecución

            if (tiempoProceso < menorTiempo) {
                menorTiempo = tiempoProceso;
                filaMenorTiempo = fila;
            }
        }

        return filaMenorTiempo;
    }

    @Override
    public int compareTo(Simulador o) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
