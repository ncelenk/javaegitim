import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ProjectFormPanel extends JPanel {

    JTextField nameField = new JTextField(20);
    JTextField leaderField = new JTextField(20);
    JTextField startDateField = new JTextField(20);

    JComboBox<String> sizeCombo = new JComboBox<>(new String[]{"2-4", "5-7", "7+"});
    JComboBox<String> typeCombo = new JComboBox<>(new String[]{"web", "mobile", "desktop"});


    public ProjectFormPanel(){
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6,2,5,5));
        JButton clearButton = new JButton("Clear");
        JButton saveButton = new JButton("Save");


        add(new JLabel("Project Name:"));
        add(nameField);

        add(new JLabel("Team Leader:"));
        add(leaderField);

        add(new JLabel("Start Date(DD/MM/YYYY):"));
        add(startDateField);

        add(new JLabel("Team Size:"));
        add(sizeCombo);

        add(new JLabel("Project Type:"));
        add(typeCombo);

        add(saveButton);
        add(clearButton);

        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String name = nameField.getText();
                String leader = leaderField.getText();
                String startDate = startDateField.getText();

                if(name.isEmpty() || leader.isEmpty() || startDate.isEmpty()
                || sizeCombo.getSelectedIndex()==0  ||
                typeCombo.getSelectedIndex()==0){
                    JOptionPane.showMessageDialog(ProjectFormPanel.this,"All fields must be filled",
                    "Error",JOptionPane.ERROR_MESSAGE);

                }
                LocalDateTime now = LocalDateTime.now();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd//MM/yyyy HH:mm:ss");
                String recordTime = now.format(formatter);

                String entry=
"===Project Entry===\n"+
"Project Name:" + name + "\n" +
"Team Leader:"  + leader + "\n" +
"Team Size:" + sizeCombo.getSelectedItem() + "\n" +
"Project Type:" + typeCombo.getSelectedItem() + "\n" +
"Start Date:" + startDate + "\n" +
"Record Time:" + recordTime + "\n" +
"=======================\n\n";

                try(FileWriter fw = new FileWriter("projects.txt",true)){
                    fw.write(entry);

                    JOptionPane.showMessageDialog(ProjectFormPanel.this,"Project saved succesfully",
                    "Success",JOptionPane.INFORMATION_MESSAGE);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(ProjectFormPanel.this,"File error:"
                    + ex.getMessage() , "Error" , JOptionPane.ERROR_MESSAGE);
                }


            }
        });
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                nameField.setText("");
                leaderField.setText("");
                startDateField.setText("");
                sizeCombo.setSelectedIndex(0);
                typeCombo.setSelectedIndex(0);
            }
        } );
    }
}
