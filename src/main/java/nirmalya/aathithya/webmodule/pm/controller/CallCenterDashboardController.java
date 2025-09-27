package nirmalya.aathithya.webmodule.pm.controller;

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
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import nirmalya.aathithya.webmodule.common.utils.DropDownModel;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.FileUpload;

@Controller
@RequestMapping(value = "pm/")
public class CallCenterDashboardController {
	Logger logger = LoggerFactory.getLogger(CallCenterDashboardController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	@Autowired
	FileUpload fileUpload;
	
	@GetMapping("/call-canter-dashboard")
	public String callCenterDashboard(Model model, HttpSession session) {

		logger.info("Method : healthCheckUpHighRisk starts");
		
		String userId1 = (String) session.getAttribute("USER_ID");
		System.out.println("pMDashboardModel@@@@@@@" + userId1);
		try {
			DropDownModel[] region = restTemplate.getForObject(env.getPmUrl() + "rest-pmDashboardgetId?id=" + userId1,
					DropDownModel[].class);
			List<DropDownModel> pMDashboardModel = Arrays.asList(region);
			model.addAttribute("pMDashboardModel", pMDashboardModel);
			System.out.println("pMDashboardModel@@@@@@@" + pMDashboardModel);
			model.addAttribute("name", pMDashboardModel.get(0).getName());
			model.addAttribute("code", pMDashboardModel.get(0).getCode());
			model.addAttribute("image", pMDashboardModel.get(0).getImage());
			model.addAttribute("language", pMDashboardModel.get(0).getLanguage());
		} catch (RestClientException e) { // TODO Auto-generated catch block
			e.printStackTrace();
		}
		 
	
		logger.info("Method : healthCheckUpHighRisk ends");
		return "pm/callCenterDashboard";

	}
}
