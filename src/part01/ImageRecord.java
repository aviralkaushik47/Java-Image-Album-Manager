package part01;

import java.time.LocalDate;

//This class represents a single image record
public class ImageRecord {
	private int id;
	private String title;
	private String description;
	private ImageType genre;
	private LocalDate date;
	private String thumbnail;

	//constructor to initialise the record with attributes for the object.
	public ImageRecord(int nextid2, String title, String description, ImageType gen, LocalDate date, String thumbnail) {

		this.id = nextid2;
		this.title = title;
		this.description = description;
		this.genre = gen;
		this.date = date;
		this.thumbnail = thumbnail;

	}

	//default constructor to initialise an empty ImageRecord object
	public ImageRecord() {
		this(-1, null, null, ImageType.OTHER, null, null);
	}

	//setting title of images and dealing with null values.
	public void setTitle(String title) {
		if (title != null) {
			this.title = title;
		} else {
			this.title = "Unknown";
		}
	}

	//setting description of images and dealing with null values.
	public void setDescription(String description) {
		if (description != null) {
			this.description = description;
		} else {
			this.description = "Unknown";
		}
	}

	//setting type of images and dealing with null values.
	public void setType(ImageType genre) {
		if (genre != null) {
			this.genre = genre;
		} else {
			this.genre = ImageType.OTHER;
		}
	}

	//setting thumb-nail of images and dealing with null values.
	public void setThumbnail(String thumbnail) {
		if (thumbnail != null) {
			this.thumbnail = thumbnail;
		} else {
			this.thumbnail = "Unknown";
		}
	}

	//setting date of images and dealing with null values.
	public void setDate(LocalDate date) {
		if (date != null) {
			this.date = date;
		} else {
			throw new IllegalArgumentException("Date cannot be null");
		}
	}

	//getter to return title of image
	public String getTitle() {
		return this.title;

	}

	//getter to return description of image
	public String getDescription() {
		return this.description;
	}

	//getter to return thumb-nail of image
	public String getThumbnail() {
		return this.thumbnail;
	}

	//getter to return genre of image
	public ImageType getGenre() {
		return genre;
	}

	//getter to return date of image
	public LocalDate getDate() {
		return this.date;
	}

	//output format for the object details
	public String toString() {
		return ("\nID: " + id + "\nTitle: " + title + "\nDescription: " + description + "\nGenre: " + genre + "\nDate: "
				+ date + "\nThumbnail: " + thumbnail);
	}

	//getter to return id of image
	public int getId() {
		return this.id++;
	}
}
