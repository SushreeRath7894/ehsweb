package nirmalya.aathithya.webmodule.vleadmin.controller;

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

import nirmalya.aathithya.webmodule.adminorganization.model.MacfosNewModel;
import nirmalya.aathithya.webmodule.common.utils.DropDownModel;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.vleadmin.model.AssignSchemeToVleModel;
import nirmalya.aathithya.webmodule.vleadmin.model.VleListModel;

@Controller
@RequestMapping(value = { "vleadmin/" })
public class AssignSchemeToVleController {
	Logger logger = LoggerFactory.getLogger(AssignSchemeToVleController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;
	
	@GetMapping("schemeto-vle-assign")
	public String viewMyPatient(Model model, HttpSession session) {

		logger.info("Method : viewMyScheme starts");

		// drop down for country list
		try {
			DropDownModel[] country = restTemplate.getForObject(env.getUserUrl() + "getCountryLists",
					DropDownModel[].class);
			List<DropDownModel> countryList = Arrays.asList(country);
			model.addAttribute("countryList", countryList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : viewMyScheme ends");
		return "vleadmin/assign-schemeto-vle";
	}
	

	// dropdown for state list

			@SuppressWarnings("unchecked")

			@GetMapping(value = { "/schemeto-vle-assign-getStateList" })
			public @ResponseBody JsonResponse<Object> getStateList(@RequestParam Integer country) {
				logger.info("Method : getStateList starts");
				JsonResponse<Object> res = new JsonResponse<Object>();
				try {
					res = restTemplate.getForObject(env.getSyndicateUrl() + "rest-getStateList-syndicate?id=" + country, JsonResponse.class);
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

			@GetMapping(value = { "schemeto-vle-assign-getDistList" })
			public @ResponseBody JsonResponse<Object> getDistLists(@RequestParam String state) {
				logger.info("Method : getDistList starts");
				JsonResponse<Object> res = new JsonResponse<Object>();
				try {
					res = restTemplate.getForObject(env.getSyndicateUrl() + "rest-getDistList-syndicate?state=" + state, JsonResponse.class);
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
			
			// dropdown for City list

			@SuppressWarnings("unchecked")

			@GetMapping(value = { "schemeto-vle-assign-getCityList" })
			public @ResponseBody JsonResponse<Object> getCityList(@RequestParam String dist) {
				logger.info("Method : getCityList starts");
				JsonResponse<Object> res = new JsonResponse<Object>();
				try {
					res = restTemplate.getForObject(env.getSyndicateUrl() + "rest-getCityList-syndicate?dist=" + dist, JsonResponse.class);
				} catch (Exception e) {
					e.printStackTrace();
				}
				if (res.getMessage() != null) {
					res.setCode(res.getMessage());
					res.setMessage("Unsuccess");
				} else {
					res.setMessage("success");
				}
				logger.info("Method : getCityList ends");
				return res;

			}
			
			@SuppressWarnings("unchecked")
			@GetMapping("schemeto-vle-assign-scheme-list")
			public @ResponseBody List<MacfosNewModel> getAllmackfocsView(HttpSession session) {

				logger.info("Method :getAllmackfocsView starts");

				JsonResponse<List<MacfosNewModel>> resp = new JsonResponse<List<MacfosNewModel>>();
			
				try {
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

				logger.info("Method :getAllmackfocsView ends"+resp.getBody());
				return resp.getBody();
			}
			
			@SuppressWarnings("unchecked")

			@PostMapping("schemeto-vle-assign-add")
			public @ResponseBody JsonResponse<Object> addAssignVle(@RequestBody List<AssignSchemeToVleModel> assignSchemeToVleModel,
					HttpSession session) {
				logger.info("Method : addAssignVle starts"+assignSchemeToVleModel);

				JsonResponse<Object> resp = new JsonResponse<Object>();

				String userId = "";

				try {
					userId = (String) session.getAttribute("USER_ID");
				} catch (Exception e) {
					e.printStackTrace();
				}
				for (AssignSchemeToVleModel a : assignSchemeToVleModel) {
					logger.info("AAAAA"+a);
					a.getCountryId();
					a.getStateId();
					a.getDistId();
					a.getCityId();
					a.getPin();
					a.getLocation();
				}
				try {

					resp = restTemplate.postForObject(env.getVleadminUrl() + "rest-addAssignVle", assignSchemeToVleModel, JsonResponse.class);

				} catch (RestClientException e) {
					e.printStackTrace();
				}

				if (resp.getMessage() != "" && resp.getMessage() != null) {
					resp.setCode(resp.getMessage());
					resp.setMessage("Unsuccess");
				} else {
					resp.setMessage("Success");
				}

				logger.info("Method : addAssignVle ends"+resp);
				return resp;
			}
			
			// Scheme to Vle List
			@SuppressWarnings("unchecked")
			@GetMapping("schemeto-vle-assign-list-view")
			public @ResponseBody List<AssignSchemeToVleModel> getSchemetoVleList(HttpSession session) {

				logger.info("Method :getSchemetoVleList starts");
				JsonResponse<List<AssignSchemeToVleModel>> resp = new JsonResponse<List<AssignSchemeToVleModel>>();
				try {
					resp = restTemplate.getForObject(env.getVleadminUrl() + "rest-getSchemetoVleList", JsonResponse.class);
				} catch (Exception e) {
					e.printStackTrace();
					logger.error("getSchemetoVleList" + e.getMessage());
				}
				ObjectMapper mapper = new ObjectMapper();

				List<AssignSchemeToVleModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
						new TypeReference<List<AssignSchemeToVleModel>>() {
						});

				resp.setBody(patientHistoryModel);
				if (resp.getMessage() != "" && resp.getMessage() != null) {
					resp.setCode(resp.getMessage());
					resp.setMessage("Unsuccess");
				} else {
					resp.setMessage("Success");
				}

				logger.info("Method :getSchemetoVleList ends" + resp.getBody());
				return resp.getBody();
			}
}
