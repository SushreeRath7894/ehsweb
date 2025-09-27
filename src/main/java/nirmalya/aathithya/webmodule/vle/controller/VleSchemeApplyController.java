package nirmalya.aathithya.webmodule.vle.controller;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import nirmalya.aathithya.webmodule.adminorganization.model.MacfosNewModel;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
@Controller
@RequestMapping(value = { "vle/" })
public class VleSchemeApplyController {
	Logger logger = LoggerFactory.getLogger(VleSchemeApplyController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;
	/*
	 * Get Mapping for view-my-patient'
	 */

	@GetMapping("view-scheme-apply")
	public String viewMyPatient(Model model, HttpSession session) {

		logger.info("Method : viewMyScheme starts");

		
		logger.info("Method : viewMyScheme ends");
		return "vle/schemeApply";
	}
	
	@SuppressWarnings("unchecked")
	@GetMapping("view-scheme-apply-scheme-list")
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

		logger.info("Method :getAllmackfocsView ends"+resp.getBody());
		return resp.getBody();
	}
}
