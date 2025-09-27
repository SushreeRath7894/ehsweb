package nirmalya.aathithya.webmodule.bpo.controller;

import java.util.Arrays;
import java.util.Base64;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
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
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.bpo.model.BpoDashboardModel;
import nirmalya.aathithya.webmodule.user.model.UserRolesAndModuleIdModel;
@Controller
@RequestMapping(value = { "bpo/" })
public class BpoDashboardController {
	Logger logger = LoggerFactory.getLogger(BpoDashboardController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	@Autowired
	PasswordEncoder passwordEncoder;

	@Autowired
	UserRolesAndModuleIdModel userModel;
	
	@GetMapping("/bpo-dashboard")
	public String bpoDashboard(Model model, HttpSession session) {
		logger.info("Method : user starts");
		String userId1 = (String) session.getAttribute("USER_ID");
		try {
			BpoDashboardModel[] region = restTemplate.getForObject(env.getBpoUrl() + "dpostateIdGet?id=" + userId1,
					BpoDashboardModel[].class);
			List<BpoDashboardModel> dpostateIdGet = Arrays.asList(region);
			model.addAttribute("dpostateIdGet", dpostateIdGet);
			model.addAttribute("logo", dpostateIdGet.get(0).getLogo());
			model.addAttribute("cm", dpostateIdGet.get(0).getImage());
			model.addAttribute("dname", dpostateIdGet.get(0).getDname());
			model.addAttribute("dmName", dpostateIdGet.get(0).getDmName());
			model.addAttribute("countryId", dpostateIdGet.get(0).getCountryId());
			model.addAttribute("distName", dpostateIdGet.get(0).getDistName());
		} catch (RestClientException e) { // TODO Auto-generated catch block
			e.printStackTrace();
			logger.error("bpoDashboard:-  "+e.getMessage());
		}
				logger.info("Method : user ends");
		return "bpo/bpo-dashboard";
	}
	

	
	
	//Count test details
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "bpo-dashboard-count-testDetails" })
	public @ResponseBody JsonResponse<Object> getCountTestDetails(Model model, @RequestParam("district") String encodedistrict, HttpSession session) {

		logger.info("Method : getCountTestDetails starts");
		byte[] encodeByte1 = Base64.getDecoder().decode(encodedistrict.getBytes());

		String district = (new String(encodeByte1));
		
		JsonResponse<Object> resp = new JsonResponse<Object>();
		
		try {
			resp = restTemplate.getForObject(
					env.getBpoUrl() + "rest-count-TestDetailsbpo?district=" + district,
					JsonResponse.class);

		} catch (RestClientException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		if (resp.getMessage() != null && resp.getMessage() != "") {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("success");
		}
		logger.info("Method : getCountTestDetails ends"+resp);
		return resp;
	}
	
	
	@SuppressWarnings("unchecked")
	@GetMapping("bpo-dashboard-aggrid_view")
	public @ResponseBody List<BpoDashboardModel> getBpoAggrid(Model model,
			HttpSession session, @RequestParam String district) {

		logger.info("Method : getBpoAggrid starts");

		JsonResponse<List<BpoDashboardModel>> patientDetails = new JsonResponse<List<BpoDashboardModel>>();
	
		try {
		
			patientDetails =restTemplate.getForObject(env.getBpoUrl() + "rest-getBpoAggrid?district="+ district, JsonResponse.class);

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getBpoAggrid ends"+patientDetails.getBody());

		return patientDetails.getBody();
	}
	
	/*
	 * Organisation No autoSearch
	 */
	@SuppressWarnings("unchecked")
	@PostMapping(value = { "bpo-dashboard-organisation-autosearch" })
	public @ResponseBody JsonResponse<BpoDashboardModel> getOrganisationAutoSearch(Model model,
			@RequestBody String searchValue, BindingResult result) {
		logger.info("Method : getOrganisationAutoSearch starts");
		JsonResponse<BpoDashboardModel> res = new JsonResponse<BpoDashboardModel>();

		try {
			res = restTemplate.getForObject(env.getBpoUrl() + "rest-getOrganisationAutoSearch?id=" + searchValue,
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
		logger.info("Method : getOrganisationAutoSearch ends"+res);
		return res;
	}
	
	/*
	 * save patient Blood Request
	 */

	@SuppressWarnings("unchecked")
	@PostMapping("bpo-dashboard-save")
	public @ResponseBody JsonResponse<List<Object>> saveAgGrid(
			@RequestBody BpoDashboardModel bpoDashboardModel, HttpSession session) {
		logger.info("Method : saveAgGrid starts");
		JsonResponse<List<Object>> resp = new JsonResponse<List<Object>>();
		String userId = "";
		String dateFormat = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			dateFormat = (String) session.getAttribute("DATEFORMAT");
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (bpoDashboardModel.getDate() != null && bpoDashboardModel.getDate() != "") {
			bpoDashboardModel.setDate(DateFormatter.inputDateFormat(bpoDashboardModel.getDate(), dateFormat));
		}
		bpoDashboardModel.setUserId(userId);
		logger.info("userId"+userId);
		try {
			resp = restTemplate.postForObject(env.getBpoUrl() + "rest-saveAgGrid", bpoDashboardModel,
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

		logger.info("Method : saveAgGrid starts"+resp);
		return resp;
	}
	
	@SuppressWarnings("unchecked")
	@GetMapping("bpo-dashboard-view-detailss")
	public @ResponseBody List<BpoDashboardModel> getDashboardDetails(HttpSession session) {

		logger.info("Method : getDashboardDetails starts");

		JsonResponse<List<BpoDashboardModel>> response = new JsonResponse<List<BpoDashboardModel>>();
		String userId = "";
		try {
			String dateFormat = "";
			userId = (String) session.getAttribute("USER_ID");
			dateFormat = (String) session.getAttribute("DATEFORMAT");

			response = restTemplate.getForObject(env.getBpoUrl() + "rest-getDashboardDetails?id=" + userId,
					JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();

			List<BpoDashboardModel> gatPatientdetails = mapper.convertValue(response.getBody(),
					new TypeReference<List<BpoDashboardModel>>() {
					});

		
			response.setBody(gatPatientdetails);

		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : getDashboardDetails ends"+response.getBody());
		return response.getBody();
	}
	

	@SuppressWarnings("unchecked")
	@GetMapping("bpo-dashboard-view-details")
	public @ResponseBody List<BpoDashboardModel> getBpoDetails(Model model,
			HttpSession session) {

		logger.info("Method : getBpoAggrid starts");

		JsonResponse<List<BpoDashboardModel>> patientDetails = new JsonResponse<List<BpoDashboardModel>>();
	
		try {
		
			patientDetails =restTemplate.getForObject(env.getBpoUrl() + "rest-getBpoDetails", JsonResponse.class);

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : getBpoAggrid ends"+patientDetails.getBody());

		return patientDetails.getBody();
	}
	//view patient Info
	
			@SuppressWarnings("unchecked")

			@GetMapping("bpo-dashboard-patient-info")
			public @ResponseBody JsonResponse<BpoDashboardModel> viewcallpatientinfo(Model model, HttpSession session,@RequestParam String apptId) {

				logger.info("Method : editpatientnew starts");
				session.setAttribute("apptId", apptId);
				JsonResponse<BpoDashboardModel> jsonResponse = new JsonResponse<BpoDashboardModel>();
			
				try {
					
					jsonResponse = restTemplate.getForObject(env.getBpoUrl() + "rest-viewcallpatientinfo?id=" +apptId,
							JsonResponse.class);
					ObjectMapper mapper = new ObjectMapper();
					BpoDashboardModel customerNewModel = mapper.convertValue(jsonResponse.getBody(),
							new TypeReference<BpoDashboardModel>() {
							});
					
					
					jsonResponse.setBody(customerNewModel);
				} catch (Exception e) {
					e.printStackTrace();
				}

				if (jsonResponse.getMessage() != null && jsonResponse.getMessage() != "") {
					jsonResponse.setCode(jsonResponse.getMessage());
					jsonResponse.setMessage("Unsuccess");

				} else {
					jsonResponse.setMessage("Success");
				}

				logger.info("Method : viewcallpatientinfo ends");

				return jsonResponse;
			}	
			
			@SuppressWarnings("unchecked")
			@GetMapping("bpo-dashboard-patientwise-view")
			public @ResponseBody List<BpoDashboardModel> getPatientWiseView(Model model,
					HttpSession session,@RequestParam String apptId) {

				logger.info("Method : getBpoAggrid starts");
				session.setAttribute("apptId", apptId);
				JsonResponse<List<BpoDashboardModel>> patientDetails = new JsonResponse<List<BpoDashboardModel>>();
			
				try {
					patientDetails = restTemplate.getForObject(env.getBpoUrl() + "rest-getPatientWiseViews?id=" +apptId,
							JsonResponse.class);

				} catch (Exception e) {
					e.printStackTrace();
				}
				logger.info("Method : getBpoAggrid ends"+patientDetails.getBody());

				return patientDetails.getBody();
			}
}
