package nirmalya.aathithya.webmodule.user.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class GovtSchemesModel {

	private Integer govtSchemeId;
	private String govtSchemeType;
	private String state;
	private String title;
	private String attachement;
	private String createdBy;
	private String flag;
	private Integer schemeDtlsId;
	private String content;

	public GovtSchemesModel() {
		super();
	}

	public Integer getGovtSchemeId() {
		return govtSchemeId;
	}

	public void setGovtSchemeId(Integer govtSchemeId) {
		this.govtSchemeId = govtSchemeId;
	}

	public String getGovtSchemeType() {
		return govtSchemeType;
	}

	public void setGovtSchemeType(String govtSchemeType) {
		this.govtSchemeType = govtSchemeType;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAttachement() {
		return attachement;
	}

	public void setAttachement(String attachement) {
		this.attachement = attachement;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	public Integer getSchemeDtlsId() {
		return schemeDtlsId;
	}

	public void setSchemeDtlsId(Integer schemeDtlsId) {
		this.schemeDtlsId = schemeDtlsId;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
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
