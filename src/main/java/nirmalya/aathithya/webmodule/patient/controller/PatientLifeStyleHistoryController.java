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
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import nirmalya.aathithya.webmodule.common.utils.DropDownModel;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.patient.model.LifeStyleHistoryModel;
@Controller
@RequestMapping(value = { "user/" })
public class PatientLifeStyleHistoryController {
	Logger logger = LoggerFactory.getLogger(PatientController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	/*
	 * Get Mapping for view-patient-lifestyle-history
	 */

	@GetMapping("view-patient-lifestyle-history")
	public String viewPatientLifeHistory(Model model, HttpSession session) {
		logger.info("Method : viewPatientLifeHistory starts");

		try {
			DropDownModel[] smoking = restTemplate.getForObject(env.getUserUrl() + "getSmokingList",
					DropDownModel[].class);
			List<DropDownModel> getSmokingList = Arrays.asList(smoking);
			model.addAttribute("getSmokingList", getSmokingList);

		} catch (RestClientException e) {
			e.printStackTrace();

		}

		try {
			DropDownModel[] alcohol = restTemplate.getForObject(env.getUserUrl() + "getAlcoholList",
					DropDownModel[].class);
			List<DropDownModel> getAlcoholList = Arrays.asList(alcohol);
			model.addAttribute("getAlcoholList", getAlcoholList);

		} catch (RestClientException e) {
			e.printStackTrace();

		}
		
		try {
			DropDownModel[] pets = restTemplate.getForObject(env.getUserUrl() + "getPetsList",
					DropDownModel[].class);
			List<DropDownModel> getPetsList = Arrays.asList(pets);
			model.addAttribute("getPetsList", getPetsList);

		} catch (RestClientException e) {
			e.printStackTrace();

		}

		logger.info("Method : viewPatientLifeHistory ends");
		return "patient/patientLifeHistory";
	}
	
	/*
	 * ADD FOR LIFE STYLE HISTORY
	 */
	@SuppressWarnings("unchecked")
	@PostMapping("/view-patient-lifestyle-history-add")
	public @ResponseBody JsonResponse<Object> addPatientLifeHistory(Model model, HttpSession session,

			@RequestBody LifeStyleHistoryModel lifeStyleHistoryModel) {

		logger.info("Method : addPatientLifeHistory starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();
		String userId = "";

		try {
			userId = (String) session.getAttribute("USER_ID");

		} catch (Exception e) {
			e.printStackTrace();
		}

	//BigInteger pId = new BigInteger(userId);

		lifeStyleHistoryModel.setPatientId(userId);

		try {
			resp = restTemplate.postForObject(env.getUserUrl() + "patientLifeHistoryAdd", lifeStyleHistoryModel,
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

		logger.info("Method : addPatientLifeHistory ends");

		return resp;
	}
	
	/*
	 * FOR EDIT LIFE STYLE
	 */
	@SuppressWarnings("unchecked")
	@GetMapping("view-patient-lifestyle-history-edit")
	public @ResponseBody JsonResponse<LifeStyleHistoryModel> editpatientLifeStyle(HttpSession session) {

		logger.info("Method : editpatientLifeStyle starts");

		JsonResponse<LifeStyleHistoryModel> response = new JsonResponse<LifeStyleHistoryModel>();
		String userId = "";
		try {

			userId = (String) session.getAttribute("USER_ID");

			response = restTemplate.getForObject(env.getUserUrl() + "editpatientLifeStyle?id=" + userId,
					JsonResponse.class);

		} catch (

		RestClientException e) {
			e.printStackTrace();
		}

		ObjectMapper mapper = new ObjectMapper();

		LifeStyleHistoryModel customer = mapper.convertValue(response.getBody(),
				new TypeReference<LifeStyleHistoryModel>() {
				});

		response.setBody(customer);
		if (response.getMessage() != null && response.getMessage() != "") {
			response.setCode(response.getMessage());
			response.setMessage("Unsuccess");

		} else {
			response.setMessage("Success");
		}

		logger.info("Method : editpatientLifeStyle ends");
		return response;
	}
}
