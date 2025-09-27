package nirmalya.aathithya.webmodule.doctor.controller;

import java.nio.file.Files;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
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

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import nirmalya.aathithya.webmodule.common.utils.DateFormatter;
import nirmalya.aathithya.webmodule.common.utils.DropDownModel;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.FileUpload;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.notice.model.IntiateNoticeModel;
import nirmalya.aathithya.webmodule.patient.model.ImmunizationModel;
import nirmalya.aathithya.webmodule.patient.model.LabTestReportModel;
import nirmalya.aathithya.webmodule.patient.model.LifeStyleHistoryModel;
import nirmalya.aathithya.webmodule.patient.model.PatientDetailsNewModel;
import nirmalya.aathithya.webmodule.patient.model.PatientDocumentModel;
import nirmalya.aathithya.webmodule.patient.model.PatientFamilyDetailsModel;
import nirmalya.aathithya.webmodule.patient.model.PatientHistoryModel;
import nirmalya.aathithya.webmodule.patient.model.PatientMedicalUploadModel;
import nirmalya.aathithya.webmodule.patient.model.PatientMedicationModel;
import nirmalya.aathithya.webmodule.patient.model.PrescriptionModel;
import nirmalya.aathithya.webmodule.patient.model.TreatmentTrackerModel;
import nirmalya.aathithya.webmodule.util.Util;

import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping(value = { "doctor/" })
public class DoctorController {
	Logger logger = LoggerFactory.getLogger(DoctorController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	@Autowired
	FileUpload fileUpload;

	@Autowired
	PasswordEncoder passEncoder;
	/*
	 * Get Mapping for view-doctor-dashboard
	 */

	/*
	 * View Doctor Dashboard
	 */
	@SuppressWarnings("unchecked")
	@GetMapping("view-doctor-dashboard-view-Throughajax")
	public @ResponseBody List<IntiateNoticeModel> viewDocDashboardThroughAjax() {

		logger.info("Method : viewDocDashboardThroughAjax starts");

		JsonResponse<List<IntiateNoticeModel>> resp = new JsonResponse<List<IntiateNoticeModel>>();

		try {
			resp = restTemplate.getForObject(env.getNotice() + "rest-viewNoticeinitiate", JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		logger.info("Method : viewDocDashboardThroughAjax ends");
		return resp.getBody();
	}

	///////////////////////////////////////////////////// view-doctor-profile
	/*
	 * Get Mapping for view-doctor-profile
	 */

	@GetMapping("view-doctor-profile")
	public String employee(Model model, HttpSession session) {

		logger.info("Method : employee starts");

		try {
			DropDownModel[] Gender = restTemplate.getForObject(env.getEmployeeUrl() + "getgenderList1",
					DropDownModel[].class);
			List<DropDownModel> genderTypeList = Arrays.asList(Gender);

			model.addAttribute("genderTypeList", genderTypeList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		try {
			DropDownModel[] Nationality = restTemplate.getForObject(env.getEmployeeUrl() + "getnationalityList1",
					DropDownModel[].class);
			List<DropDownModel> nationalityList = Arrays.asList(Nationality);

			model.addAttribute("nationalityList", nationalityList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		try {
			DropDownModel[] BloodGroup = restTemplate.getForObject(env.getEmployeeUrl() + "getbloodgroupList1",
					DropDownModel[].class);
			List<DropDownModel> bloodgroupList = Arrays.asList(BloodGroup);

			model.addAttribute("bloodgroupList", bloodgroupList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		try {
			DropDownModel[] MaritalStatus = restTemplate.getForObject(env.getEmployeeUrl() + "getmaritalstatusList1",
					DropDownModel[].class);
			List<DropDownModel> maritalstatusList = Arrays.asList(MaritalStatus);

			model.addAttribute("maritalstatusList", maritalstatusList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		try {
			DropDownModel[] Country = restTemplate.getForObject(env.getEmployeeUrl() + "getCountryList",
					DropDownModel[].class);
			List<DropDownModel> counntryList = Arrays.asList(Country);

			model.addAttribute("counntryList", counntryList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		try {

			DropDownModel[] addressType = restTemplate.getForObject(env.getRecruitment() + "addressTypeList",
					DropDownModel[].class);
			List<DropDownModel> addressTypeList = Arrays.asList(addressType);
			model.addAttribute("addressTypeList", addressTypeList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		try {
			DropDownModel[] JobType = restTemplate.getForObject(env.getEmployeeUrl() + "getJobType1",
					DropDownModel[].class);
			List<DropDownModel> jobtypeList = Arrays.asList(JobType);

			model.addAttribute("jobtypeList", jobtypeList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		try {
			DropDownModel[] Department = restTemplate.getForObject(env.getEmployeeUrl() + "getDepartmentList1",
					DropDownModel[].class);
			List<DropDownModel> DepartmentList = Arrays.asList(Department);

			model.addAttribute("DepartmentList", DepartmentList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		try {
			DropDownModel[] JobType = restTemplate.getForObject(env.getEmployeeUrl() + "getJobType1",
					DropDownModel[].class);
			List<DropDownModel> jobtypeList = Arrays.asList(JobType);

			model.addAttribute("jobtypeList", jobtypeList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		try {
			DropDownModel[] Department = restTemplate.getForObject(env.getEmployeeUrl() + "getDepartmentList1",
					DropDownModel[].class);
			List<DropDownModel> DepartmentList = Arrays.asList(Department);

			model.addAttribute("DepartmentList", DepartmentList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		try {
			DropDownModel[] TimesheetType = restTemplate.getForObject(env.getEmployeeUrl() + "getTimesheetType1",
					DropDownModel[].class);
			List<DropDownModel> TimesheetList = Arrays.asList(TimesheetType);

			model.addAttribute("TimesheetList", TimesheetList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		try {

			DropDownModel[] band = restTemplate.getForObject(env.getRecruitment() + "bandList", DropDownModel[].class);
			List<DropDownModel> bandList = Arrays.asList(band);
			model.addAttribute("bandList", bandList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		try {
			DropDownModel[] employmentType = restTemplate.getForObject(env.getEmployeeUrl() + "getemploymentType1",
					DropDownModel[].class);
			List<DropDownModel> employmentstatusList = Arrays.asList(employmentType);

			model.addAttribute("employmentstatusList", employmentstatusList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		try {

			DropDownModel[] manager = restTemplate.getForObject(env.getEmployeeUrl() + "EmployeeList",
					DropDownModel[].class);
			List<DropDownModel> managerList = Arrays.asList(manager);
			model.addAttribute("EmployeeList", managerList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		try {
			DropDownModel[] Benefits = restTemplate.getForObject(env.getEmployeeUrl() + "getBenefits",
					DropDownModel[].class);
			List<DropDownModel> benefitsList = Arrays.asList(Benefits);

			model.addAttribute("benefitsList", benefitsList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		try {
			DropDownModel[] dependentType = restTemplate.getForObject(env.getEmployeeUrl() + "dependentTypeList",
					DropDownModel[].class);
			List<DropDownModel> dependentTypeList = Arrays.asList(dependentType);

			model.addAttribute("dependentTypeList", dependentTypeList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		try {
			DropDownModel[] relationship = restTemplate.getForObject(env.getEmployeeUrl() + "relationshipList",
					DropDownModel[].class);
			List<DropDownModel> relationshipList = Arrays.asList(relationship);

			model.addAttribute("relationshipList", relationshipList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		try {
			DropDownModel[] Bank = restTemplate.getForObject(env.getEmployeeUrl() + "getBankNameList",
					DropDownModel[].class);
			List<DropDownModel> BankNameList = Arrays.asList(Bank);

			model.addAttribute("BankNameList", BankNameList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		try {
			DropDownModel[] Bank = restTemplate.getForObject(env.getEmployeeUrl() + "insuranceCompanyList",
					DropDownModel[].class);
			List<DropDownModel> insuranceCompanyList = Arrays.asList(Bank);

			model.addAttribute("insuranceCompanyList", insuranceCompanyList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		try {
			DropDownModel[] Bank = restTemplate.getForObject(env.getEmployeeUrl() + "documentTypeList",
					DropDownModel[].class);
			List<DropDownModel> documentTypeList = Arrays.asList(Bank);

			model.addAttribute("documentTypeList", documentTypeList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		logger.info("Method : employee ends");
		return "doctor/myProfile";
	}

	/*
	 * Get Mapping for view-doctor-opd
	 */

	@GetMapping("view-doctor-opd")
	public String viewDoctorOPD(Model model, HttpSession session) {

		logger.info("Method : viewDoctorOPD starts");

		// drop down for employee list
		try {
			DropDownModel[] notice = restTemplate.getForObject(env.getNotice() + "getempLists", DropDownModel[].class);
			List<DropDownModel> noticelists = Arrays.asList(notice);
			model.addAttribute("emplists", noticelists);

		} catch (RestClientException e) {
			e.printStackTrace();
		}

		try {
			DropDownModel[] notice = restTemplate.getForObject(env.getNotice() + "getdeptLists", DropDownModel[].class);
			List<DropDownModel> noticelists = Arrays.asList(notice);
			model.addAttribute("deptList", noticelists);

		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : viewDoctorOPD ends");
		return "doctor/opd";
	}

	/////////////////////////////////

	/*
	 * view-doctor-opd-view-Throughajax
	 */
	@SuppressWarnings("unchecked")
	@GetMapping("view-doctor-opd-view-Throughajax")
	public @ResponseBody List<IntiateNoticeModel> viewDoctorOPDThroughAjax() {

		logger.info("Method : viewMyAccountThroughAjax starts");

		JsonResponse<List<IntiateNoticeModel>> resp = new JsonResponse<List<IntiateNoticeModel>>();

		try {
			resp = restTemplate.getForObject(env.getNotice() + "rest-viewNoticeinitiate", JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		logger.info("Method : viewDoctorOPDThroughAjax ends");
		return resp.getBody();
	}

	/////////////////////////////////////////////////////////////////// doctor/view-my-account

	/*
	 * Get Mapping for notice page '/doctor/view-my-patient'
	 */

	@GetMapping("view-my-account")
	public String viewMyAccount(Model model, HttpSession session) {

		logger.info("Method : viewMyAccount starts");

		// drop down for employee list
		try {
			DropDownModel[] notice = restTemplate.getForObject(env.getNotice() + "getempLists", DropDownModel[].class);
			List<DropDownModel> noticelists = Arrays.asList(notice);
			model.addAttribute("emplists", noticelists);

		} catch (RestClientException e) {
			e.printStackTrace();
		}

		try {
			DropDownModel[] notice = restTemplate.getForObject(env.getNotice() + "getdeptLists", DropDownModel[].class);
			List<DropDownModel> noticelists = Arrays.asList(notice);
			model.addAttribute("deptList", noticelists);

		} catch (RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : viewMyAccount ends");
		return "doctor/myAccount";
	}

	@SuppressWarnings("unchecked")
	@PostMapping("/view-my-account-reset-password")
	public @ResponseBody JsonResponse<Object> saveNewPassword(HttpSession session,
			@RequestBody DropDownModel dropDownModel) {
		logger.info("Method : saveResetPassword starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();
		String mob = "";
		mob = (String) session.getAttribute("USER_MOBILE");
		dropDownModel.setKey(mob);
		String pass = "";
		pass = (String) session.getAttribute("USER_PASSWORD");
		try {
			if (passEncoder.matches(dropDownModel.getName(), pass)) {

				resp = restTemplate.postForObject(env.getApiUrl() + "change-password", dropDownModel,
						JsonResponse.class);
				ObjectMapper mapper = new ObjectMapper();

				DropDownModel seat = mapper.convertValue(resp.getBody(), new TypeReference<DropDownModel>() {
				});
				resp.setBody(seat);
			} else {
				resp.setCode("failed");
				resp.setMessage("Old Passsword not matched");
			}
		} catch (Exception e) {

			e.printStackTrace();
		}

		logger.info("Method : saveResetPassword ends");

		return resp;
	}

	/*
	 * View Notice Details
	 */
	@SuppressWarnings("unchecked")
	@GetMapping("view-my-account-view-Throughajax")
	public @ResponseBody List<IntiateNoticeModel> viewMyAccountThroughAjax() {

		logger.info("Method : viewMyAccountThroughAjax starts");

		JsonResponse<List<IntiateNoticeModel>> resp = new JsonResponse<List<IntiateNoticeModel>>();

		try {
			resp = restTemplate.getForObject(env.getNotice() + "rest-viewNoticeinitiate", JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		logger.info("Method : viewMyAccountThroughAjax ends");
		return resp.getBody();
	}

	/*
	 * Get Mapping for patient medication details(Medicine)
	 */

	@GetMapping("doctor-patient-medication")
	public String viewPatientMedication(Model model, HttpSession session) {
		logger.info("Method : viewPatientMedication starts");

		try {

			DropDownModel[] medType = restTemplate.getForObject(env.getDoctorUrl() + "getMedTypeList",
					DropDownModel[].class);
			List<DropDownModel> medTypeList = Arrays.asList(medType);

			model.addAttribute("medTypeList", medTypeList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		logger.info("Method : viewPatientMedication ends");
		return "doctor/doc-view-patient-medication";
	}

	/*
	 * Medicine Name autoSearch
	 */
	@SuppressWarnings("unchecked")
	@PostMapping(value = { "doctor-patient-medication-Details" })
	public @ResponseBody JsonResponse<PatientMedicationModel> getMedicineNameList(Model model,
			@RequestBody String searchValue, BindingResult result) {
		logger.info("Method : getMedicineNameList starts");
		JsonResponse<PatientMedicationModel> res = new JsonResponse<PatientMedicationModel>();

		try {
			res = restTemplate.getForObject(env.getDoctorUrl() + "rest-medicineNameList?id=" + searchValue,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		if (res.getMessage() != null) {

			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}
		logger.info("Method : getMedicineNameList ends");
		return res;
	}

	/*
	 * TestName Name autoSearch
	 */
	@SuppressWarnings("unchecked")
	@PostMapping(value = { "doctor-patient-medication-test-autosearch" })
	public @ResponseBody JsonResponse<PatientMedicationModel> getTestNameList(Model model,
			@RequestBody String searchValue, BindingResult result) {
		logger.info("Method : getTestNameList starts");
		JsonResponse<PatientMedicationModel> res = new JsonResponse<PatientMedicationModel>();

		try {
			res = restTemplate.getForObject(env.getDoctorUrl() + "rest-TestNameListList?id=" + searchValue,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("getTestNameList: " + res);
		if (res.getMessage() != null) {

			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}

		logger.info("Method : getTestNameList ends");
		return res;
	}

	/*
	 * Add prescription details
	 */
	@SuppressWarnings("unchecked")
	@PostMapping("doctor-patient-medication-addDetails")
	public @ResponseBody JsonResponse<Object> savePrescriptionDetails(Model model,
			@RequestBody PatientMedicationModel patientModel, HttpSession session) {
		logger.info("Method : savePrescriptionDetails starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();

		String drId = "";
		String patientId = "";
		String apptIdL = "";

		String dateFormat = "";
		try {
			dateFormat = (String) session.getAttribute("DATEFORMAT");
		} catch (Exception e) {
			e.printStackTrace();
		}

		if (patientModel.getFromDate() != null && patientModel.getFromDate() != "") {
			patientModel.setFromDate(DateFormatter.inputDateFormat(patientModel.getFromDate(), dateFormat));
		}

		try {
			drId = (String) session.getAttribute("USER_ID");
			patientId = (String) session.getAttribute("PATIENT_ID");
			apptIdL = (String) session.getAttribute("apptId");
		} catch (Exception e) {
			e.printStackTrace();
		}
		// BigInteger pId = new BigInteger(patientId);

		patientModel.setDoctorId(drId);
		patientModel.setUserId(patientId);
		patientModel.setApptNo(apptIdL);
		// System.out.println("patientModel.setApptNo(apptIdL);" +
		// patientModel.getApptNo());
		try {

			resp = restTemplate.postForObject(env.getDoctorUrl() + "save-prescription-details", patientModel,
					JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method : savePrescriptionDetails starts");
		return resp;
	}

	/*
	 * Add Test details
	 */
	@SuppressWarnings("unchecked")
	@PostMapping("doctor-patient-medication-addTestDetails")
	public @ResponseBody JsonResponse<Object> addTestDetails(Model model,
			@RequestBody PatientMedicationModel patientModel, HttpSession session) {
		logger.info("Method : savePrescriptionDetails starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();

		String drId = "";
		String patientId = "";
		String apptmtId = "";
		try {
			drId = (String) session.getAttribute("USER_ID");
			patientId = (String) session.getAttribute("PATIENT_ID");
			apptmtId = (String) session.getAttribute("apptId");
		} catch (Exception e) {
			e.printStackTrace();
		}
		// BigInteger pId = new BigInteger(patientId);

		patientModel.setDoctorId(drId);
		patientModel.setUserId(patientId);
		patientModel.setApptNo(apptmtId);

		logger.info("addTestDetails: " + patientModel);
		try {

			resp = restTemplate.postForObject(env.getDoctorUrl() + "save-test-details", patientModel,
					JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method : addTestDetails starts");
		return resp;
	}

	@SuppressWarnings("unchecked")
	@GetMapping("doctor-patient-medication-current")
	public @ResponseBody JsonResponse<List<PatientMedicationModel>> viewPatientCurrentMedicines(Model model,
			HttpSession session) {

		logger.info("Method : viewPatientCurrentMedicines starts");
		JsonResponse<List<PatientMedicationModel>> resp = new JsonResponse<List<PatientMedicationModel>>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("PATIENT_ID");
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.error("viewPatientCurrentMedicines:" + userId);
		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-viewCurrentMedication?uId=" + userId,
					JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
			logger.error("viewPatientCurrentMedicines" + e.getMessage());
		}
		logger.info("viewPatientCurrentMedicines: " + resp);
		if (resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}
		logger.info("Method : viewPatientCurrentMedicines ends");
		return resp;
	}

	@SuppressWarnings("unchecked")
	@GetMapping("doctor-patient-medication-view-prescription")
	public String viewPatientPrescription(Model model, HttpSession session, @RequestParam String id,
			@RequestParam String date, @RequestParam String appNo) {
		logger.info("Method : viewPatientMedication starts");
		String userId = "";
		try {
			userId = (String) session.getAttribute("PATIENT_ID");
		} catch (Exception e) {
			e.printStackTrace();
		}
		byte[] encodeByte = Base64.getDecoder().decode(id.getBytes());
		byte[] encodeByte1 = Base64.getDecoder().decode(date.getBytes());
		byte[] encodeByte2 = Base64.getDecoder().decode(appNo.getBytes());

		String id1 = (new String(encodeByte));
		String date1 = (new String(encodeByte1));
		String appNo1 = (new String(encodeByte2));

		try {
			JsonResponse<PrescriptionModel> res = new JsonResponse<PrescriptionModel>();

			logger.info("data" + id1);
			logger.info("data" + date1);
			logger.info("data" + userId);
			res = restTemplate.getForObject(env.getUserUrl() + "rest-viewCurrentPrescription?uid=" + userId + "&id="
					+ id1 + "&date=" + date1 + "&appno=" + appNo1, JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();

			List<PrescriptionModel> PrescriptionList = mapper.convertValue(res.getBody(),
					new TypeReference<List<PrescriptionModel>>() {
					});
			/*
			 * String file2 = ""; if (PrescriptionList.get(0).getDsign() == null ||
			 * PrescriptionList.get(0).getDsign() == "") { file2 =
			 * "../assets/eHealth/images/noimage_card.jpg"; } else { file2 =
			 * PrescriptionList.get(0).getDsign(); }
			 */

			// String file2 = "../assets/eHealth/images/user_img.jpg";
			System.err.println("PrescriptionList=====" + PrescriptionList);
			String fulladdress = null;
			if (PrescriptionList.get(0).getDoctorAddress() == "") {
				model.addAttribute("fulladdress", PrescriptionList.get(0).getFinalAddress());
			} else {
				model.addAttribute("fulladdress", PrescriptionList.get(0).getDoctorAddress());
			}
			/*
			 * if(PrescriptionList.get(0).getAdvice()=="") { data.put("advice",
			 * PrescriptionList.get(0).getAdvice()); }else { data.put("advice", ""); }
			 */
			logger.info("prescriptionListttt" + PrescriptionList);
			model.addAttribute("prescriptionList", PrescriptionList);
			// data.put("digitalsign", file2);
			// model.addAttribute("prescriptionList", PrescriptionList);
		} catch (RestClientException e) {
			e.printStackTrace();
			logger.error("prescriptionList" + e.getMessage());
		}

		try {

			JsonResponse<PrescriptionModel> res1 = new JsonResponse<PrescriptionModel>();

			res1 = restTemplate.getForObject(env.getUserUrl() + "rest-viewCurrentPrescriptionMedList?uid=" + userId
					+ "&id=" + id1 + "&date=" + date1 + "&appno=" + appNo1, JsonResponse.class);

			ObjectMapper mapper1 = new ObjectMapper();
			List<PrescriptionModel> PrescriptionMedList = mapper1.convertValue(res1.getBody(),
					new TypeReference<List<PrescriptionModel>>() {
					});
			/*
			 * List<String> datalist1 = new ArrayList<String>(); for (PrescriptionModel m :
			 * PrescriptionMedList) { datalist1.add(m.getApnt_no()); }
			 */
			model.addAttribute("prescriptionMedList", PrescriptionMedList);
			// model.addAttribute("prescriptionMedList", PrescriptionMedList);
			logger.info("prescriptionMedList" + PrescriptionMedList);
		} catch (RestClientException e) {
			e.printStackTrace();
			logger.error("prescriptionMedList" + e.getMessage());
		}

		try {

			JsonResponse<PrescriptionModel> res2 = new JsonResponse<PrescriptionModel>();

			res2 = restTemplate.getForObject(env.getUserUrl() + "rest-viewCurrentPrescriptionTestList?uid=" + userId
					+ "&id=" + id1 + "&date=" + date1 + "&appno=" + appNo1, JsonResponse.class);

			ObjectMapper mapper2 = new ObjectMapper();
			List<PrescriptionModel> PrescriptionTestList = mapper2.convertValue(res2.getBody(),
					new TypeReference<List<PrescriptionModel>>() {
					});
			/*
			 * List<String> datalist2 = new ArrayList<String>(); for (PrescriptionModel m :
			 * PrescriptionTestList) { datalist2.add(m.getApnt_no()); }
			 * 
			 */

			model.addAttribute("prescriptionTestList", PrescriptionTestList);

			// model.addAttribute("prescriptionTestList", PrescriptionTestList);
			logger.info("prescriptionTestList" + PrescriptionTestList);
		} catch (RestClientException e) {
			e.printStackTrace();
			logger.error("prescriptionTestList: " + e.getMessage());
		}

		try {

			JsonResponse<PrescriptionModel> res3 = new JsonResponse<PrescriptionModel>();

			res3 = restTemplate.getForObject(env.getUserUrl() + "rest-viewCurrentPrescriptionSymptomtList?uid=" + userId
					+ "&id=" + id1 + "&date=" + date1 + "&appno=" + appNo1, JsonResponse.class);

			ObjectMapper mapper3 = new ObjectMapper();
			List<PrescriptionModel> prescriptionSymptomtList = mapper3.convertValue(res3.getBody(),
					new TypeReference<List<PrescriptionModel>>() {
					});

			model.addAttribute("prescriptionSymptomtList", prescriptionSymptomtList);

			logger.info("prescriptionSymptomtList" + prescriptionSymptomtList);
		} catch (RestClientException e) {
			e.printStackTrace();
			logger.error("prescriptionSymptomtList: " + e.getMessage());
		}

		try {

			JsonResponse<PrescriptionModel> res4 = new JsonResponse<PrescriptionModel>();

			res4 = restTemplate.getForObject(env.getUserUrl() + "editpatientvitalsignnew?id=" + userId,
					JsonResponse.class);

			ObjectMapper mapper4 = new ObjectMapper();
			PatientDetailsNewModel vitalList = mapper4.convertValue(res4.getBody(),
					new TypeReference<PatientDetailsNewModel>() {
					});

			model.addAttribute("vital", vitalList);

			logger.info("vitalList" + vitalList);
		} catch (RestClientException e) {
			e.printStackTrace();
			logger.error("vitalList: " + e.getMessage());
		}

		logger.info("Method : viewPatientCurrentPrescription ends");
		return "doctor/doctor-prescription";
	}

	/*
	 * Patient prescription
	 */
	/*
	 * @SuppressWarnings("unchecked")
	 * 
	 * @GetMapping("doctor-patient-medication-view-prescription") public String
	 * viewPatientPrescription(Model model, HttpSession session,@RequestParam String
	 * id,@RequestParam String date,@RequestParam String appNo) {
	 * logger.info("Method : viewPatientMedication starts"); String userId = ""; try
	 * { userId = (String) session.getAttribute("PATIENT_ID"); } catch (Exception e)
	 * { e.printStackTrace(); } byte[] encodeByte =
	 * Base64.getDecoder().decode(id.getBytes()); byte[] encodeByte1 =
	 * Base64.getDecoder().decode(date.getBytes()); byte[] encodeByte2 =
	 * Base64.getDecoder().decode(appNo.getBytes());
	 * 
	 * String id1 = (new String(encodeByte)); String date1 = (new
	 * String(encodeByte1)); String appNo1 = (new String(encodeByte2));
	 * 
	 * try { PrescriptionModel[] prescription = restTemplate.getForObject(
	 * env.getUserUrl() + "rest-viewCurrentPrescription?uid=" + userId + "&id=" +
	 * id1 + "&date=" + date1 + "&appno="+appNo1, PrescriptionModel[].class);
	 * 
	 * 
	 * List<PrescriptionModel> PrescriptionList = Arrays.asList(prescription);
	 * String dateFormat = ""; try { dateFormat = (String)
	 * session.getAttribute("DATEFORMAT"); } catch (Exception e) {
	 * 
	 * } for (PrescriptionModel a : PrescriptionList) {
	 * 
	 * if (a.getPrescriptionDate() != null && a.getPrescriptionDate() != "") {
	 * a.setPrescriptionDate(DateFormatter.dateFormat(a.getPrescriptionDate(),
	 * dateFormat)); }
	 * 
	 * } String fulladdress = null;
	 * if(PrescriptionList.get(0).getDoctorAddress()=="") {
	 * model.addAttribute("fulladdress", PrescriptionList.get(0).getFinalAddress());
	 * }else { model.addAttribute("fulladdress",
	 * PrescriptionList.get(0).getDoctorAddress()); } logger.info("prescriptionList"
	 * + PrescriptionList); model.addAttribute("prescriptionList",
	 * PrescriptionList); } catch (RestClientException e) { e.printStackTrace();
	 * logger.error("prescriptionList" + e.getMessage()); }
	 * 
	 * try { PrescriptionModel[] prescriptionMedList =
	 * restTemplate.getForObject(env.getUserUrl() +
	 * "rest-viewCurrentPrescriptionMedList?uid=" + userId + "&id=" + id1 + "&date="
	 * + date1, PrescriptionModel[].class); List<PrescriptionModel>
	 * PrescriptionMedList = Arrays.asList(prescriptionMedList);
	 * model.addAttribute("prescriptionMedList", PrescriptionMedList);
	 * logger.info("prescriptionMedList" + PrescriptionMedList); } catch
	 * (RestClientException e) { e.printStackTrace();
	 * logger.error("prescriptionMedList" + e.getMessage()); }
	 * 
	 * try { PrescriptionModel[] prescriptionTestList =
	 * restTemplate.getForObject(env.getUserUrl() +
	 * "rest-viewCurrentPrescriptionTestList?uid=" + userId + "&id=" + id1 +
	 * "&date=" + date1, PrescriptionModel[].class); List<PrescriptionModel>
	 * PrescriptionTestList = Arrays.asList(prescriptionTestList);
	 * model.addAttribute("prescriptionTestList", PrescriptionTestList);
	 * logger.info("prescriptionTestList" + PrescriptionTestList); } catch
	 * (RestClientException e) { e.printStackTrace();
	 * logger.error("prescriptionTestList: " + e.getMessage()); }
	 * logger.info("Method : viewPatientCurrentPrescription ends");
	 * 
	 * return "doctor/doctor-prescription"; }
	 */
	// Current test details(Medication)

	@SuppressWarnings("unchecked")
	@GetMapping("doctor-patient-medication-test-details")
	public @ResponseBody List<PatientMedicationModel> viewPatientTestDetails(Model model, HttpSession session) {

		logger.info("Method : viewPatientTestDetails starts");
		JsonResponse<List<PatientMedicationModel>> resp = new JsonResponse<List<PatientMedicationModel>>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("PATIENT_ID");

		} catch (Exception e) {
			e.printStackTrace();
		}
		if (resp.getMessage() != null) {

			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		try {
			resp = restTemplate.getForObject(env.getDoctorUrl() + "rest-view-testDetails?uId=" + userId,
					JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		logger.info("Method : viewPatientTestDetails ends");
		return resp.getBody();
	}

	/**************** View Doctor details to show in accordion *******************/

	@SuppressWarnings("unchecked")
	@GetMapping("doctor-patient-medication-view-doctor-details")
	public @ResponseBody JsonResponse<List<PatientMedicationModel>> viewPatientCurrentDrDetails(Model model,
			HttpSession session) {

		logger.info("Method : viewPatientCurrentDrDetails starts");
		JsonResponse<List<PatientMedicationModel>> resp = new JsonResponse<List<PatientMedicationModel>>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("PATIENT_ID");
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

	// EMR FUNCTIONALITY START
	@GetMapping("view-doctor-patient-details")
	public String viewPatientDetails(Model model, HttpSession session, @RequestParam("id") Optional<String> encodeId,
			@RequestParam("apptId") Optional<String> appointmentId) {
		logger.info("Method : viewPatientDetails starts");
//		if(encodeId.get().getBytes()!=null && appointmentId.get()!=null) {

		if (encodeId.isPresent() && !Util.isNull(encodeId.get().getBytes()) && appointmentId.isPresent()
				&& !Util.isNull(appointmentId.get().getBytes())) {
			byte[] decodeId = Base64.getDecoder().decode(encodeId.get().getBytes());
			String patid = (new String(decodeId));
			System.out.println("patid" + patid);

			session.setAttribute("PATIENT_ID", patid);
			session.setAttribute("apptId", appointmentId.get());

			try {

				DropDownModel[] allerName = restTemplate.getForObject(env.getUserUrl() + "get-allerName-list",
						DropDownModel[].class);
				List<DropDownModel> alernameList = Arrays.asList(allerName);

				model.addAttribute("alernameList", alernameList);
			} catch (Exception e) {
				e.printStackTrace();

			}

			try {

				DropDownModel[] allerName = restTemplate.getForObject(env.getUserUrl() + "get-allertype-list",
						DropDownModel[].class);
				List<DropDownModel> alertypeList = Arrays.asList(allerName);

				model.addAttribute("alertypeList", alertypeList);
			} catch (Exception e) {
				e.printStackTrace();

			}

			try {

				DropDownModel[] allerName = restTemplate.getForObject(env.getUserUrl() + "get-bname-list",
						DropDownModel[].class);
				List<DropDownModel> bnamelist = Arrays.asList(allerName);

				model.addAttribute("bioMedicalList", bnamelist);
			}

			catch (Exception e) {
				e.printStackTrace();

			}
			String userId = "";

			try {
				userId = (String) session.getAttribute("PATIENT_ID");
			} catch (Exception e) {
				e.printStackTrace();
			}
			model.addAttribute("patId", userId);
		} else {

			String userId = "";
			try {
				userId = (String) session.getAttribute("PATIENT_ID");
			} catch (Exception e) {
				e.printStackTrace();
			}
			System.out.println("else patid" + userId);
			model.addAttribute("patId", userId);
		}
		logger.info("Method : viewPatientDetails ends");
		return "doctor/patientrdetails";
	}

	@PostMapping("view-doctor-patient-upload-file")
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

	@SuppressWarnings("unused")
	private String saveAllImageString(byte[] imageBytes, String ext) {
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

			Path path = Paths.get(env.getFileUploadMaster() + imageName);
			if (imageBytes != null) {
				Files.write(path, imageBytes);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Method : saveAllImage ends");
		return imageName;

	}

	@PostMapping("view-doctor-patient-details-delete-file")
	public @ResponseBody JsonResponse<Object> deleteFile(HttpSession session) {
		logger.info("Method : deleteFile controller function 'post-mapping' starts");

		JsonResponse<Object> response = new JsonResponse<Object>();

		try {
			session.removeAttribute("quotationPFile");
		} catch (RestClientException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.info("Method : deleteFile controller function 'post-mapping' ends");
		return response;
	}

	@SuppressWarnings("unchecked")

	@GetMapping("view-doctor-patient-details-edit")
	public @ResponseBody JsonResponse<PatientDetailsNewModel> editpatientnew(Model model, HttpSession session) {

		logger.info("Method : editpatientnew starts");

		JsonResponse<PatientDetailsNewModel> jsonResponse = new JsonResponse<PatientDetailsNewModel>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("PATIENT_ID");

			jsonResponse = restTemplate.getForObject(env.getUserUrl() + "editpatientnew?id=" + userId,
					JsonResponse.class);

			ObjectMapper mapper = new ObjectMapper();
			PatientDetailsNewModel customerNewModel = mapper.convertValue(jsonResponse.getBody(),
					new TypeReference<PatientDetailsNewModel>() {
					});

			String profile = null;
			if (customerNewModel.getFileDetails() != null && customerNewModel.getFileDetails() != ""
					&& !customerNewModel.getFileDetails().equals("null")) {

				profile = env.getBaseURL() + "document/profile/" + customerNewModel.getFileDetails();
				customerNewModel.setFileDetails(profile);
			}

			jsonResponse.setBody(customerNewModel);
		} catch (Exception e) {
			e.printStackTrace();
		}

		if (jsonResponse.getMessage() != null && jsonResponse.getMessage() != "") {
			jsonResponse.setCode(jsonResponse.getMessage());
			jsonResponse.setMessage("Unsuccess");

		} else {
			jsonResponse.setMessage("Success");
		}

		logger.info("Method : editpatientnew ends");
		return jsonResponse;
	}

	@SuppressWarnings("unchecked")

	@GetMapping("view-doctor-patient-details-edit-vitalsign")
	public @ResponseBody JsonResponse<PatientDetailsNewModel> editpatientvitalsignnew(Model model,
			HttpSession session) {

		logger.info("Method : editpatientvitalsignnew starts");

		JsonResponse<PatientDetailsNewModel> jsonResponse = new JsonResponse<PatientDetailsNewModel>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("PATIENT_ID");
			jsonResponse = restTemplate.getForObject(env.getUserUrl() + "editpatientvitalsignnew?id=" + userId,
					JsonResponse.class);

		} catch (Exception e) {
			e.printStackTrace();
		}

		if (jsonResponse.getMessage() != null && jsonResponse.getMessage() != "") {
			jsonResponse.setCode(jsonResponse.getMessage());
			jsonResponse.setMessage("Unsuccess");

		} else {
			jsonResponse.setMessage("Success");
		}

		logger.info("Method : editpatientvitalsignnew ends");
		return jsonResponse;
	}

	@GetMapping("doctor-view-patient-history")
	public String viewPatientHistory(Model model, HttpSession session) {
		logger.info("Method : viewPatientHistory starts");
		logger.info("Method : viewPatientHistory ends");
		return "doctor/doctor-view-patient-history";
	}

	@SuppressWarnings("unchecked")
	@GetMapping("doctor-view-patient-history-through-ajax")
	public @ResponseBody List<PatientHistoryModel> getAllPatientHistory(HttpSession session) {

		logger.info("Method :getAllPatientHistory starts");

		JsonResponse<List<PatientHistoryModel>> resp = new JsonResponse<List<PatientHistoryModel>>();
		String userId = "";
		userId = (String) session.getAttribute("PATIENT_ID");
		try {

			resp = restTemplate.getForObject(env.getUserUrl() + "getAllPatientHistory?id=" + userId,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<PatientHistoryModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<PatientHistoryModel>>() {
				});
		String dateFormat = "";
		try {
			dateFormat = (String) session.getAttribute("DATEFORMAT");
		} catch (Exception e) {

		}
		for (PatientHistoryModel a : patientHistoryModel) {
			if (a.getDate() != null && a.getDate() != "") {
				a.setDate(DateFormatter.dateFormat(a.getDate(), dateFormat));
			}
		}

		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :getAllPatientHistory ends");
		return resp.getBody();
	}

	@SuppressWarnings("unchecked")

	@GetMapping("doctor-view-patient-history-major-surgery")
	public @ResponseBody List<PatientHistoryModel> getPatientHistoryMajorSurgery(HttpSession session) {

		logger.info("Method :getPatientHistoryMajorSurgery starts");

		JsonResponse<List<PatientHistoryModel>> resp = new JsonResponse<List<PatientHistoryModel>>();
		String userId = "";
		userId = (String) session.getAttribute("PATIENT_ID");
		try {

			resp = restTemplate.getForObject(env.getUserUrl() + "getPatientHistoryMajorSurgery?id=" + userId,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<PatientHistoryModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<PatientHistoryModel>>() {
				});
		String dateFormat = "";
		try {
			dateFormat = (String) session.getAttribute("DATEFORMAT");
		} catch (Exception e) {

		}
		for (PatientHistoryModel a : patientHistoryModel) {
			if (a.getSurgeryDate() != null && a.getSurgeryDate() != "") {
				a.setSurgeryDate(DateFormatter.dateFormat(a.getSurgeryDate(), dateFormat));
			}
		}

		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :getPatientHistoryMajorSurgery ends");
		// System.out.println("RESPONSE" + resp);
		return resp.getBody();
	}

	/*
	 * VIEW MEDICAL CONDITION
	 */
	@SuppressWarnings("unchecked")

	@GetMapping("doctor-view-patient-history-medical-condition")
	public @ResponseBody List<PatientHistoryModel> getPatientHistoryMedicalCondition(HttpSession session) {

		logger.info("Method :getPatientHistoryMedicalCondition starts");

		JsonResponse<List<PatientHistoryModel>> resp = new JsonResponse<List<PatientHistoryModel>>();
		String userId = "";
		userId = (String) session.getAttribute("PATIENT_ID");
		try {

			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getPatientHistoryMedicalCondition?id=" + userId,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<PatientHistoryModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<PatientHistoryModel>>() {
				});
		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :getPatientHistoryMedicalCondition ends");
		return resp.getBody();
	}

	@GetMapping("doc-view-patient-immunization")
	public String viewPatientImmunization(Model model, HttpSession session) {
		logger.info("Method : viewPatientImmunization starts");

		// drop down for Immunization Type
		try {
			DropDownModel[] immuType = restTemplate.getForObject(env.getUserUrl() + "getImmunizationTypeList",
					DropDownModel[].class);
			List<DropDownModel> immunizationTypeList = Arrays.asList(immuType);
			model.addAttribute("immunizationTypeList", immunizationTypeList);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		String userId = "";

		try {
			userId = (String) session.getAttribute("PATIENT_ID");
		} catch (Exception e) {
			e.printStackTrace();
		}
		model.addAttribute("patId", userId);

		logger.info("Method : viewPatientImmunization ends");
		return "doctor/docpatientImmunization";
	}

	/**************************************
	 * Immunization
	 ************************************/
	/*
	 * View patient immunization
	 */
	@SuppressWarnings("unchecked")
	@GetMapping("doc-view-patient-immunization-viewDetails")
	public @ResponseBody List<ImmunizationModel> viewPatientImmunizThroughAjax(@RequestParam String userId,
			HttpSession session, Model model) {

		logger.info("Method : viewPatientImmunizThroughAjax starts");

		JsonResponse<List<ImmunizationModel>> resp = new JsonResponse<List<ImmunizationModel>>();

		try {
			resp = restTemplate.getForObject(env.getUserUrl() + "viewPatientImmunization?id=" + userId,
					JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		logger.info("Method : viewPatientImmunizThroughAjax ends");
		return resp.getBody();
	}
	/*
	 * ADD FOR IMMUNIZATION
	 */

	@SuppressWarnings("unchecked")
	@PostMapping("doc-view-patient-immunization-addDetails")
	public @ResponseBody JsonResponse<Object> addImunizationByDoctor(@RequestBody ImmunizationModel immuModel,
			HttpSession session) {
		logger.info("Method : addImunizationByDoctor starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();
		String userId = "";
		String dateFormat = "";
		try {
			dateFormat = (String) session.getAttribute("DATEFORMAT");
			userId = (String) session.getAttribute("PATIENT_ID");
		} catch (Exception e) {
			e.printStackTrace();
		}

		if (immuModel.getImmunizationDate() != null && immuModel.getImmunizationDate() != "") {
			immuModel.setImmunizationDate(DateFormatter.inputDateFormat(immuModel.getImmunizationDate(), dateFormat));
		}
		System.out.println("immuModel 111===" + immuModel);
		immuModel.setPatientId(userId);
		System.out.println("immuModel===" + immuModel);
		try {
			resp = restTemplate.postForObject(env.getUserUrl() + "addImunization", immuModel, JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}
		logger.info("Method : addImunizationByDoctor starts");
		return resp;
	}
	/*
	 * Edit Imunization
	 * 
	 */

	@SuppressWarnings("unchecked")
	@GetMapping("doc-view-patient-immunization-edit")
	public @ResponseBody JsonResponse<ImmunizationModel> editPatientImunizationByDoctor(@RequestParam String id,
			HttpSession session) {
		logger.info("Method : editPatientImunizationByDoctor starts");

		JsonResponse<ImmunizationModel> jsonResponse = new JsonResponse<ImmunizationModel>();

		try {
			jsonResponse = restTemplate.getForObject(env.getUserUrl() + "edit-patient-imunization?id=" + id,
					JsonResponse.class);

		} catch (RestClientException e) {
			e.printStackTrace();
		}

		ObjectMapper mapper = new ObjectMapper();

		ImmunizationModel immuModel = mapper.convertValue(jsonResponse.getBody(),
				new TypeReference<ImmunizationModel>() {
				});
		String dateFormat = "";
		try {
			dateFormat = (String) session.getAttribute("DATEFORMAT");
		} catch (Exception e) {
			e.printStackTrace();
		}

		if (immuModel.getImmunizationDate() != null && immuModel.getImmunizationDate() != "") {
			immuModel.setImmunizationDate(DateFormatter.dateFormat(immuModel.getImmunizationDate(), dateFormat));
		}

		jsonResponse.setBody(immuModel);
		if (jsonResponse.getMessage() != null && jsonResponse.getMessage() != "") {
			jsonResponse.setCode(jsonResponse.getMessage());
			jsonResponse.setMessage("Unsuccess");

		} else {
			jsonResponse.setMessage("Success");
		}

		logger.info("Method : editPatientImunizationByDoctor ends");
		System.out.println("editPatientImunization" + jsonResponse);
		return jsonResponse;
	}

	@GetMapping("doc-view-patient-lifestyle-history")
	public String viewPatientLifeHistory(Model model, HttpSession session) {
		logger.info("Method : viewPatientLifeHistory starts");

		try {
			DropDownModel[] smoking = restTemplate.getForObject(env.getUserUrl() + "getSmokingList",
					DropDownModel[].class);
			List<DropDownModel> getSmokingList = Arrays.asList(smoking);
			model.addAttribute("getSmokingList", getSmokingList);
			// System.out.println("getSmokingList"+getSmokingList);
		} catch (RestClientException e) {
			e.printStackTrace();

		}

		try {
			DropDownModel[] alcohol = restTemplate.getForObject(env.getUserUrl() + "getAlcoholList",
					DropDownModel[].class);
			List<DropDownModel> getAlcoholList = Arrays.asList(alcohol);
			model.addAttribute("getAlcoholList", getAlcoholList);

		} catch (RestClientException e) {
			e.printStackTrace();

		}
		logger.info("Method : viewPatientLifeHistory ends");
		return "doctor/docpatientLifeHistory";
	}

	/************************************
	 * Life Style History
	 **************************************/
	@SuppressWarnings("unchecked")
	@GetMapping("doc-view-patient-lifestyle-history-edit")
	public @ResponseBody JsonResponse<LifeStyleHistoryModel> editpatientLifeStyleByDoctor(HttpSession session) {

		logger.info("Method : editpatientLifeStyleByDoctor starts");

		JsonResponse<LifeStyleHistoryModel> response = new JsonResponse<LifeStyleHistoryModel>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("PATIENT_ID");
			response = restTemplate.getForObject(env.getUserUrl() + "editpatientLifeStyle?id=" + userId,
					JsonResponse.class);
		} catch (

		RestClientException e) {
			e.printStackTrace();
		}

		ObjectMapper mapper = new ObjectMapper();

		LifeStyleHistoryModel customer = mapper.convertValue(response.getBody(),
				new TypeReference<LifeStyleHistoryModel>() {
				});

		response.setBody(customer);
		if (response.getMessage() != null && response.getMessage() != "") {
			response.setCode(response.getMessage());
			response.setMessage("Unsuccess");

		} else {
			response.setMessage("Success");
		}
		// System.out.println("webbbb====" + response);
		logger.info("Method : editpatientLifeStyleByDoctor ends");
		return response;
	}

	/*
	 * ADD FOR LIFE STYLE HISTORY
	 */
	@SuppressWarnings("unchecked")
	@PostMapping("/doc-view-patient-lifestyle-history-add")
	public @ResponseBody JsonResponse<Object> addPatientLifeHistoryByDoctor(Model model, HttpSession session,

			@RequestBody LifeStyleHistoryModel lifeStyleHistoryModel) {

		logger.info("Method : addPatientLifeHistoryByDoctor starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();
		String userId = "";

		try {
			userId = (String) session.getAttribute("USER_ID");

		} catch (Exception e) {
			e.printStackTrace();
		}

		lifeStyleHistoryModel.setPatientId(userId);
		System.out.println("lifeStyleHistoryModel===" + lifeStyleHistoryModel);
		try {
			resp = restTemplate.postForObject(env.getUserUrl() + "patientLifeHistoryAdd", lifeStyleHistoryModel,
					JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method : addPatientLifeHistoryByDoctor ends");

		return resp;
	}

	@GetMapping("doc-view-patient-treatment-tracker")
	public String viewPatientTreatmentTracker(Model model, HttpSession session) {
		logger.info("Method : viewPatientTreatmentTracker starts");
		logger.info("Method : viewPatientTreatmentTracker ends");
		return "doctor/docpatientTreatmentTracker";
	}

	@SuppressWarnings("unchecked")

	@GetMapping("doc-view-patient-treatment-tracker-user")
	public @ResponseBody List<TreatmentTrackerModel> getPatientTreatmentTracker(HttpSession session) {

		logger.info("Method :getPatientTreatmentTracker starts");

		JsonResponse<List<TreatmentTrackerModel>> resp = new JsonResponse<List<TreatmentTrackerModel>>();

		String userId = "";
		try {
			userId = (String) session.getAttribute("PATIENT_ID");
			resp = restTemplate.getForObject(env.getUserUrl() + "rest-getPatientTreatmentTracker?id=" + userId,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<TreatmentTrackerModel> treatmentTrackerModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<TreatmentTrackerModel>>() {
				});
		String dateFormat = "";
		try {
			dateFormat = (String) session.getAttribute("DATEFORMAT");
		} catch (Exception e) {

		}
		for (TreatmentTrackerModel a : treatmentTrackerModel) {
			if (a.getFromDate() != null && a.getFromDate() != "") {
				a.setFromDate(DateFormatter.dateFormat(a.getFromDate(), dateFormat));
			}
			if (a.getToDate() != null && a.getToDate() != "") {
				a.setToDate(DateFormatter.dateFormat(a.getToDate(), dateFormat));
			}
			// System.out.println(treatmentTrackerModel);

		}

		resp.setBody(treatmentTrackerModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :getPatientTreatmentTracker ends");
		// System.out.println("RESPONSE" + resp);
		return resp.getBody();
	}

	@GetMapping("doc-view-patient-family-details")
	public String viewPatientFaimilyDetails(Model model, HttpSession session) {
		logger.info("Method : viewPatientFaimilyDetails starts");
		logger.info("Method : viewPatientFaimilyDetails ends");
		return "doctor/docpatientFamilyDtls";
	}

	@SuppressWarnings("unchecked")
	@GetMapping("doc-view-patient-family-details-familydata")
	public @ResponseBody List<PatientFamilyDetailsModel> viewPatientFamilyDataDetails(Model model,
			HttpSession session) {

		logger.info("Method :viewPatientFamilyDataDetails starts");

		JsonResponse<List<PatientFamilyDetailsModel>> resp = new JsonResponse<List<PatientFamilyDetailsModel>>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("PATIENT_ID");
			resp = restTemplate.getForObject(env.getUserUrl() + "viewPatientFamilyDataDetails?id=" + userId,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<PatientFamilyDetailsModel> familydetailsModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<PatientFamilyDetailsModel>>() {
				});
		String dateFormat = "";
		try {
			dateFormat = (String) session.getAttribute("DATEFORMAT");
		} catch (Exception e) {

		}
		for (PatientFamilyDetailsModel a : familydetailsModel) {
			if (a.getBirthDate() != null && a.getBirthDate() != "") {
				a.setBirthDate(DateFormatter.dateFormat(a.getBirthDate(), dateFormat));
			}
			if (a.getSince() != null && a.getSince() != "") {
				a.setSince(DateFormatter.dateFormat(a.getSince(), dateFormat));
			}
		}

		resp.setBody(familydetailsModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :viewPatientFamilyDataDetails ends");
		return resp.getBody();
	}

	// EMR FUNCTIONALITY START Emergency access
	@GetMapping("view-doctor-patient-details-emergency-access")
	public String emergenCyAccess(Model model, HttpSession session, @RequestParam("id") String encodeId,
			@RequestParam("apptId") String appointmentId) {
		logger.info("Method : viewPatientDetails starts");
		// System.out.println("@@@@@id@@@@@@@@"+id);
		byte[] decodeId = Base64.getDecoder().decode(encodeId.getBytes());
		// byte[] appointmentId = Base64.getDecoder().decode(appointId.getBytes());
		// System.out.println(appointId);
		String patid = (new String(decodeId));
		session.setAttribute("PATIENT_ID", patid);
		session.setAttribute("apptId", appointmentId);
		try {

			DropDownModel[] allerName = restTemplate.getForObject(env.getUserUrl() + "get-allerName-list",
					DropDownModel[].class);
			List<DropDownModel> alernameList = Arrays.asList(allerName);

			model.addAttribute("alernameList", alernameList);
		} catch (Exception e) {
			e.printStackTrace();

		}

		try {

			DropDownModel[] allerName = restTemplate.getForObject(env.getUserUrl() + "get-allertype-list",
					DropDownModel[].class);
			List<DropDownModel> alertypeList = Arrays.asList(allerName);

			model.addAttribute("alertypeList", alertypeList);
		} catch (Exception e) {
			e.printStackTrace();

		}

		try {

			DropDownModel[] allerName = restTemplate.getForObject(env.getUserUrl() + "get-bname-list",
					DropDownModel[].class);
			List<DropDownModel> bnamelist = Arrays.asList(allerName);

			model.addAttribute("bnamelist", bnamelist);
		}

		catch (Exception e) {
			e.printStackTrace();

		}
		String userId = "";

		try {
			userId = (String) session.getAttribute("PATIENT_ID");
		} catch (Exception e) {
			e.printStackTrace();
		}
		model.addAttribute("patId", userId);

		logger.info("Method : viewPatientDetails ends");
		return "doctor/patientrdetails";
	}

	// EMR FUNCTIONALITY START walk in patient
	@GetMapping("view-doctor-patient-details-show-emr")
	public String viewPatientDetails1(Model model, HttpSession session, @RequestParam("id") String id,
			@RequestParam("pw") String pw, @RequestParam("apptId") String appointmentId) {
		logger.info("Method : viewPatientDetails starts");
		byte[] decodeId = Base64.getDecoder().decode(id.getBytes());
		// byte[] appointmentId = Base64.getDecoder().decode(appointId.getBytes());
		// System.out.println(appointId);
		String patid = (new String(decodeId));
		session.setAttribute("PATIENT_ID", patid);
		session.setAttribute("apptId", appointmentId);
		try {

			DropDownModel[] allerName = restTemplate.getForObject(env.getUserUrl() + "get-allerName-list",
					DropDownModel[].class);
			List<DropDownModel> alernameList = Arrays.asList(allerName);

			model.addAttribute("alernameList", alernameList);
		} catch (Exception e) {
			e.printStackTrace();

		}

		try {

			DropDownModel[] allerName = restTemplate.getForObject(env.getUserUrl() + "get-allertype-list",
					DropDownModel[].class);
			List<DropDownModel> alertypeList = Arrays.asList(allerName);

			model.addAttribute("alertypeList", alertypeList);
		} catch (Exception e) {
			e.printStackTrace();

		}

		try {

			DropDownModel[] allerName = restTemplate.getForObject(env.getUserUrl() + "get-bname-list",
					DropDownModel[].class);
			List<DropDownModel> bioMedicalList = Arrays.asList(allerName);

			model.addAttribute("bioMedicalList", bioMedicalList);
		} catch (Exception e) {
			e.printStackTrace();

		}
		String userId = "";

		try {
			userId = (String) session.getAttribute("PATIENT_ID");
		} catch (Exception e) {
			e.printStackTrace();
		}
		model.addAttribute("patId", userId);

		logger.info("Method : viewPatientDetails ends");
		return "doctor/patientrdetails";
	}
	/*
	 * save vitals
	 */

	@SuppressWarnings("unchecked")
	@PostMapping("view-doctor-patient-details-vitals-add")
	public @ResponseBody JsonResponse<Object> addvitalsSignByDoctor(
			@RequestBody PatientDetailsNewModel patientDetailsNewModel, HttpSession session) {
		logger.info("Method : addvitalsSignByDoctor starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();

		String userId = "";

		try {
			userId = (String) session.getAttribute("PATIENT_ID");

		} catch (Exception e) {
			e.printStackTrace();
		}

		// BigInteger pId = new BigInteger(userId);

		patientDetailsNewModel.setUserId(userId);
		try {
			resp = restTemplate.postForObject(env.getUserUrl() + "addvitalsSign", patientDetailsNewModel,
					JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		if (resp.getMessage() == "" || resp.getMessage() == null) {

			resp.setMessage("Success");
		}

		logger.info("Method : addvitalsSignByDoctor starts");
		return resp;
	}

	/*
	 * view emergency contact
	 */
	@SuppressWarnings("unchecked")
	@GetMapping("view-doctor-patient-details-edit-emercontact")
	public @ResponseBody List<PatientDetailsNewModel> editpatientemercontactnewByDoctor(HttpSession session) {

		logger.info("Method :editpatientemercontactnewByDoctor starts");

		JsonResponse<List<PatientDetailsNewModel>> resp = new JsonResponse<List<PatientDetailsNewModel>>();
		String userId = "";
		try {
			userId = (String) session.getAttribute("PATIENT_ID");
			resp = restTemplate.getForObject(env.getUserUrl() + "patientemercontactnew?id=" + userId,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<PatientDetailsNewModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<PatientDetailsNewModel>>() {
				});
		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}
		logger.info("Method :editpatientemercontactnewByDoctor ends");
		return resp.getBody();
	}

	/*
	 * Allergy Save
	 * 
	 */
	@SuppressWarnings("unchecked")
	@PostMapping("view-doctor-patient-details-alergy-save")
	public @ResponseBody JsonResponse<Object> savedpatallergyByDoctor(
			@RequestBody PatientDetailsNewModel patientDetailsNewModel, HttpSession session) {
		logger.info("Method : savedpatallergyByDoctor starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();

		String userId = "";

		try {
			userId = (String) session.getAttribute("PATIENT_ID");

		} catch (Exception e) {
			e.printStackTrace();
		}

		// BigInteger pId = new BigInteger(userId);

		patientDetailsNewModel.setUserId(userId);

		try {
			resp = restTemplate.postForObject(env.getUserUrl() + "savedpatallergy", patientDetailsNewModel,
					JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		System.out.println("savedpatallergy" + resp);
		logger.info("Method : saveemercontactdetailsByDoctor starts");
		return resp;
	}

	/*
	 * VIEW alergy
	 */

	@SuppressWarnings("unchecked")
	@GetMapping("view-doctor-patient-details-alergy-through-ajax")
	public @ResponseBody List<PatientDetailsNewModel> getallergynewviewByDoctor(HttpSession session) {

		logger.info("Method :getallergynewviewByDoctor starts");

		JsonResponse<List<PatientDetailsNewModel>> resp = new JsonResponse<List<PatientDetailsNewModel>>();
		String userId = "";

		try {
			userId = (String) session.getAttribute("PATIENT_ID");
			resp = restTemplate.getForObject(env.getUserUrl() + "getallergynewview?id=" + userId, JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<PatientDetailsNewModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<PatientDetailsNewModel>>() {
				});
		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :getallergynewviewByDoctor ends");
		return resp.getBody();
	}

	/*
	 * view family doctor
	 */
	@SuppressWarnings("unchecked")
	@GetMapping("view-doctor-patient-details-edit-famdoc")
	public @ResponseBody List<PatientDetailsNewModel> editpatientfamdocnewByDoctor(HttpSession session) {

		logger.info("Method :editpatientfamdocnewByDoctor starts");

		JsonResponse<List<PatientDetailsNewModel>> resp = new JsonResponse<List<PatientDetailsNewModel>>();

		String userId = "";
		try {
			userId = (String) session.getAttribute("PATIENT_ID");
			resp = restTemplate.getForObject(env.getUserUrl() + "editpatientfamdocnew?id=" + userId,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<PatientDetailsNewModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<PatientDetailsNewModel>>() {
				});

		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}
		logger.info("Method :editpatientfamdocnewByDoctor ends");
		return resp.getBody();
	}
	/*
	 * VIEW biomedical
	 */

	@SuppressWarnings("unchecked")
	@GetMapping("view-doctor-patient-details-biomedical-through-ajax")
	public @ResponseBody List<PatientDetailsNewModel> getbiomedicalnewviewByDoctor(HttpSession session) {

		logger.info("Method :getbiomedicalnewviewByDoctor starts");

		JsonResponse<List<PatientDetailsNewModel>> resp = new JsonResponse<List<PatientDetailsNewModel>>();

		String userId = "";

		try {
			userId = (String) session.getAttribute("PATIENT_ID");
			resp = restTemplate.getForObject(env.getUserUrl() + "getbiomedicalnewview?id=" + userId,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ObjectMapper mapper = new ObjectMapper();

		List<PatientDetailsNewModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
				new TypeReference<List<PatientDetailsNewModel>>() {
				});

		resp.setBody(patientHistoryModel);
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method :getbiomedicalnewviewByDoctor ends");
		return resp.getBody();
	}

	/*
	 * Save Biomedical
	 */

	@SuppressWarnings("unchecked")
	@PostMapping("view-doctor-patient-details-biomedical-save")
	public @ResponseBody JsonResponse<Object> savebiomedicalByDoctor(
			@RequestBody PatientDetailsNewModel patientDetailsNewModel, HttpSession session) {
		logger.info("Method : savebiomedicalByDoctor starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();

		String userId = "";
		String dateformat = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			dateformat = (String) (session).getAttribute("DATEFORMAT");

			if (patientDetailsNewModel.getImplantDate() != null && patientDetailsNewModel.getImplantDate() != "") {
				patientDetailsNewModel.setImplantDate(
						DateFormatter.inputDateFormat(patientDetailsNewModel.getImplantDate(), dateformat));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		try {
			userId = (String) session.getAttribute("USER_ID");

		} catch (Exception e) {
			e.printStackTrace();
		}

		// BigInteger pId = new BigInteger(userId);

		patientDetailsNewModel.setUserId(userId);
		try {

			resp = restTemplate.postForObject(env.getUserUrl() + "savebiomedical", patientDetailsNewModel,
					JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
		}

		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method : savebiomedicalByDoctor starts");
		return resp;
	}

	/************************* Test Report *******************************/
	@GetMapping("doc-view-patient-test-report")
	public String viewPatientTestReportByDoc(Model model, HttpSession session) {

		logger.info("Method : viewPatientTestReportByDoc starts");

		logger.info("Method : viewPatientTestReportByDoc ends");
		return "doctor/docpatientTestReport";
	}

	// view
	@SuppressWarnings("unchecked")
	@GetMapping("doc-view-patient-test-report-view")
	public @ResponseBody List<LabTestReportModel> getPatientTestDetailsByDoctor(HttpSession session) {

		logger.info("Method : getPatientTestDetailsByDoctor starts");

		JsonResponse<List<LabTestReportModel>> response = new JsonResponse<List<LabTestReportModel>>();
		String userId = "";
		try {
			String dateFormat = "";
			userId = (String) session.getAttribute("PATIENT_ID");
			dateFormat = (String) session.getAttribute("DATEFORMAT");

			response = restTemplate.getForObject(env.getUserUrl() + "getpatienttestdetails?id=" + userId,
					JsonResponse.class);
			ObjectMapper mapper = new ObjectMapper();

			List<LabTestReportModel> gatPatientdetails = mapper.convertValue(response.getBody(),
					new TypeReference<List<LabTestReportModel>>() {
					});

			for (LabTestReportModel m : gatPatientdetails) {
				if (m.getTestDate() != null && m.getTestDate() != "") {
					m.setTestDate(DateFormatter.dateFormat(m.getTestDate(), dateFormat));

				}
			}

			response.setBody(gatPatientdetails);

		} catch (

		RestClientException e) {
			e.printStackTrace();
		}
		logger.info("Method : getPatientTestDetailsByDoctor ends");
		System.out.println(response.getBody());
		return response.getBody();
	}

	/************************* Medical Data Upload *******************************/
	/*
	 * Get Mapping for view-patient-medical-data-upload
	 */

	@GetMapping("doc-view-patient-medical-data-upload")
	public String viewPatientMedicalUploadByDoctor(Model model, HttpSession session) {
		logger.info("Method : viewPatientMedicalUploadByDoctor starts");
		logger.info("Method : viewPatientMedicalUploadByDoctor ends");
		return "doctor/docmedicalDataUpload";
	}

	/*
	 * Add Medical Upload
	 *
	 */
	@SuppressWarnings("unchecked")
	@PostMapping(value = "doc-view-patient-medical-data-upload-add")
	public @ResponseBody JsonResponse<Object> addMedicalUploadByDoctor(
			@RequestBody List<PatientMedicalUploadModel> patientMedicalUploadModel, HttpSession session, Model model) {
		logger.info("Method : addMedicalUploadByDoctor starts");

		System.out.println("Data=================" + patientMedicalUploadModel);

		JsonResponse<Object> res = new JsonResponse<Object>();
		List<PatientMedicalUploadModel> medicaldataList = new ArrayList<PatientMedicalUploadModel>();
		List<PatientDocumentModel> docList = new ArrayList<PatientDocumentModel>();
		String userId = "";

		try {
			userId = (String) session.getAttribute("PATIENT_ID");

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
					String delimiters = "\\.";
					String[] x = a.getFileName().split(delimiters);

					if (x[1].contentEquals("png") || x[1].contentEquals("jpg") || x[1].contentEquals("jpeg")) {

						for (String s1 : a.getDocumentFile()) {
							if (s1 != null)
								try {
									byte[] bytes = Base64.getDecoder().decode(s1);
									System.out.println("@@@@@" + bytes);
									String imageName = fileUpload.saveAllImage(bytes);
									a.setFileName(imageName);
								} catch (Exception e) {
									e.printStackTrace();
								}
						}
					} else if (x[1].contentEquals("pdf")) {
						for (String s1 : a.getDocumentFile()) {
							try {
								byte[] bytes = Base64.getDecoder().decode(s1);
								String pdfName = fileUpload.saveAllPdf(bytes);
								a.setFileName(pdfName);
							} catch (Exception e) {
								e.printStackTrace();
							}
						}
					} else if (x[1].contentEquals("docx")) {
						for (String s1 : a.getDocumentFile()) {
							try {
								byte[] bytes = Base64.getDecoder().decode(s1);
								String pdfName = fileUpload.saveAllDocx(bytes);
								a.setFileName(pdfName);
							} catch (Exception e) {
								e.printStackTrace();
							}
						}
					} else if (x[1].contentEquals("doc")) {
						for (String s1 : a.getDocumentFile()) {
							try {
								byte[] bytes = Base64.getDecoder().decode(s1);
								String pdfName = fileUpload.saveAllDoc(bytes);
								a.setFileName(pdfName);
							} catch (Exception e) {
								e.printStackTrace();
							}
						}
					} else if (x[1].contentEquals("xls")) {
						for (String s1 : a.getDocumentFile()) {
							try {
								byte[] bytes = Base64.getDecoder().decode(s1);
								String pdfName = fileUpload.saveAllXls(bytes);
								a.setFileName(pdfName);
							} catch (Exception e) {
								e.printStackTrace();
							}
						}
					} else if (x[1].contentEquals("xlsx")) {
						for (String s1 : a.getDocumentFile()) {
							try {
								byte[] bytes = Base64.getDecoder().decode(s1);
								String pdfName = fileUpload.saveAllXlsx(bytes);
								a.setFileName(pdfName);
							} catch (Exception e) {
								e.printStackTrace();
							}
						}
					}
				}
			}
		}
		System.out.println("EEEEEE" + patientMedicalUploadModel);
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
		}
		String message = res.getMessage();
		patientMedicalUploadModel.get(0).setDocumentList(docList);
		if (message != null && message != "") {

		} else {
			res.setMessage("Success");
		}
		res.setBody(medicaldataList);

		System.out.println("@@@@@RES" + res);
		logger.info("Method :  addMedicalUploadByDoctor Ends");
		return res;
	}

	/*
	 * function for View
	 * 
	 * 
	 */
	@SuppressWarnings("unchecked")
	@GetMapping(value = { "doc-view-patient-medical-data-upload-viewDetails" })
	public @ResponseBody JsonResponse<List<PatientMedicalUploadModel>> viewMedicalUploadByDoctor(HttpSession session,
			@RequestParam String type) {
		logger.info("Method : viewMedicalUploadByDoctor starts");
		List<PatientDocumentModel> documentList = new ArrayList<PatientDocumentModel>();
		List<PatientMedicalUploadModel> details = new ArrayList<PatientMedicalUploadModel>();
		JsonResponse<List<PatientMedicalUploadModel>> resp = new JsonResponse<List<PatientMedicalUploadModel>>();
		String userId = "";
		userId = (String) session.getAttribute("PATIENT_ID");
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
		} else {
			resp.setMessage("Unsuccess");
		}
		resp.setBody(details);
		System.out.println("@@@@@RES++++++++++++++" + resp);
		logger.info("Method : viewMedicalUploadByDoctor ends");
		return resp;
	}
}