package nirmalya.aathithya.webmodule.patient.controller;

import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.List;
import nirmalya.aathithya.webmodule.common.utils.FileUpload;
import javax.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import nirmalya.aathithya.webmodule.common.utils.DateFormatter;
import nirmalya.aathithya.webmodule.common.utils.DropDownModel;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.doctor.model.DoctorProfileDocumentModel;
import nirmalya.aathithya.webmodule.doctor.model.DoctorProfileModel;
import nirmalya.aathithya.webmodule.patient.model.InsuranceDocumentModel;
import nirmalya.aathithya.webmodule.patient.model.InsuranceModel;
import nirmalya.aathithya.webmodule.patient.model.PatientDocumentModel;
import nirmalya.aathithya.webmodule.patient.model.PatientInsuranceDocumentModel;
import nirmalya.aathithya.webmodule.user.model.UserRegistrationModel;
@Controller
@RequestMapping(value = { "user/" })
public class PatientInsuranceController {
	Logger logger = LoggerFactory.getLogger(PatientController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;
	
	@Autowired
	FileUpload fileUpload;
	
	/*
	 * Get Mapping for view-patient-insurance
	 */

	@SuppressWarnings("unchecked")
	@GetMapping("view-patient-insurance")
	public String viewPatientInsurance(Model model, HttpSession session) {

		logger.info("Method : viewPatientInsurance starts");
		JsonResponse<List<DropDownModel>> resp = new JsonResponse<List<DropDownModel>>();
		try {
			resp = restTemplate.getForObject(env.getApiUrl() + "get-insurance-title-list", JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();
			
			List<DropDownModel> noticelists = mapper.convertValue(resp.getBody(),
					new TypeReference<List<DropDownModel>>() {
					});
			model.addAttribute("getAvsTitleList", noticelists);

		} catch (RestClientException e) {
			e.printStackTrace();
		}
		//dropdown for gender list
		/*
		 * try { resp = restTemplate.getForObject(env.getApiUrl() + "get-gender-list",
		 * JsonResponse.class); ObjectMapper mapper = new ObjectMapper();
		 * 
		 * List<DropDownModel> noticelists = mapper.convertValue(resp.getBody(), new
		 * TypeReference<List<DropDownModel>>() { });
		 * model.addAttribute("getGenderList", noticelists); } catch
		 * (RestClientException e) { e.printStackTrace(); }
		 */
		
		try {
			resp = restTemplate.getForObject(env.getApiUrl() + "get-insurance-relationCode-list", JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();

			List<DropDownModel> noticelists = mapper.convertValue(resp.getBody(),
					new TypeReference<List<DropDownModel>>() {
					});
			model.addAttribute("getrelationCodeList", noticelists);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		//dropdown for marital status
		try {
			resp = restTemplate.getForObject(env.getApiUrl() + "get-insurance-maritalstatus-list", JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();
			
			List<DropDownModel> noticelists = mapper.convertValue(resp.getBody(),
					new TypeReference<List<DropDownModel>>() {
					});
			model.addAttribute("getMaritalstatusList", noticelists);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		//dropdown for occupation
		try {
			resp = restTemplate.getForObject(env.getApiUrl() + "get-insurance-ocupation-list", JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();
			
			List<DropDownModel> noticelists = mapper.convertValue(resp.getBody(),
					new TypeReference<List<DropDownModel>>() {
					});
			model.addAttribute("getOcuupationList", noticelists);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		
		logger.info("Method : viewPatientInsurance ends");
		return "patient/patientInsurance";
	}
	
	/*
	 * VIEW INSURANCE
	 */

	@SuppressWarnings("unchecked")
	@GetMapping("view-patient-insurance-through-ajax")
	public @ResponseBody List<InsuranceModel> getAllPatientInsuranceView(HttpSession session) {

		logger.info("Method :getAllPatientInsuranceView starts");

		JsonResponse<List<InsuranceModel>> resp = new JsonResponse<List<InsuranceModel>>();
		//List<DropDownModel> resp1 = new ArrayList<DropDownModel>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			resp = restTemplate.getForObject(env.getUserUrl() + "getPatientInsuranceView?id=" + userId, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<InsuranceModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<InsuranceModel>>() {
				});
		String dateFormat = "";
		try {
			dateFormat = (String) session.getAttribute("DATEFORMAT");
		} catch (Exception e) {

		}
		for (InsuranceModel a : patientHistoryModel) {

			if (a.getPremiumDueDate() != null && a.getPremiumDueDate() != "") {
				a.setPremiumDueDate(DateFormatter.dateFormat(a.getPremiumDueDate(), dateFormat));
			}

		}

		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :getAllPatientInsuranceView ends");

		return resp.getBody();
	}
	
	/*
	 * Edit Insurance
	 * 
	 */

	@SuppressWarnings("unchecked")
	@GetMapping("view-patient-insurance-edit")
	public @ResponseBody Object editPatientInsurance(@RequestParam String id, HttpSession session) {
		logger.info("Method :editPatientInsurance starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();
		
		try {

			resp = restTemplate.getForObject(env.getUserUrl() + "edit-patient-insurance?id=" + id, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}
		logger.info("Method :editPatientInsurance ends");
		return resp;
	}
	
	/*
	 * ADD FOR INSURANCE
	 */

	@SuppressWarnings("unchecked")
	@PostMapping(value = { "view-patient-insurance-add" })
	public @ResponseBody JsonResponse<Object> addInsurance(@RequestBody List<InsuranceModel> pi, HttpSession session) {
		logger.info("Method : addInsurance starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();

	
		String userId = "";

		try {
			userId = (String) session.getAttribute("USER_ID");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		// JSONObject json = new JSONObject();

		
		for (InsuranceModel m : pi) {
			m.setCreatedBy(userId);
			
		}
		 
		logger.info("DATAAAA" + pi);
		try {
			resp = restTemplate.postForObject(env.getUserUrl() + "rest-addInsurances", pi, JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		String message = resp.getMessage();

		if (message != null && message != "") {

		} else {
			resp.setMessage("Success");
		}

		logger.info("Method : addInsurance starts");
		return resp;
	}

	// Upload image for Insurance 
	public String saveAllInsuranceImages(byte[] imageBytes, String ext) {
		logger.info("Method : saveAllInsuranceImages starts");
		
		String imageName1 = null;
		
		try {
			
			if (imageBytes != null) {
				long nowTime = new Date().getTime();
				if (ext.contentEquals("jpeg")) {
					imageName1 = nowTime + ".jpg";
				} else {
					imageName1 = nowTime + "." + ext;
				}
			}
			Path path = Paths.get(env.getInsuranceUpload() + imageName1);
			if (imageBytes != null) {
				Files.write(path, imageBytes);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : saveAllInsuranceImages ends");
		return imageName1;
	}	
	
}
