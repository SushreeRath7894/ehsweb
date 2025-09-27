package nirmalya.aathithya.webmodule.syndicate.controller;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.client.RestTemplate;

import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.FileUpload;

@Controller
@RequestMapping(value = { "syndicate/" })
public class SyndicateDashboardController {
	Logger logger = LoggerFactory.getLogger(SyndicateWalkinUserController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	@Autowired
	FileUpload fileUpload;
	
	@GetMapping("view-syndicate-dashboard")
	public String viewWalkinUser(Model model, HttpSession session) {
		logger.info("Method : viewWalkinUser starts");
		
		logger.info("Method : viewWalkinUser ends");
		return "syndicate/syndicateDashboard";
	}
}
