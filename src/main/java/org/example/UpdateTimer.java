package org.example;

import javazoom.jl.decoder.JavaLayerException;
import javazoom.jl.player.Player;

import javax.print.DocFlavor;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;

public class UpdateTimer extends JPanel {
    JFrame frame;
    Button buttonS, buttonM, buttonM5, button_start, button_pause, button_null;
    JLabel jLabel, jLabel2, jLabel3;
    JTextField textField, textField2, textField3, textField4;
    Player audio;
    UpdateTimer() throws InterruptedException {
        frame = new JFrame("Таймер");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 400);
        frame.getContentPane().setBackground(Color.getHSBColor(0.61f, 0.1f, 1.0f));
        frame.setLayout(null);
        button_start = new Button("start");
        button_start.setBounds(255, 210, 80, 100); // start
        button_pause = new Button("pause");
        button_pause.setBounds(350, 210, 80, 100); // stop
        buttonS = new Button("+0:30"); // секунда
        buttonS.setBounds(60, 210, 90, 45); // секунда
        buttonM = new Button("+1:00"); // минута
        buttonM.setBounds(60, 265, 90, 45); // минута
        buttonM5 = new Button("+5:00"); // минута +
        buttonM5.setBounds(160, 210, 80, 100); // минута +
        button_null = new Button("NULL");
        button_null.setBounds(350, 320, 80, 40); // числа все, в ноль

        button_pause.setBackground(Color.GRAY);
        button_start.setBackground(Color.GRAY);
        button_null.setBackground(Color.RED);
        buttonS.setBackground(Color.GRAY);
        buttonM.setBackground(Color.GRAY);
        buttonM5.setBackground(Color.GRAY);

        textField = new JTextField("00");
        textField2 = new JTextField("00");
        textField3 = new JTextField("00");
        textField4 = new JTextField("00");

        textField.setBounds(160, 125, 80, 60);
        textField2.setBounds(60, 125, 80, 60);
        textField3.setBounds(260, 125, 80, 60);
        textField4.setBounds(360, 125, 80, 60);

        jLabel = new JLabel(":");
        jLabel2 = new JLabel(":");
        jLabel3 = new JLabel(":");

        jLabel.setBounds(141, 100, 100, 100);
        jLabel2.setBounds(241, 100, 100, 100);
        jLabel3.setBounds(341, 100, 100, 100);

        jLabel.setFont(new Font("label", Font.BOLD, 54));
        jLabel2.setFont(new Font("label2", Font.BOLD, 54));
        jLabel3.setFont(new Font("label3", Font.BOLD, 54));
        textField.setFont(new Font("text", Font.BOLD, 54));
        textField2.setFont(new Font("text2", Font.BOLD, 54));
        textField3.setFont(new Font("text3", Font.BOLD, 54));
        textField4.setFont(new Font("text4", Font.BOLD, 54));
        button_start.setFont(new Font("start", Font.BOLD, 16));
        button_pause.setFont(new Font("pause", Font.BOLD, 16));
        button_null.setFont(new Font("NULL", Font.BOLD, 16));
        buttonM5.setFont(new Font("+5:00", Font.BOLD, 16));
        buttonM.setFont(new Font("+1:00", Font.BOLD, 16));
        buttonS.setFont(new Font("+0:30", Font.BOLD, 16));

        frame.add(textField);
        frame.add(textField2);
        frame.add(textField3);
        frame.add(textField4);
        frame.add(button_start);
        frame.add(button_pause);
        frame.add(button_null);
        frame.add(jLabel);
        frame.add(jLabel2);
        frame.add(jLabel3);
        frame.add(buttonS);
        frame.add(buttonM);
        frame.add(buttonM5);
        String stringN = textField4.getText().trim();
        String stringM = textField3.getText().trim();
        String stringH = textField2.getText().trim();
        String stringS = textField.getText().trim();
        Timer timer = new Timer(10, null);
        final long[] parseN = {Long.parseLong(stringN)};
        final long[] parseS = {Long.parseLong(stringS)};
        final long[] parseM = {Long.parseLong(stringM)};
        final long[] parseH = {Long.parseLong(stringH)};
        timer.addActionListener(e -> {
            updateUI();
            if (parseN[0] > 0) {
                parseN[0]--;
                textField4.setText(String.format("%02d", parseN[0]));
            } else if (parseS[0] > 0) {
                parseS[0]--;
                parseN[0] = 98; // сбросить миллисекунды (как десятые доли)
                textField4.setText(String.format("%02d", parseN[0]));
                textField3.setText(String.format("%02d", parseS[0]));
            } else if (parseM[0] > 0) {
                parseM[0]--;
                parseS[0] = 59;
                parseN[0] = 98;
                textField4.setText(String.format("%02d", parseN[0]));
                textField3.setText(String.format("%02d", parseS[0]));
                textField.setText(String.format("%02d", parseM[0]));
            } else if (parseH[0] > 0) {
                parseH[0]--;
                parseM[0] = 59;
                parseS[0] = 59;
                parseN[0] = 98;
                textField4.setText(String.format("%02d", parseN[0]));
                textField3.setText(String.format("%02d", parseS[0]));
                textField2.setText(String.format("%02d", parseH[0]));
                textField.setText(String.format("%02d", parseM[0]));
            } else {
                textField.setText("00"); // час
                textField2.setText("00"); // минута
                textField3.setText("00"); // секунда
                textField4.setText("00"); // Мили секунда
                textField.setEditable(true);
                textField2.setEditable(true);
                textField3.setEditable(true);
                textField4.setEditable(true);
                button_null.setEnabled(true);
                buttonM5.setEnabled(true);
                buttonS.setEnabled(true);
                buttonM.setEnabled(true);
                AudioUtils();
                timer.stop();
            }
        });
        repaint();
        buttonS.addActionListener(e -> {
            parseS[0] += 30;
            textField3.setText("00");
            textField3.setText(String.format("%02d", parseS[0]));
            if (parseS[0] > 60) {
                parseS[0] = 0;
                textField3.setText(String.format("%02d", parseS[0]));
            } else if (parseS[0] == 60) {
                parseM[0] += 1;
                textField.setText(String.format("%02d", parseM[0]));
                parseS[0] = 0;
                textField3.setText("00");
            } else if (parseM[0] == 59) {
                parseH[0] += 1;
                textField2.setText(String.format("%02d", parseH[0]));
                parseM[0] = 0;
                textField.setText("00");
            }
        });
        buttonM.addActionListener(e -> {
            parseM[0] += 1;
            textField.setText("00");
            textField.setText(String.format("%02d", parseM[0]));
            if (parseM[0] > 59) {
                textField.setText(String.format("%02d", parseM[0]));
            } else if (parseM[0] == 59) {
                parseH[0] += 1;
                textField2.setText(String.format("%02d", parseH[0]));
                parseM[0] = 0;
                textField.setText("00");
            }
        });
        buttonM5.addActionListener(e -> {
            parseM[0] += 5;
            textField.setText("00");
            textField.setText(String.format("%02d", parseM[0]));
            if (parseM[0] > 60) {
                parseM[0] = 0;
                textField.setText(String.format("%02d", parseM[0]));
            } else if (parseM[0] == 60) {
                parseH[0] += 1;
                textField2.setText(String.format("%02d", parseH[0]));
                parseM[0] = 0;
                textField.setText("00");
            }
        });
        button_start.addActionListener(e -> {
            try {
                if (parseS[0] > 0) {
                    parseS[0] = 59;
                    parseS[0] = (Long.parseLong(textField3.getText().trim())); // секунда
                }
                if (parseM[0] > 0) {
                    parseM[0] = 59;
                    parseM[0] = (Long.parseLong(textField.getText().trim())); // минута
                }
                parseH[0] = (Long.parseLong(textField2.getText().trim())); // час
            } catch (ArithmeticException exception) {
                exception.getSuppressed();
            }
            timer.start();
            textField.setEditable(false);
            textField2.setEditable(false);
            textField3.setEditable(false);
            textField4.setEditable(false);
            button_null.setEnabled(false);
            buttonM5.setEnabled(false);
            buttonS.setEnabled(false);
            buttonM.setEnabled(false);
        });
        button_pause.addActionListener(e -> {
            timer.stop();
            textField.setEditable(true);
            textField2.setEditable(true);
            textField3.setEditable(true);
            textField4.setEditable(true);
            button_null.setEnabled(true);
            buttonM5.setEnabled(true);
            buttonS.setEnabled(true);
            buttonM.setEnabled(true);
        });
        // проверка длины строки
        textField.addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {
                if (textField.getText().length() >= 2) {
                    e.consume();
                }
            }

            @Override
            public void keyPressed(KeyEvent e) {
            }

            @Override
            public void keyReleased(KeyEvent e) {
            }
        });
        textField2.addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {
                if (textField2.getText().length() >= 2) {
                    e.consume();
                }
            }

            @Override
            public void keyPressed(KeyEvent e) {
            }

            @Override
            public void keyReleased(KeyEvent e) {
            }
        });
        textField3.addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {
                if (textField3.getText().length() >= 2) {
                    e.consume();
                }
            }

            @Override
            public void keyPressed(KeyEvent e) {
            }

            @Override
            public void keyReleased(KeyEvent e) {
            }
        });
        textField4.addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {
                if (textField4.getText().length() >= 2) {
                    e.consume();
                }
            }

            @Override
            public void keyPressed(KeyEvent e) {
            }

            @Override
            public void keyReleased(KeyEvent e) {
            }
        });
        int[] buttonY = {210, 265, 210, 210, 210};
        buttonS.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                while (buttonY[0] > 205) {
                    buttonY[0] -= 1;
                }
                buttonS.setLocation(buttonS.getX(), buttonY[0]);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                while (buttonY[0] < 210) {
                    buttonY[0] += 1;
                }
                buttonS.setLocation(buttonS.getX(), buttonY[0]);
            }
        });
        buttonM.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                while (buttonY[1] > 260) {
                    buttonY[1] -= 1;
                }
                buttonM.setLocation(buttonM.getX(), buttonY[1]);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                while (buttonY[1] < 265) {
                    buttonY[1] += 1;
                }
                buttonM.setLocation(buttonM.getX(), buttonY[1]);
            }
        });
        buttonM5.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                while (buttonY[2] > 205) {
                    buttonY[2] -= 1;
                }
                buttonM5.setLocation(buttonM5.getX(), buttonY[2]);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                while (buttonY[2] < 210) {
                    buttonY[2] += 2;
                }
                buttonM5.setLocation(buttonM5.getX(), buttonY[2]);
            }
        });
        button_start.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                while (buttonY[3] > 205) {
                    buttonY[3] -= 1;
                }
                button_start.setEnabled(true);
                button_start.setLocation(button_start.getX(), buttonY[3]);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                while (buttonY[3] < 210) {
                    buttonY[3] += 1;
                }
                button_start.setLocation(button_start.getX(), buttonY[3]);
            }
        });
        button_pause.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                while (buttonY[4] > 205) {
                    buttonY[4] -= 1;
                }
                button_pause.setLocation(button_pause.getX(), buttonY[4]);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                while (buttonY[4] < 210) {
                    buttonY[4] += 1;
                }
                button_pause.setLocation(button_pause.getX(), buttonY[4]);
            }
        });
        button_null.addActionListener(e -> {
            if (parseS[0] > 0 || parseM[0] > 0 || parseH[0] > 0 || parseN[0] > 0) { // Сбросить числа в ноль.
                parseN[0] = 0;
                parseS[0] = 0;
                parseM[0] = 0;
                parseH[0] = 0;
                textField4.setText("00");
                textField3.setText("00");
                textField2.setText("00");
                textField.setText("00");
                textField.setText(String.format("%02d", parseM[0]));
                textField2.setText(String.format("%02d", parseH[0]));
                textField3.setText(String.format("%02d", parseS[0]));
                textField4.setText(String.format("%02d", parseN[0]));
            }
        });
        frame.setVisible(true);
    }
    public void AudioUtils() {
        new Thread(() -> {
            try {
                for(int i = 0; i < 6; i++) {
                    FileInputStream fileInputStream = new FileInputStream("/home/pomidor/Загрузки/c4b1f2cfd3e881c.mp3");
                    audio = new Player(fileInputStream);
                    audio.play();
                }
                audio.close();
            } catch (IOException exception) {
                exception.getCause();
            } catch (JavaLayerException e) {
                throw new RuntimeException(e);
            }
        }).start();
    }
    public static void main (String[]args ) throws InterruptedException {
        new UpdateTimer();

    }
}