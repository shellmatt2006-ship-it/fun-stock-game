import javax.swing.*;

public class StockGame extends JFrame {
    //creating components
    JPanel panel = new JPanel();
    JLabel textField = new JLabel();
    JTextField textField2 = new JTextField();
    //for actual stock
    JLabel label = new JLabel();
    JTextField textField3= new JTextField();

    StockGame(){
      //creating the panel
      setSize(400,400);
      CreateComonents();
    }

    public void CreateComonents(){
        //initializing components
        panel = new JPanel();
        textField = new JLabel("how many shares will you buy?");
        textField2 = new JTextField("3");

        panel.add(textField);
        panel.add(textField2);
        add(panel);


    }

}
