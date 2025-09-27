package nirmalya.aathithya.webmodule.vleadmin.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class VleBillingModel {
	 private String amount;
     private String schemeId;
     
     
 	public VleBillingModel() {
		super();
		// TODO Auto-generated constructor stub
	}


	public String getAmount() {
		return amount;
	}


	public void setAmount(String amount) {
		this.amount = amount;
	}


	public String getSchemeId() {
		return schemeId;
	}


	public void setSchemeId(String schemeId) {
		this.schemeId = schemeId;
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
