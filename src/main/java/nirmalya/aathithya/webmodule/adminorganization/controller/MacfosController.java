package nirmalya.aathithya.webmodule.adminorganization.controller;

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
import nirmalya.aathithya.webmodule.employee.model.ScheduleManagementModel;
import nirmalya.aathithya.webmodule.adminorganization.controller.MacfosController;
import nirmalya.aathithya.webmodule.adminorganization.model.AdminUserModel;
import nirmalya.aathithya.webmodule.adminorganization.model.MacfosNewModel;




@Controller
@RequestMapping(value = { "adminorganization/" })
public class MacfosController {
	Logger logger = LoggerFactory.getLogger(MacfosController.class);


	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	@Autowired
	FileUpload fileUpload;
	/*
	 * Get Mapping for view-patient-mackfocs
	 */
	@GetMapping("mackfocs")
	public String viewPatientmedicalpdf(Model model, HttpSession session) {

		logger.info("Method : viewPatientmedicalpdf starts");
		
		// drop down for country list
				try {
					DropDownModel[] country = restTemplate.getForObject(env.getUserUrl() + "getCountryLists-rest",
							DropDownModel[].class);
					List<DropDownModel> countryList = Arrays.asList(country);
					model.addAttribute("countryList", countryList);
				} catch (RestClientException e) {
					e.printStackTrace();
				}
				
		logger.info("Method : viewPatientmedicalpdf ends");
		return "adminorganization/macfos";
	}
	// dropdown for state list

		@SuppressWarnings("unchecked")
		@GetMapping(value = { "mackfocs-getStateList" })
		public @ResponseBody JsonResponse<Object> getStateList(@RequestParam Integer country) {
			logger.info("Method : getStateList starts");
			JsonResponse<Object> res = new JsonResponse<Object>();
			try {
				res = restTemplate.getForObject(env.getUserUrl() + "rest-getStateList-patientss?id=" + country,
						JsonResponse.class);
			} catch (Exception e) {
				e.printStackTrace();
			}
			if (res.getMessage() != null) {
				res.setCode(res.getMessage());
				res.setMessage("Unsuccess");
			} else {
				res.setMessage("success");
			}
			logger.info("Method : getStateList ends");
			return res;

		}

		// dropdown for District list

		@SuppressWarnings("unchecked")

		@GetMapping(value = { "mackfocs-getDistList" })
		public @ResponseBody JsonResponse<Object> getDistLists(@RequestParam String state) {
			logger.info("Method : getDistList starts");
			JsonResponse<Object> res = new JsonResponse<Object>();
			try {
				res = restTemplate.getForObject(env.getUserUrl() + "rest-getDistList-patient?state=" + state,
						JsonResponse.class);
			} catch (Exception e) {
				e.printStackTrace();
			}
			if (res.getMessage() != null) {
				res.setCode(res.getMessage());
				res.setMessage("Unsuccess");
			} else {
				res.setMessage("success");
			}
			logger.info("Method : getDistList ends");
			return res;

		}
		
		/*
		 * VIEW mackfocs User
		 */

		@SuppressWarnings("unchecked")
		@GetMapping("mackfocs-view-through-ajax")
		public @ResponseBody List<MacfosNewModel> getAllmackfocsView(HttpSession session) {

			logger.info("Method :getAllmackfocsView starts");

			JsonResponse<List<MacfosNewModel>> resp = new JsonResponse<List<MacfosNewModel>>();
			//String userId = "";
			try {
				//userId = (String) session.getAttribute("USER_ID");
				resp = restTemplate.getForObject(env.getAdminorganizationUrl() + "rest-getAllmackfocsView", JsonResponse.class);
			} catch (Exception e) {
				e.printStackTrace();
			}
			ObjectMapper mapper = new ObjectMapper();

			List<MacfosNewModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
					new TypeReference<List<MacfosNewModel>>() {
					});
			

			resp.setBody(patientHistoryModel);
			if (resp.getMessage() != "" && resp.getMessage() != null) {
				resp.setCode(resp.getMessage());
				resp.setMessage("Unsuccess");
			} else {
				resp.setMessage("Success");
			}

			logger.info("Method :getAllmackfocsView ends");
			return resp.getBody();
		}
		
		/*
		 * Add  mackfocs
		 */
		
		@SuppressWarnings("unchecked")
		@PostMapping("mackfocs-addData")
		public @ResponseBody JsonResponse<Object> addAdminUser(
				@RequestBody MacfosNewModel Admin, HttpSession session) {
			logger.info("Method : addAdminUser starts");
			JsonResponse<Object> resp = new JsonResponse<Object>();
			
			String dateformat = "";
			try {
				
				dateformat = (String) (session).getAttribute("DATEFORMAT");
				
				if (Admin.getFromDate() != null && Admin.getFromDate() != "") {
					Admin.setFromDate(DateFormatter.inputDateFormat(Admin.getFromDate(), dateformat));
				}
				if (Admin.getToDate() != null && Admin.getToDate() != "") {
					Admin.setToDate(DateFormatter.inputDateFormat(Admin.getToDate(), dateformat));
				}
				
			} catch (Exception e) {
				e.printStackTrace();
			}
			try {
				resp = restTemplate.postForObject(env.getAdminorganizationUrl() + "addmackfocsAdd", Admin,
						JsonResponse.class);
			} catch (RestClientException e) {
				e.printStackTrace();
			}
			ObjectMapper mapper = new ObjectMapper();

			List<MacfosNewModel> addreq = mapper.convertValue(resp.getBody(),
					new TypeReference<List<MacfosNewModel>>() {
					});
			if (resp.getMessage() != "" && resp.getMessage() != null) {
				resp.setCode(resp.getMessage());
				resp.setMessage("Unsuccess");
			} else {
				resp.setMessage("Success");
			}
	        resp.setBody(addreq);
		logger.info("resp"+resp);
			logger.info("Method : addAdminUser starts");
			return resp;
		}
		
/*
 * edit Macfos	
 	
 */
		@SuppressWarnings("unchecked")
		@GetMapping("mackfocs-organization-edit")
		public @ResponseBody JsonResponse<MacfosNewModel> getAllMacfosEdit(@RequestParam String schemeId,
				HttpSession session) {
			
			logger.info("Method : getAllMacfosEdit starts");

			JsonResponse<MacfosNewModel> jsonResponse = new JsonResponse<MacfosNewModel>();
			try {
				jsonResponse = restTemplate.getForObject(env.getAdminorganizationUrl() + "rest-getlMacfosEdis?id=" + schemeId,
						JsonResponse.class);

			} catch (RestClientException e) {
				e.printStackTrace();
			}

			ObjectMapper mapper = new ObjectMapper();

			MacfosNewModel reimModel = mapper.convertValue(jsonResponse.getBody(),
					new TypeReference<MacfosNewModel>() {
					});
		
			jsonResponse.setBody(reimModel);
			if (jsonResponse.getMessage() != null && jsonResponse.getMessage() != "") {
				jsonResponse.setCode(jsonResponse.getMessage());
				jsonResponse.setMessage("Unsuccess");

			} else {
				jsonResponse.setMessage("Success");
			}

			logger.info("Method : getAllMacfosEdit ends");
			return jsonResponse;
		}	
		
}
