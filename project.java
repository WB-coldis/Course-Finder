import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.Border;
public class project {

    public static void main(String[] args) {
        
        JFrame frame = new JFrame("Course Finder"); 
      frame.setSize(500, 600);
      frame.setLocationRelativeTo(null);

      CardLayout options = new CardLayout();
      JPanel course = new JPanel(options);

      JPanel titleScreen = new JPanel(new GridBagLayout());
      titleScreen.setBackground(new Color(255, 255, 153));

      JLabel label = new JLabel("COURSES AVAILABLE");
      label.setFont(new Font("Arial", Font.BOLD, 16));

      Border boxLine = BorderFactory.createLineBorder(Color.BLACK, 1);
      Border padding = BorderFactory.createEmptyBorder(10, 25, 10, 25);
      
      label.setBorder(BorderFactory.createCompoundBorder(boxLine, padding));

      label.setOpaque(true);
      label.setBackground(new Color(200, 220, 255));
      label.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

      titleScreen.add(label);

      JPanel coursePanel = new JPanel(new BorderLayout());
      coursePanel.setBackground(new Color(255, 255, 153));

      JLabel panels = new JLabel(
              "COURSES AVAILABLE",
              SwingConstants.CENTER);

        panels.setFont(new Font("Arial", Font.BOLD, 16));
        coursePanel.add(panels, BorderLayout.NORTH);

        JPanel screen = new JPanel(new GridLayout(4, 1, 10, 10));
        screen.setBackground(new Color(255, 255, 153));

        coursePanel.setBorder(
                BorderFactory.createEmptyBorder(20, 50, 20, 50));
   

      String[] courses = 
      {
              "Computer Engineering",
              "Information Technology",
              "Civil Engineering",
              "Mechanical Engineering"
      };

      String[] descriptions = 
      {
        "Computer Engineering focuses on the design and development of computer systems, "
          + "hardware, and software. Students learn programming, electronics, computer "
          + "architecture, and how different technologies work together. This course is "
          + "suitable for students interested in computers, technology, and problem-solving.",

        "Information Technology focuses on the use of computers and technology to manage, "
          + "store, and process information. Students learn programming, networking, "
          + "database management, web development, and computer systems. This course is "
          + "ideal for those who want to develop technical skills and work with modern "
          + "information systems.",

        "Civil Engineering focuses on the planning, design, and construction of buildings, "
          + "roads, bridges, and other structures. Students study mathematics, physics, "
          + "structural design, and construction materials. This course is suitable for "
          + "students who are interested in designing and building structures that are "
          + "useful to communities.",

        "Mechanical Engineering focuses on the design, development, and maintenance of "
          + "machines and mechanical systems. Students study mechanics, thermodynamics, "
          + "machine design, and manufacturing processes. This course is ideal for students "
          + "who are interested in how machines work and how technology can improve them."
      };

      String[] availability = 
      {
              "Available - 15 Slots",
              "Available - 20 Slots",
              "Full - 0 Slots",
              "Available - 10 Slots"
      };



      JTextArea detailsLabel = new JTextArea();

      detailsLabel.setEditable(false);
      detailsLabel.setLineWrap(true);
      detailsLabel.setWrapStyleWord(true);
      detailsLabel.setFont(new Font("Arial", Font.PLAIN, 15));
      detailsLabel.setBackground(Color.WHITE);
      detailsLabel.setMargin(new Insets(15, 15, 15, 15));


      for (int i = 0; i < courses.length; i++) {

          final int index = i;

          JButton button = new JButton(courses[i]);

         button.setFont(new Font ("Arial", Font.BOLD, 16));
         button.addActionListener(e -> {

            detailsLabel.setText("Course:" + courses[index]+ "\n\n" 
            + "Description: " + descriptions[index] + "\n\n" 
            + "Availabilty: " + availability[index]);

        options.show(course, "DETAILS");
          });
          screen.add(button);
      }

      coursePanel.add(screen, BorderLayout.CENTER);


      JPanel details = new JPanel(new BorderLayout());
      JPanel newContent = new JPanel(new BorderLayout());

      details.setBackground(new Color(255, 255, 153));
      newContent.setBackground(new Color(255, 255, 153));

      newContent.add(new JScrollPane(detailsLabel), BorderLayout.CENTER);

      JButton backButton = new JButton("BACK TO COURSES");

      newContent.add(backButton, BorderLayout.SOUTH);

      details.add(newContent, BorderLayout.CENTER);

      backButton.addActionListener(e -> {
        options.show(course, "COURSES");
      });


      course.add(titleScreen, "TITLE_SCREEN");
      course.add(coursePanel, "COURSES");
      course.add(details, "DETAILS");


    
      ImageIcon image = new ImageIcon("Course Finder.png");
      frame.setIconImage(image.getImage());

      if (Taskbar.isTaskbarSupported()) {
          Taskbar taskbar = Taskbar.getTaskbar();
          if (taskbar.isSupported(Taskbar.Feature.ICON_IMAGE)) {
              taskbar.setIconImage(image.getImage());
          }
      }


        label.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {
                options.show(course, "COURSES");
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                label.setBackground(
                        new Color(200, 220, 255));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                label.setBackground(new Color(200, 220, 255));
            }
        });

      
      frame.add(course);
      frame.setDefaultCloseOperation(3);
      frame.setVisible(true);

     
    }
    
}
