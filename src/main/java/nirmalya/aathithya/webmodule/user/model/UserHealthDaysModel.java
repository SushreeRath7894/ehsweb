package nirmalya.aathithya.webmodule.user.model;

public class UserHealthDaysModel {
	
	private String hiddenId;
	private String dueDateId;
	private String description;
	private String attachment;
	private String createdBy;
	private String createdOn;
	
	
	public UserHealthDaysModel() {
		super();
		// TODO Auto-generated constructor stub
	}


	public String getHiddenId() {
		return hiddenId;
	}


	public void setHiddenId(String hiddenId) {
		this.hiddenId = hiddenId;
	}


	public String getDueDateId() {
		return dueDateId;
	}


	public void setDueDateId(String dueDateId) {
		this.dueDateId = dueDateId;
	}


	public String getDescription() {
		return description;
	}


	public void setDescription(String description) {
		this.description = description;
	}


	public String getAttachment() {
		return attachment;
	}


	public void setAttachment(String attachment) {
		this.attachment = attachment;
	}


	public String getCreatedBy() {
		return createdBy;
	}


	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}


	public String getCreatedOn() {
		return createdOn;
	}


	public void setCreatedOn(String createdOn) {
		this.createdOn = createdOn;
	}

}
