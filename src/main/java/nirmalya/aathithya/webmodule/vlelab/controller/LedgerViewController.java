package nirmalya.aathithya.webmodule.vlelab.controller;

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
@RequestMapping(value = { "vlelab/" })
public class LedgerViewController {
	Logger logger = LoggerFactory.getLogger(LedgerViewController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;
	

	/*
	 * Get Mapping for view-my-patient'
	 */

	@GetMapping("ledger-view")
	public String vleLedger(Model model, HttpSession session) {

		logger.info("Method : vleDashboard starts");
	
		
		logger.info("Method : vleDashboard ends");
		return "vlelab/ledger-view";
	}
	

	/*
	 * VIEW Ledger list
	 */

	@SuppressWarnings("unchecked")
	@GetMapping("ledger-view-list-through-ajax")
	public @ResponseBody List<VleLedgerModel> getAllLedgerList(HttpSession session) {

		logger.info("Method :getAllLedgerList starts");

		JsonResponse<List<VleLedgerModel>> resp = new JsonResponse<List<VleLedgerModel>>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			logger.info("userId"+userId);
			resp = restTemplate.getForObject(
					env.getVlelabUrl() + "rest-getAllLedgerList-vlelab?id=" + userId,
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

		logger.info("Method :getAllLedgerList ends"+resp.getBody());
		return resp.getBody();
	}
	
	/*
	 * VIEW Ledger Details
	 */

	@SuppressWarnings("unchecked")
	@GetMapping("ledger-view-list-details-lab")
	public @ResponseBody List<VleLedgerModel> getledgerDetails(@RequestParam String id,HttpSession session,@RequestParam String patientId) {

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
	///ledger view controller lab
	
		@SuppressWarnings("unchecked")
		@GetMapping("ledger-view-transaction-list-vlelabs")
		public @ResponseBody List<VleLedgerModel> gettransactionledgerview(@RequestParam String fromDate,
				@RequestParam String toDate, HttpSession session) {

			logger.info("Method :gettransactionledgerview starts");

			JsonResponse<List<VleLedgerModel>> resp = new JsonResponse<List<VleLedgerModel>>();
			String userId =  (String) session.getAttribute("USER_ID");
			try {
				logger.info("userId"+userId);
				
				resp = restTemplate.getForObject(env.getVlelabUrl() + "rest-transaction-ledgervlelab?fromDate=" + fromDate + 
						 "&toDate=" + toDate +"&userId="+userId, JsonResponse.class);
			} catch (Exception e) {
				e.printStackTrace();
			}
			System.out.println("===>>>>>"+resp);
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

			logger.info("Method :gettransactionledgerview ends"+resp.getBody());
			System.out.println("#############################resp"+resp);
			return resp.getBody();
		}
}
