package nirmalya.aathithya.webmodule.chemist.controller;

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

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import nirmalya.aathithya.webmodule.chemist.model.ChemistManageMedicineModel;
import nirmalya.aathithya.webmodule.common.utils.DateFormatter;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;
import nirmalya.aathithya.webmodule.util.StringUtil;
import nirmalya.aathithya.webmodule.util.Util;


@Controller
@RequestMapping("chemist/")
public class ChemistManageMedicine {
	Logger logger = LoggerFactory.getLogger(ChemistManageMedicine.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

	@GetMapping("view-chemist-manage-medicine")
	public String viewChemistManageMedicine(Model model, HttpSession session) {

		logger.info("Method : viewChemistManageMedicine Starts");

		logger.info("Method : viewChemistManageMedicine Ends");
		return "chemist/view-chemist-manage-medicine";
	}

	/*
	 * AutoSearch For Medicine
	 */

	@SuppressWarnings("unchecked")
	@PostMapping(value = { "view-chemist-manage-medicine-medicineList" })
	public @ResponseBody JsonResponse<ChemistManageMedicineModel> getMedicineListAutoSearch(Model model,
			@RequestBody String searchValue, BindingResult result) {
		logger.info("Method : getMedicineListAutoSearch starts");
		logger.info("getMedicineListAutoSearch: " + searchValue);
		JsonResponse<ChemistManageMedicineModel> res = new JsonResponse<ChemistManageMedicineModel>();

		try {
			res = restTemplate.getForObject(env.getChemistUrl() + "getMedicineListAutoSearch?id=" + searchValue,
					JsonResponse.class);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("getMedicineListAutoSearch: " + e.getMessage());
		}

		if (res.getMessage() != null) {

			res.setCode(res.getMessage());
			res.setMessage("Unsuccess");
		} else {
			res.setMessage("success");
		}

		logger.info("Method : getMedicineListAutoSearch ends");
		return res;
	}

	/*
	 * view Medicine StockData
	 */
	@SuppressWarnings("unchecked")
	@GetMapping("view-chemist-manage-medicine-stockdata")
	public @ResponseBody List<ChemistManageMedicineModel> viewMedicineStockData(Model model, HttpSession session,
			@RequestParam String id) {

		logger.info("Method : viewMedicineStockData starts");
		JsonResponse<List<ChemistManageMedicineModel>> resp = new JsonResponse<List<ChemistManageMedicineModel>>();
		logger.info("viewMedicineStockData: " + id);
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
		} catch (Exception e) {
			e.printStackTrace();
		}

		try {
			logger.info("Method : viewMedicineStockData starts" + userId);
			resp = restTemplate.getForObject(env.getChemistUrl() + "rest-medicine-stock?id=" + id + "&uid=" + userId,
					JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
			logger.error("viewMedicineStockData: " + e.getMessage());
		}
		ObjectMapper mapper = new ObjectMapper();

		List<ChemistManageMedicineModel> medicine = mapper.convertValue(resp.getBody(),
				new TypeReference<List<ChemistManageMedicineModel>>() {
				});
		String dateFormat = "";
		try {
			dateFormat = (String) session.getAttribute("DATEFORMAT");
		} catch (Exception e) {
			e.printStackTrace();
		}
		for (ChemistManageMedicineModel a : medicine) {

			if (!StringUtil.isNull(a.getManufacturingDate())) {
				a.setManufacturingDate(DateFormatter.dateFormat(a.getManufacturingDate(), dateFormat));
			}
			if (!StringUtil.isNull(a.getExpiryDate())) {
				a.setExpiryDate(DateFormatter.dateFormat(a.getExpiryDate(), dateFormat));
			}
		}
		resp.setBody(medicine);
		if (resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method : viewMedicineStockData ends");
		return resp.getBody();
	}

	/*
	 * chemist medicine save
	 */
	@SuppressWarnings("unchecked")
	@PostMapping("view-chemist-manage-medicine-save")
	public @ResponseBody JsonResponse<Object> manageMedicineSave(HttpSession session,
			@RequestBody ChemistManageMedicineModel medicine) {

		logger.info("Method : manageMedicineSave starts");

		JsonResponse<Object> resp = new JsonResponse<Object>();
		String dateformat = "";
		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
			dateformat = (String) (session).getAttribute("DATEFORMAT");
			
			
			if (medicine.getManufacturingDate() != null && medicine.getManufacturingDate() != "") {
				medicine.setManufacturingDate(DateFormatter.inputDateFormat(medicine.getManufacturingDate(), dateformat));
			}
			
			if (medicine.getExpiryDate() != null && medicine.getExpiryDate() != "") {
				medicine.setExpiryDate(DateFormatter.inputDateFormat(medicine.getExpiryDate(), dateformat));
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		medicine.setPharmacyId(userId);
		logger.info("manageMedicineSave: " + medicine);
		try {
			resp = restTemplate.postForObject(env.getChemistUrl() + "rest-chemist-save-medicine", medicine,
					JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
			logger.error("manageMedicineSave: " + e.getMessage());
		}
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}


		logger.info("Method : manageMedicineSave ends");

		return resp;
	}

	/*
	 * view Medicine List
	 */
	@SuppressWarnings("unchecked")
	@GetMapping("view-chemist-manage-medicine-list")
	public @ResponseBody List<ChemistManageMedicineModel> viewMedicineList(Model model, HttpSession session) {

		logger.info("Method : viewMedicineList starts");
		JsonResponse<List<ChemistManageMedicineModel>> resp = new JsonResponse<List<ChemistManageMedicineModel>>();

		String userId = "";
		try {
			userId = (String) session.getAttribute("USER_ID");
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			resp = restTemplate.getForObject(env.getChemistUrl() + "rest-medicine-list?id=" + userId,
					JsonResponse.class);
		} catch (RestClientException e) {
			e.printStackTrace();
			logger.error("viewMedicineList: " + e.getMessage());
		}
		ObjectMapper mapper = new ObjectMapper();

		List<ChemistManageMedicineModel> medicine = mapper.convertValue(resp.getBody(),
				new TypeReference<List<ChemistManageMedicineModel>>() {
				});
		String dateFormat = "";
		try {
			dateFormat = (String) session.getAttribute("DATEFORMAT");
		} catch (Exception e) {
			e.printStackTrace();
		}
		for (ChemistManageMedicineModel a : medicine) {

			if (!StringUtil.isNull(a.getManufacturingDate())) {
				a.setManufacturingDate(DateFormatter.dateFormat(a.getManufacturingDate(), dateFormat));
			}
			if (!StringUtil.isNull(a.getExpiryDate())) {
				a.setExpiryDate(DateFormatter.dateFormat(a.getExpiryDate(), dateFormat));
			}
		}

		resp.setBody(medicine);
		if (resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("Unsuccess");
		} else {
			resp.setMessage("Success");
		}

		logger.info("Method : viewMedicineList ends");
		return resp.getBody();
	}
}
