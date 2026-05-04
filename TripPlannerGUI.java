import java.awt.*;
import java.time.LocalDate;
import javax.swing.*;

public class TripPlannerGUI {

    private TripManager manager;//stores all trips
    private JPanel tripPanel;//the panel that shows trip cards

    public TripPlannerGUI(TripManager manager) {

        this.manager = manager;//connect manager

        JFrame frame = new JFrame("Trip Planner");//creates main window
        frame.setSize(900, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        Color bg = new Color(255, 254, 235);//colors used in the UI
        Color ocean = new Color(28, 199, 237);
        Color sunset = new Color(255, 140, 100);
        Color sand = new Color(255, 250, 240);

        frame.getContentPane().setBackground(bg);//sets the background color

        //header starts here
        JPanel header = new JPanel() {

            @Override
            protected void paintComponent(Graphics g) {//custom painting for header
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;

                g2.setColor(ocean);//the headers color 
                g2.fillRect(0, 0, getWidth(), getHeight());

                g2.setColor(new Color(0, 120, 110));//bottom line
                g2.fillRect(0, getHeight() - 4, getWidth(), 4);
            }
        };

        header.setPreferredSize(new Dimension(900, 80));//size of the header
        header.setLayout(new BorderLayout());

        JLabel title = new JLabel("Plan Your Trip!");//titles text
        title.setFont(new Font("Brush Script MT", Font.BOLD, 36));
        title.setForeground(Color.WHITE);//text color
        title.setHorizontalAlignment(SwingConstants.CENTER);

        header.add(title, BorderLayout.CENTER);//adds title on headerin the center
        frame.add(header, BorderLayout.NORTH);//adds title on header on top

        //image "ad" on the left starts here
        ImageIcon icon = new ImageIcon("aruba.jpg");//loads image
        Image img = icon.getImage().getScaledInstance(200, 500, Image.SCALE_SMOOTH);
        JLabel leftImage = new JLabel(new ImageIcon(img));//inage label

        JPanel leftPanel = new JPanel();//conatiner for image
        leftPanel.setBackground(bg);
        leftPanel.add(leftImage);

        frame.add(leftPanel, BorderLayout.WEST);//places on left

        JPanel form = new JPanel(new GridBagLayout());//form layout
        form.setBackground(bg);

        GridBagConstraints gbc = new GridBagConstraints();//layout rules
        gbc.insets = new Insets(10, 10, 10, 10);//spacing
        gbc.anchor = GridBagConstraints.CENTER;

        JTextField destination = new JTextField(10);//all the input fields
        JTextField budget = new JTextField(8);
        JTextField startDate = new JTextField(10);
        JTextField stay = new JTextField(5);
        JTextField flightTime = new JTextField(6);
        JComboBox<String> ampm = new JComboBox<>(new String[]{"AM", "PM"});//AM/PM selector

        int y = 0;//row tracker

        addRow(form, gbc, y++, "Destination", destination);//adds the input rows
        addRow(form, gbc, y++, "Budget", budget);
        addRow(form, gbc, y++, "Start Date (YYYY-MM-DD)", startDate);
        addRow(form, gbc, y++, "Stay (days)", stay);

        gbc.gridx = 0;//flight time row
        gbc.gridy = y;
        form.add(label("Flight Time"), gbc);

        JPanel flightPanel = new JPanel(new FlowLayout());//flight input container
        flightPanel.setBackground(bg);
        flightPanel.add(flightTime);
        flightPanel.add(ampm);

        gbc.gridx = 1;
        form.add(flightPanel, gbc);

        y++;//next row

        JButton saveBtn = new JButton(" Save Trip");//save button
        styleButton(saveBtn, ocean);//save button
        gbc.gridx = 0;
        gbc.gridy = y;
        gbc.gridwidth = 2;
        form.add(saveBtn, gbc);

        frame.add(form, BorderLayout.CENTER);//centers the form

        //trip pannel starts here
        tripPanel = new JPanel();//hold each trip card
        tripPanel.setLayout(new BoxLayout(tripPanel, BoxLayout.Y_AXIS));
        tripPanel.setBackground(new Color(255, 254, 235));//pannel color

        JScrollPane scroll = new JScrollPane(tripPanel);//makes pannel scrollable(not used)
        scroll.setPreferredSize(new Dimension(300, 0));
        scroll.setBorder(BorderFactory.createTitledBorder(" Your Trips"));

        frame.add(scroll, BorderLayout.EAST); // right side

        //save action starts here
        saveBtn.addActionListener(e -> {

            try {
                String dest = destination.getText();//get destination
                double bud = Double.parseDouble(budget.getText());//budget number
                int days = Integer.parseInt(stay.getText());//trip length

                LocalDate start = LocalDate.parse(startDate.getText());//start date
                LocalDate end = start.plusDays(days);//calculate end date

                Trip t = new Trip(//create trip object
                        dest,
                        start.toString(),
                        end.toString(),
                        bud,
                        flightTime.getText() + " " + ampm.getSelectedItem()
                );
                manager.addTrip(t);//save trip
                refreshTrips();//update UI

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, " Fix your inputs!");//error message for invalid input
            }
        });

        refreshTrips();//load existing trips
        frame.setVisible(true);//load existing trips
    }

    //trip cards start here
    private void refreshTrips() {

        tripPanel.removeAll();//clear old cards

        for (Trip t : manager.getTrips()) {

            JPanel card = new JPanel();//trip card
            card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
            card.setBackground(Color.WHITE);
            card.setBorder(BorderFactory.createLineBorder(new Color(255, 254, 235), 2));//boarder color
            
            JLabel title = new JLabel(t.getDestination());//destination
             title.setFont(new Font("SansSerif", Font.BOLD, 16));
             JLabel dates = new JLabel(t.getStartDate() + " → " + t.getEndDate());//dates
             JLabel flight = new JLabel(t.getFlightTime());//flight time
             JLabel budget = new JLabel("$" + t.getBudget());//budget
            
            JButton delete = new JButton("Delete");//delete button
            styleButton(delete, new Color(255, 140, 100));

            delete.addActionListener(e -> {
                manager.removeTrip(t);//remove trip
                refreshTrips();//refresh UI
            });

            card.add(title);//add everything to card
            card.add(dates);
            card.add(flight);
            card.add(budget);
            card.add(delete);

            tripPanel.add(card);//add card to panel
            tripPanel.add(Box.createVerticalStrut(10));//spacing
        }

        tripPanel.revalidate();//refresh layout
        tripPanel.repaint();//redraw UI
    }

    private void addRow(JPanel panel, GridBagConstraints gbc, int y, String text, JTextField field) {

        gbc.gridx = 0;
        gbc.gridy = y;
        panel.add(label( text), gbc);//label

        gbc.gridx = 1;
        panel.add(field, gbc);//input field
    }

    private JLabel label(String text) {

        JLabel l = new JLabel(text);//create label
        l.setFont(new Font("SansSerif", Font.BOLD, 14));
        l.setForeground(new Color(0, 120, 110));//text color
        return l;
    }
    private void styleButton(JButton b, Color c) {

        b.setFont(new Font("SansSerif", Font.BOLD, 13));
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBackground(c);//button color
    }}