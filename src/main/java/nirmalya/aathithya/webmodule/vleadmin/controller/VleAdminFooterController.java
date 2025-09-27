package nirmalya.aathithya.webmodule.vleadmin.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import nirmalya.aathithya.webmodule.common.utils.DropDownModel;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.user.model.UserRegistrationModel;
import nirmalya.aathithya.webmodule.vleadmin.model.VleAdminheaderModel;

@Controller
@RequestMapping(value = { "vleadmin/" })
public class VleAdminFooterController {
	Logger logger = LoggerFactory.getLogger(VleAdminFooterController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;
	
	/*
	 * Get Mapping for view-my-patient'
	 */

	@GetMapping("manage-footer")
	public String vleLedger(Model model, HttpSession session) {

		logger.info("Method : vleAdminHeader starts");
	
		// drop down for vle list
				try {
					DropDownModel[] vle = restTemplate.getForObject(env.getEhsadminUrl() + "rest-getvleList",
							DropDownModel[].class);
					List<DropDownModel> vleList = Arrays.asList(vle);
					model.addAttribute("vleList", vleList);
				} catch (RestClientException e) {
					e.printStackTrace();
				}

		logger.info("Method : vleAdminHeader ends");
		return "vleadmin/vleadminfooter";
	}
	
	//Image upload
	@PostMapping("manage-footer-upload-image-file")
	public @ResponseBody JsonResponse<Object> uploadFile(@RequestParam("file") MultipartFile inputFile,
			HttpSession session) {
		logger.info("Method : uploadFile controller function 'post-mapping' starts");
		JsonResponse<Object> response = new JsonResponse<Object>();

		try {
			response.setMessage(inputFile.getOriginalFilename());
			session.setAttribute("quotationPFile", inputFile);

		} catch (RestClientException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : uploadFile controller function 'post-mapping' ends");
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
			logger.info("path  "+path);
			if (imageBytes != null) {
				Files.write(path, imageBytes);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : saveAllImage ends");
		return imageName;
		
	}
	//for add vle admin header
	@SuppressWarnings("unchecked")
	@PostMapping("manage-footer-submit-image")
	public @ResponseBody JsonResponse<Object> VleAdminheaderModel(Model model, HttpSession session,

			@RequestBody VleAdminheaderModel vleAdminHeaderModel) {

		logger.info("Method : addDoctorContactDetails starts");
		
		JsonResponse<Object> resp = new JsonResponse<Object>();
		
		MultipartFile inputFile = (MultipartFile) session.getAttribute("quotationPFile");
		byte[] bytes;
		String imageName = null;
 
		if (inputFile != null) {
			try {
				bytes = inputFile.getBytes();
				String[] fileType = inputFile.getContentType().split("/");
				imageName = saveAllImage(bytes, fileType[1]);

				vleAdminHeaderModel.setImage(imageName);
			} catch (IOException e1) {
				e1.printStackTrace();
			}
		}
		
		try {
		resp = restTemplate.postForObject(env.getVleadminUrl() + "rest-addImageVleHeader", vleAdminHeaderModel,
					JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
			session.removeAttribute("quotationPFile");
		}

		logger.info("Method : addDoctorContactDetails ends");
		return resp;
	}
	
	@SuppressWarnings("unchecked")
	@PostMapping(value = { "manage-footer-autoSearch-vle" })
	public @ResponseBody JsonResponse<DropDownModel> getVleheaderList(Model model,
			@RequestBody String search, BindingResult result) {
		logger.info("Method : getVleheaderList starts");
		
		JsonResponse<DropDownModel> res = new JsonResponse<DropDownModel>();

		try {
			res = restTemplate.getForObject(
					env.getVleadminUrl() + "rest-getVleheaderList?id=" + search,
					JsonResponse.class);

			/*
			 * resp = restTemplate.getForObject(env.getDoctorUrl() +
			 * "rest-viewDocumentAttachment?id=" + userId + "&rolid=" + demo.get(0),
			 * JsonResponse.class);
			 */
		} catch (Exception e) {
			e.printStackTrace();
		}

		if (res.getMessage() != null) {

			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}
		logger.info("Method : getVleheaderList ends"+res);
		return res;
	}
}