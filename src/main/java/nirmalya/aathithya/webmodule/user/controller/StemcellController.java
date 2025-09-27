package nirmalya.aathithya.webmodule.user.controller;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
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

import nirmalya.aathithya.webmodule.common.pagination.DataTableRequest;
import nirmalya.aathithya.webmodule.common.pagination.DataTableResponse;
import nirmalya.aathithya.webmodule.common.utils.DropDownModel;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.patient.model.HealthTipsModel;
import nirmalya.aathithya.webmodule.ticket.model.CallAgentTicketModel;
import nirmalya.aathithya.webmodule.user.model.ProcessMasterModel;
import nirmalya.aathithya.webmodule.user.model.StemcellpdfModel;

/**
 * @author NirmalyaLabs
 *
 */

@Controller
@RequestMapping(value = "user")
public class StemcellController {
	
	Logger logger = LoggerFactory.getLogger(ProcessMasterController.class);
	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	/*
	 * View Default 'stemcell' page
	 *
	 */

	@SuppressWarnings("unchecked")

	@GetMapping("stemcellpdf")
	public String viewAllAgentTicket(Model model) {
		logger.info("Method : stemcellpdf starts");

		return "user/stemcellpdf";
	}
	
	
	
	@SuppressWarnings("unchecked")
	@PostMapping("stemcellpdf-add")
	public @ResponseBody JsonResponse<Object> stemcellpdfadd(Model model, HttpSession session,

			@RequestBody StemcellpdfModel model1) {

		logger.info("Method : stemcellpdfadd starts"+model1);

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

				model1.setStemcell_img(imageName);
				logger.info("aaaaaaaaaaaaaaaaa----------"+ model1.getStemcell_img());
			} catch (IOException e1) {
				e1.printStackTrace();
			}
		}

		try {
			userId = (String) session.getAttribute("USER_ID");
			model1.setCreatedBy(userId);
			resp = restTemplate.postForObject(env.getUserUrl() + "rest-stemcellpdf-add", model1,
					JsonResponse.class);
			
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		
		if (resp.getCode() != "" && resp.getCode() != null) {
			//resp.setCode(resp.getMessage());
			resp.setCode("success");
		} else {
			resp.setCode("unsuccess");
		}
		logger.info("Method : stemcellpdfadd ends"+resp);
		return resp;
	}

	
	@PostMapping("stemcellpdf-upload-file")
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
	@SuppressWarnings("unchecked")
	@GetMapping("stemcellpdf-view")
	public @ResponseBody Object stemcellpdfview(HttpSession session) {
		logger.info("Method :stemcellpdfview starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();
		
		System.out.println(env.getUserUrl() + "rest-stemcellpdf-get?stemcellId=");
		
		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-stemcellpdf-get?stemcellId=", JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		};
		
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}
		
		List<Object> obj = new ArrayList<Object>();
		if(resp.getBody() == null) {
			resp.setBody(obj);
		}
		
		logger.info("Method :stemcellpdfview ends"+resp.getBody());
		return resp.getBody();
	}
	
	
	

}
