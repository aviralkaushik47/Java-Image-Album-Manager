package part02;



public class Menu {

	private String items[];
	private String title;
	private final PortfolioConsole view;

	public Menu(String title, String data[], PortfolioConsole view) {
		this.title = title;
		this.items = data;
		this.view = view;
	}

	private void display() {
		view.println(title);
		for (int count = 0; count < title.length(); count++) {
			view.print("+");
		}
		view.println();
		for (int option = 1; option <= items.length; option++) {
			view.println(option + ". " + items[option - 1]);
		}
		view.println();
	}

	public int getUserChoice() {
		display();
		view.print("Enter Selection: ");
		int value = Integer.parseInt(view.readLn());
		return value;
	}
}
