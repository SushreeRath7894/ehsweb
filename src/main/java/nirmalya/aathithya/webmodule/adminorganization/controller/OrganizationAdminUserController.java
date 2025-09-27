package nirmalya.aathithya.webmodule.adminorganization.controller;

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

import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.adminorganization.model.AdminUserModel;
@Controller
@RequestMapping(value = { "adminorganization/" })
public class OrganizationAdminUserController {
	Logger logger = LoggerFactory.getLogger(OrganizationAdminUserController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;
	//Function for Admin User
	
			@GetMapping("/useradmin")
			public String adminUser(Model model, HttpSession session) {
				logger.info("Method : user starts");

				
				logger.info("Method : user ends");
				return "adminorganization/admin_User";
			}
			
			
			/*
			 * VIEW Admin User
			 */

			@SuppressWarnings("unchecked")
			@GetMapping("useradmin-organization-view-allorganization-through-ajax")
			public @ResponseBody List<AdminUserModel> getAllorganizationView(HttpSession session) {

				logger.info("Method :getAllorganizationView starts");

				JsonResponse<List<AdminUserModel>> resp = new JsonResponse<List<AdminUserModel>>();
				//String userId = "";
				try {
					//userId = (String) session.getAttribute("USER_ID");
					resp = restTemplate.getForObject(env.getAdminorganizationUrl() + "rest-getorganizationViewData", JsonResponse.class);
				} catch (Exception e) {
					e.printStackTrace();
				}
				ObjectMapper mapper = new ObjectMapper();

				List<AdminUserModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
						new TypeReference<List<AdminUserModel>>() {
						});
				

				resp.setBody(patientHistoryModel);
				if (resp.getMessage() != "" && resp.getMessage() != null) {
					resp.setCode(resp.getMessage());
					resp.setMessage("Unsuccess");
				} else {
					resp.setMessage("Success");
				}

				logger.info("Method :getAllorganizationView ends");
				return resp.getBody();
			}
			
			@SuppressWarnings("unchecked")
			@GetMapping("useradmin-organization-edit-allorganization")
			public @ResponseBody JsonResponse<AdminUserModel> getAllOrganizationEdit(@RequestParam String id,
					HttpSession session) {
				logger.info("Method : getAllOrganizationEdit starts");

				JsonResponse<AdminUserModel> jsonResponse = new JsonResponse<AdminUserModel>();

				try {
					jsonResponse = restTemplate.getForObject(env.getAdminorganizationUrl() + "rest-getAllOrganizationEdit?id=" + id,
							JsonResponse.class);

				} catch (RestClientException e) {
					e.printStackTrace();
				}

				ObjectMapper mapper = new ObjectMapper();

				AdminUserModel reimModel = mapper.convertValue(jsonResponse.getBody(),
						new TypeReference<AdminUserModel>() {
						});
			
				jsonResponse.setBody(reimModel);
				if (jsonResponse.getMessage() != null && jsonResponse.getMessage() != "") {
					jsonResponse.setCode(jsonResponse.getMessage());
					jsonResponse.setMessage("Unsuccess");

				} else {
					jsonResponse.setMessage("Success");
				}

				logger.info("Method : getAllOrganizationEdit ends");
				return jsonResponse;
			}
			
			/*
			 * Modify  Organization
			 */
			
			@SuppressWarnings("unchecked")
			@PostMapping("useradmin-organization-modify")
			public @ResponseBody JsonResponse<Object> addAdminUser(
					@RequestBody AdminUserModel lifeHistoryModel, HttpSession session) {
				logger.info("Method : addAdminUser starts");
				JsonResponse<Object> resp = new JsonResponse<Object>();
				
				try {
					resp = restTemplate.postForObject(env.getAdminorganizationUrl() + "addAdminUserModify", lifeHistoryModel,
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
				logger.info("Method : addAdminUser starts");
				return resp;
			}
}
