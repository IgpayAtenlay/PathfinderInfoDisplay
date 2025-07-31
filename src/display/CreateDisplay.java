package display;

import javax.swing.*;

public class CreateDisplay {
    public static void createDisplay() {
        JFrame frame = new JFrame("Pathfinder Calculations");

        // settings
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));

        CalculationPage.addPanel(frame);

        // visuals
        frame.pack();
        frame.setSize(1200, 700);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setVisible(true);
    }
}
