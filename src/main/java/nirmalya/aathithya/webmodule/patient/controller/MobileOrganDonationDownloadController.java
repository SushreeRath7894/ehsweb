package nirmalya.aathithya.webmodule.patient.controller;

import java.util.ArrayList;
import java.util.Base64;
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
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import nirmalya.aathithya.webmodule.common.utils.DropDownModel;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.patient.model.OrganDonationModel;

@Controller
@RequestMapping(value = { "user/" })
public class MobileOrganDonationDownloadController {
Logger logger = LoggerFactory.getLogger(MobileOrganDonationDownloadController.class);
	
	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;
	
	@SuppressWarnings("unchecked")
	@GetMapping("mobile-organ-donation-pdf-download")
	public String organDonationDownload(Model model, HttpSession session, @RequestParam String id) {
		logger.info("Method : organDonationDownload starts");
		OrganDonationModel organDetails = new OrganDonationModel();
		
		byte[] encodeByte = Base64.getDecoder().decode(id.getBytes());
		String userId = (new String(encodeByte));
		
		logger.info("Main==="+userId);
		try {
			OrganDonationModel title = restTemplate
					.getForObject(env.getUserUrl() + "rest-organdonation-pdf?id=" + userId, OrganDonationModel.class);
			organDetails = title;
			model.addAttribute("organDetails", organDetails);

		} catch (RestClientException e) {
			e.printStackTrace();
		}
		
		JsonResponse<List<OrganDonationModel>> jsonResponse = new JsonResponse<List<OrganDonationModel>>();
		try {
			jsonResponse = restTemplate.getForObject(env.getUserUrl() + "rest-viewOrganDonationWitness?id=" + userId,
					JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();
			List<OrganDonationModel> organDonationModel = mapper.convertValue(jsonResponse.getBody(),
					new TypeReference<List<OrganDonationModel>>() {
					});

			model.addAttribute("wittnessList", organDonationModel);

		} catch (Exception e) {
			e.printStackTrace();
		}

		// organ list starts
		JsonResponse<List<Object>> resp1 = new JsonResponse<List<Object>>();

		try {

			resp1 = restTemplate.getForObject(env.getUserUrl() + "get-organ-list-web", JsonResponse.class);

			ObjectMapper mapper1 = new ObjectMapper();
			organDetails.setOrganList(mapper1.convertValue(resp1.getBody(), new TypeReference<List<Object>>() {
			}));
			model.addAttribute("totalorganList", organDetails.getOrganList());
		} catch (Exception e) {
			e.printStackTrace();
		}

		JsonResponse<List<DropDownModel>> resp = new JsonResponse<List<DropDownModel>>();
		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "get-getOrganLists-web?id=" + userId,
					JsonResponse.class);

			ObjectMapper mapper = new ObjectMapper();

			List<DropDownModel> organList = mapper.convertValue(resp.getBody(),
					new TypeReference<List<DropDownModel>>() {
					});
			List<String> datalist = new ArrayList<String>();
			for (DropDownModel m : organList) {
				datalist.add(m.getKey());
			}
			model.addAttribute("organList", datalist);
		} catch (Exception e) {
			e.printStackTrace();
		}
		// organ list ends

		// tissue list starts
		// total tissue list
		JsonResponse<List<Object>> resptissuelist = new JsonResponse<List<Object>>();
		try {

			resptissuelist = restTemplate.getForObject(env.getUserUrl() + "get-tissue-list-web", JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();
		organDetails
				.setTissueLists(mapper.convertValue(resptissuelist.getBody(), new TypeReference<List<DropDownModel>>() {
				}));
		model.addAttribute("totaltissueList", organDetails.getTissueLists());

		// selected tissue list
		JsonResponse<List<Object>> resp3 = new JsonResponse<List<Object>>();
		try {
			resp3 = restTemplate.getForObject(env.getUserUrl() + "get-getTissueLists-web?id=" + userId,
					JsonResponse.class);
			ObjectMapper mappertissue = new ObjectMapper();
			List<DropDownModel> tissueList = mappertissue.convertValue(resp3.getBody(),
					new TypeReference<List<DropDownModel>>() {
					});
			List<String> datalist = new ArrayList<String>();
			for (DropDownModel m : tissueList) {
				datalist.add(m.getKey());
			}
			model.addAttribute("tissueList", datalist);
		} catch (Exception e) {
			e.printStackTrace();
		}
		// tissue list ends
		logger.info("Method : getOrganDonationPdf ends");
		System.out.println("daaaaaaaaataa------------"+model);
		model.addAttribute("userid", userId);

		logger.info("Method : organDonationDownload ends");
		return "patient/view-organ-donation-pdf-download";
	}
}
