import java.awt.*;
import java.awt.event.*;
import java.awt.Desktop;
import java.net.URI;
import javax.swing.*;
import javax.swing.border.*;

public class TopFiveDestinationList {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
            	TopDestinationListFrame topDestinationListFrame = new TopDestinationListFrame();
                topDestinationListFrame.setTitle("Top 5 Destination List");
                topDestinationListFrame.setVisible(true);
            }
        });
    }
}


class TopDestinationListFrame extends JFrame {
    private DefaultListModel listModel;

    public TopDestinationListFrame() {
        super("Top Five Destination List");

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(900, 750);

        listModel = new DefaultListModel();


        //Make updates to your top 5 list below. Import the new image files to resources directory.
     // Updated destination list for the SNHU Travel project
        addDestinationNameAndPicture(
            "<html><b>1. Banff National Park, Canada</b><br>"
            + "Discover turquoise lakes, towering mountains, and world-class hiking in the Canadian Rockies.<br>"
            + "<font color='blue'><u>Click this destination to view travel packages.</u></font></html>",
            new ImageIcon(getClass().getResource("/resources/Banff.jpg"))
        );

        addDestinationNameAndPicture(
            "<html><b>2. Kyoto, Japan</b><br>"
            + "Experience historic temples, beautiful gardens, and traditional Japanese culture.<br>"
            + "<font color='blue'><u>Click this destination to view travel packages.</u></font></html>",
            new ImageIcon(getClass().getResource("/resources/Kyoto.jpg"))
        );

        addDestinationNameAndPicture(
            "<html><b>3. Santorini, Greece</b><br>"
            + "Relax on stunning island cliffs while enjoying breathtaking sunsets over the Aegean Sea.<br>"
            + "<font color='blue'><u>Click this destination to view travel packages.</u></font></html>",
            new ImageIcon(getClass().getResource("/resources/Santorini.jpg"))
        );

        addDestinationNameAndPicture(
            "<html><b>4. Queenstown, New Zealand</b><br>"
            + "Explore the adventure capital of the world with skiing, hiking, and bungee jumping.<br>"
            + "<font color='blue'><u>Click this destination to view travel packages.</u></font></html>",
            new ImageIcon(getClass().getResource("/resources/Queenstown.jpg"))
        );

        addDestinationNameAndPicture(
            "<html><b>5. Reykjavik, Iceland</b><br>"
            + "See waterfalls, volcanoes, glaciers, and the Northern Lights in one unforgettable trip.<br>"
            + "<font color='blue'><u>Click this destination to view travel packages.</u></font></html>",
            new ImageIcon(getClass().getResource("/resources/Reykjavik.jpg"))
        );
        
        /*
         * Image Credits
         * Photos sourced from Unsplash.
         *
         * Photographers:
         * Fernando Trabuli
         * David Maunsell
         * Tania Mousinho
         * Jacky Huang
         * Su-San Lee
         */
        
        JList list = new JList(listModel);
        
        //Change the background color to something offwhite
        list.setBackground(new Color(245, 245, 230));
        JScrollPane scrollPane = new JScrollPane(list);

        TextAndIconListCellRenderer renderer = new TextAndIconListCellRenderer(2);

        list.setCellRenderer(renderer);
     // Open the destination's travel page when the user clicks a destination.
        
        list.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                int index = list.locationToIndex(e.getPoint());

                try {

                    switch (index) {

                    case 0:
                        Desktop.getDesktop().browse(new URI("https://www.banfflakelouise.com"));
                        break;

                    case 1:
                        Desktop.getDesktop().browse(new URI("https://kyoto.travel/en"));
                        break;

                    case 2:
                        Desktop.getDesktop().browse(new URI("https://www.visitgreece.gr/islands/cyclades/santorini/"));
                        break;

                    case 3:
                        Desktop.getDesktop().browse(new URI("https://www.queenstownnz.co.nz"));
                        break;

                    case 4:
                        Desktop.getDesktop().browse(new URI("https://visitreykjavik.is"));
                        break;

                    }

                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
     // Added name label for assignment requirements
        JLabel authorLabel = new JLabel("Created by Nathan O'Dell", SwingConstants.CENTER);
        authorLabel.setFont(new Font("Arial", Font.BOLD, 14));
        authorLabel.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));

        getContentPane().add(authorLabel, BorderLayout.SOUTH);
        getContentPane().add(scrollPane, BorderLayout.CENTER);
    }

    private void addDestinationNameAndPicture(String text, Icon icon) {
        TextAndIcon tai = new TextAndIcon(text, icon);
        listModel.addElement(tai);
    }
}


class TextAndIcon {
    private String text;
    private Icon icon;

    public TextAndIcon(String text, Icon icon) {
        this.text = text;
        this.icon = icon;
    }

    public String getText() {
        return text;
    }

    public Icon getIcon() {
        return icon;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setIcon(Icon icon) {
        this.icon = icon;
    }
}


class TextAndIconListCellRenderer extends JLabel implements ListCellRenderer {
    private static final Border NO_FOCUS_BORDER = new EmptyBorder(1, 1, 1, 1);

    private Border insideBorder;

    public TextAndIconListCellRenderer() {
        this(0, 0, 0, 0);
    }

    public TextAndIconListCellRenderer(int padding) {
        this(padding, padding, padding, padding);
    }

    public TextAndIconListCellRenderer(int topPadding, int rightPadding, int bottomPadding, int leftPadding) {
        insideBorder = BorderFactory.createEmptyBorder(topPadding, leftPadding, bottomPadding, rightPadding);
        setOpaque(true);
    }

    public Component getListCellRendererComponent(JList list, Object value,
    int index, boolean isSelected, boolean hasFocus) {
        // The object from the combo box model MUST be a TextAndIcon.
        TextAndIcon tai = (TextAndIcon) value;

        // Sets text and icon on 'this' JLabel.
        setText(tai.getText());
        setIcon(tai.getIcon());

        if (isSelected) {
            setBackground(list.getSelectionBackground());
            setForeground(list.getSelectionForeground());
        } else {
            setBackground(list.getBackground());
            setForeground(list.getForeground());
        }

        Border outsideBorder;

        if (hasFocus) {
            outsideBorder = UIManager.getBorder("List.focusCellHighlightBorder");
        } else {
            outsideBorder = NO_FOCUS_BORDER;
        }

        setBorder(BorderFactory.createCompoundBorder(outsideBorder, insideBorder));
        setComponentOrientation(list.getComponentOrientation());
        setEnabled(list.isEnabled());
        setFont(list.getFont());

        return this;
    }

    // The following methods are overridden to be empty for performance
    // reasons. If you want to understand better why, please read:
    //
    // http://java.sun.com/javase/6/docs/api/javax/swing/DefaultListCellRenderer.html#override

    public void validate() {}
    public void invalidate() {}
    public void repaint() {}
    public void revalidate() {}
    public void repaint(long tm, int x, int y, int width, int height) {}
    public void repaint(Rectangle r) {}
}