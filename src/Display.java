import javax.swing.*;

public class Display {
    JFrame display = new JFrame("Display");

    public Display (int a, int b){
        display.setSize(a, b);
        display.setLocationRelativeTo(null);
        display.setResizable(false);
        display.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }
    public void visible(){
        display.setVisible(true);
    }


}
