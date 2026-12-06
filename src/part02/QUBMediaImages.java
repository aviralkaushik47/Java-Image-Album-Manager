package part02;



import java.awt.Color;
import java.awt.Font;
import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.ImageIcon;

public class QUBMediaImages {

	// constant variables
	static final int MAX = 10;
	static final String PROMPT = "~~~~>";
	static final String SPACES = " ";
	static final String options[] = { "Add Image", "Search", "Display All", "Exit" };
	static final int QUIT = options.length;
	static int count = 10;
	static ImageManager imageManager = new ImageManager();
	static PortfolioConsole view = new PortfolioConsole(true);

	public static void main(String[] args) {

		// modifying the console appearance
		view.setSize(1400, 700);
		view.setVisible(true);
		view.setBgColour(Color.WHITE);
		view.setFont(new Font("SansSerif", Font.PLAIN, 16));
		view.setColour(Color.black);

		int choice; // user choice for the main menu navigation
		do {
			view.clear();
			choice = getMenuChoice("Image Album - Menu", options);
			switch (choice) {
			case 1:
				addImage();// adds an image
				break;
			case 2:
				search();// searches for images using title or id
				break;
			case 3:
				displayAllImages();// will display all images
				break;
			case 4:
				view.println("Exiting...");
				break;
			default:
				view.println("Invalid choice. Please try again.");
			}
		} while (choice != QUIT);
        view.close();
		// Close scanner after use

	}

	// method to take input from user for the main menu
	private static int getMenuChoice(String title, String[] options) {
		Menu menu = new Menu(title, options, view);// initialising a new menu
		return menu.getUserChoice();
	}

	private static void addImage() {// method to add an image that is called in the menu aBOVE
		if (imageManager.getAllImages().getSize() < MAX) {
			view.println("\nAdding a new Image");
			ImageRecord Image = new ImageRecord(count++, null, null, null, null, null);// creates a default instance for
																						// an imagerecord.

			view.print(PROMPT + "Enter Title: ");
			String title = view.readLn();
			Image.setTitle(title);// sets the input as the title of the image

			view.print(PROMPT + "Enter Description: ");
			String description = view.readLn();
			Image.setDescription(description);// sets the input as the description of the image

			view.println("Image Types:");
			ImageType[] genre = ImageType.values();
			for (int i = 0; i < genre.length; i++) {
				view.println((i + 1) + ". " + genre[i]);
			}
			view.print(PROMPT + "Choose Image Type (1-" + genre.length + "): ");
			int typeChoice = Integer.parseInt(view.readLn());// converts int to string as console cannot read integers
			ImageType type = genre[typeChoice - 1];
			Image.setType(type);// sets the input as the genre of the image

			view.print(PROMPT + "Enter Date (YYYY-MM-DD): ");
			String dateStr = view.readLn();
			LocalDate date = LocalDate.parse(dateStr);// converts int to string as console cannot read integers
			Image.setDate(date);// sets the input as the new date

			view.print(PROMPT + "Enter Thumbnail: ");
			String thumbnail = view.readLn();
			Image.setThumbnail(thumbnail);// sets the input as the thumnail of the image

			imageManager.addImage(Image);
			view.println("Image added successfully.");// prints this if the adding process is complete
		} else {
			view.println("No room to add any more images!");
		}
	}

	private static void search() {// method to search through the array object created for imageRecord.
		int searchChoice;
		do {
			searchChoice = getMenuChoice("Search Menu", new String[] { "By ID", "By Title", "Back to Main Menu" });
			switch (searchChoice) {
			case 1:
				searchById();// will search by id of the image
				break;
			case 2:
				searchByTitle();// will search using the title
				break;
			case 3:
				view.println("Returning to Main Menu.");// return to main page
				break;
			default:
				view.println("Invalid choice. Please try again.");
			}
		} while (searchChoice != 3);
	}

	private static void searchById() {
		view.println("\nSearching by ID>>>");
		view.print(PROMPT + "Enter ID to search: ");
		int id = Integer.parseInt(view.readLn());// converts int to string and passes on the integer
		ImageRecord result = imageManager.searchbyId(id);// calls search method for image-manager instance
		if (result != null) {// check if null
			view.println("Image found:");
			view.println(result);// if not null prints the image
		} else {
			view.println("No image found with ID: " + id);
		}
	}

	private static void searchByTitle() {// method to search by title
		view.println("\nSearch by Title>>> ");
		view.print(PROMPT + "Enter Title to search: ");// asking for user input
		String title = view.readLn();
		ImageAlbum result = imageManager.searchbyTitle(title);
		if (result != null && result.getSize() > 0) {// check if title is valid
			view.println("Images found:");
			for (int i = 0; i < result.getSize(); i++) {// go through the images that were found and then print
				view.println(result.getImage(i));
			}
		} else {
			view.println("No images with title, " + title + "were found");
		}
	}

	private static void displayAllImages() {// method that outputs an album that we can browse
		view.println("\nDisplaying All Images...");
		ImageAlbum allImages = imageManager.getAllImages();
		ArrayList<ImageRecord> testerImages = ImageTester.images();
		if ((allImages != null && allImages.getSize() > 0) || (testerImages != null && !testerImages.isEmpty())) {// check
																													// if
																													// null
																													// values
			System.out.println("All Images:");
			int currentIndex = 0; // Initialise currentIndex to 0
			while (true) { // Iterate until currentIndex reaches the end of images
				ImageRecord currentImage = allImages.getImage(currentIndex);
				view.clear();
                view.println(currentImage);
                imageDisplay(currentImage.getThumbnail(), view);
				view.println("Album:");// prints menu for scrolling in the album
				view.println("1. Next Image");
				view.println("2. Previous Image");
				view.println("3. Exit");
				int choice = getUserChoice();
				
				switch (choice) {
				case 1:
					currentIndex = (currentIndex + 1) % allImages.getSize();// next image math
					break;
				case 2:
					currentIndex = (currentIndex - 1 + allImages.getSize()) % allImages.getSize();// previous image math
					break;
				case 3:
					return;
				default:
					view.println("Invalid choice. Please try again.");
				}

			}
		} else {
			view.println("No images found.");
		}
	}

	private static int getUserChoice() {// user choice for the album instance
		view.println("Enter Selection: ");
		int value = Integer.parseInt(view.readLn());
		return value;

	}

	public static void imageDisplay(String thumbnail, PortfolioConsole con) {
        if (thumbnail == null || thumbnail.isBlank()) {
            con.println("No thumbnail supplied.");
            return;
        }
        java.nio.file.Path root = java.nio.file.Path.of("Images", "Images").toAbsolutePath().normalize();
        java.nio.file.Path image = root.resolve(thumbnail).normalize();
        if (image.startsWith(root) && java.nio.file.Files.isRegularFile(image)) {
            con.print(new ImageIcon(image.toString()));
            con.println();
        } else {
            con.println("Thumbnail unavailable.");
        }
    }
}
