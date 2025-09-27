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

import nirmalya.aathithya.webmodule.chemist.model.ChemistManageMedicineModel;
import nirmalya.aathithya.webmodule.common.utils.DateFormatter;
import nirmalya.aathithya.webmodule.common.utils.DropDownModel;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.FileUpload;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.common.utils.PdfGeneratatorUtil;
import nirmalya.aathithya.webmodule.patient.model.DeliveryProcessModel;
import nirmalya.aathithya.webmodule.patient.model.InvoiceModel;
import nirmalya.aathithya.webmodule.patient.model.MedicationCemistModel;
import nirmalya.aathithya.webmodule.patient.model.PatientBloodBankModel;
import nirmalya.aathithya.webmodule.patient.model.PatientFamilyDetailsModel;
import nirmalya.aathithya.webmodule.patient.model.PatientMedicationModel;
import nirmalya.aathithya.webmodule.patient.model.PatientMedicationRequestedMdcnModel;
import nirmalya.aathithya.webmodule.patient.model.PrescriptionModel;
import nirmalya.aathithya.webmodule.patient.model.RequestMedcineModel;
import nirmalya.aathithya.webmodule.patient.model.RequestTestModel;
import nirmalya.aathithya.webmodule.util.StringUtil;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

@Controller
@RequestMapping(value = { "user/" })
public class PatientMedicationController {
	Logger logger = LoggerFactory.getLogger(PatientMedicationController.class);
	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	@Autowired
	FileUpload fileUpload;
	
	@Autowired
	PdfGeneratatorUtil pdfGeneratorUtil;
	
	/*
	 * Get Mapping for patient-medication
	 */

	@GetMapping("view-patient-medication")
	public String viewPatientMedication(Model model, HttpSession session) {
		logger.info("Method : viewPatientMedication starts");

		logger.info("Method : viewPatientMedication ends");
		return "patient/view-patient-medication";
	}

	/*
	 * View current medicine
	 */
	@SuppressWarnings("unchecked")
	@GetMapping("view-patient-medication-current")
	public @ResponseBody JsonResponse<List<PatientMedicationModel>> viewPatientCurrentMedicines(Model model,
			HttpSession session) {

		logger.info("Method : viewPatientCurrentMedicines starts");
		JsonResponse<List<PatientMedicationModel>> resp = new JsonResponse<List<PatientMedicationModel>>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
		} catch (Exception e) {
			e.printStackTrace();
		}

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-viewCurrentMedication?uId=" + userId,
					JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
			logger.error("viewPatientCurrentMedicines"+e.getMessage());
		}

		if (resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}
		logger.info("Method : viewPatientCurrentMedicines ends");
		return resp;
	}
	/*
	 * Patient prescription
	 */
	@SuppressWarnings("unchecked")
	@GetMapping("view-patient-medication-invoice")
	public String viewPatientInvoice(Model model, HttpSession session,@RequestParam String userid, @RequestParam String id,
			@RequestParam String date) {
		logger.info("Method : viewPatientMedication starts");
		byte[] encodeByte = Base64.getDecoder().decode(id.getBytes());
		byte[] encodeByte1 = Base64.getDecoder().decode(date.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(userid.getBytes());
		String id1 = (new String(encodeByte));
		String date1 = (new String(encodeByte1));
		String userId = (new String(encodeByte2));
		
		try {
			InvoiceModel[] invoice = restTemplate.getForObject(
					env.getUserUrl() + "rest-view-invoice?uid=" + userId + "&id=" + id1 + "&date=" + date1,
					InvoiceModel[].class);
			List<InvoiceModel> InvoiceList = Arrays.asList(invoice);
			logger.info("invoiceList" + InvoiceList);
			model.addAttribute("invoiceList", InvoiceList);
		} catch (RestClientException e) {
			e.printStackTrace();
			logger.error("invoiceList" + e.getMessage());
		}
		try {
			InvoiceModel[] invoice = restTemplate.getForObject(
					env.getUserUrl() + "rest-view-invoice-medicinedetails?uid=" + userId + "&id=" + id1 + "&date=" + date1,
					InvoiceModel[].class);
			List<InvoiceModel> invoiceMedicineList = Arrays.asList(invoice);
			logger.info("invoiceMedicineList" + invoiceMedicineList);
			model.addAttribute("invoiceMedicineList", invoiceMedicineList);
		} catch (RestClientException e) {
			e.printStackTrace();
			logger.error("invoiceList" + e.getMessage());
		}
		logger.info("Method : viewPatientCurrentPrescription ends");

		return "patient/invoice";
	}

	/*
	 * Patient prescription
	 */
	@SuppressWarnings("unchecked")
	@GetMapping("view-patient-medication-view-prescription")
	public void viewPatientPrescription(Model model,HttpSession session, HttpServletResponse response, @RequestParam String userid, @RequestParam String id,
			@RequestParam String date,@RequestParam String appno) {
		logger.info("Method : viewPatientMedication starts"+ userid);

		byte[] encodeByte = Base64.getDecoder().decode(id.getBytes());
		byte[] encodeByte1 = Base64.getDecoder().decode(date.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(userid.getBytes());
		byte[] encodeByte3 = Base64.getDecoder().decode(appno.getBytes());
		String id1 = (new String(encodeByte));
		String date1 = (new String(encodeByte1));
		String userId = (new String(encodeByte2));
		String aptno = (new String(encodeByte3));
		Map<String, Object> data = new HashMap<String, Object>();
		
		try {
			JsonResponse<PrescriptionModel> res = new JsonResponse<PrescriptionModel>();
			
			logger.info("data"+id1);
			logger.info("data"+date1);
			logger.info("data"+userId);
			res = restTemplate.getForObject(
					env.getUserUrl() + "rest-viewCurrentPrescription?uid=" + userId + "&id=" + id1 +
					"&date=" + date1  + "&appno="+aptno,
					JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();

			List<PrescriptionModel> PrescriptionList = mapper.convertValue(res.getBody(),
					new TypeReference<List<PrescriptionModel>>() {
					});
			
			
			String file2 = PrescriptionList.get(0).getDsign();  
			
			//String file2 = "../assets/eHealth/images/user_img.jpg"; 
			
			  String fulladdress = null;
			  if(PrescriptionList.get(0).getDoctorAddress()=="")
			  {
				 data.put("fulladdress", PrescriptionList.get(0).getFinalAddress());  
			  }else {
				  data.put("fulladdress", PrescriptionList.get(0).getDoctorAddress());  
			  }  
			logger.info("prescriptionListttt" + PrescriptionList);
			logger.info(file2);	
			data.put("prescriptionList", PrescriptionList);
			data.put("digitalsign", file2);
		//	model.addAttribute("prescriptionList", PrescriptionList);
		} catch (RestClientException e) {
			e.printStackTrace();
			logger.error("prescriptionList" + e.getMessage());
		}

		try {
			
             JsonResponse<PrescriptionModel> res1 = new JsonResponse<PrescriptionModel>();
			
			res1 = restTemplate.getForObject(env.getUserUrl()
					+ "rest-viewCurrentPrescriptionMedList?uid=" + userId + "&id=" + id1 + "&date=" + date1 + "&appno="+aptno,
					JsonResponse.class);
			
			ObjectMapper mapper1 = new ObjectMapper();
			List<PrescriptionModel> PrescriptionMedList = mapper1.convertValue(res1.getBody(),
					new TypeReference<List<PrescriptionModel>>() {
					});
			/*
			 * List<String> datalist1 = new ArrayList<String>(); for (PrescriptionModel m :
			 * PrescriptionMedList) { datalist1.add(m.getApnt_no()); }
			 */
			data.put("prescriptionMedList", PrescriptionMedList);
			//model.addAttribute("prescriptionMedList", PrescriptionMedList);
			logger.info("prescriptionMedList" + PrescriptionMedList);
		} catch (RestClientException e) {
			e.printStackTrace();
			logger.error("prescriptionMedList" + e.getMessage());
		}
		
		try {
			
            JsonResponse<PrescriptionModel> res2 = new JsonResponse<PrescriptionModel>();
			
			res2 = restTemplate.getForObject(env.getUserUrl()
					+ "rest-viewCurrentPrescriptionTestList?uid=" + userId + "&id=" + id1 + "&date=" + date1 + "&appno="+aptno,
					JsonResponse.class);
			
			ObjectMapper mapper2 = new ObjectMapper();
			List<PrescriptionModel> PrescriptionTestList = mapper2.convertValue(res2.getBody(),
					new TypeReference<List<PrescriptionModel>>() {
					});
			/*
			 * List<String> datalist2 = new ArrayList<String>(); for (PrescriptionModel m :
			 * PrescriptionTestList) { datalist2.add(m.getApnt_no()); }
			 * 
			 */
			
			data.put("prescriptionTestList", PrescriptionTestList);
			
			//model.addAttribute("prescriptionTestList", PrescriptionTestList);
			logger.info("prescriptionTestList" + PrescriptionTestList);
		} catch (RestClientException e) {
			e.printStackTrace();
			logger.error("prescriptionTestList: " + e.getMessage());
		}
		
		response.setContentType("application/pdf");
		response.setHeader("Content-disposition", "inline; filename=prescription.pdf");
		File file;
		byte[] fileData = null;
		try {
			file = pdfGeneratorUtil.createPdf("patient/prescription", data);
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
		logger.info("Method : viewPatientCurrentPrescription ends");

		
	}
	
	
	
	/*
	 * @SuppressWarnings("unchecked")
	 * 
	 * @GetMapping("view-patient-medication-view-prescription") public String
	 * viewPatientPrescription(Model model, HttpSession session, @RequestParam
	 * String userid,
	 * 
	 * @RequestParam String id,
	 * 
	 * @RequestParam String date) {
	 * logger.info("Method : viewPatientMedication starts");
	 * 
	 * byte[] encodeByte = Base64.getDecoder().decode(id.getBytes()); byte[]
	 * encodeByte1 = Base64.getDecoder().decode(date.getBytes()); byte[] encodeByte2
	 * = Base64.getDecoder().decode(userid.getBytes()); String id1 = (new
	 * String(encodeByte)); String date1 = (new String(encodeByte1)); String userId
	 * = (new String(encodeByte2));
	 * 
	 * try { JsonResponse<PrescriptionModel> res = new
	 * JsonResponse<PrescriptionModel>();
	 * 
	 * res = restTemplate.getForObject( env.getUserUrl() +
	 * "rest-viewCurrentPrescription?uid=" + userId + "&id=" + id1 + "&date=" +
	 * date1, JsonResponse.class); ObjectMapper mapper = new ObjectMapper();
	 * 
	 * List<PrescriptionModel> PrescriptionList = mapper.convertValue(res.getBody(),
	 * new TypeReference<List<PrescriptionModel>>() { }); String file2 =
	 * PrescriptionList.get(0).getDsign();
	 * 
	 * model.addAttribute("digitalsign", file2); String fulladdress = null; if
	 * (PrescriptionList.get(0).getDoctorAddress() == "") {
	 * model.addAttribute("fulladdress", PrescriptionList.get(0).getFinalAddress());
	 * } else { model.addAttribute("fulladdress",
	 * PrescriptionList.get(0).getDoctorAddress()); } logger.info("prescriptionList"
	 * + PrescriptionList); model.addAttribute("prescriptionList",
	 * PrescriptionList); } catch (RestClientException e) { e.printStackTrace();
	 * logger.error("prescriptionList" + e.getMessage()); }
	 * 
	 * try {
	 * 
	 * JsonResponse<PrescriptionModel> res1 = new JsonResponse<PrescriptionModel>();
	 * 
	 * res1 = restTemplate.getForObject(env.getUserUrl() +
	 * "rest-viewCurrentPrescriptionMedList?uid=" + userId + "&id=" + id1 + "&date="
	 * + date1, JsonResponse.class);
	 * 
	 * ObjectMapper mapper1 = new ObjectMapper();
	 * 
	 * List<PrescriptionModel> PrescriptionMedList =
	 * mapper1.convertValue(res1.getBody(), new
	 * TypeReference<List<PrescriptionModel>>() { });
	 * 
	 * model.addAttribute("prescriptionMedList", PrescriptionMedList);
	 * logger.info("prescriptionMedList" + PrescriptionMedList); } catch
	 * (RestClientException e) { e.printStackTrace();
	 * logger.error("prescriptionMedList" + e.getMessage()); }
	 * 
	 * try { JsonResponse<PrescriptionModel> res2 = new
	 * JsonResponse<PrescriptionModel>(); res2 =
	 * restTemplate.getForObject(env.getUserUrl() +
	 * "rest-viewCurrentPrescriptionTestList?uid=" + userId + "&id=" + id1 +
	 * "&date=" + date1, JsonResponse.class);
	 * 
	 * ObjectMapper mapper2 = new ObjectMapper();
	 * 
	 * List<PrescriptionModel> PrescriptionTestList =
	 * mapper2.convertValue(res2.getBody(), new
	 * TypeReference<List<PrescriptionModel>>() { });
	 * 
	 * model.addAttribute("prescriptionTestList", PrescriptionTestList);
	 * logger.info("prescriptionTestList" + PrescriptionTestList); } catch
	 * (RestClientException e) { e.printStackTrace();
	 * logger.error("prescriptionTestList: " + e.getMessage()); }
	 * 
	 * logger.info("Method : viewPatientCurrentPrescription ends");
	 * 
	 * return "patient/prescription"; }
	 */
	 

	/*
	 * View Doctor details
	 */
	@SuppressWarnings("unchecked")
	@GetMapping("view-patient-medication-doctor-details")
	public @ResponseBody JsonResponse<List<PatientMedicationModel>> viewPatientCurrentDrDetails(Model model,
			HttpSession session) {

		logger.info("Method : viewPatientCurrentDrDetails starts");
		JsonResponse<List<PatientMedicationModel>> resp = new JsonResponse<List<PatientMedicationModel>>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
		} catch (Exception e) {
			e.printStackTrace();
		}

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-doctorDetails?uId=" + userId, JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		if (resp.getMessage() != null) {

			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method : viewPatientCurrentDrDetails ends");
		return resp;
	}

	/***************************************
	 * start function for agGrid to get cchemist list
	 ******************************/
	@GetMapping("/view-patient-medication-getChemist-through-agGrid")
	@ResponseBody
	List<MedicationCemistModel> veiwChemistForMedicine(HttpSession session, Model model, @RequestParam String place) {
		logger.info("Methos : veiwChemistForMedicine starts");
		List<MedicationCemistModel> chemistlist = new ArrayList<MedicationCemistModel>();
		try {
			MedicationCemistModel[] chemistArray = restTemplate
					.getForObject(env.getUserUrl() + "rest-chemitstList?place=" + place, MedicationCemistModel[].class);
			chemistlist = Arrays.asList(chemistArray);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		logger.info("Methos : veiwChemistForMedicine ends");
		return chemistlist;
	}

	/***************************************
	 * start function for saving data
	 ******************************/
	@SuppressWarnings("unchecked")
	@PostMapping("/view-patient-medication-save-request")
	@ResponseBody
	JsonResponse<RequestMedcineModel> addRequestMedicine(HttpSession session, Model model,
			@RequestBody RequestMedcineModel requestMedcineModel) {
		logger.info("Methos : addRequestMedicine starts");
		System.out.println(requestMedcineModel);
		JsonResponse<RequestMedcineModel> response = new JsonResponse<RequestMedcineModel>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			requestMedcineModel.setPatientId(userId);
		} catch (Exception e) {
			e.printStackTrace();
		}
		RequestMedcineModel req = new RequestMedcineModel();
		try {
			response = restTemplate.postForObject(env.getUserUrl() + "rest-send-requestMedcine", requestMedcineModel,
					JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Methos : addRequestMedicine starts");
		return response;
	}

	/***************************************
	 * start function for agGrid to get request mdcn list
	 ******************************/
	@GetMapping("/view-patient-medication-view-request-mdcn-agGrid")
	@ResponseBody
	List<PatientMedicationRequestedMdcnModel> viewRequestMdcn(HttpSession session, Model model) {
		logger.info("Methos : viewRequestMdcn starts");
		List<PatientMedicationRequestedMdcnModel> chemistlist = new ArrayList<PatientMedicationRequestedMdcnModel>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			PatientMedicationRequestedMdcnModel[] chemistArray = restTemplate.getForObject(
					env.getUserUrl() + "rest-viewRequestMdcn?userId=" + userId,
					PatientMedicationRequestedMdcnModel[].class);
			chemistlist = Arrays.asList(chemistArray);
			System.out.println(chemistlist);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		logger.info("Methos : viewRequestMdcn ends");
		return chemistlist;
	}
	@GetMapping("/view-patient-medication-medicine-orderlist")
	@ResponseBody
	List<PatientMedicationRequestedMdcnModel> viewMedicineOrderlist(HttpSession session, Model model) {
		logger.info("Methos : viewMedicineOrderlist starts");
		List<PatientMedicationRequestedMdcnModel> chemistlist = new ArrayList<PatientMedicationRequestedMdcnModel>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			PatientMedicationRequestedMdcnModel[] chemistArray = restTemplate.getForObject(
					env.getUserUrl() + "rest-medicine-orderlist?userId=" + userId,
					PatientMedicationRequestedMdcnModel[].class);
			chemistlist = Arrays.asList(chemistArray);
			logger.info("viewMedicineOrderlist: "+chemistlist);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		logger.info("Methos : viewMedicineOrderlist ends");
		return chemistlist;
	}
	// Current test details(Medication)

	@SuppressWarnings("unchecked")
	@GetMapping("view-patient-medication-test-details")
	public @ResponseBody List<PatientMedicationModel> viewPatientTestDetails(Model model, HttpSession session) {

		logger.info("Method : viewPatientTestDetails starts");
		JsonResponse<List<PatientMedicationModel>> resp = new JsonResponse<List<PatientMedicationModel>>();
		String userId = "";
		try {
			// userId = (String) session.getAttribute("PATIENT_ID");

			userId = (String) session.getAttribute("USER_ID");
			// userId=(String) session.getAttribute("PATIENT_ID");

		} catch (Exception e) {
			e.printStackTrace();
		}
		if (StringUtil.isNull(resp.getMessage())) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-view-patient-test-details?uId=" + userId,
					JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		logger.info("Method : viewPatientTestDetails ends");
		return resp.getBody();
	}

	/**************************************
	 * start function for agGrid to get Laborotory list
	 *****************************/
	@GetMapping("/view-patient-medication-getLabList-through-agGrid")
	@ResponseBody
	List<MedicationCemistModel> veiwLabList(HttpSession session, Model model, @RequestParam String place) {
		logger.info("Methos : veiwLabList  starts");
		List<MedicationCemistModel> chemistlist = new ArrayList<MedicationCemistModel>();
		try {
			MedicationCemistModel[] chemistArray = restTemplate
					.getForObject(env.getUserUrl() + "rest-veiwLabList?place=" + place, MedicationCemistModel[].class);
			chemistlist = Arrays.asList(chemistArray);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		logger.info("Methos : veiwChemistForMedicine ends"+chemistlist);
		return chemistlist;
	}

	/***************************************
	 * start function for saving data of lab test request
	 ******************************/
	@SuppressWarnings("unchecked")
	@PostMapping("/view-patient-medication-save-lab-test-request")
	@ResponseBody
	JsonResponse<RequestTestModel> addRequestTest(HttpSession session, Model model,
			@RequestBody RequestTestModel requestTestModel) {
		logger.info("Methos : addRequestMedicine starts");
		// System.out.println(requestTestModel);
		JsonResponse<RequestTestModel> response = new JsonResponse<RequestTestModel>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			requestTestModel.setPatientId(userId);
		} catch (Exception e) {
			e.printStackTrace();
		}
		RequestTestModel req = new RequestTestModel();
		try {
			response = restTemplate.postForObject(env.getUserUrl() + "rest-send-requestLab", requestTestModel,
					JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Methos : addRequestMedicine starts");
		return response;
	}

	/**************************************
	 * start function for agGrid to get request Test list
	 *****************************/
	@GetMapping("/view-patient-medication-view-request-lab-agGrid")
	@ResponseBody
	List<RequestTestModel> viewRequestTest(HttpSession session, Model model) {
		logger.info("Methos : viewRequestTest starts");
		List<RequestTestModel> lablist = new ArrayList<RequestTestModel>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			RequestTestModel[] chemistArray = restTemplate
					.getForObject(env.getUserUrl() + "rest-viewRequestTest?userId=" + userId, RequestTestModel[].class);
			lablist = Arrays.asList(chemistArray);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		logger.info("Methos : viewRequestTest ends");
		return lablist;
	}

	/***************************************
	 * start function for agGrid to get medicine price details while requesting
	 * medicine
	 ******************************/
	@SuppressWarnings("unchecked")
	@PostMapping("/view-patient-medication-medicine-price-agGrid")
	@ResponseBody
	JsonResponse<List<DeliveryProcessModel>> medicinePriceDetails(HttpSession session, Model model,
			@RequestBody DropDownModel dropdownModel) {
		logger.info("Methos : medicinePriceDetails starts");
		JsonResponse<List<DeliveryProcessModel>> resp = new JsonResponse<List<DeliveryProcessModel>>();
		resp = restTemplate.postForObject(env.getApiUrl() + "view-medicine-priceby-organization", dropdownModel,
				JsonResponse.class);
		ObjectMapper mapper = new ObjectMapper();
		List<DeliveryProcessModel> medicineList = mapper.convertValue(resp.getBody(),
				new TypeReference<List<DeliveryProcessModel>>() {
				});
		logger.info("Methos : medicinePriceDetails ends");
		return resp;
	}
	/***************************************
	 * start function for agGrid to get medicine price details while requesting
	 * medicine
	 ******************************/
	@SuppressWarnings("unchecked")
	@PostMapping("/view-patient-medication-test-price-agGrid")
	@ResponseBody
	JsonResponse<List<DeliveryProcessModel>> testPriceDetails(HttpSession session, Model model,
			@RequestBody DropDownModel dropdownModel) {
		logger.info("Methos : testPriceDetails starts");
		JsonResponse<List<DeliveryProcessModel>> resp = new JsonResponse<List<DeliveryProcessModel>>();
		resp = restTemplate.postForObject(env.getApiUrl() + "view-test-priceby-organization", dropdownModel,
				JsonResponse.class);
		ObjectMapper mapper = new ObjectMapper();
		logger.info("Methos : testPriceDetails ends");
		return resp;
	}
}
