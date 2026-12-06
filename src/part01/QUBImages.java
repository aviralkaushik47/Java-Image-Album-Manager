package part01;

import java.util.Scanner;

import java.time.LocalDate;
import java.util.ArrayList;

//Main class to manage the QUB Images
public class QUBImages {

	static final int MAX = 20; // max number of images
	static final String PROMPT = "~~~~>";
	static final String SPACES = " ";
	static final String options[] = { "Add Image", "Search", "Display All", "Exit" };
	static final int QUIT = options.length;
	static int count = 9;
	static ImageManager imageManager = new ImageManager();// instance of an imageManager
	static Scanner scanner = new Scanner(System.in);// scanner object to take user input

	public static void main(String[] args) {
		int choice;
		do {
			choice = getMenuChoice("Image Album - Menu", options);// main menu options and getting user input
			switch (choice) {
			case 1:
				addImage();// adds a new image
				break;
			case 2:
				search();// searches for image
				break;
			case 3:
				displayAllImages();// creates an album to browse through images 1 by 1.
				break;
			case 4:
				System.out.println("Exiting...");
				break;
			default:
				System.out.println("Invalid choice. Please try again.");
			}
		} while (choice != QUIT);
		// Close scanner after use
		scanner.close();
	}

	private static int getMenuChoice(String title, String[] options) {
		Menu menu = new Menu(title, options, scanner);
		return menu.getUserChoice();
	}

	private static void addImage() {
		if (count < MAX) {
			System.out.println("\nAdding a new Image");
			ImageRecord Image = new ImageRecord(count++, null, null, null, null, null);

			System.out.print(PROMPT + "Enter Title: ");
			String title = scanner.nextLine();
			Image.setTitle(title);

			System.out.print(PROMPT + "Enter Description: ");
			String description = scanner.nextLine();
			Image.setDescription(description);

			System.out.println("Image Types:");
			ImageType[] genre = ImageType.values();
			for (int i = 0; i < genre.length; i++) {
				System.out.println((i + 1) + ". " + genre[i]);
			}
			System.out.print(PROMPT + "Choose Image Type (1-" + genre.length + "): ");
			int typeChoice = Integer.parseInt(scanner.nextLine().trim());
			ImageType type = genre[typeChoice - 1];
			
			Image.setType(type);

			System.out.print(PROMPT + "Enter Date (YYYY-MM-DD): ");
			String dateStr = scanner.nextLine();
			LocalDate date = LocalDate.parse(dateStr);
			Image.setDate(date);

			System.out.print(PROMPT + "Enter Thumbnail: ");
			String thumbnail = scanner.nextLine();
			Image.setThumbnail(thumbnail);

			imageManager.addImage(Image);
			System.out.println("Image added successfully.");
		} else {
			System.out.println("No room to add any more images!");
		}
	}

	private static void search() {
		int searchChoice;
		do {
			searchChoice = getMenuChoice("Search Menu", new String[] { "By ID", "By Title", "Back to Main Menu" });
			switch (searchChoice) {
			case 1:
				searchById();
				break;
			case 2:
				searchByTitle();
				break;
			case 3:
				System.out.println("Returning to Main Menu.");
				break;
			default:
				System.out.println("Invalid choice. Please try again.");
			}
		} while (searchChoice != 3);
	}

	private static void searchById() {
		System.out.println("\nSearching by ID>>>");
		System.out.print(PROMPT + "Enter ID to search: ");
		int id = Integer.parseInt(scanner.nextLine().trim());
		ImageRecord result = imageManager.searchbyId(id);
		if (result != null) {
			System.out.println("Image found:");
			System.out.println(result);
		} else {
			System.out.println("No image found with ID: " + id);
		}
	}

	private static void searchByTitle() {
		System.out.println("\nSearch by Title>>> ");
		System.out.print(PROMPT + "Enter Title to search: ");
		String title = scanner.nextLine();
		ImageAlbum result = imageManager.searchbyTitle(title);
		if (result != null && result.getSize() > 0) {
			System.out.println("Images found:");
			for (int i = 0; i < result.getSize(); i++) {
				System.out.println(result.getImage(i));
			}
		} else {
			System.out.println("No images with title, " + title + "were found");
		}
	}

	private static void displayAllImages() {
		System.out.println("\nDisplaying All Images...");
		ImageAlbum allImages = imageManager.getAllImages();
		ArrayList<ImageRecord> testerImages = ImageTester.images();
		if ((allImages != null && allImages.getSize() > 0) || (testerImages != null && !testerImages.isEmpty())) {
			System.out.println("All Images:");
			int currentIndex = 0; // Initialise currentIndex to 0
			while (true) { // Iterate until currentIndex reaches the end of images
				ImageRecord currentImage = allImages.getImage(currentIndex);
				System.out.println(currentImage);
				System.out.println("Album:");
				System.out.println("1. Next Image");
				System.out.println("2. Previous Image");
				System.out.println("3. Exit");
				int choice = getUserChoice();
				switch (choice) {
				case 1:
					currentIndex = (currentIndex + 1) % allImages.getSize(); // Move to the next image
					break;
				case 2:
					currentIndex = (currentIndex - 1 + allImages.getSize()) % allImages.getSize(); // Move to the
																									// previous image
					break;
				case 3:
					return;
				default:
					System.out.println("Invalid choice. Please try again.");
				}
			}
		} else {
			System.out.println("No images found.");
		}
	}

	private static int getUserChoice() {
		System.out.print("Enter Selection: ");
		int value = Integer.parseInt(scanner.nextLine().trim());
		return value;

	}

}
