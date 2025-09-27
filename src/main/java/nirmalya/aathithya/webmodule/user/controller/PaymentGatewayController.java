package nirmalya.aathithya.webmodule.user.controller;

import javax.servlet.http.HttpSession;

import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.http.client.ClientProtocolException;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestTemplate;
import nirmalya.aathithya.webmodule.user.model.PackageModel;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;

import nirmalya.aathithya.webmodule.common.utils.CommonUsed;
import nirmalya.aathithya.webmodule.common.utils.DropDownModel;
import nirmalya.aathithya.webmodule.common.utils.EnvironmentVaribles;
import nirmalya.aathithya.webmodule.common.utils.JsonResponse;


@Controller
@RequestMapping(value = { "user/" })
public class PaymentGatewayController {
	Logger logger = LoggerFactory.getLogger(PaymentGatewayController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	EnvironmentVaribles env;

//	@Autowired
//	PasswordEncoder passwordEncoder;

	
	
	/**
	 * Create Order in Razorpay
	 * 
	 * @throws JSONException
	 * @throws NumberFormatException
	 **/

	@SuppressWarnings("unchecked")
	@PostMapping("create-order-web")
	public @ResponseBody String createOrderregistration(Model model, HttpSession session, @RequestBody Map<String, Object> data)
			throws NumberFormatException, JSONException {
		logger.info("Method : createOrderregistration starts");

		logger.info("Data found successfully......"+data);

		String key_id = RazorpayKey.key_id;
		String key_secret = RazorpayKey.key_secret;

		String amount = data.get("amnt").toString();
		String orderid = data.get("orderid").toString();
		
		RazorpayClient razorpayClient = null;
		try {
			razorpayClient = new RazorpayClient(key_id, key_secret);
		} catch (Exception e1) {
			e1.printStackTrace();
		}

		JSONObject options = new JSONObject();
		options.put("amount", Double.parseDouble(amount) * 100);
		options.put("currency", "INR");
		options.put("receipt", orderid);
		Order order = null;
		try {
			order = razorpayClient.Orders.create(options);
		} catch (Exception e) {
			e.printStackTrace();
		}

		JSONObject jsonObj = order.toJson();

		String userid = (String) session.getAttribute("USER_ID");
		String username = (String) session.getAttribute("USER_NAME");
		String usermob = (String) session.getAttribute("USER_MOBILE");
		String useremail = (String) session.getAttribute("USER_EMAIL");

		jsonObj.put("userid", userid);
		jsonObj.put("username", username);
		jsonObj.put("usermob", usermob);
		jsonObj.put("useremail", useremail);
		jsonObj.put("key_id", key_id);
		jsonObj.put("key_secret", key_secret);

		logger.info(jsonObj.toString());

		/* Save your data to DB */
		JsonResponse<Object> resp = new JsonResponse<Object>();
		DropDownModel dropdownModel = new DropDownModel();
		dropdownModel.setKey(orderid);
		dropdownModel.setCode(jsonObj.get("id").toString());
		dropdownModel.setName(amount);
		logger.info("save-payment-details" + dropdownModel);
		logger.info("save-payment-details" + dropdownModel.getCode());
		try {
			resp = restTemplate.postForObject(env.getApiUrl() + "save-payment-details-web-regd", dropdownModel,
					JsonResponse.class);
		} catch (Exception e) {
			logger.error("payment details not saved");
			e.printStackTrace();
		}

		logger.info("Method : createOrderregistration ends"+jsonObj.toString());
		return jsonObj.toString();
	}
	
	@GetMapping(value = { "mobile-payment-gateway-regd" })
	public String getMobilePaymentGatewayt(HttpServletResponse response, Model model, HttpSession session,
			@RequestParam String order_id, @RequestParam String SyndId,@RequestParam String selpackage) throws IOException {

		logger.info("Method : getMobilePaymentGatewayt starts"+order_id);
		//SyndId ="SP0000001";
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		
		String uri = env.getNerpUrl() + "api/getPackagesDetails?sId=" + SyndId +"&pckId="+selpackage+ "&organization=EHEALTHSYSTEM%20HEALTHCARE%20LIMITED&orgDivision=EHS";
		logger.info(uri);
		HttpEntity<Object> entity = new HttpEntity<Object>(headers);
		ResponseEntity<String> data = restTemplate.exchange(uri, HttpMethod.GET, entity, String.class);
		ObjectMapper mapper = new ObjectMapper();
		Map<String, Object> mapList = null;
		try {
			mapList = mapper.readValue(data.getBody().toString(), new TypeReference<Map<String, Object>>() {
			});
		} catch (JsonParseException e) {
			e.printStackTrace();
		} catch (JsonMappingException e) { 
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		List<PackageModel> pkg = new ArrayList<PackageModel>();
		try {
			pkg = mapper.readValue(mapList.get("body").toString(), new TypeReference<List<PackageModel>>() {
			});
		} catch (JsonMappingException e) {
			e.printStackTrace();
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}
		
		for(PackageModel p : pkg) {
			String encrypt_val = Base64.getEncoder().encodeToString(p.getService_provider().getBytes());
			String encrypt_amnt = Base64.getEncoder().encodeToString(p.getPackage_value().getBytes());
			p.setEncrypt_val(encrypt_val);
			p.setEncrypt_amnt(encrypt_amnt);
		}
		
		model.addAttribute("package_list", pkg);
		model.addAttribute("selpackage", selpackage);
       logger.info("pkg"+pkg);
       model.addAttribute("order_id", order_id);
		//model.addAttribute("amount", amount);
		logger.info("Method : getMobilePaymentGatewayt ends");
		return "user/paymentGateway";
	}
	
	@GetMapping(value = { "thankyou" })
	public String thankyou(HttpServletResponse response) {

		logger.info("Method : thankyou starts");
	
		logger.info("Method : thankyou ends");
		return "user/thankyou";
	}

	
	@SuppressWarnings("unchecked")
	@PostMapping("save-payment-status-web-regd")
	public @ResponseBody JsonResponse<Object> savePaymentStatus(@RequestBody Map<String, Object> map) {
		logger.info("Method : savePaymentStatus starts");
		JsonResponse<Object> resp = new JsonResponse<Object>();
		try {
			resp = restTemplate.postForObject(env.getApiUrl() + "rest-save-payment-status", map, JsonResponse.class);
		} catch (Exception e) {
			logger.error("payment status not updated");
			e.printStackTrace();
		}
		if (resp.getMessage() != "" && resp.getMessage() != null) {
			resp.setCode(resp.getMessage());
			resp.setMessage("success");
			
		
		} else {
			resp.setMessage("Unsuccess");
		}
		logger.info("Method : savePaymentStatus ends"+resp);
		
		return resp;
	}
}
