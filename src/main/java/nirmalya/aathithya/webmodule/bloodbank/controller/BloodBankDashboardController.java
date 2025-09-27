package nirmalya.aathithya.webmodule.bloodbank.controller;

import java.util.Arrays;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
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
import nirmalya.aathithya.webmodule.patient.model.PatientBloodBankModel;

@Controller
@RequestMapping(value = { "bloodbank/" })
public class BloodBankDashboardController {

	Logger logger = LoggerFactory.getLogger(BloodBankDashboardController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;


	@GetMapping("bloodbank-dashboard")
	public String viewMyLabProfile(Model model, HttpSession session) {
		logger.info("Method : view bloodbank starts");
		String userid = (String)session.getAttribute("USER_ID");
		try {
			PatientBloodBankModel[] dashboardregion = restTemplate.getForObject(
					env.getBloodbankUrl() + "getBloodBankCount?id=" + userid, PatientBloodBankModel[].class);
			List<PatientBloodBankModel> dashboardRegiontList = Arrays.asList(dashboardregion);
			model.addAttribute("BloodBankCount", dashboardRegiontList);
		} catch (RestClientException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		logger.info("Method : view bloodbank ends");
		return "blood-bank/bloodbank-dashboard";
	}
	
	/**
	 * for requested patient list
	 *
	 * 
	 */
	@SuppressWarnings("unchecked")
	@GetMapping("bloodbank-dashboard-view-employee")
	public @ResponseBody JsonResponse<List<PatientBloodBankModel>> viewBloodRequestPatients(@RequestParam String date,HttpSession session) {
		logger.info("Method : viewBloodRequestPatients starts");
		String userid = (String)session.getAttribute("USER_ID");
		String dateFormat = (String) session.getAttribute("DATEFORMAT");
		JsonResponse<List<PatientBloodBankModel>> resp = new JsonResponse<List<PatientBloodBankModel>>();
		try {
			resp = 
			restTemplate.getForObject(env.getBloodbankUrl() + "rest-viewBloodRequestPatients?userid="+userid+ "&date="+date, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<PatientBloodBankModel> patientBloodBankModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<PatientBloodBankModel>>() {
				});
		for(PatientBloodBankModel m: patientBloodBankModel) {
			if (m.getDate() != null && m.getDate() != "") {
				m.setDate(DateFormatter.dateFormat(m.getDate(), dateFormat));
			}
		}
		resp.setBody(patientBloodBankModel);
		if (resp.getMessage() != null && resp.getMessage() != "") {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}
		logger.info("Method : viewBloodRequestPatients starts");
		return resp;
	}
	/**
	 * to update blood bank request status
	 *
	 * 
	 */
	@SuppressWarnings("unchecked")
	@GetMapping(value = "/bloodbank-dashboard-save-blood-bank-status")
	public @ResponseBody JsonResponse<Object> saveChemistStatus(@RequestParam String orderid,Model model, HttpSession session, @RequestParam String status, @RequestParam String bloodbankNote) {
		logger.info("Method : saveAmbulanceStatus  methods Starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();
	      
		try { 
			resp = restTemplate.getForObject(env.getBloodbankUrl() + "rest-saveBloodBankStatus?orderid="+orderid+"&status="+status+ "&bloodbankNote="+bloodbankNote,JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (resp.getMessage() != null) {
			resp.setCode(resp																																																																																																											.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}
		
		logger.info("Method : saveAmbulanceStatus methods ends");
		return resp;
	}
	
	/*
	 * 
	 * get DashBoardPieChart through ajax
	 * 
	 */

	@SuppressWarnings("unchecked")
	@GetMapping("bloodbank-dashboard-piechart")
	public @ResponseBody JsonResponse<List<DropDownModel>> getDashBldBankPieChart(HttpSession session, Model model) {
		logger.info("Method : getDashBldBankPieChart starts");

		JsonResponse<List<DropDownModel>> jsonResponse = new JsonResponse<List<DropDownModel>>();
		String userid = (String) session.getAttribute("USER_ID");
		try {
			jsonResponse = restTemplate.getForObject(env.getBloodbankUrl() + "rest-getDashBldBankPieCharts?id=" + userid,
					JsonResponse.class);
			System.out.println("XCFE"+userid);
		} catch (RestClientException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if (jsonResponse.getMessage() != null && jsonResponse.getMessage() != "") {
			jsonResponse.setCode(jsonResponse.getMessage());
			jsonResponse.setMessage("Unsuccess");

		} else {
			jsonResponse.setMessage("Success");
		}
System.out.println("getDashBldBankPieChart"+jsonResponse);
		logger.info("Method : getDashBldBankPieChart ends");
		return jsonResponse;
	}
}
