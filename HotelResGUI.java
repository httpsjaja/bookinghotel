package ditabis;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import com.toedter.calendar.JDateChooser;
public class HotelResGUI extends JFrame {
private static final long serialVersionUID = 1L;
private JPanel contentPane;
private JTextField txtDitoImagesAnd;
private JTextField textField;
private JTextField textField_1;
private JTextField textField_2;
private JTextField txtKayoNaBahala;
private JTextField textField_3;
/**
* Launch the application.
*/
public static void main(String[] args) {
EventQueue.invokeLater(new Runnable() {
public void run() {
try {
HotelResGUI frame = new HotelResGUI();
frame.setVisible(true);
} catch (Exception e) {
e.printStackTrace();
}
}
});
}
/**
* Create the frame.
*/
private void switchPanel(JPanel pane, String panelName) {
CardLayout layout = (CardLayout) pane.getLayout();
layout.show(pane, panelName);}
public HotelResGUI() {
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
setExtendedState(JFrame.MAXIMIZED_BOTH);
setBounds(100, 100, 450, 300);
contentPane = new JPanel();
contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
contentPane.setPreferredSize(new Dimension(1920,1080));
setContentPane(contentPane);
contentPane.setLayout(new BorderLayout(0, 0));
JPanel panel = new JPanel();
contentPane.add(panel);
panel.setLayout(new CardLayout(0, 0));
JPanel landingpage = new JPanel();
panel.add(landingpage, "landingpage");
landingpage.setLayout(null);
JButton btnNewButton = new JButton("LOGIN");
btnNewButton.addActionListener(new ActionListener() {
public void actionPerformed(ActionEvent e) {
Login loginWindow = new Login();
loginWindow.show();
switchPanel(panel,"roomdetails");
}
});
btnNewButton.setBounds(1109, 44, 110, 21);
landingpage.add(btnNewButton);
JButton btnRegister = new JButton("REGISTER");
btnRegister.addActionListener(new ActionListener() {
public void actionPerformed(ActionEvent e) {
LoginForm registerWindow = new LoginForm();
registerWindow.setVisible(true);
}
});
btnRegister.setBounds(1277, 44, 110, 21);
landingpage.add(btnRegister);
JScrollPane scrollPane = new JScrollPane();
scrollPane.setBounds(120, 161, 1308, 350);
landingpage.add(scrollPane);
txtDitoImagesAnd = new JTextField();
txtDitoImagesAnd.setText("Dito images and texts, browsing without logging-in");
scrollPane.setViewportView(txtDitoImagesAnd);
txtDitoImagesAnd.setColumns(10);
textField = new JTextField();
textField.setBounds(124, 132, 253, 19);
landingpage.add(textField);
textField.setColumns(10);
JPanel roomdetails = new JPanel();
panel.add(roomdetails, "roomdetails");
roomdetails.setLayout(null);
JButton btnNewButton_1 = new JButton("ROOMS");
btnNewButton_1.setBounds(59, 20, 121, 21);
roomdetails.add(btnNewButton_1);
JButton btnNewButton_1_1 = new JButton("PROFILE");
btnNewButton_1_1.addActionListener(new ActionListener() {
public void actionPerformed(ActionEvent e) {
}
});
btnNewButton_1_1.setBounds(235, 20, 121, 21);
roomdetails.add(btnNewButton_1_1);
JButton btnNewButton_1_1_1 = new JButton("BOOK NOW");
btnNewButton_1_1_1.setBounds(412, 20, 121, 21);
roomdetails.add(btnNewButton_1_1_1);
JPanel menucontainer = new JPanel();
menucontainer.setBounds(0, 59, 1530, 788);
roomdetails.add(menucontainer);
menucontainer.setLayout(new CardLayout(0, 0));
JPanel roompanel = new JPanel();
menucontainer.add(roompanel, "roompanel");
roompanel.setLayout(null);
JLabel lblNewLabel = new JLabel("picture");
lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
lblNewLabel.setBounds(62, 59, 165, 151);
roompanel.add(lblNewLabel);
textField_1 = new JTextField();
textField_1.setBounds(251, 117, 96, 19);
roompanel.add(textField_1);
textField_1.setColumns(10);
textField_2 = new JTextField();
textField_2.setBounds(251, 146, 96, 19);
roompanel.add(textField_2);
textField_2.setColumns(10);
txtKayoNaBahala = new JTextField();
txtKayoNaBahala.setText("kayo na bahala kung pano displaying at filtering itsura, tas
gagawan ko nalang method kung ano maisip nyong design at flow");
txtKayoNaBahala.setBounds(132, 264, 582, 93);
roompanel.add(txtKayoNaBahala);
txtKayoNaBahala.setColumns(10);
JButton btnNewButton_2 = new JButton("FILTER");
JPopupMenu popupMenu = new JPopupMenu();
addPopup(btnNewButton_2, popupMenu);
popupMenu.setLocation(382, 133);
JMenu roomtypes = new JMenu("Room Type");
String[] roomtypeslist = { "Deluxe", "Casual", "Premium" };
JMenu pricerange = new JMenu("Price Range");
String[] pricerangelist = {
"₱1,000 - ₱2,000",
"₱2,001 - ₱3,000",
"₱3,001 - ₱5,000",
"₱5,001 and above"
};
JMenu noofguests = new JMenu("No. of Guests");
String[] guestCounts = { "1 Guest", "2 Guests", "3 Guests", "4+ Guests" };
for (String type : roomtypeslist) {
JMenuItem item = new JMenuItem(type);
roomtypes.add(item);
}
popupMenu.add(roomtypes);
for (String range : pricerangelist) {
JMenuItem item = new JMenuItem(range);
pricerange.add(item);
}
popupMenu.add(pricerange);
for (String guest : guestCounts) {
JMenuItem item = new JMenuItem(guest);
noofguests.add(item);
}
popupMenu.add(noofguests);
JPanel profile = new JPanel();
menucontainer.add(profile, "profile");
profile.setLayout(null);
JLabel lblNewLabel_1 = new JLabel("Personal Details:");
lblNewLabel_1.setBounds(46, 22, 161, 13);
profile.add(lblNewLabel_1);
JLabel lblNewLabel_2 = new JLabel("Email:");
lblNewLabel_2.setBounds(49, 71, 105, 13);
profile.add(lblNewLabel_2);
JPanel booknow = new JPanel();
menucontainer.add(booknow, "booknow");
booknow.setLayout(null);
JDateChooser dateChooser = new JDateChooser();
dateChooser.setBounds(47, 70, 161, 19);
booknow.add(dateChooser);
JDateChooser dateChooser_1 = new JDateChooser();
dateChooser_1.setBounds(271, 70, 161, 19);
booknow.add(dateChooser_1);
JLabel lblNewLabel_3 = new JLabel("Check-in");
lblNewLabel_3.setBounds(54, 47, 99, 13);
booknow.add(lblNewLabel_3);
JLabel lblNewLabel_3_1 = new JLabel("Check-out");
lblNewLabel_3_1.setBounds(279, 47, 99, 13);
booknow.add(lblNewLabel_3_1);
JComboBox comboBox = new JComboBox();
comboBox.setBounds(500, 70, 60, 19);
booknow.add(comboBox);
JLabel lblNewLabel_3_1_1 = new JLabel("No. of Guests");
lblNewLabel_3_1_1.setBounds(505, 47, 99, 13);
booknow.add(lblNewLabel_3_1_1);
JProgressBar progressBar = new JProgressBar();
progressBar.setBounds(10, 10, 952, 14);
booknow.add(progressBar);
JLabel lblNewLabel_4 = new JLabel("List or Table ng mga inadd to cart na rooms");
lblNewLabel_4.setBounds(10, 142, 217, 155);
booknow.add(lblNewLabel_4);
JLabel lblNewLabel_5 = new JLabel("Optional inclusions");
lblNewLabel_5.setBounds(10, 527, 217, 30);
booknow.add(lblNewLabel_5);
JButton btnNewButton_3 = new JButton("CHECKOUT");
btnNewButton_3.setBounds(10, 615, 131, 13);
booknow.add(btnNewButton_3);
btnNewButton_2.addActionListener(new ActionListener() {
public void actionPerformed(ActionEvent e) {
popupMenu.show(btnNewButton_2, 0, btnNewButton_2.getHeight());
}
});
btnNewButton_2.setBounds(340, 37, 85, 21);
roompanel.add(btnNewButton_2);
textField_3 = new JTextField();
textField_3.setBounds(10, 38, 320, 19);
roompanel.add(textField_3);
textField_3.setColumns(10);
JPanel confirmation = new JPanel();
menucontainer.add(confirmation, "name_123933135746400");
confirmation.setLayout(null);
JLabel lblNewLabel_6 = new JLabel("list or table ng booking details ");
lblNewLabel_6.setBounds(115, 117, 199, 13);
confirmation.add(lblNewLabel_6);
JButton btnNewButton_4 = new JButton("CONFIRM");
btnNewButton_4.setBounds(43, 552, 159, 43);
confirmation.add(btnNewButton_4);
}
private static void addPopup(Component component, final JPopupMenu popup) {
component.addMouseListener(new MouseAdapter() {
public void mousePressed(MouseEvent e) {
if (e.isPopupTrigger()) {
showMenu(e);
}
}
public void mouseReleased(MouseEvent e) {
if (e.isPopupTrigger()) {
showMenu(e);
}
}
private void showMenu(MouseEvent e) {
popup.show(e.getComponent(), e.getX(), e.getY());
}
});
}
}