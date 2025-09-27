package nirmalya.aathithya.webmodule.chemist.controller;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import nirmalya.aathithya.webmodule.common.utils.DropDownModel;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.FileUpload;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.syndicate.controller.SyndicateMyAccountController;

@Controller
@RequestMapping(value = { "chemist/" })
public class ChemistMyAccountController {
	Logger logger = LoggerFactory.getLogger(SyndicateMyAccountController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	@Autowired
	FileUpload fileUpload;
	

	@Autowired
	PasswordEncoder passEncoder;
	
	@GetMapping("my-chemist-account")
	public String chemistMyAccount(Model model, HttpSession session) {

		logger.info("Method : chemistMyAccount starts");
		
		logger.info("Method : chemistMyAccount ends");
		return "chemist/myAccount";
	}
	
	@SuppressWarnings("unchecked")
	@PostMapping("/my-chemist-account-chemist-reset-password")
	public @ResponseBody JsonResponse<Object> saveNewPassword(HttpSession session,
			@RequestBody DropDownModel dropDownModel) {
		logger.info("Method : saveResetPassword starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();
		String mob = "";
			mob = (String) session.getAttribute("USER_MOBILE");
			dropDownModel.setKey(mob);
			String pass = "";
			pass = (String) session.getAttribute("USER_PASSWORD");
		try {
			if (passEncoder.matches(dropDownModel.getName(), pass)) {

			resp = restTemplate.postForObject(env.getApiUrl() + "change-password", dropDownModel, JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();

			DropDownModel seat = mapper.convertValue(resp.getBody(), new TypeReference<DropDownModel>() {
			});
			resp.setBody(seat);
		} else {
			resp.setCode("failed");
			resp.setMessage("Old Passsword not matched");
		}
		} catch (Exception e) {

			logger.error(e.getMessage());
		}
		logger.info("Method : saveResetPassword ends");
	
		return resp;
	}
}
