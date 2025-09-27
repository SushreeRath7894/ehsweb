package nirmalya.aathithya.webmodule.user.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class PackageModel {
	private String package_id;
	private String package_name;
	private String package_image;
	private String package_validity;
	private String service_provider;
	private String package_value;
	private String package_desc;
	private String encrypt_val;
	private String encrypt_amnt;
	
	public PackageModel() {
		super();
	}

	public String getPackage_id() {
		return package_id;
	}

	public void setPackage_id(String package_id) {
		this.package_id = package_id;
	}

	public String getPackage_name() {
		return package_name;
	}

	public void setPackage_name(String package_name) {
		this.package_name = package_name;
	}

	public String getPackage_image() {
		return package_image;
	}

	public void setPackage_image(String package_image) {
		this.package_image = package_image;
	}

	public String getPackage_validity() {
		return package_validity;
	}

	public void setPackage_validity(String package_validity) {
		this.package_validity = package_validity;
	}

	public String getService_provider() {
		return service_provider;
	}

	public void setService_provider(String service_provider) {
		this.service_provider = service_provider;
	}
	
	public String getPackage_value() {
		return package_value;
	}

	public void setPackage_value(String package_value) {
		this.package_value = package_value;
	}

	public String getPackage_desc() {
		return package_desc;
	}

	public void setPackage_desc(String package_desc) {
		this.package_desc = package_desc;
	}

	public String getEncrypt_val() {
		return encrypt_val;
	}

	public void setEncrypt_val(String encrypt_val) {
		this.encrypt_val = encrypt_val;
	}

	public String getEncrypt_amnt() {
		return encrypt_amnt;
	}

	public void setEncrypt_amnt(String encrypt_amnt) {
		this.encrypt_amnt = encrypt_amnt;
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
