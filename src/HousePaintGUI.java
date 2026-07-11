package src;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class HousePaintGUI extends JFrame {

    private final JTextField roomNameField;
    private final JTextField heightField;
    private final JTextField widthField;
    private final JTextField lengthField;

    private final JButton addRoomButton;
    private final JButton calculateTotalButton;
    private final JButton clearAllButton;
    private final JButton removeSelectedButton;

    private final JList<String> roomList;
    private final DefaultListModel<String> roomListModel;

    private final JLabel resultLabel;

    private final ArrayList<Room> rooms;

    public HousePaintGUI() {
        rooms = new ArrayList<>();

        setTitle("House Paint Calculator");
        setIconImage(new ImageIcon("assets/brushIconNormal.png").getImage());
        setSize(750, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));

        // LEFT PANEL - all rooms are here
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BorderLayout(10, 10));
        leftPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 10));
        leftPanel.setPreferredSize(new Dimension(320, 600));

        JLabel roomListLabel = new JLabel("Added Rooms:");

        roomListModel = new DefaultListModel<>();
        roomList = new JList<>(roomListModel);
        roomList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        removeSelectedButton = new JButton("Remove Selected Room");

        leftPanel.add(roomListLabel, BorderLayout.NORTH);
        leftPanel.add(new JScrollPane(roomList), BorderLayout.CENTER);
        leftPanel.add(removeSelectedButton, BorderLayout.SOUTH);

        // RIGHT PANEL - add rooms here
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(12, 1, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 20));

        JLabel roomNameLabel = new JLabel("Enter room name:");
        roomNameField = new JTextField();

        JLabel widthLabel = new JLabel("Enter room width (in cm):");
        widthField = new JTextField();

        JLabel lengthLabel = new JLabel("Enter room length (in cm):");
        lengthField = new JTextField();

        JLabel heightLabel = new JLabel("Enter room height (in cm):");
        heightField = new JTextField();

        addRoomButton = new JButton("Add Room");
        clearAllButton = new JButton("Clear All");
        calculateTotalButton = new JButton("Calculate Total Area");
        
        resultLabel = new JLabel("Total area is:");

        formPanel.add(roomNameLabel);
        formPanel.add(roomNameField);

        formPanel.add(widthLabel);
        formPanel.add(widthField);

        formPanel.add(lengthLabel);
        formPanel.add(lengthField);

        formPanel.add(heightLabel);
        formPanel.add(heightField);

        formPanel.add(addRoomButton);
        formPanel.add(calculateTotalButton);
        formPanel.add(clearAllButton);
        formPanel.add(resultLabel);

        add(leftPanel, BorderLayout.WEST);
        add(formPanel, BorderLayout.CENTER);

        addRoomButton.addActionListener(e -> addRoom());
        calculateTotalButton.addActionListener(e -> calculateTotalArea());
        clearAllButton.addActionListener(e -> clearAll());
        removeSelectedButton.addActionListener(e -> removeSelectedRoom());
    }

    private void addRoom() {
        try {
            String roomName = roomNameField.getText().trim();

            if (roomName.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please enter a room name.",
                        "Input Error",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            double width = Double.parseDouble(widthField.getText());
            double length = Double.parseDouble(lengthField.getText());
            double height = Double.parseDouble(heightField.getText());

            Room room = new Room(width, length, height, roomName);
            rooms.add(room);

            String roomText = room.getRoomName()
                    + " - Width: " + room.getWidth() + " cm"
                    + ", Length: " + room.getLength() + " cm"
                    + ", Height: " + room.getHeight() + " cm";

            roomListModel.addElement(roomText);

            roomNameField.setText("");
            widthField.setText("");
            lengthField.setText("");
            heightField.setText("");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid numbers for width, lenght and height.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void removeSelectedRoom() {
        int selectedIndex = roomList.getSelectedIndex();

        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a room to remove.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        rooms.remove(selectedIndex);
        roomListModel.remove(selectedIndex);

        resultLabel.setText("Total area is:");
    }

    private void calculateTotalArea() {
        if (rooms.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please add at least one room first.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        House house = new House();

        double totalArea = 0;

        for (Room room : rooms) {
            double area = house.calculatePaintArea(room);
            totalArea += area;
        }

        resultLabel.setText("Total area to paint: " + totalArea + " cm²");
    }

    private void clearAll() {
        rooms.clear();
        roomListModel.clear();

        roomNameField.setText("");
        widthField.setText("");
        lengthField.setText("");
        heightField.setText("");

        resultLabel.setText("Total area is:");
    }

}