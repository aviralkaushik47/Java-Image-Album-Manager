package part01;

import java.util.ArrayList;

import java.time.LocalDate;

public class ImageTester {

	public static ArrayList<ImageRecord> images() {

		int nextid = 0;

		ArrayList<ImageRecord> imageRecords = new ArrayList<ImageRecord>();

		ImageRecord record01 = new ImageRecord(nextid++, "Andromeda Galaxy", "Image of the Andromeda galaxy",
				ImageType.ASTRONOMY, LocalDate.of(2023, 01, 01), "Andromeda.png");
		ImageRecord record02 = new ImageRecord(nextid++, "Historic Building", "A generic architecture thumbnail",
				ImageType.ARCHITECTURE, LocalDate.of(2023, 01, 02), "Building.png");
		ImageRecord record03 = new ImageRecord(nextid++, "Golf Practice",
				"A generic sport thumbnail", ImageType.SPORT, LocalDate.of(2023, 01, 03),
				"Golf.png");
		ImageRecord record04 = new ImageRecord(nextid++, "Mourne Mountains", "A panoramic view of the Mourne mountains",
				ImageType.LANDSCAPE, LocalDate.of(2023, 01, 04), "Mournes.png");
		ImageRecord record05 = new ImageRecord(nextid++, "Portrait Study", "A generic portrait thumbnail",
				ImageType.PORTRAIT, LocalDate.of(2023, 01, 03), "Portrait.png");
		ImageRecord record06 = new ImageRecord(nextid++, "Red Kite", "A Red Kite bird of prey on flight",
				ImageType.NATURE, LocalDate.of(2023, 01, 04), "RedKite.png");
		ImageRecord record07 = new ImageRecord(nextid++, "Central Park",
				"An overhead view of Central Park New York USA", ImageType.AERIAL, LocalDate.of(2023, 01, 05),
				"CentralPark.png");
		ImageRecord record08 = new ImageRecord(nextid++, "Apples", "A bunch of apples", ImageType.FOOD,
				LocalDate.of(2023, 01, 06), "Apples.png");
		ImageRecord record09 = new ImageRecord(nextid++, "Programming", "A generic coding thumbnail",
				ImageType.OTHER, LocalDate.of(2023, 01, 07), "Programming.png");

		imageRecords.add(record01);
		imageRecords.add(record02);
		imageRecords.add(record03);
		imageRecords.add(record04);
		imageRecords.add(record05);
		imageRecords.add(record06);
		imageRecords.add(record07);
		imageRecords.add(record08);
		imageRecords.add(record09);

		System.out.println("Records have been added");
		return imageRecords;
	}

}
