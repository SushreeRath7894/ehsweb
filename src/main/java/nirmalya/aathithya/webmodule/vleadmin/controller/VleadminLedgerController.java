package nirmalya.aathithya.webmodule.vleadmin.controller;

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
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.vle.controller.LedgerController;
import nirmalya.aathithya.webmodule.vlelab.model.VleLedgerModel;

@Controller
@RequestMapping(value = { "vleadmin/" })
public class VleadminLedgerController {
	Logger logger = LoggerFactory.getLogger(VleadminLedgerController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;
	
	/*
	 * Get Mapping for view-my-patient'
	 */

	@GetMapping("vleadmin-ledger-list")
	public String vleLedger(Model model, HttpSession session) {

		logger.info("Method : vleDashboard starts");
	
		
		logger.info("Method : vleDashboard ends");
		return "vleadmin/ledger";
	}
	
	/*
	 * VIEW Ledger list
	 */

	@SuppressWarnings("unchecked")
	@GetMapping("vleadmin-ledger-list-through-ajax")
	public @ResponseBody List<VleLedgerModel> getAllLedgerList(HttpSession session,Model model) {

		logger.info("Method :getAllLedgerList starts");

		JsonResponse<List<VleLedgerModel>> resp = new JsonResponse<List<VleLedgerModel>>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			logger.info("userId"+userId);
			resp = restTemplate.getForObject(
					env.getVleadminUrl() + "rest-getAllLedgerList-admin?id=" + userId,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<VleLedgerModel> vleLedgerModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<VleLedgerModel>>() {
				});
		resp.setBody(vleLedgerModel);
		int count = 0;
		for (VleLedgerModel m : vleLedgerModel) {
			count++;
			m.setSlNumber(count);
			
		}
		
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}
		logger.info("Method :getAllLedgerList ends"+resp.getBody());
		return resp.getBody();
	}
	
	/*
	 * VIEW Ledger Details
	 */

	@SuppressWarnings("unchecked")
	@GetMapping("vleadmin-ledger-list-details")
	public @ResponseBody List<VleLedgerModel> getledgerDetails(@RequestParam String id, @RequestParam String patientId,
			HttpSession session) {

		logger.info("Method :getledgerDetails starts");

		JsonResponse<List<VleLedgerModel>> resp = new JsonResponse<List<VleLedgerModel>>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			logger.info("userId"+userId);
			resp = restTemplate.getForObject(
					env.getVleadminUrl() + "rest-getledgerDetailsAdmin?id=" + id+ "&patientId="+patientId,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<VleLedgerModel> vleLedgerModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<VleLedgerModel>>() {
				});
	
		int count = 0;
		for (VleLedgerModel m : vleLedgerModel) {
			count++;
			m.setSlNumber(count);
			
		}
		resp.setBody(vleLedgerModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :getledgerDetails ends"+resp.getBody());
		return resp.getBody();
	}
	
	//serach for form date to to date
	
	@SuppressWarnings("unchecked")
	@GetMapping("vleadmin-ledger-list-transaction-details-aggrid")
	public @ResponseBody List<VleLedgerModel> gettransactionvleadminlist(@RequestParam String fromDate,
			@RequestParam String toDate, HttpSession session) {

		logger.info("Method :gettransactionvleadminlist starts");

		JsonResponse<List<VleLedgerModel>> resp = new JsonResponse<List<VleLedgerModel>>();
		
		try {
		
			resp = restTemplate.getForObject(env.getVleadminUrl() + "rest-transaction-vleadmin-list?fromDate=" + fromDate + 
					 "&toDate=" + toDate, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		ObjectMapper mapper = new ObjectMapper();

		List<VleLedgerModel> vleLedgerModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<VleLedgerModel>>() {
				});
	
		int count = 0;
		for (VleLedgerModel m : vleLedgerModel) {
			count++;
			m.setSlNumber(count);
			
		}
		resp.setBody(vleLedgerModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :gettransactionvleadminlist ends"+resp.getBody());
		return resp.getBody();
	}
}
