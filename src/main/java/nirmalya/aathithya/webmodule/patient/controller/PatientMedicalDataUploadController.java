package nirmalya.aathithya.webmodule.patient.controller;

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

import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.FileUpload;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.patient.model.PatientDocumentModel;
import nirmalya.aathithya.webmodule.patient.model.PatientMedicalUploadModel;

@Controller
@RequestMapping(value = { "user/" })
public class PatientMedicalDataUploadController {
	Logger logger = LoggerFactory.getLogger(PatientMedicalDataUploadController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	@Autowired
	FileUpload fileUpload;

	/*
	 * Get Mapping for view-patient-medical-data-upload
	 */

	@GetMapping("view-patient-medical-data-upload")
	public String viewPatientMedicalUpload(Model model, HttpSession session) {
		logger.info("Method : viewPatientMedicalUpload starts");
		logger.info("Method : viewPatientMedicalUpload ends");
		return "patient/patientMedicalUpload";
	}

	/*
	 * Add Medical Upload
	 *
	 */
	@SuppressWarnings("unchecked")
	@PostMapping(value = "view-patient-medical-data-upload-add")
	public @ResponseBody JsonResponse<Object> addMedicalUpload(
			@RequestBody List<PatientMedicalUploadModel> patientMedicalUploadModel, HttpSession session, Model model) {
		logger.info("Method : add Medical Upload starts");
		JsonResponse<Object> res = new JsonResponse<Object>();
		List<PatientMedicalUploadModel> medicaldataList = new ArrayList<PatientMedicalUploadModel>();
		List<PatientDocumentModel> docList = new ArrayList<PatientDocumentModel>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");

		} catch (Exception e) {
			e.printStackTrace();
		}
		for (PatientMedicalUploadModel s : patientMedicalUploadModel) {
			s.setMedUpldId(userId);
		}
		for (PatientDocumentModel a : patientMedicalUploadModel.get(0).getDocumentList()) {
			if (a.getImageNameEdit() != null && a.getImageNameEdit() != "") {
				a.setFileName(a.getImageNameEdit());
			} else {
				if (a.getFileName() != null && a.getFileName() != "") {
					String[] extension = a.getFileName().split("\\.");
					int lastindex = extension.length - 1;
						for (String s1 : a.getDocumentFile()) {
								try {
									byte[] bytes = Base64.getDecoder().decode(s1);
									String imageName = saveAllImages(bytes, extension[lastindex]);
									a.setFileName(imageName);
								} catch (Exception e) {
									e.printStackTrace();
								}
						}
				}
			}
		}
		try {

			res = restTemplate.postForObject(env.getUserUrl() + "rest-addPatientDataUpload", patientMedicalUploadModel,
					JsonResponse.class);

		}

		catch (RestClientException e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();
		medicaldataList = mapper.convertValue(res.getBody(), new TypeReference<List<PatientMedicalUploadModel>>() {
		});
		if (medicaldataList != null) {
			docList = patientMedicalUploadModel.get(0).getDocumentList();
			for (PatientDocumentModel m : docList) {
				if (m.getFileName() != null && m.getFileName() != "") {
					String[] extension = m.getFileName().split("\\.");
					int lastindex = extension.length - 1;
					if (extension[lastindex].equals("xls") || extension[lastindex].equals("xlsx")) {

						String docPath = "<i class=\"fa fa-file-excel-o excel\" title= " + m.getFileName() + "></i> ";

						m.setAction(docPath);
					}
					if (extension[lastindex].equals("pdf")) {
						String docPath = " <i class=\"fa fa-file-pdf-o excel pdf\"   title=" + m.getFileName()
								+ " ;></i> ";
						m.setAction(docPath);
					}
					if (extension[lastindex].equals("doc") || extension[lastindex].equals("dox")
							|| extension[lastindex].equals("docx")) {
						String docPath = " <i class=\"fa fa-file-word-o \" aria-hidden=\"true\"  title="
								+ m.getFileName() + "></i> ";
						m.setAction(docPath);
					}
					if (extension[lastindex].equals("png") || extension[lastindex].equals("jpg")
							|| extension[lastindex].equals("jpeg")) {
						String docPath = " <i class=\"fa fa-picture-o \"\" aria-hidden=\"true\" title="
								+ m.getFileName() + "></i>  ";
						m.setAction(docPath);
					}
				} else {
					m.setAction("N/A");
				}
				m.setAction(
						"<a href=\"/document/" + m.getFileName() + "\" target=\"_blank\" >" + m.getAction() + "</a>");

			}
		}
		String message = res.getMessage();
		patientMedicalUploadModel.get(0).setDocumentList(docList);
		if (message != null && message != "") {

		} else {
			res.setMessage("Success");
		}
		res.setBody(medicaldataList);
		logger.info("Method :  add Medical Upload Ends");
		return res;
	}

	// Upload image
	public String saveAllImages(byte[] imageBytes, String ext) {
		logger.info("Method : saveAllImage starts");
		String imageName1 = null;
		try {
			if (imageBytes != null) {
				long nowTime = new Date().getTime();
				if (ext.contentEquals("jpeg")) {
					imageName1 = nowTime + ".jpg";
				} else {
					imageName1 = nowTime + "." + ext;
				}
			}
			Path path = Paths.get(env.getDocumentUpload() + imageName1);
			if (imageBytes != null) {
				Files.write(path, imageBytes);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : saveAllImage ends");
		return imageName1;
	}

	/*
	 * function for View
	 * 
	 * 
	 */
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "view-patient-medical-data-upload-viewDetails" })
	public @ResponseBody JsonResponse<List<PatientMedicalUploadModel>> viewMedicalUpload(HttpSession session,
			@RequestParam String type) {
		logger.info("Method : viewMedicalUpload starts");
		List<PatientDocumentModel> documentList = new ArrayList<PatientDocumentModel>();
		List<PatientMedicalUploadModel> details = new ArrayList<PatientMedicalUploadModel>();
		JsonResponse<List<PatientMedicalUploadModel>> resp = new JsonResponse<List<PatientMedicalUploadModel>>();
		String userId = "";
		userId = (String) session.getAttribute("USER_ID");
		try {

			resp = restTemplate.getForObject(
					env.getUserUrl() + "rest-patientMedicalview?id=" + userId + "&type=" + type, JsonResponse.class);

		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		details = mapper.convertValue(resp.getBody(), new TypeReference<List<PatientMedicalUploadModel>>() {
		});
		if (details.isEmpty() == false) {
			documentList = details.get(0).getDocumentList();
			for (PatientDocumentModel m : documentList) {

				if (m.getFileName() != null && m.getFileName() != "") {

					String[] extension = m.getFileName().split("\\.");
					if (extension.length == 2) {
						if (extension[1].equals("xls") || extension[1].equals("xlsx")) {

							String docPath = "<i class=\"fa fa-file-excel-o excel\" title= " + m.getFileName()
									+ "></i>VIEW ";

							m.setAction(docPath);
						}
						if (extension[1].equals("pdf")) {
							String docPath = " <i class=\"fa fa-file-pdf-o excel pdf\"   title=" + m.getFileName()
									+ " ;></i>VIEW ";

							m.setAction(docPath);
						}
						if (extension[1].equals("doc") || extension[1].equals("dox") || extension[1].equals("docx")) {
							String docPath = " <i class=\"fa fa-file-word-o \" aria-hidden=\"true\"  title="
									+ m.getFileName() + "></i>VIEW ";
							m.setAction(docPath);
						}
						if (extension[1].equals("png") || extension[1].equals("jpg") || extension[1].equals("jpeg")) {
							String docPath = " <i class=\"fa fa-picture-o \" aria-hidden=\"true\" title="
									+ m.getFileName() + "></i>VIEW  ";
							m.setAction(docPath);
						}
					} else {
						m.setAction("N/A");
					}
				} else {
					m.setAction("N/A");
				}
				m.setAction("<a style=\\\"color:#FFF!important;\\\" class='btn btn-primary' href=\"/document/document/" + m.getFileName() + "\" target=\"_blank\" >"
						+ m.getAction() + "</a>");

			}
			details.get(0).setDocumentList(documentList);
			resp.setMessage("Success");
		} else {
			resp.setMessage("Unsuccess");
		}
		resp.setBody(details);
		System.out.println("@@@@@RES++++++++++++++" + resp);
		logger.info("Method : viewMedicalUpload ends");
		return resp;
	}
}