package nirmalya.aathithya.webmodule.patient.model;

import java.io.IOException;
import java.math.BigInteger;

import com.fasterxml.jackson.databind.ObjectMapper;

public class ImmunizationModel {
	private String slNo;
	private String immunizationId;
	private String comment;
	private String immunizationDate;
	private String status;
	private String patientId;
	private String prescribedBy;

	public ImmunizationModel() {
		super();
	}

	
	public String getSlNo() {
		return slNo;
	}


	public void setSlNo(String slNo) {
		this.slNo = slNo;
	}


	public String getImmunizationId() {
		return immunizationId;
	}


	public void setImmunizationId(String immunizationId) {
		this.immunizationId = immunizationId;
	}


	public String getComment() {
		return comment;
	}


	public void setComment(String comment) {
		this.comment = comment;
	}


	public String getImmunizationDate() {
		return immunizationDate;
	}


	public void setImmunizationDate(String immunizationDate) {
		this.immunizationDate = immunizationDate;
	}


	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}


	public String getPatientId() {
		return patientId;
	}


	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}


	public String getPrescribedBy() {
		return prescribedBy;
	}


	public void setPrescribedBy(String prescribedBy) {
		this.prescribedBy = prescribedBy;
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
