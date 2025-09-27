package nirmalya.aathithya.webmodule.user.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Base64;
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
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.patient.model.HealthTipsModel;
import nirmalya.aathithya.webmodule.user.model.GovtSchemesModel;

@Controller
@RequestMapping(value = "user")
public class EHSGovtSchemeController {

	Logger logger = LoggerFactory.getLogger(EHSGovtSchemeController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	@GetMapping("/govtschemenew")
	public String viewGovtScheme(Model model, HttpSession session) {
		logger.info("Method : viewGovtScheme starts");
		logger.info("Method : viewGovtScheme ends");
		return "user/viewGovtScheme";
	}
	
	@GetMapping("/govtschemenew-details")
	public String viewGovtSchemeDetails(Model model, HttpSession session, @RequestParam Integer id, @RequestParam String title) {
		logger.info("Method : viewGovtSchemeDetails starts");
		
		byte[] decodedBytes = Base64.getDecoder().decode(title);
		String decodedString = new String(decodedBytes);
		
		model.addAttribute("scheme_id", id);
		model.addAttribute("scheme_title", decodedString);
		
		logger.info("Method : viewGovtSchemeDetails ends");
		return "user/viewGovtScheme-details";
	}

	@SuppressWarnings("unchecked")
	@GetMapping(value = { "govtschemenew-getStateList" })
	public @ResponseBody JsonResponse<Object> getStateListss(@RequestParam Integer country) {
		logger.info("Method : getStateList starts" + country);
		JsonResponse<Object> res = new JsonResponse<Object>();
		try {
			res = restTemplate.getForObject(env.getUserUrl() + "rest-getStateList?id=" + country, JsonResponse.class);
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

	@PostMapping("govtschemenew-upload-file")
	public @ResponseBody JsonResponse<Object> uploadFile(@RequestParam("file") MultipartFile inputFile,
			HttpSession session) {
		logger.info("Method : uploadFile controller function 'post-mapping' starts");
		JsonResponse<Object> response = new JsonResponse<Object>();

		try {
			response.setMessage(inputFile.getOriginalFilename());
			session.setAttribute("file", inputFile);
		} catch (RestClientException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : uploadFile controller function 'post-mapping' ends");
		return response;
	}
	
	@PostMapping("govtschemenew-details-upload-file")
	public @ResponseBody JsonResponse<Object> uploadFileDetails(@RequestParam("file") MultipartFile inputFile,
			HttpSession session) {
		logger.info("Method : uploadFileDetails controller function 'post-mapping' starts");
		JsonResponse<Object> response = new JsonResponse<Object>();
		
		try {
			response.setMessage(inputFile.getOriginalFilename());
			session.setAttribute("file_dtls", inputFile);
		} catch (RestClientException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		logger.info("Method : uploadFileDetails controller function 'post-mapping' ends");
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
	@PostMapping("govtschemenew-add")
	public @ResponseBody JsonResponse<Object> addGovernmentScheme(Model model, HttpSession session,
			@RequestBody GovtSchemesModel model1) {
		logger.info("Method : addGovernmentScheme starts" + model1);

		JsonResponse<Object> resp = new JsonResponse<Object>();
		String userId = "";
		MultipartFile inputFile = (MultipartFile) session.getAttribute("file");
		byte[] bytes;
		String imageName = null;

		if (inputFile != null) {
			try {
				bytes = inputFile.getBytes();
				String[] fileType = inputFile.getContentType().split("/");
				imageName = saveAllImage(bytes, fileType[1]);
				model1.setAttachement(imageName);
			} catch (IOException e1) {
				e1.printStackTrace();
			}
		}

		try {
			userId = (String) session.getAttribute("USER_ID");
			model1.setCreatedBy(userId);
			resp = restTemplate.postForObject(env.getUserUrl() + "rest-add-govt-schemes", model1, JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		if (resp.getCode() != "" && resp.getCode() != null) {
			resp.setCode("success");
			session.removeAttribute("file");
		} else {
			resp.setCode("unsuccess");
		}
		
		logger.info("Method : addGovernmentScheme ends" + resp);
		return resp;
	}
	
	@SuppressWarnings("unchecked")
	@PostMapping("govtschemenew-details-add")
	public @ResponseBody JsonResponse<Object> addGovernmentSchemeDetails(Model model, HttpSession session,
			@RequestBody GovtSchemesModel model1) {
		logger.info("Method : addGovernmentSchemeDetails starts");
		
		JsonResponse<Object> resp = new JsonResponse<Object>();
		String userId = "";
		MultipartFile inputFile = (MultipartFile) session.getAttribute("file_dtls");
		byte[] bytes;
		String imageName = null;
		
		if (inputFile != null) {
			try {
				bytes = inputFile.getBytes();
				String[] fileType = inputFile.getContentType().split("/");
				imageName = saveAllImage(bytes, fileType[1]);
				model1.setAttachement(imageName);
			} catch (IOException e1) {
				e1.printStackTrace();
			}
		}
		
		try {
			userId = (String) session.getAttribute("USER_ID");
			model1.setCreatedBy(userId);
			resp = restTemplate.postForObject(env.getUserUrl() + "rest-add-govt-schemes-dtls", model1, JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		
		if (resp.getCode() != "" && resp.getCode() != null) {
			resp.setCode("success");
			session.removeAttribute("file_dtls");
		} else {
			resp.setCode("unsuccess");
		}
		
		logger.info("Method : addGovernmentSchemeDetails ends");
		return resp;
	}
	
	@SuppressWarnings("unchecked")
	@GetMapping("govtschemenew-view")
	public @ResponseBody Object getGovtSchemeData(HttpSession session) {
		logger.info("Method :getGovtSchemeData starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();
		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-get-govtscheme-list?schemeId=", JsonResponse.class);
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
		
		logger.info("Method :getGovtSchemeData ends"+resp.getBody());
		return resp.getBody();
	}
	
	@SuppressWarnings("unchecked")
	@GetMapping("govtschemenew-details-view")
	public @ResponseBody Object getGovtSchemeDetailsData(HttpSession session, @RequestParam Integer schemeId) {
		logger.info("Method :getGovtSchemeDetailsData starts");
		
		JsonResponse<Object> resp = new JsonResponse<Object>();
		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-get-govtschemedtls-list?schemeId="+schemeId, JsonResponse.class);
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
		
		logger.info("Method :getGovtSchemeDetailsData ends"+resp.getBody());
		return resp.getBody();
	}	
}
