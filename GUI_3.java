import javax.swing.*; // Import Swing for the GUI.
import java.io.File; // Import File for the audio file.
import javax.sound.sampled.*; // Import tool for playing WAV audio.

public class GUI_2 { // Name the GUI_2.
public static void main(String[] args) { // Start the program.
JFrame aFrame = new JFrame ("MENU"); // Create a window titled MENU.
aFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Set the close button.
JPanel menu = new JPanel(); // Create a panel for the menu.
menu.setBackground(new java.awt.Color(224, 242, 255)); // Add the color to the menu background.
menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS)); // Arrange the items vertically.
JLabel title = new JLabel("Select your foood:"); // Create the menu title.

String[] foods = {"Rice $3.00", "Beef $5.00","Chicken $5.00","Noodles $3.00","Broccoli $4.00"}; // Store the food options.
double[] prices = {3,5,5,3,4}; // Store the food prices.
String[] pictures = {"rice.jpg", "beef.jpg", "chicken.jpg", "noodles.jpg", "broccoli.jpg"}; // Store the food image filenames.
JComboBox<String> food = new JComboBox<String>(foods);// Create the food dropdown.
JLabel picture = new JLabel(); // Create the food image label.
picture.setIcon(new ImageIcon(new ImageIcon(pictures[0]).getImage().getScaledInstance(160, 100, java.awt.Image.SCALE_SMOOTH))); // Resize the first image.
food.addActionListener(e -> { // Run when the food selection changes.
picture.setIcon(new ImageIcon(new ImageIcon(pictures[food.getSelectedIndex()]).getImage().getScaledInstance(160, 100, java.awt.Image.SCALE_SMOOTH))); // Resize the selected image.
}); // End the action listener.
food.addActionListener(e -> { // Update the picture when the selection changes.
picture.setIcon(new ImageIcon(pictures[food.getSelectedIndex()])); // Show the selected food image.
}); // End the action.

JLabel ingredients = new JLabel("Select ingredients (free):"); // Create the ingredients label.
JCheckBox mushroom = new JCheckBox("Mushroom"); // Create the mushroom checkbox.
JCheckBox chilli = new JCheckBox("chilli"); // Create the chilli checkbox.
JCheckBox onions = new JCheckBox("Onions"); // Create the onions checkbox.
JCheckBox garlic = new JCheckBox("Garlic"); // Create the garlic checkbox.

menu.add(title); // Add the title to the panel.
ImageIcon foodGif = new ImageIcon("food.gif"); // Load the GIF.
java.awt.Image smallGif = foodGif.getImage().getScaledInstance(120, 120, java.awt.Image.SCALE_DEFAULT); // Resize the GIF.
menu.add(new JLabel(new ImageIcon(smallGif))); // Add the GIF to the menu panel.
menu.add(food); // Add the food dropdown.
menu.add(picture); // Add the food image.

menu.add(ingredients); // Add the ingredients to the panel.
menu.add(mushroom); // Add the mushroom checkbox to the panel.
menu.add(new JLabel(new ImageIcon(new ImageIcon("mushroom.jpg").getImage().getScaledInstance(40, 40, java.awt.Image.SCALE_SMOOTH)))); // Resize and add the mushroom image.
menu.add(chilli); // Add the chilli checkbox to the panel.
menu.add(new JLabel(new ImageIcon(new ImageIcon("chilli.jpg").getImage().getScaledInstance(40, 40, java.awt.Image.SCALE_SMOOTH)))); // Resize and add the chilli image.
menu.add(onions); // Add the onions checkbox to the panel.
menu.add(new JLabel(new ImageIcon(new ImageIcon("onion.jpg").getImage().getScaledInstance(40, 40, java.awt.Image.SCALE_SMOOTH)))); // Resize and add the onion image.
menu.add(garlic); // Add the garlic checkbox to the panel.
menu.add(new JLabel(new ImageIcon(new ImageIcon("garlic.jpg").getImage().getScaledInstance(40, 40, java.awt.Image.SCALE_SMOOTH)))); // Resize and add the garlic image.

double total = 0; // Set the starting total to zero.
String order = ""; // Store all ordered items.
int again; // store whether the user wants another item.

do{
int choice = JOptionPane.showConfirmDialog(aFrame,menu, "Foof Menu",JOptionPane.OK_CANCEL_OPTION); // Show the menu and save the choice.
if (choice != JOptionPane.OK_OPTION){ // Check whether the user cancels.
break; // stop adding items.
} // End the cancel check.
total+= prices[food.getSelectedIndex()]; // Add the selected food price.
String selected =""; // Start the ingredient list for this item.
if (mushroom.isSelected()){ // Check whether mushroom is selected.
selected += "mushroom"; // Add mushroom to the list.
} // End the mushroom check.
if (chilli.isSelected()){ // Check whether chilli is selected.
selected += "Chiili"; // Add chilli to the list.
} // End the chilli check.
if (onions.isSelected()){ // Check whether onions is selected.
selected += "onions"; // Add onions to the list.
} // End the onions check.
if (garlic.isSelected()){ // Check whether garlic is selected.
selected += "garlic"; // Add garlic to the list.
} // End the garlic check.
if (selected.isEmpty()){ // Check whether no ingredients are selected.
selected += "None"; // Display None.
} // End the empty selection check.
order += food.getSelectedItem() + "\nIngredients: " + selected + "\n\n"; // Add this item and its ingredients to the order.
again = JOptionPane.showConfirmDialog(aFrame,"Add another food?", "Continue", JOptionPane.YES_NO_OPTION); // Ask whether to order another item.
}while(again == JOptionPane.YES_OPTION); // Repeat the menu when the user chooses yes.

try { // Try to play the sound.
File file = new File("thankyou.wav"); // Find the sound file.
AudioInputStream audio = AudioSystem.getAudioInputStream(file); // Read the sound.
Clip sound = AudioSystem.getClip(); // Create a sound player.
sound.open(audio); // Load the sound.
audio.close(); // Close the input file.
sound.start(); // Play the sound.
} catch (Exception e) { // Handle an error.
System.out.println("Cannot play sound."); // Show an error message.
} // End the audio code.
JOptionPane.showMessageDialog(aFrame, order + String.format("Total: $%.2f", total) + "\nThank you :)"); // Show the order.
aFrame.dispose(); // Close the window.
} // End the main method.
} // End the program.