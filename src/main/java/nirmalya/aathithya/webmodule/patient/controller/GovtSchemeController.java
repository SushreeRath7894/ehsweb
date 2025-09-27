package nirmalya.aathithya.webmodule.patient.controller;

import java.util.Arrays;
import java.util.Base64;
import java.util.List;
import java.util.Map;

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

import nirmalya.aathithya.webmodule.common.utils.DropDownModel;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.FileUpload;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.dropdown.DropdownService;

@Controller
@RequestMapping(value = { "user/" })
public class GovtSchemeController {
	Logger logger = LoggerFactory.getLogger(GovtSchemeController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	@Autowired
	FileUpload fileUpload;
	/*
	 * Get Mapping for view-patient-insurance
	 */

	@GetMapping("govt-scheme")
	public String viewPatientInsurance(Model model, HttpSession session) {

		logger.info("Method : viewPatientInsurance starts");

		try {
			DropDownModel[] country = restTemplate.getForObject(env.getUserUrl() + "getCountryLists-govtscheme",
					DropDownModel[].class);
			List<DropDownModel> countryList = Arrays.asList(country);
			model.addAttribute("countryList", countryList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		logger.info("Method : viewPatientInsurance ends");
		return "patient/govtScheme";
	}

	// dropdown for state list

	@SuppressWarnings("unchecked")

	@GetMapping(value = { "govt-scheme-getStateList" })
	public @ResponseBody JsonResponse<Object> getStateList(@RequestParam Integer country) {
		logger.info("Method : getStateList starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-getStateList-govtscheme?id=" + country,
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

	// dropdown for City list

	@SuppressWarnings("unchecked")

	@GetMapping(value = { "govt-scheme-search-list" })
	public @ResponseBody JsonResponse<Object> getSearchScheme(@RequestParam String country,
			@RequestParam String state) {
		logger.info("Method : getSearchScheme starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {

			res = restTemplate.getForObject(
					"http://api.ehealthsystem.com/nirmalyaRest/api/view-government-scheme-list?country=" + country +"&state="+state,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		/*
		 * if (res.getMessage() != null) { res.setCode(res.getMessage());
		 * res.setMessage("Unsuccess"); } else { res.setMessage("success"); }
		 */
		logger.info("Method : getSearchScheme ends");
		return res;

	}

	@GetMapping("govt-scheme-content")
	public String viewGovtScheme(Model model, HttpSession session, @RequestParam String id) {
		logger.info("Method : viewGovtScheme starts");
		byte[] encodeByte = Base64.getDecoder().decode(id.getBytes());
		String id1 = (new String(encodeByte));

		try {
			DropDownModel[] country = restTemplate.getForObject(env.getUserUrl() + "govt-scheme-content?id=" + id1,
					DropDownModel[].class);
			List<DropDownModel> countryList = Arrays.asList(country);
			model.addAttribute("countryList", countryList);
			logger.info("viewGovtScheme: " + countryList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		logger.info("Method : viewGovtScheme ends");
		return "patient/govtSchemeContent";
	}
}
