package part02;

import java.util.ArrayList;



//ImageAlbum class represents an array-list collection of ImageRecord objects.
public class ImageAlbum {

	private ArrayList<ImageRecord> records;
	private int curindex;//pointer later used to use image positions to call them to screen.

	// Constructor to initialise the ImageAlbum object
	public ImageAlbum() {
		this.records = new ArrayList<ImageRecord>();// Initialise records ArrayList
		this.curindex = 0;
	}

	public ImageRecord getFirst() {
		if (records.isEmpty()) {// check if album is empty
			return null; //if yes then return null value.
		}
		curindex = 0;
		return records.get(curindex);
	}

	public ImageRecord getNext() { //check for more images in the album
		if (curindex < records.size()) {
			curindex++; //choose the next image
			return records.get(curindex); //return the image that is next in the album.
		}
		return null; //return null if no more images left.
	}

	public ImageRecord getPrevious() {
		if (curindex > 0) { //check if there are images in the album
			curindex--;//more to the previous image in the album
			return records.get(curindex); //return the previous image
		}
		return null;
	}

	public ImageRecord getImage(int index) {
		if (index >= 0 && index < records.size()) {//check if index is valid or invalid.
			return records.get(index);//return image at the existing index.
		}
		return null;
	}

	public int getSize() {
		return records.size();//returns size of the record arrayList.
	}

	public void setRecords(ArrayList<ImageRecord> record) {
		this.records = new ArrayList<>(record);
        this.curindex = 0;//setter for records to list of images.

	}

	public void addImage(ImageRecord image) {
		records.add(image);//adds image to the records arrayList.

	}

}

