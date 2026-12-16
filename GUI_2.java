import javax.swing.*; // Import Swing for the GUI
public class GUI_2 { // Name the class
public static void main(String[] args) { // Start the program
JFrame aFrame = new JFrame("MENU"); // Create a window titled MENU
aFrame.setSize(250,100); // Set the window width and height
aFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Set the close button
JPanel menu = new JPanel(); // Create a panel for the menu
menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS)); // Arrange the items vertically
JLabel title = new JLabel("Select your food:"); // Create the menu title
JCheckBox rice = new JCheckBox("Rice $3.00"); // Create a checkbox for rice
JCheckBox beef = new JCheckBox("Beef $5.00"); // Create a checkbox for beef
JCheckBox chicken = new JCheckBox("Chicken $5.00"); // Create a checkbox for chicken
JCheckBox noodles = new JCheckBox("Noodles $3.00"); // Create a checkbox for noodles
JCheckBox broccoli = new JCheckBox("Broccoli $4.00"); // Create a checkbox for broccoli
menu.add(title); // Add the title to the panel
menu.add(rice); // Add the rice checkbox to the panel
menu.add(beef); // Add the beef checkbox to the panel
menu.add(chicken); // Add the chicken checkbox to the panel
menu.add(noodles); // Add the noodles checkbox to the panel
menu.add(broccoli); // Add the broccoli checkbox to the panel
int choice = JOptionPane.showConfirmDialog(aFrame, menu, "Food Menu", JOptionPane.OK_CANCEL_OPTION); // Show the menu and save the choice
if (choice == JOptionPane.OK_OPTION) { // Calculate the total if the user presses OK
double total = 0; // Set the starting total to zero
if (rice.isSelected()) { // Check if the rice is selected or not
total += 3; // Add the price of rice to the total
} // End the rice option
if (beef.isSelected()) { // Check if the beef is selected or not
total += 5; // Add the price of beef to the total
} // End the beef option
if (chicken.isSelected()) { // Check if the chicken is selected or not
total += 5; // Add the price of chicken to the total
} // End the chicken option
if (noodles.isSelected()) { // Check if the noodles is selected or not
total += 3; // Add the price of noodles to the total
} // End the noodles option
if (broccoli.isSelected()) { // Check if the broccoli is selected or not
total += 4; // Add the price of broccoli to the total
} // End the broccoli option
JOptionPane.showMessageDialog(aFrame, "Total: $" + total); // Show the total price
} // End the OK button
aFrame.dispose(); // Close the window
} // End the main method
} // End the program