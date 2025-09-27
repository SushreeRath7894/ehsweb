package nirmalya.aathithya.webmodule.patient.controller;

import java.math.BigInteger;  
import java.util.Arrays;
import java.util.List;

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
import nirmalya.aathithya.webmodule.common.utils.FileUpload;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.customer.model.CustomerNewModel;
import nirmalya.aathithya.webmodule.employee.model.ReimbrusementOtherModel;
import nirmalya.aathithya.webmodule.notice.model.IntiateNoticeModel;
import nirmalya.aathithya.webmodule.patient.model.ImmunizationModel;
import nirmalya.aathithya.webmodule.patient.model.InsuranceModel;
import nirmalya.aathithya.webmodule.patient.model.LoginDetailsModel;
import nirmalya.aathithya.webmodule.patient.model.PatientDetailsNewModel;
@Controller
@RequestMapping(value = { "user/" })
public class PatientImmunizationController {
	Logger logger = LoggerFactory.getLogger(PatientImmunizationController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	@Autowired
	FileUpload fileUpload;
	/*
	 * Get Mapping for patient immunization
	 */
	@GetMapping("view-patient-immunization")
	public String viewPatientImmunization(Model model, HttpSession session) {
		logger.info("Method : viewPatientImmunization starts");

		// drop down for Immunization Type
		try {
			DropDownModel[] immuType = restTemplate.getForObject(env.getUserUrl() + "getImmunizationTypeList",
					DropDownModel[].class);
			List<DropDownModel> immunizationTypeList = Arrays.asList(immuType);
			model.addAttribute("immunizationTypeList", immunizationTypeList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		String userId = "";

		try {
			userId = (String) session.getAttribute("USER_ID");
		} catch (Exception e) {
			e.printStackTrace();
		}
		model.addAttribute("patId", userId);

		logger.info("Method : viewPatientImmunization ends");
		return "patient/patientImmunization";
	}

	/*
	 * View patient immunization
	 */
	

	@SuppressWarnings("unchecked")
	@GetMapping("view-patient-immunization-viewDetails")
	public @ResponseBody List<ImmunizationModel> viewPatientImmunization(HttpSession session) {

		logger.info("Method :viewPatientImmunization starts");

		JsonResponse<List<ImmunizationModel>> resp = new JsonResponse<List<ImmunizationModel>>();
		String userId = "";
		String dateFormat = "";

		try {
			userId = (String) session.getAttribute("USER_ID");
			dateFormat = (String) session.getAttribute("DATEFORMAT");

			resp = restTemplate.getForObject(env.getUserUrl() + "viewPatientImmunization?id=" + userId, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<ImmunizationModel> lifeHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<ImmunizationModel>>() {
				});
		resp.setBody(lifeHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}
			System.out.println("AADR"+resp.getBody());
		logger.info("Method :viewPatientImmunization ends");
		return resp.getBody();
	}

	/*
	 * ADD FOR IMMUNIZATION
	 */
	
	@SuppressWarnings("unchecked")
	@PostMapping("view-patient-immunization-addDetails")
	public @ResponseBody JsonResponse<Object> addImunization(
			@RequestBody ImmunizationModel lifeHistoryModel, HttpSession session) {
		logger.info("Method : addImunization starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();
		String userId = "";
		String dateFormat = "";
      try {
			userId = (String) session.getAttribute("USER_ID");
			dateFormat = (String) session.getAttribute("DATEFORMAT");
		} catch (Exception e) {
			e.printStackTrace();
		}
		lifeHistoryModel.setPatientId(userId);
		System.out.println("#####################"+lifeHistoryModel);
		try {
			resp = restTemplate.postForObject(env.getUserUrl() + "addImunization", lifeHistoryModel,
					JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}
       // resp.setBody(body);
		System.out.println("addImunization" + resp);
		logger.info("Method : addImunization starts");
		return resp;
	}
	/*
	 * Edit Imunization
	 * 
	 */
	/*
	 * @SuppressWarnings("unchecked")
	 * 
	 * @GetMapping("view-patient-immunization-edit") public @ResponseBody
	 * JsonResponse<ImmunizationModel> editPatientImunization( HttpSession session)
	 * { logger.info("Method : editPatientImunization starts");
	 * JsonResponse<ImmunizationModel> jsonResponse = new
	 * JsonResponse<ImmunizationModel>(); //System.out.println(); String userId =
	 * ""; String dateFormat = ""; try { userId = (String)
	 * session.getAttribute("USER_ID"); dateFormat = (String)
	 * session.getAttribute("DATEFORMAT");
	 * 
	 * 
	 * jsonResponse = restTemplate.getForObject(env.getUserUrl() +
	 * "edit-patient-imunization?id=" + userId, JsonResponse.class);
	 * System.out.println("user id"+userId); ObjectMapper mapper = new
	 * ObjectMapper(); ImmunizationModel lifeHistoryModel =
	 * mapper.convertValue(jsonResponse.getBody(), new
	 * TypeReference<ImmunizationModel>() { });
	 * //System.out.println("lifeHistoryModel.getFileCustomer()"
	 * +lifeHistoryModel.getFileCustomer());
	 * 
	 * jsonResponse.setBody(lifeHistoryModel); } catch (Exception e) {
	 * e.printStackTrace(); }
	 * 
	 * if (jsonResponse.getMessage() != null && jsonResponse.getMessage() != "") {
	 * jsonResponse.setCode(jsonResponse.getMessage());
	 * jsonResponse.setMessage("Unsuccess");
	 * 
	 * } else { jsonResponse.setMessage("Success"); }
	 * 
	 * System.out.println("REsp" + jsonResponse);
	 * logger.info("Method : editPatientImunization ends"); return jsonResponse; }
	 */
	
	@SuppressWarnings("unchecked")
	@GetMapping("view-patient-immunization-edit")
	public @ResponseBody JsonResponse<ImmunizationModel> editPatientImunization(@RequestParam String id,
			HttpSession session) {
		System.out.println("edrtgy/uugfde5wsrdty/ugtfrertyg/u"+id);
		logger.info("Method : editPatientImunization starts");

		JsonResponse<ImmunizationModel> jsonResponse = new JsonResponse<ImmunizationModel>();

		try {
			jsonResponse = restTemplate.getForObject(env.getUserUrl() + "edit-patient-imunization?id=" + id,
					JsonResponse.class);

		} catch (RestClientException e) {
			e.printStackTrace();
		}

		ObjectMapper mapper = new ObjectMapper();

		ImmunizationModel reimModel = mapper.convertValue(jsonResponse.getBody(),
				new TypeReference<ImmunizationModel>() {
				});
		String dateFormat = "";
		try {
			dateFormat = (String) session.getAttribute("DATEFORMAT");
		} catch (Exception e) {
			e.printStackTrace();
		}
		/*
		 * if (reimModel.getDate() != null && reimModel.getDate() != "") {
		 * reimModel.setDate(DateFormatter.dateFormat(reimModel.getDate(), dateFormat));
		 * }
		 */
		

		jsonResponse.setBody(reimModel);
		if (jsonResponse.getMessage() != null && jsonResponse.getMessage() != "") {
			jsonResponse.setCode(jsonResponse.getMessage());
			jsonResponse.setMessage("Unsuccess");

		} else {
			jsonResponse.setMessage("Success");
		}

		logger.info("Method : editPatientImunization ends");
		System.out.println("editPatientImunization"+jsonResponse);
		return jsonResponse;
	}

	/*
	 * View -patient-immunization-view-Throughajax
	 */
	@SuppressWarnings("unchecked")
	@GetMapping("view-patient-immunization-view-Throughajax")
	public @ResponseBody List<IntiateNoticeModel> viewPatientImmunizThroughAjax() {

		logger.info("Method : viewPatientImmunizThroughAjax starts");

		JsonResponse<List<IntiateNoticeModel>> resp = new JsonResponse<List<IntiateNoticeModel>>();

		try {
			resp = restTemplate.getForObject(env.getNotice() + "rest-viewNoticeinitiate?id=", JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		logger.info("Method : viewPatientImmunizThroughAjax ends");
		return resp.getBody();
	}
}
