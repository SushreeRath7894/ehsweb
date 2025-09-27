package nirmalya.aathithya.webmodule.patient.controller;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import groovyjarjarpicocli.CommandLine.Model;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.patient.model.PatientDocumentModel;
import nirmalya.aathithya.webmodule.patient.model.PatientMedicalUploadModel;


@Controller
@RequestMapping(value = { "user/" })
public class MediPdf {
	Logger logger = LoggerFactory.getLogger(MediPdf.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;


	/*
	 * Get Mapping for view-patient-medicalpdf
	 */
	@GetMapping("medi-pdf")
	public String viewPatientmedicalpdf(Model model, HttpSession session) {

		logger.info("Method : viewPatientmedicalpdf starts");

		logger.info("Method : viewPatientmedicalpdf ends");
		return "patient/patient-medicalPdf";
	}

	/*
	 * function for View
	 * 
	 * 
	 */
	@SuppressWarnings("unchecked")
	@GetMapping(value =  "medi-pdf-view-details" )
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
		if (details.isEmpty()==false) {
			documentList = details.get(0).getDocumentList();
			for (PatientDocumentModel m : documentList) {

				if (m.getFileName() != null && m.getFileName() != "") {

					String[] extension = m.getFileName().split("\\.");
					if (extension.length == 2) {
						if (extension[1].equals("xls") || extension[1].equals("xlsx")) {

							String docPath = "<i class=\"fa fa-file-excel-o excel\" title= " + m.getFileName()
									+ "></i> ";

							m.setAction(docPath);
						}
						if (extension[1].equals("pdf")) {
							String docPath = " <i class=\"fa fa-file-pdf-o excel pdf\"   title=" + m.getFileName()
									+ " ;></i> ";

							m.setAction(docPath);
						}
						if (extension[1].equals("doc") || extension[1].equals("dox") || extension[1].equals("docx")) {
							String docPath = " <i class=\"fa fa-file-word-o \" aria-hidden=\"true\"  title="
									+ m.getFileName() + "></i> ";
							m.setAction(docPath);
						}
						if (extension[1].equals("png") || extension[1].equals("jpg") || extension[1].equals("jpeg")) {
							String docPath = " <i class=\"fa fa-picture-o \"\" aria-hidden=\"true\" title="
									+ m.getFileName() + "></i>  ";
							m.setAction(docPath);
						}
					} else {
						m.setAction("N/A");
					}
				} else {
					m.setAction("N/A");
				}
				m.setAction("<a href=\"/document/procurment/" + m.getFileName() + "\" target=\"_blank\" >"
						+ m.getAction() + "</a>");

			}
			details.get(0).setDocumentList(documentList);
			resp.setMessage("Success");
		}
		 else {
			resp.setMessage("Unsuccess");
		}
		resp.setBody(details);
		System.out.println("@@@@@RES++++++++++++++" + resp);
		logger.info("Method : viewMedicalUpload ends");
		return resp;
	}

}
