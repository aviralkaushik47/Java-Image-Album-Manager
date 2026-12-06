package part01;

import java.util.ArrayList;

import java.time.LocalDate;

//ImageManager class manages a collection of ImageRecord objects
public class ImageManager {

	private ArrayList<ImageRecord> record;// arrayLsit to store ImageRecord instances.

	// creates an ImageManager instance that operates on images stored in the
	// arrayList record.
	public ImageManager() { // Initialising the ImageManager object with an existing record
		this.record = new ArrayList<ImageRecord>();
		ArrayList<ImageRecord> image = ImageTester.images();
		if (image != null) {
			this.record.addAll(image);
		}

	}

//adds a new image to the record array using the add method.
	public void addImage(ImageRecord newImage) {
		record.add(newImage);

	}

	// creates and returns an album with the images that have the same title.
	public ImageAlbum searchbyTitle(String input) {
        ImageAlbum album = new ImageAlbum();
        for (ImageRecord image : record) {
            if (image.getTitle().contains(input)) {
                album.addImage(image);
            }
        }
        return album;
    }

    // creates and returns an album with the images that match with the id.
	public ImageRecord searchbyId(int id) {
		for (ImageRecord Image : record) {// go through each image in the record
			if (Image.getId() == id) {// check for id matches in existing ids and input id.
				return Image;// if match is found return image
			}
		}
		return null;// match not found
	}

	// creates and returns an album with the images that have the same genre.
	public ImageAlbum searchbyGenre(ImageType type) {
        ImageAlbum album = new ImageAlbum();
		for (ImageRecord image : record) {// go through each image in the record
			if (image.getGenre() == type) {// check for genre matches in existing images.
				album.addImage(image);// add results to album to display later
			}
		}
		return album;
	}

//creates and returns an album with the images that lie in date range specified.
	public ImageAlbum searchDates(LocalDate start, LocalDate end) {
        ImageAlbum album = new ImageAlbum();
		for (ImageRecord image : record) {// go through each image in the record
			if (!image.getDate().isBefore(start) && !image.getDate().isAfter(end)) {// check whether the image falls
																					// within the specified dates or
																					// not.
				album.addImage(image);
			}
		}
		return album;

	}

//returns reference to ImageAlbum created instance for the images managed by ImageManager object
	public ImageAlbum getAllImages() {
        ImageAlbum album = new ImageAlbum();
		album.setRecords(record);// set records for existing image instances and adds them to an album to display
									// later.
		return album;
	}
}