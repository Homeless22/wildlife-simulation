package main.java.ui;

import main.java.SimulatorEngine;

import javax.swing.*;
import java.awt.*;

public class SimulatorUI {
    private final SimulatorEngine simulatorEngine;

    private static JTextField textField = new JTextField();
    private static JTextArea textArea;// = new JTextArea();
    private String prompter=" \n % ";

    public SimulatorUI(SimulatorEngine simulatorEngine) {
        this.simulatorEngine = simulatorEngine;
    }

    public void init() {
        JFrame frame = new JFrame("Test player");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel context = new JPanel();
        context.setLayout(new BoxLayout(context, BoxLayout.Y_AXIS));
        frame.getContentPane().add(context);
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER));
        context.add(textField);
        context.add(buttons);

        JButton start = new JButton("Start");
        start.addActionListener(e -> simulatorEngine.startSimulation());
        JButton pause = new JButton("Pause");
        pause.addActionListener(e -> simulatorEngine.pauseSimulation());
        JButton resume = new JButton("Resume");
        resume.addActionListener(e -> simulatorEngine.resumeSimulation());
        JButton stop = new JButton("Stop");
        stop.addActionListener(e -> simulatorEngine.stopSimulation());
        JButton status = new JButton("Status");
        status.addActionListener(e -> simulatorEngine.showStatus());

        //JMenuBar mbConsole = new JMenuBar();//create menubar-bottom for cli
        textArea = new JTextArea(prompter,10,20);//create jtextarea with a1 a2 a3
        textArea.setEditable(false);
        textArea.scrollRectToVisible(new Rectangle(0, 0, 500, 100));
        //textArea.addKeyListener(new CmrPrompter());//connect keyevent
        //mbConsole.add(t2);//connect jtextarea-cli to bottom menubar
        context.add(textArea);

        frame.setVisible(true);
        frame.setSize(500, 100);
        buttons.add(start);
        buttons.add(pause);
        buttons.add(resume);
        buttons.add(stop);
        buttons.add(status);
    }
}
