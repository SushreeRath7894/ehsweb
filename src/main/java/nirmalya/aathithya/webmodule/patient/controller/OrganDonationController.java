package nirmalya.aathithya.webmodule.patient.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.io.IOUtils;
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

import nirmalya.aathithya.webmodule.common.utils.DateFormatter;
import nirmalya.aathithya.webmodule.common.utils.DropDownModel;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.common.utils.PdfGeneratatorUtil;
import nirmalya.aathithya.webmodule.patient.model.OrganDonationModel;

@Controller
@RequestMapping(value = "user/")
public class OrganDonationController {
	Logger logger = LoggerFactory.getLogger(OrganDonationController.class);
	@Autowired
	RestTemplate restTemplate;
	@Autowired
	EnvironmentVaribles env;
	@Autowired
	PdfGeneratatorUtil pdfGeneratorUtil;
	@GetMapping(value = "patient-organ-donation")
	public String getOrganDonationPage(HttpSession session, Model model) {
		logger.info("Method : getOrganDonationPage starts");
		String userId = (String) session.getAttribute("USER_ID");

		/** For Blood Group DropDown **/
		try {
			DropDownModel[] bloodGroup = restTemplate.getForObject(env.getUserUrl() + "get-bloogGroup-list",
					DropDownModel[].class);
			List<DropDownModel> bloodGroupList = Arrays.asList(bloodGroup);
			model.addAttribute("bloodGroupList", bloodGroupList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		/** For Relation DropDown **/
		try {
			DropDownModel[] relation = restTemplate.getForObject(env.getUserUrl() + "get-relation-list",
					DropDownModel[].class);
			List<DropDownModel> relationList = Arrays.asList(relation);
			model.addAttribute("relationList", relationList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		model.addAttribute("pId", userId);
		logger.info("Method : getOrganDonationPage ends");
		return "patient/patientOrganDonation";
	}

	/** For Organ List **/
	@SuppressWarnings("unchecked")

	@GetMapping("patient-organ-donation-organ-list")
	public @ResponseBody List<Object> getOrganList(HttpSession session) {

		logger.info("Method :getOrganList starts");

		JsonResponse<List<Object>> resp = new JsonResponse<List<Object>>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "get-organ-list-web", JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<Object> organList = mapper.convertValue(resp.getBody(), new TypeReference<List<Object>>() {
		});

		resp.setBody(organList);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}
		logger.info("Method :getOrganList ends");
		return resp.getBody();
	}

	/** For Organ List **/
	@SuppressWarnings("unchecked")
	@GetMapping("patient-organ-donation-tissue-list")
	public @ResponseBody List<Object> getTissueList(HttpSession session) {

		logger.info("Method :getTissueList starts");

		JsonResponse<List<Object>> resp = new JsonResponse<List<Object>>();

		try {

			resp = restTemplate.getForObject(env.getUserUrl() + "get-tissue-list-web", JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<Object> organList = mapper.convertValue(resp.getBody(), new TypeReference<List<Object>>() {
		});

		resp.setBody(organList);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}
		logger.info("Method :getTissueList ends");
		return resp.getBody();
	}

	/* save organdonorlist */
	@SuppressWarnings("unchecked")
	@PostMapping("patient-organ-donation-save")
	@ResponseBody
	JsonResponse<OrganDonationModel> saveOrganDonorDetails(HttpSession session, Model model,
			@RequestBody OrganDonationModel organDonorModel) {
		logger.info("Method : saveOrganDonorDetails starts");

		JsonResponse<OrganDonationModel> response = new JsonResponse<OrganDonationModel>();
		String userId = "";
		String dateFormat = (String) session.getAttribute("DATEFORMAT");
		try {
			userId = (String) session.getAttribute("USER_ID");
			organDonorModel.setPatientId(userId);

			for (OrganDonationModel s : organDonorModel.getWitnessList()) {
				if (s.getDonorName() != null && s.getDonorName() != "") {
					s.setPatientId(userId);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		if (organDonorModel.getDob() != null && organDonorModel.getDob() != "") {
			organDonorModel.setDob(DateFormatter.inputDateFormat(organDonorModel.getDob(), dateFormat));
		}
		try {
			response = restTemplate.postForObject(env.getUserUrl() + "rest-add-organDonor", organDonorModel,
					JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		if (response.getMessage() != "" && response.getMessage() != null) {
			response.setCode(response.getMessage());
			response.setMessage("Unsuccess");
		} else {
			response.setMessage("Success");
		}
		logger.info("Method : saveOrganDonorDetails ends");
		return response;
	}

	@SuppressWarnings("unchecked")
	@GetMapping(value = "patient-organ-donation-pdf-download")
	public String getOrganDonationPdf(HttpSession session, Model model, @RequestParam String id) {
		logger.info("Method : getOrganDonationPdf starts");
		String userId = "";
		byte[] encodeByte1 = Base64.getDecoder().decode(id.getBytes());
		userId = (new String(encodeByte1));
		OrganDonationModel organDetails = new OrganDonationModel();
		try {

		} catch (Exception e) {
			e.printStackTrace();
		}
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
			System.out.println("wittnessList----"+organDonationModel);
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
		return "patient/view-organ-donation-pdf-download";
	}

	@SuppressWarnings("unchecked")

	@GetMapping("patient-organ-donation-organ-lists")
	public @ResponseBody JsonResponse<List<DropDownModel>> getOrganLists(HttpSession session) {

		logger.info("Method :getOrganLists starts");

		JsonResponse<List<DropDownModel>> resp = new JsonResponse<List<DropDownModel>>();
		String userId = "";
		try {

			userId = (String) session.getAttribute("USER_ID");

			resp = restTemplate.getForObject(env.getUserUrl() + "get-getOrganLists-web?id=" + userId,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}
		logger.info("Method :getOrganLists ends");
		return resp;
	}

	@SuppressWarnings("unchecked")

	@GetMapping("patient-organ-donation-tissue-lists")
	public @ResponseBody JsonResponse<List<Object>> getTissueLists(HttpSession session) {

		logger.info("Method :getTissueLists starts");

		JsonResponse<List<Object>> resp = new JsonResponse<List<Object>>();
		String userId = "";
		try {

			userId = (String) session.getAttribute("USER_ID");

			resp = restTemplate.getForObject(env.getUserUrl() + "get-getTissueLists-web?id=" + userId,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}
		logger.info("Method :getTissueLists ends");
		return resp;
	}

	@SuppressWarnings("unchecked")

	@GetMapping("patient-organ-donation-lists-view")
	public @ResponseBody JsonResponse<OrganDonationModel> viewOrganDonation(Model model, HttpSession session) {

		logger.info("Method : viewOrganDonation starts");

		JsonResponse<OrganDonationModel> jsonResponse = new JsonResponse<OrganDonationModel>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			jsonResponse = restTemplate.getForObject(env.getUserUrl() + "rest-viewOrganDonation?id=" + userId,
					JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();
			OrganDonationModel organDonationModel = mapper.convertValue(jsonResponse.getBody(),
					new TypeReference<OrganDonationModel>() {
					});

			jsonResponse.setBody(organDonationModel);

		} catch (Exception e) {
			e.printStackTrace();
		}

		if (jsonResponse.getMessage() != null && jsonResponse.getMessage() != "") {
			jsonResponse.setCode(jsonResponse.getMessage());
			jsonResponse.setMessage("Unsuccess");

		} else {
			jsonResponse.setMessage("Success");
		}
		logger.info("Method : viewOrganDonation ends");
		return jsonResponse;
	}

	@SuppressWarnings("unchecked")

	@GetMapping("patient-organ-donation-lists-witness")
	public @ResponseBody JsonResponse<List<OrganDonationModel>> viewOrganDonationWitness(Model model, HttpSession session) {

		logger.info("Method : viewOrganDonationWitness starts");

		JsonResponse<List<OrganDonationModel>> jsonResponse = new JsonResponse<List<OrganDonationModel>>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			jsonResponse = restTemplate.getForObject(env.getUserUrl() + "rest-viewOrganDonationWitness?id=" + userId,
					JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();
			List<OrganDonationModel> organDonationModel = mapper.convertValue(jsonResponse.getBody(),
					new TypeReference<List<OrganDonationModel>>() {
					});

			jsonResponse.setBody(organDonationModel);

		} catch (Exception e) {
			e.printStackTrace();
		}

		if (jsonResponse.getMessage() != null && jsonResponse.getMessage() != "") {
			jsonResponse.setCode(jsonResponse.getMessage());
			jsonResponse.setMessage("Unsuccess");

		} else {
			jsonResponse.setMessage("Success");
		}
		logger.info("Method : viewOrganDonationWitness ends");
		return jsonResponse;
	}

	@SuppressWarnings("unchecked")
	@GetMapping(value = "patient-organ-donation-card")
	public String getOrganDonationCardPdf(HttpSession session, Model model, @RequestParam String id) {
		logger.info("Method : getOrganDonationPdf starts");
		String userId = "";
		byte[] encodeByte1 = Base64.getDecoder().decode(id.getBytes());
		userId = (new String(encodeByte1));
		OrganDonationModel organDetails = new OrganDonationModel();
		try {

		} catch (Exception e) {
			e.printStackTrace();
		}
		// organ details
		try {
			OrganDonationModel title = restTemplate
					.getForObject(env.getUserUrl() + "rest-organdonation-pdf?id=" + userId, OrganDonationModel.class);
			organDetails = title;
			model.addAttribute("organDetails", organDetails);
				System.out.println("SS##########"+organDetails);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		JsonResponse<List<Object>> resp1 = new JsonResponse<List<Object>>();
		// total organ list
		try {
			resp1 = restTemplate.getForObject(env.getUserUrl() + "get-organ-list-web", JsonResponse.class);
			ObjectMapper mapper1 = new ObjectMapper();
			organDetails.setOrganList(mapper1.convertValue(resp1.getBody(), new TypeReference<List<Object>>() {
			}));
			model.addAttribute("totalorganList", organDetails.getOrganList());
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("resp11111------------------"+resp1);

		// selectged organ list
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
		System.out.println("organ------------------"+resp);
		// total tissue list
		JsonResponse<List<Object>> resptissuelist = new JsonResponse<List<Object>>();
		try {

			resptissuelist = restTemplate.getForObject(env.getUserUrl() + "get-tissue-list-web", JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("tissue------------------"+resptissuelist);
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
		System.out.println("resp333333333------------------"+resp3);
		logger.info("Method : getOrganDonationPdf ends");
		return "patient/organ-donation-card.html";
	}
	
	
	@SuppressWarnings("unchecked")
	@GetMapping(value = "patient-organ-donation-card-download")
	public void getOrganDonationCardPdfDownload(HttpSession session, HttpServletResponse response, @RequestParam String id) {
		logger.info("Method : getOrganDonationPdf starts");
		String userId = "";
		byte[] encodeByte1 = Base64.getDecoder().decode(id.getBytes());
		userId = (new String(encodeByte1));
		OrganDonationModel organDetails = new OrganDonationModel();
		try {

		} catch (Exception e) {
			e.printStackTrace();
		}
		Map<String, Object> data = new HashMap<String, Object>();
		
		String bg1 = env.getBaseURL()+"assets/eHealth/images/organ_cardback.jpg";
		String bg2 = env.getBaseURL()+"assets/eHealth/images/organ_card.jpg";

		data.put("bg1", bg1);
		data.put("bg2", bg2);
		
		logger.info("bg1"+bg1);
		logger.info("bg2"+bg2);
		// organ details
		try {
			OrganDonationModel title = restTemplate
					.getForObject(env.getUserUrl() + "rest-organdonation-pdf?id=" + userId, OrganDonationModel.class);
			organDetails = title;
			data.put("organDetails", organDetails);
				System.out.println("SS##########"+organDetails);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		JsonResponse<List<Object>> resp1 = new JsonResponse<List<Object>>();
		// total organ list
		try {
			resp1 = restTemplate.getForObject(env.getUserUrl() + "get-organ-list-web", JsonResponse.class);
			ObjectMapper mapper1 = new ObjectMapper();
			organDetails.setOrganList(mapper1.convertValue(resp1.getBody(), new TypeReference<List<Object>>() {
			}));
			data.put("totalorganList", organDetails.getOrganList());
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("resp11111------------------"+resp1);

		// selectged organ list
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
			data.put("organList", datalist);
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("organ------------------"+resp);
		// total tissue list
		JsonResponse<List<Object>> resptissuelist = new JsonResponse<List<Object>>();
		try {

			resptissuelist = restTemplate.getForObject(env.getUserUrl() + "get-tissue-list-web", JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("tissue------------------"+resptissuelist);
		ObjectMapper mapper = new ObjectMapper();
		organDetails
				.setTissueLists(mapper.convertValue(resptissuelist.getBody(), new TypeReference<List<DropDownModel>>() {
				}));
		data.put("totaltissueList", organDetails.getTissueLists());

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
			data.put("tissueList", datalist);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
		response.setContentType("application/pdf");
		response.setHeader("Content-disposition", "inline; filename=organcardpdf.pdf");
		File file;
		byte[] fileData = null;
		try {
			file = pdfGeneratorUtil.createPdf("patient/organcardpdf", data);
			InputStream in = new FileInputStream(file);
			fileData = IOUtils.toByteArray(in);
			response.setContentLength(fileData.length);
			response.getOutputStream().write(fileData);
			response.getOutputStream().flush();

		} catch (IOException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("resp333333333------------------"+resp3);
		logger.info("Method : getOrganDonationPdf ends");
	}
}
