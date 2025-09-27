package nirmalya.aathithya.webmodule.user.model;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;

public class StemcellpdfModel {
	private Integer stemcell_Id;
	private String stemcell_title;
	private String stemcell_content;
	private String stemcell_img;
	private String createdBy;
	private String flag;

	public StemcellpdfModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	public void setStemcell_Id(Integer stemcell_Id) {
		this.stemcell_Id = stemcell_Id;
	}

	public String getStemcell_title() {
		return stemcell_title;
	}

	public void setStemcell_title(String stemcell_title) {
		this.stemcell_title = stemcell_title;
	}

	public String getStemcell_content() {
		return stemcell_content;
	}

	public void setStemcell_content(String stemcell_content) {
		this.stemcell_content = stemcell_content;
	}

	public String getStemcell_img() {
		return stemcell_img;
	}

	public void setStemcell_img(String stemcell_img) {
		this.stemcell_img = stemcell_img;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public Integer getStemcell_Id() {
		return stemcell_Id;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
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
