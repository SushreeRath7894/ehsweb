package nirmalya.aathithya.webmodule.patient.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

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
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import nirmalya.aathithya.webmodule.common.utils.DateFormatter;
import nirmalya.aathithya.webmodule.common.utils.DropDownModel;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.FileUpload;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.patient.model.HealthTipsModel;
import nirmalya.aathithya.webmodule.patient.model.HealthTipsModel;

@Controller
@RequestMapping(value = { "user/" })
public class HealthTipsController {
	Logger logger = LoggerFactory.getLogger(HealthTipsController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;
	
	@Autowired
	FileUpload fileUpload;
	
	/*
	 * Get Mapping for view-patient-insurance
	 */
	

	@GetMapping("health-tips")
	public String HealthTips(Model model, HttpSession session) {

		logger.info("Method : HealthTips starts");
		

		logger.info("Method : HealthTips ends");
		return "patient/health_tips_admin";
	}
	
	/*
	 * save image
	 */
	
	@PostMapping("health-tips-upload-file")
	public @ResponseBody JsonResponse<Object> uploadFile(@RequestParam("file") MultipartFile inputFile,
			HttpSession session) {
		logger.info("Method : uploadFile controller function 'post-mapping' starts");
		System.out.println("MultipartFile"+inputFile);
		JsonResponse<Object> response = new JsonResponse<Object>();

		try {
			response.setMessage(inputFile.getOriginalFilename());
			session.setAttribute("file", inputFile);

			logger.info(" addHealthTips -------------"+session.getAttribute("file"));
			
		} catch (RestClientException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		logger.info("Method : uploadFile controller function 'post-mapping' ends");
		System.out.println("img"+response);
		return response;
	}
	private String saveAllImage(byte[] imageBytes, String ext) {
		logger.info("Method : saveAllImage starts");

		String imageName = null;

		try {

			if (imageBytes != null) {
				long nowTime = new Date().getTime();
				if (ext.contentEquals("jpeg")) {
					imageName = nowTime + ".jpg";
				} else {
					imageName = nowTime + "." + ext;
				}

			}

			Path path = Paths.get(env.getDocumentUpload() + imageName);
			if (imageBytes != null) {
				Files.write(path, imageBytes);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : saveAllImage ends");
		return imageName;
		
	}

	/*
	 * addHealthTips
	 */
	@SuppressWarnings("unchecked")
	@PostMapping("health-tips-add")
	public @ResponseBody JsonResponse<Object> addHealthTips(Model model, HttpSession session,

			@RequestBody HealthTipsModel model1) {

		logger.info("Method : addHealthTips starts"+model1);

		JsonResponse<Object> resp = new JsonResponse<Object>();
		String userId = "";
		String orgName = "";
		MultipartFile inputFile = (MultipartFile) session.getAttribute("file");
		logger.info(" addHealthTips -------------"+session.getAttribute("file"));
		byte[] bytes;
		String imageName = null;

		if (inputFile != null) {
			try {
				bytes = inputFile.getBytes();
				String[] fileType = inputFile.getContentType().split("/");
				imageName = saveAllImage(bytes, fileType[1]);

				model1.setAttachment(imageName);
				logger.info("aaaaaaaaaaaaaaaaa----------"+ model1.getAttachment());
			} catch (IOException e1) {
				e1.printStackTrace();
			}
		}

		try {
			userId = (String) session.getAttribute("USER_ID");
			model1.setCreatedBy(userId);
			resp = restTemplate.postForObject(env.getUserUrl() + "rest-addHealthTips", model1,
					JsonResponse.class);
			
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		
		if (resp.getCode() != "" && resp.getCode() != null) {
			//resp.setCode(resp.getMessage());
			resp.setCode("success");
			session.removeAttribute("file");
		} else {
			resp.setCode("unsuccess");
		}
		logger.info("Method : addHealthTips ends"+resp);
		return resp;
	}

	/*
	 * getLiveStreamingData
	 */

	@SuppressWarnings("unchecked")
	@GetMapping("health-tips-view")
	public @ResponseBody List<HealthTipsModel> getHealthTipsData(HttpSession session) {

		logger.info("Method :getHealthTipsData starts");

		JsonResponse<List<HealthTipsModel>> resp = new JsonResponse<List<HealthTipsModel>>();
		//String userId = "";
		try {
			//userId = (String) session.getAttribute("USER_ID");
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getHealthTipsData" , JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<HealthTipsModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<HealthTipsModel>>() {
				});
		String dateFormat = "";
		try {
			dateFormat = (String) session.getAttribute("DATEFORMAT");
		} catch (Exception e) {

		}
		for (HealthTipsModel a : patientHistoryModel) {

			if (a.getStartDate() != null && a.getStartDate() != "") {
				a.setStartDate(DateFormatter.dateFormat(a.getStartDate(), dateFormat));
			}
			if (a.getEndDate() != null && a.getEndDate() != "") {
				a.setEndDate(DateFormatter.dateFormat(a.getEndDate(), dateFormat));
			}
			

		}
		System.out.println(patientHistoryModel);
		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :getHealthTipsData ends"+resp.getBody());

		return resp.getBody();
	}	
	/*
	 * getLiveStreamingData
	 */

	@SuppressWarnings("unchecked")
	@GetMapping("health-tips-edit")
	public @ResponseBody List<HealthTipsModel> editHealthTipsData(@RequestParam String id,HttpSession session) {

		logger.info("Method :editHealthTipsData starts");

		JsonResponse<List<HealthTipsModel>> resp = new JsonResponse<List<HealthTipsModel>>();
		//List<DropDownModel> resp1 = new ArrayList<DropDownModel>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-editHealthTipsData?id=" + id, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<HealthTipsModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<HealthTipsModel>>() {
				});
		String dateFormat = "";
		try {
			dateFormat = (String) session.getAttribute("DATEFORMAT");
		} catch (Exception e) {

		}
		for (HealthTipsModel a : patientHistoryModel) {

			if (a.getStartDate() != null && a.getStartDate() != "") {
				a.setStartDate(DateFormatter.dateFormat(a.getStartDate(), dateFormat));
			}
			if (a.getEndDate() != null && a.getEndDate() != "") {
				a.setEndDate(DateFormatter.dateFormat(a.getEndDate(), dateFormat));
			}

		}

		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :editHealthTipsData ends"+resp.getBody());

		return resp.getBody();
	}	
}
