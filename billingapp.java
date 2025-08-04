import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class BillingApp {

    static ArrayList<String> selectedItems = new ArrayList<>();
    static int totalCost = 0;

    public static void main(String[] args) {
        firstFrame();
    }

    // 🪟 Frame 1
    public static void firstFrame() {
        JFrame frame1 = new JFrame("Welcome");
        frame1.getContentPane().setBackground(Color.PINK);
        frame1.setSize(400, 200);
        frame1.setLayout(null); 

        JLabel label = new JLabel("Hello customer! Select items to generate bill");
        label.setBounds(40, 30, 320, 30);

        JButton proceedButton = new JButton("Proceed");
        proceedButton.setBackground(Color.GRAY);
        proceedButton.setBounds(140, 80, 120, 40); 

        proceedButton.addActionListener(e -> {
            frame1.dispose();
            secondFrame();
        });

        frame1.add(label);
        frame1.add(proceedButton);
        frame1.setVisible(true);
        frame1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    // 🪟 Frame 2
    public static void secondFrame() {
        JFrame frame2 = new JFrame("Select Items");
        frame2.getContentPane().setBackground(Color.PINK);
        frame2.setSize(400, 400);
        frame2.setLayout(new GridLayout(13, 1));

        JLabel label = new JLabel("Select items to proceed");

        JCheckBox[] itemBoxes = {
            new JCheckBox("Pencil - 5rs"),
            new JCheckBox("Pen (Blue/Black) - 10rs"),
            new JCheckBox("Eraser - 5rs"),
            new JCheckBox("Scale - 10rs"),
            new JCheckBox("Highlighter - 25rs"),
            new JCheckBox("Marker - 20rs"),
            new JCheckBox("Notebook - 60rs"),
            new JCheckBox("Sketchbook - 50rs"),
            new JCheckBox("Stapler - 80rs"),
            new JCheckBox("Bookmark - 30rs")
        };

        JButton billButton = new JButton("Generate Bill");
        billButton.setBackground(Color.LIGHT_GRAY);

        billButton.addActionListener(e -> {
            selectedItems.clear();
            totalCost = 0;
            for (JCheckBox box : itemBoxes) {
                if (box.isSelected()) {
                    selectedItems.add(box.getText());
                    totalCost += extractPrice(box.getText());
                }
            }
            frame2.dispose();
            thirdFrame();
        });

        frame2.add(label);
        for (JCheckBox box : itemBoxes) {
            frame2.add(box);
        }
        frame2.add(billButton);
        frame2.setVisible(true);
        frame2.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    // 🪟 Frame 3
    public static void thirdFrame() {
        JFrame frame3 = new JFrame("Bill Summary");
        frame3.setSize(400, 400);
        frame3.setLayout(new BoxLayout(frame3.getContentPane(), BoxLayout.Y_AXIS));
        frame3.getContentPane().setBackground(Color.PINK);

        JLabel label = new JLabel("Selected Items:");
        frame3.add(label);

        for (String item : selectedItems) {
            frame3.add(new JLabel(item));
        }

        JLabel totalLabel = new JLabel("Total Cost: Rs " + totalCost);
        frame3.add(Box.createVerticalStrut(50));
        frame3.add(totalLabel);

        JButton exitButton = new JButton("Exit");
        exitButton.setBackground(Color.LIGHT_GRAY);
        exitButton.addActionListener(e -> {
            frame3.dispose();
            fourthFrame();
        });

        frame3.add(Box.createVerticalStrut(10));
        frame3.add(exitButton);

        frame3.setVisible(true);
        frame3.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    // 🪟 Frame 4
    public static void fourthFrame() {
        JFrame frame4 = new JFrame("Thank You");
        frame4.setSize(300, 100);
        frame4.setLayout(new FlowLayout());
        frame4.getContentPane().setBackground(Color.PINK);

        JLabel thankYouLabel = new JLabel("Thank you for visiting!");

        frame4.add(thankYouLabel);
        frame4.setVisible(true);
        frame4.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    
    public static int extractPrice(String itemText) {
        String[] parts = itemText.split("-");
        String pricePart = parts[1].replaceAll("[^0-9]", ""); 
        return Integer.parseInt(pricePart.trim());
    }
}