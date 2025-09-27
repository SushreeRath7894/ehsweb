package nirmalya.aathithya.webmodule.patient.model;

import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;


public class PatientMedicalUploadModel {
	private String medUpldId;
	private String medicationId;
	private List<PatientDocumentModel> documentList;

	public PatientMedicalUploadModel() {
		super();
		// TODO Auto-generated constructor stub
	}


	public String getMedUpldId() {
		return medUpldId;
	}


	public void setMedUpldId(String medUpldId) {
		this.medUpldId = medUpldId;
	}


	public List<PatientDocumentModel> getDocumentList() {
		return documentList;
	}

	public void setDocumentList(List<PatientDocumentModel> documentList) {
		this.documentList = documentList;
	}

	public String getMedicationId() {
		return medicationId;
	}

	public void setMedicationId(String medicationId) {
		this.medicationId = medicationId;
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
