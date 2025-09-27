package nirmalya.aathithya.webmodule.vleadmin.controller;

import java.util.List;

import javax.servlet.http.HttpSession;
import java.util.Base64;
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

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.vleadmin.model.VleListModel;

@Controller
@RequestMapping(value = { "vleadmin/" })
public class VleAdminController {
	Logger logger = LoggerFactory.getLogger(VleAdminController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;
	/*
	 * Get Mapping for view-my-patient'
	 */

	@GetMapping("vle-list")
	public String viewMyPatient(Model model, HttpSession session) {

		logger.info("Method : viewMyScheme starts");

		logger.info("Method : viewMyScheme ends");
		return "vleadmin/vle_approve";
	}

//vle list	
	@SuppressWarnings("unchecked")
	@GetMapping("vle-list-view")
	public @ResponseBody List<VleListModel> getAllvleListView(HttpSession session) {

		logger.info("Method :getAllvleListView starts");
		JsonResponse<List<VleListModel>> resp = new JsonResponse<List<VleListModel>>();
		try {
			resp = restTemplate.getForObject(env.getVleadminUrl() + "rest-getAllvleListView", JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<VleListModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<VleListModel>>() {
				});

		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}
		logger.info("LISTTTT" + resp.getBody());
		logger.info("Method :getAllvleListView ends" + resp.getBody());
		return resp.getBody();
	}
//vle approve

	@SuppressWarnings("unchecked")

	@GetMapping(value = { "/vle-list-approve" })
	public @ResponseBody JsonResponse<Object> vleListApprove(@RequestParam String id, @RequestParam String status) {
		logger.info("Method : vleListApprove starts");
		JsonResponse<Object> res = new JsonResponse<Object>();

		String[] idList = id.split(",");

		String[] statusList = status.split(",");

		for (int i = 0; i < idList.length; i++) {

			try {
				byte[] encodeByte1 = Base64.getDecoder().decode(idList[i].getBytes());

				String pid = (new String(encodeByte1));

				res = restTemplate.getForObject(
						env.getVleadminUrl() + "update-vle-approve?id=" + pid + "&status=" + statusList[i],
						JsonResponse.class);

			} catch (RestClientException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

		if (res.getMessage() != "" && res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("Success");

		}

		logger.info("Method : sendReportSms ends");
		return res;
	}
//vle reject
	@SuppressWarnings("unchecked")

	@GetMapping(value = { "/vle-list-reject" })
	public @ResponseBody JsonResponse<Object> vleListReject(@RequestParam String id, @RequestParam String status) {
		logger.info("Method : vleListReject starts");
		JsonResponse<Object> res = new JsonResponse<Object>();

		String[] idList = id.split(",");

		String[] statusList = status.split(",");

		for (int i = 0; i < idList.length; i++) {

			try {
				byte[] encodeByte1 = Base64.getDecoder().decode(idList[i].getBytes());

				String pid = (new String(encodeByte1));

				res = restTemplate.getForObject(
						env.getVleadminUrl() + "update-vle-reject?id=" + pid + "&status=" + statusList[i],
						JsonResponse.class);

			} catch (RestClientException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

		if (res.getMessage() != "" && res.getMessage() != null) {
			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("Success");

		}

		logger.info("Method : vleListReject ends");
		return res;
	}

}
