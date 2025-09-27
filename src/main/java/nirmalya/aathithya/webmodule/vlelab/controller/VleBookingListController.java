package nirmalya.aathithya.webmodule.vlelab.controller;

import java.util.Arrays;
import java.util.Base64;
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

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import nirmalya.aathithya.webmodule.common.utils.DateFormatter;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.patient.model.MedicationCemistModel;
import nirmalya.aathithya.webmodule.patient.model.PatientDetailsNewModel;
import nirmalya.aathithya.webmodule.patient.model.PrescriptionModel;
import nirmalya.aathithya.webmodule.vle.model.VleBokingTestModel;
import nirmalya.aathithya.webmodule.vle.model.VleBookingListModel;
import nirmalya.aathithya.webmodule.vleadmin.model.ManageTestToVleModel;

@Controller
@RequestMapping(value = { "vlelab/" })
public class VleBookingListController {
	Logger logger = LoggerFactory.getLogger(VleBookingListController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;
	
	@GetMapping("booking-list")
	public String vleDashboard(Model model, HttpSession session) {

		logger.info("Method : vleDashboard starts");
		
		
		logger.info("Method : vleDashboard ends");
		return "vlelab/vle-bookinglist";
	}
	
	//view patient Name list 
		@SuppressWarnings("unchecked")
		@GetMapping("booking-list-patient-names")
		public @ResponseBody List<VleBookingListModel> getBookingPatientList(@RequestParam String patientId,HttpSession session) {

			logger.info("Method :getBookingPatientList starts");

			JsonResponse<List<VleBookingListModel>> resp = new JsonResponse<List<VleBookingListModel>>();
			String userId = "";
			try {
				userId = (String) session.getAttribute("USER_ID");
				System.out.println("patientId"+userId);
				
				patientId =(String) session.getAttribute("PATIENT_ID");
				System.out.println("patientId"+patientId);
				
				resp = restTemplate.getForObject(env.getVlelabUrl() + "rest-getBookingPatientList?id=" + userId, JsonResponse.class);
			} catch (Exception e) {
				e.printStackTrace();
			}
			ObjectMapper mapper = new ObjectMapper();

			List<VleBookingListModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
					new TypeReference<List<VleBookingListModel>>() {
					});
			
			String dateFormat = "";
			try {
				dateFormat = (String) session.getAttribute("DATEFORMAT");
			} catch (Exception e) {

			}
			for (VleBookingListModel a : patientHistoryModel) {

				if (a.getBookingDate() != null && a.getBookingDate() != "") {
					a.setBookingDate(DateFormatter.dateFormat(a.getBookingDate(), dateFormat));
				}
				
				/*
				 * if (a.getBookingTime() != null && a.getBookingTime() != "") {
				 * a.setBookingTime(DateFormatter.dateFormat(a.getBookingTime(), dateFormat)); }
				 */

			}

			resp.setBody(patientHistoryModel);
			if (resp.getMessage() != "" && resp.getMessage() != null) {
				resp.setCode(resp.getMessage());
				resp.setMessage("Unsuccess");
			} else {
				resp.setMessage("Success");
			}

			logger.info("Method :getBookingPatientList ends"+resp.getBody());
			return resp.getBody();
		}
		
	//view All test Data
		
		@SuppressWarnings("unchecked")
		@GetMapping("booking-list-test-list")
		public @ResponseBody List<VleBookingListModel> getAllBookingTestList(@RequestParam String bookId,HttpSession session) {

			logger.info("Method :getAllBookingTestList starts");

			JsonResponse<List<VleBookingListModel>> resp = new JsonResponse<List<VleBookingListModel>>();
			String userId = "";
			try {
				userId = (String) session.getAttribute("USER_ID");
				resp = restTemplate.getForObject(env.getVlelabUrl() + "rest-getAllBookingTestList?id=" + userId
						+"&bookId=" + bookId, JsonResponse.class);
			} catch (Exception e) {
				e.printStackTrace();
			}
			ObjectMapper mapper = new ObjectMapper();

			List<VleBookingListModel> patientHistoryModel = mapper.convertValue(resp.getBody(),
					new TypeReference<List<VleBookingListModel>>() {
					});
			
			resp.setBody(patientHistoryModel);
			if (resp.getMessage() != "" && resp.getMessage() != null) {
				resp.setCode(resp.getMessage());
				resp.setMessage("Unsuccess");
			} else {
				resp.setMessage("Success");
			}

			logger.info("Method :getAllBookingTestList ends"+resp.getBody());
			return resp.getBody();
		}
		
		/*
		 * Patient Bill
		 */
		/*
		 * Patient Bill
		 */
		@SuppressWarnings("unchecked")
		@GetMapping("booking-list-billing-prescription")
		public String viewBillingPrescription(Model model, HttpSession session, @RequestParam String patientId,
				@RequestParam String bookingId,@RequestParam String bookingDate) {
			logger.info("Method : viewBillingPrescription starts");
			byte[] encodeByte = Base64.getDecoder().decode(patientId.getBytes());
			byte[] encodeByte1 = Base64.getDecoder().decode(bookingId.getBytes());
			byte[] encodeByte2 = Base64.getDecoder().decode(bookingDate.getBytes());
			
			String patientId1 = (new String(encodeByte));
			String bookingId1 = (new String(encodeByte1));
			String bookingDate1 = (new String(encodeByte2));
			//Patient billing details
			try {
				VleBookingListModel[] billing = restTemplate.getForObject(
						env.getVlelabUrl() + "rest-viewPrescriptionBilling?patientId=" + patientId1 + "&bookingId="
								+ bookingId1+ "&bookingDate="+ bookingDate1,
						VleBookingListModel[].class);
				List<VleBookingListModel> BillingList = Arrays.asList(billing);

				logger.info("BillingList" + BillingList);
				model.addAttribute("BillingList", BillingList);
			} catch (RestClientException e) {
				e.printStackTrace();
				logger.error("BillingList" + e.getMessage());
			}
			
			  //Test list 
				try {
					VleBookingListModel[] billingTestList = restTemplate.getForObject(
							env.getVlelabUrl() + "rest-billingTestList?patientId=" + patientId1 + "&bookingId="
									+ bookingId1 + "&bookingDate=" + bookingDate1,
							VleBookingListModel[].class);
					List<VleBookingListModel> BillingTestList = Arrays.asList(billingTestList);
					model.addAttribute("BillingTestList", BillingTestList);
					System.out.println(BillingTestList);
				logger.info("BillingTestList" + BillingTestList);
				} catch (RestClientException e) {
					e.printStackTrace();
					logger.error("billingTestList" + e.getMessage());
				}
			   
			  //Test Wise Price list
				try {
					VleBookingListModel[] totalPrice = restTemplate.getForObject(
							env.getVlelabUrl() + "rest-totalPriceList?patientId=" + patientId1 + "&bookingId=" + bookingId1
									+ "&bookingDate=" + bookingDate1,
							VleBookingListModel[].class);
					List<VleBookingListModel> totalPriceList = Arrays.asList(totalPrice);
					model.addAttribute("totalPriceList", totalPriceList);
					logger.info("totalPriceList" + totalPriceList);
				} catch (RestClientException e) {
					e.printStackTrace();
					logger.error("billingTestList" + e.getMessage());
				}
			 
				  //Test Wise Test list
				try {
					VleBookingListModel[] totalTestwise = restTemplate.getForObject(
							env.getVlelabUrl() + "rest-totaltestList-testwise?patientId=" + patientId1 + "&bookingId=" + bookingId1
									+ "&bookingDate=" + bookingDate1,
							VleBookingListModel[].class);
					List<VleBookingListModel> totalTestwiseList = Arrays.asList(totalTestwise);
					model.addAttribute("totalTestwiseList", totalTestwiseList);
					logger.info("totalTestwiseList" + totalTestwiseList);
				} catch (RestClientException e) {
					e.printStackTrace();
					logger.error("totalTestwiseList" + e.getMessage());
				}
				
				  //Package Wise Price list 
			
					try {
						VleBookingListModel[] totalPackageWisePrice = restTemplate.getForObject(
								env.getVlelabUrl() + "rest-totalPackageWisePrice?patientId=" + patientId1 + "&bookingId=" + bookingId1
										+ "&bookingDate=" + bookingDate1,
								VleBookingListModel[].class);
						List<VleBookingListModel> totalPackageWisePriceList = Arrays.asList(totalPackageWisePrice);
						model.addAttribute("totalPackageWisePriceList", totalPackageWisePriceList);
						logger.info("totalPackageWisePriceList" + totalPackageWisePriceList);
					} catch (RestClientException e) {
						e.printStackTrace();
						logger.error("billingTestList" + e.getMessage());
					}
					
					  //Total Amount Received
					
					try {
						VleBookingListModel[] totalAmt = restTemplate.getForObject(
								env.getVlelabUrl() + "rest-totalAmt?patientId=" + patientId1 + "&bookingId=" + bookingId1
										+ "&bookingDate=" + bookingDate1,
								VleBookingListModel[].class);
						List<VleBookingListModel> totalAmtList = Arrays.asList(totalAmt);
						model.addAttribute("totalAmtList", totalAmtList);
						logger.error("totalAmtotalAmtListtList" +totalAmtList);
					} catch (RestClientException e) {
						e.printStackTrace();
						logger.error("totalAmtList" + e.getMessage());
					}
					
				//grand total amount with discount
					try {
						VleBookingListModel[] grandtotalAmt = restTemplate.getForObject(
								env.getVlelabUrl() + "rest-grandtotalAmt?patientId=" + patientId1 + "&bookingId=" + bookingId1
										+ "&bookingDate=" + bookingDate1,
								VleBookingListModel[].class);
						List<VleBookingListModel> grandtotalAmtList = Arrays.asList(grandtotalAmt);
						model.addAttribute("grandtotalAmtList", grandtotalAmtList);
					} catch (RestClientException e) {
						e.printStackTrace();
						logger.error("grandtotalAmtList" + e.getMessage());
					}		
	
				 
			logger.info("Method : viewBillingPrescription ends");

			return "vlelab/patient-billing";
		}
		
		@SuppressWarnings("unchecked")
		@PostMapping("/booking-list-debit-price")
		public @ResponseBody JsonResponse<Object> addAssignVle(HttpSession session,
				@RequestBody VleBookingListModel vleBookingListModel) {
			logger.info("Method : addAssignVle starts"+vleBookingListModel);
		JsonResponse<Object> resp = new JsonResponse<Object>();
			try {
				resp = restTemplate.postForObject(env.getVlelabUrl() + "rest-debitPrice", vleBookingListModel,
						JsonResponse.class);
				ObjectMapper mapper = new ObjectMapper();

				List<VleBookingListModel> seat = mapper.convertValue(resp.getBody(),
						new TypeReference<List<VleBookingListModel>>() {
						});

				resp.setBody(seat);
			} catch (Exception e) {

				e.printStackTrace();
			}
			if (resp.getMessage() != "" && resp.getMessage() != null) {
				resp.setCode(resp.getMessage());
				resp.setMessage("Unsuccess");
			} else {
				resp.setMessage("Success");

			}
			logger.info("Method : addAssignVle ends"+resp);

			return resp;
		}
		@SuppressWarnings("unchecked")
		@PostMapping("/booking-list-calculate-discount-price")
		public @ResponseBody JsonResponse<Object> addDiscountPrice(HttpSession session,
				@RequestBody VleBookingListModel vleBookingListModel) {
			logger.info("Method : addDiscountPrice starts"+vleBookingListModel);
		JsonResponse<Object> resp = new JsonResponse<Object>();
			try {
				resp = restTemplate.postForObject(env.getVlelabUrl() + "rest-addDiscountPrice", vleBookingListModel,
						JsonResponse.class);
				ObjectMapper mapper = new ObjectMapper();

				List<VleBookingListModel> seat = mapper.convertValue(resp.getBody(),
						new TypeReference<List<VleBookingListModel>>() {
						});

				resp.setBody(seat);
			} catch (Exception e) {

				e.printStackTrace();
			}
			if (resp.getMessage() != "" && resp.getMessage() != null) {
				resp.setCode(resp.getMessage());
				resp.setMessage("Unsuccess");
			} else {
				resp.setMessage("Success");

			}
			logger.info("Method : addDiscountPrice ends"+resp);

			return resp;
		}
		
}
