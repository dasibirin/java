package Gui;

import javax.swing.*;

public class NewEmployee extends JFrame{

    private JButton id;
    private JComboBox subject;
    private JSpinner salary;
    private JButton name;
    private  JPanel temp;

    public NewEmployee() {

        this.setVisible(true);
        this.setSize(500, 600);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setContentPane(temp);
        salary.setModel(new SpinnerNumberModel(3000,3000,10000,500));
        subject.setModel(new DefaultComboBoxModel(Subs.values()));

    }


}
