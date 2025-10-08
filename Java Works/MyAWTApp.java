import java.awt.*;
import java.awt.event.*;

public class MyAWTApp {
    public static void main(String[] args) {
        Frame f = new Frame("AWT Example");
        Button b = new Button("Click Me");

        b.setBounds(50, 100, 80, 30); // x, y, width, height
        f.add(b);

        f.setSize(300, 200);
        f.setLayout(null);
        f.setVisible(true);

        b.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.out.println("Button Clicked!");
            }
        });
    }
}
