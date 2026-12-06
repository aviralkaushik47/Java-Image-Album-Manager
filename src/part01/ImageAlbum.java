package part01;

import java.util.ArrayList;

//ImageAlbum class represents an array-list collection of ImageRecord objects.
public class ImageAlbum {

	private ArrayList<ImageRecord> records;
	private int curindex;// pointer later used to use image positions to call them to screen.
	

	// Constructor to initialise the ImageAlbum object
	public ImageAlbum() {
		this.records = new ArrayList<ImageRecord>();// Initialise records ArrayList
		this.curindex = 0;
	}

	public ImageRecord getFirst() {
		if (records.isEmpty()) {// check if album is empty
			return null; // if yes then return null value.
		}
		curindex = 0;
		return records.get(curindex);
	}

	public ImageRecord getNext() {
		if (!records.isEmpty()) { // Check if the album is not empty
			curindex = (curindex + 1) % records.size(); // Increment the index in a circular manner
			return records.get(curindex); // Return the image at the new index
		}
		return null; // Return null if the album is empty
	}

	public ImageRecord getPrevious() {
		if (!records.isEmpty()) { // Check if the album is not empty
			curindex = (curindex - 1 + records.size()) % records.size(); // Decrement the index in a circular manner
			return records.get(curindex); // Return the image at the new index
		}
		return null; // Return null if the album is empty
	}

	public ImageRecord getImage(int index) {
		if (index >= 0 && index < records.size()) {// check if index is valid or invalid.
			return records.get(index);// return image at the existing index.
		}
		return null;
	}

	public int getSize() {
		return records.size();// returns size of the record arrayList.
	}

	public void setRecords(ArrayList<ImageRecord> record) {
		this.records = new ArrayList<>(record);
        this.curindex = 0;// setter for records to list of images.

	}

	public void addImage(ImageRecord image) {
		records.add(image);// adds image to the records arrayList.

	}

}
