package nirmalya.aathithya.webmodule.vleadmin.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class VleAdminheaderModel {
	private String vleadminheader;
	private String vleId;
	private String title;
	private String image;
	private String notes;

	public String getVleadminheader() {
		return vleadminheader;
	}

	public void setVleadminheader(String vleadminheader) {
		this.vleadminheader = vleadminheader;
	}

	public String getVleId() {
		return vleId;
	}

	public void setVleId(String vleId) {
		this.vleId = vleId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	@Override
	public String toString() {
		ObjectMapper mapperObj = new ObjectMapper();
		String jsonStr;
		try {
			jsonStr = mapperObj.writeValueAsString(this);
		} catch (IOException ex) {

			jsonStr = ex.toString();
		}
		return jsonStr;
	}
}
