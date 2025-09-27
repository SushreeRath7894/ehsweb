package nirmalya.aathithya.webmodule.common.security;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurerAdapter;

@SuppressWarnings("deprecation")
@Configuration
public class SpringMvcConfig extends WebMvcConfigurerAdapter{

	@Override
	public void addInterceptors (InterceptorRegistry registry) {
		registry.addInterceptor(new RequestInterceptor())
			.excludePathPatterns("/index-assets/**","/index-get-activity-list","/index-get-function-list-resp","/register-getStateList","/user/view-patient-test-report-pdf-download","/assets/**","/extend/**", "/css/**", "/datatables/**", "/FileUpload/**","/download/**", "/js/**", "/login", "/logout", "/register","/" ,"/document/**","/access-denied", "/order-status" ,"/restaurant/kitchen-staff-order-details","/restaurant/kitchen-staff-order-details-modal",
					"/user/ehealthcard-download-pdf","/user/mobile-view-patient-health-chart-forLiverTest","/user/mobile-view-patient-health-chart-forElectrolyte","/user/mobile-view-patient-health-chart-forBloodSugar","/user/mobile-view-patient-health-chart-forLipidProfile","/user/mobile-view-patient-health-chart-forKidneyTest","/user/mobile-view-patient-health-chart-forHematology","/user/mobile-view-patient-health-chart-details","/user/mobile-view-patient-health-chart-graph","/user/mobile-view-patient-health-chart","/error",
					"/user/view-patient-medication-view-prescription","/user/mobile-ehealthcard-download-pdf","/user/mobile-abhaIdCard-download-pdf","/get-profile-swap","/login-swap","/user/govt-scheme-content","/user/patient-organ-donation-card-download","/user/patient-organ-donation-card", "/user/patient-organ-donation-pdf-download","/login-with-otp","/login-send-otp","/dm-dashboard",
					"/dm-dashboard-genderWise-patientno","/dm-dashboard-areaWise-patientno","/dm-dashboard-ageWise-patientno","/dm-dashboard-diseaseWise-patientno",
					"/dm-dashboard-high-risk-data-location-wise","/dm-dashboard-total-health-checkup-statuss","/dm-dashboard-healthchkup-status-drilldown","/dm-dashboard-healthchkup-diseasewise-drilldown",
					"/dm-dashboard-view-healthChkupStatusagGrid","/dm-dashboard-dieaseWise-patientno","/dm-dashboard-top-treanding-disease","/dm-dashboard-count-testDetails","/dm-dashboard-disease-lists","/dm-dashboard-areaWise-bodyanalyzer",
					"/dm-dashboard-total-getTotalCopronaryDisease","/dm-dashboard-total-getTotalHeartDisease","/dm-dashboard-total-getTotalKidney","/dm-dashboard-total-getTotalLiverDisease","/dm-dashboard-total-thyroid-disease","/dm-dashboard-total-getTotalSugar","/dm-dashboard-total-getTotalMyeloma",
					"/dm-dashboard-total-bp-piechart","/dm-dashboard-total-bmi-piechart","/dm-dashboard-total-getTotalCardioVascularDisease","/dm-dashboard-view-regd","/dm-dashboard-areaWise-hlthchkup-drilldown","/dm-dashboard-view-arawiseHealthChkupagGrid","/dm-dashboard-agewise-total-healthchkup-drilldown",
					"/dm-dashboard-ageWise-health-aggrid","/dm-dashboard-view-ageWise-healthchkup-aggrid","/dm-dashboard-high-risk-data-location-wise-drilldown","/dm-dashboard-high-risk-data-location-wise-aggrid","/dm-dashboard-testwise-health-checkup-drilldown","/dm-dashboard-testwise-health-checkup-aggrid",
					"/dm-dashboard-top-trending-disease-drilldown","/dm-dashboard-top-trending-disease-aggrid","/dm-dashboard-total_bp_-drilldown","/dm-dashboard-total-bp-aggrid","/dm-dashboard-total_bmi_-drilldown","/dm-dashboard-total-bmi-aggrid","/dm-dashboard-total_cardiovascular-aggrid","/dm-dashboard-total_coronary-disease-drilldown","/dm-dashboard-total-coronary-disease-aggrid",
					"/dm-dashboard-total_heart-disease-drilldown","/dm-dashboard-total-heart-disease-aggrid","/dm-dashboard-total_kidney-disease-drilldown","/dm-dashboard-total-kidney-disease-aggrid","/dm-dashboard-total_liver-disease-drilldown", "/dm-dashboard-total-liver-disease-aggrid","/dm-dashboard-total-thyroid-disease-aggrid",
					"/dm-dashboard-gender-patient-drilldown", "/dm-dashboard-gender-patient-aggrid", "/dm-dashboard-disease-male/female-drilldown",
					"/dm-dashboard-disease-male/female-aggrid", "/dm-dashboard-sugar-drilldown","/dm-dashboard-sugar-aggrid","/dm-dashboard-myeloma-drilldown","/dm-dashboard-myeloma-aggrid",
					"/dm-dashboard-total-getTotalMalnutrition","/dm-dashboard-total-getTotalDehydration","/dm-dashboard-malnutrition-drilldown", "/dm-dashboard-malnutrition-aggrid", "/dm-dashboard-dehydration-drilldown","/dm-dashboard-dehydration-aggrid","/user/view-patient-test-report-merge","/address-wise-registration","/user/view-patient-test-report-merge-dashboard", "/user/view-patient-test-report-pdf-download-dashboard"
					,"/dm-dashboard-testwise","/dm-dashboard-testwise-genderWise-patientno","/dm-dashboard-testwise-areaWise-patientno","/dm-dashboard-testwise-ageWise-patientno","/dm-dashboard-testwise-diseaseWise-patientno-testWise","/dm-dashboard-testwise-high-risk-data-location-wise","/dm-dashboard-testwise-total-health-checkup-statuss",
					"/dm-dashboard-testwise-healthchkup-status-drilldown","/dm-dashboard-testwise-healthchkup-diseasewise-drilldown","/dm-dashboard-testwise-view-healthChkupStatusagGrid","/dm-dashboard-testwise-dieaseWise-patientno-testDm","/dm-dashboard-testwise-top-treanding-disease-testWise","/dm-dashboard-testwise-count-testDetails","/dm-dashboard-testwise-disease-lists",
					"/dm-dashboard-testwise-areaWise-bodyanalyzer","/dm-dashboard-testwise-total-getTotalCopronaryDisease-testWise","/dm-dashboard-testwise-total-getTotalHeartDisease","/dm-dashboard-testwise-total-getTotalKidney-testWise","/dm-dashboard-testwise-total-getTotalLiverDisease-testWise","/dm-dashboard-testwise-total-thyroid-disease",
					"/dm-dashboard-testwise-total-bp-piechart-testwise","/dm-dashboard-testwise-total-bmi-piechart","/dm-dashboard-testwise-total-getTotalCardioVascularDisease","/dm-dashboard-testwise-view-regd","/dm-dashboard-testwise-total-getTotalSugar","/dm-dashboard-testwise-total-getTotalMyeloma-testWise","/dm-dashboard-testwise-areaWise-hlthchkup-drilldown","/dm-dashboard-testwise-view-arawiseHealthChkupagGrid","/dm-dashboard-testwise-agewise-total-healthchkup-drilldown","/dm-dashboard-testwise-ageWise-health-aggrid",
					"/dm-dashboard-testwise-view-ageWise-healthchkup-aggrid","/dm-dashboard-testwise-high-risk-data-location-wise-drilldown","/dm-dashboard-testwise-high-risk-data-location-wise-aggrid","/dm-dashboard-testwise-testwise-health-checkup-drilldown-testWise","/dm-dashboard-testwise-testwise-health-checkup-aggrid-testWise","/dm-dashboard-testwise-top-trending-disease-drilldown-testWise",
					"/dm-dashboard-testwise-top-trending-disease-aggrid-testWise","/dm-dashboard-testwise-total-bp-drilldown-testwise","/dm-dashboard-testwise-total-bp-aggrid-testwise","/dm-dashboard-testwise-total_bmi_-drilldown","/dm-dashboard-testwise-total-bmi-aggrid","/dm-dashboard-testwise-total_cardiovascular_-drilldown","/dm-dashboard-testwise-total_cardiovascular-aggrid","/dm-dashboard-testwise-total_coronary-disease-drilldown-testWise","/dm-dashboard-testwise-total-coronary-disease-aggrid-testWise",
					"/dm-dashboard-testwise-total_heart-disease-drilldown","/dm-dashboard-testwise-total-heart-disease-aggrid-testWise","/dm-dashboard-testwise-total_kidney-disease-drilldown-testWise","/dm-dashboard-testwise-total-kidney-disease-aggrid-testWise",
					"/dm-dashboard-testwise-total_liver-disease-drilldown-testWise","/dm-dashboard-testwise-total-liver-disease-aggrid-testWise","/dm-dashboard-testwise-total_thyroid-disease-drilldown",
					"/dm-dashboard-testwise-total-thyroid-disease-aggrid","/dm-dashboard-testwise-gender-patient-drilldown","/dm-dashboard-testwise-gender-patient-aggrid","/dm-dashboard-testwise-disease-male/female-drilldown-testWise","/dm-dashboard-testwise-disease-male/female-aggrid-testWise","/dm-dashboard-testwise-sugar-drilldown","/dm-dashboard-testwise-sugar-aggrid",
					"/dm-dashboard-testwise-myeloma-drilldown-testWise","/dm-dashboard-testwise-myeloma-aggrid-testWise","/dm-dashboard-testwise-total-getTotalMalnutrition-testWise","/dm-dashboard-testwise-total-getTotalDehydration-test-wise","/dm-dashboard-testwise-malnutrition-drilldown-testWise","dm-dashboard-testwise-malnutrition-aggrid-testWise",
					"/dm-dashboard-testwise-dehydration-drilldown-testWise","/dm-dashboard-testwise-dehydration-aggrid-testWise","/bpo/bpo-consultation","/bpo/bpo-consultation-getStateList","/bpo/bpo-consultation-getCityList","/bpo/bpo-consultation-getCityList","/bpo/bpo-consultation-getHospitalList","/bpo/bpo-consultation-through-more-thanone month-ajax","/bpo/bpo-consultation-through-ajax"
					,"/bpo/bpo-consultation-doctor-list-ehs","/bpo/bpo-consultation-save-rating","/bpo/bpo-consultation-doctor-profile","/bpo/bpo-consultation-check-slot","/bpo/bpo-consultation-get-doctor-availabilityDate","/bpo/bpo-consultation-add","/bpo/bpo-consultation-through-ajax","/bpo/bpo-consultation-through-more-thanone month-ajax","/bpo/bpo-consultation-doctor-list","/bpo/bpo-consultation-add-slotDetails"
					,"/bpo/bpo-consultation-get-time-slot","/bpo/bpo-consultation-avaibality","/dm-dashboard-testwise-creatinine-drilldown","/dm-dashboard-testwise-creatinine-aggrid",
					
					"/dm-dashboard-testwise","/dm-dashboard-testwise-genderWise-patientno","/dm-dashboard-testwise-areaWise-patientno","/dm-dashboard-testwise-ageWise-patientno","/dm-dashboard-testwise-diseaseWise-patientno-testWise","/dm-dashboard-testwise-high-risk-data-location-wise","/dm-dashboard-testwise-total-health-checkup-statuss",
					"/dm-dashboard-testwise-healthchkup-status-drilldown","/dm-dashboard-testwise-healthchkup-diseasewise-drilldown","/dm-dashboard-testwise-view-healthChkupStatusagGrid","/dm-dashboard-testwise-dieaseWise-patientno-testDm","/dm-dashboard-testwise-top-treanding-disease-testWise","/dm-dashboard-testwise-count-testDetails","/dm-dashboard-testwise-disease-lists",
					"/dm-dashboard-testwise-areaWise-bodyanalyzer","/dm-dashboard-testwise-total-getTotalCopronaryDisease-testWise","/dm-dashboard-testwise-total-getTotalHeartDisease","/dm-dashboard-testwise-total-getTotalKidney-testWise","/dm-dashboard-testwise-total-getTotalLiverDisease-testWise","/dm-dashboard-testwise-total-thyroid-disease",
					"/dm-dashboard-testwise-total-bp-piechart-testwise","/dm-dashboard-testwise-total-bmi-piechart","/dm-dashboard-testwise-total-getTotalCardioVascularDisease","/dm-dashboard-testwise-view-regd","/dm-dashboard-testwise-total-getTotalSugar","/dm-dashboard-testwise-total-getTotalMyeloma-testWise","/dm-dashboard-testwise-areaWise-hlthchkup-drilldown","/dm-dashboard-testwise-view-arawiseHealthChkupagGrid","/dm-dashboard-testwise-agewise-total-healthchkup-drilldown","/dm-dashboard-testwise-ageWise-health-aggrid",
					"/dm-dashboard-testwise-view-ageWise-healthchkup-aggrid","/dm-dashboard-testwise-high-risk-data-location-wise-drilldown","/dm-dashboard-testwise-high-risk-data-location-wise-aggrid","/dm-dashboard-testwise-testwise-health-checkup-drilldown-testWise","/dm-dashboard-testwise-testwise-health-checkup-aggrid-testWise","/dm-dashboard-testwise-top-trending-disease-drilldown-testWise",
					"/dm-dashboard-testwise-top-trending-disease-aggrid-testWise","/dm-dashboard-testwise-total-bp-drilldown-testwise","/dm-dashboard-testwise-total-bp-aggrid-testwise","/dm-dashboard-testwise-total_bmi_-drilldown","/dm-dashboard-testwise-total-bmi-aggrid","/dm-dashboard-testwise-total_cardiovascular_-drilldown","/dm-dashboard-testwise-total_cardiovascular-aggrid","/dm-dashboard-testwise-total_coronary-disease-drilldown-testWise","/dm-dashboard-testwise-total-coronary-disease-aggrid-testWise",
					"/dm-dashboard-testwise-total_heart-disease-drilldown","/dm-dashboard-testwise-total-heart-disease-aggrid-testWise","/dm-dashboard-testwise-total_kidney-disease-drilldown-testWise","/dm-dashboard-testwise-total-kidney-disease-aggrid-testWise",
					"/dm-dashboard-testwise-total_liver-disease-drilldown-testWise","/dm-dashboard-testwise-total-liver-disease-aggrid-testWise","/dm-dashboard-testwise-total_thyroid-disease-drilldown",
					"/dm-dashboard-testwise-total-thyroid-disease-aggrid","/dm-dashboard-testwise-gender-patient-drilldown","/dm-dashboard-testwise-gender-patient-aggrid","/dm-dashboard-testwise-disease-male/female-drilldown-testWise","/dm-dashboard-testwise-disease-male/female-aggrid-testWise","/dm-dashboard-testwise-sugar-drilldown","/dm-dashboard-testwise-sugar-aggrid",
					"/dm-dashboard-testwise-myeloma-drilldown-testWise","/dm-dashboard-testwise-myeloma-aggrid-testWise","/dm-dashboard-testwise-total-getTotalMalnutrition-testWise","/dm-dashboard-testwise-total-getTotalDehydration-test-wise","/dm-dashboard-testwise-malnutrition-drilldown-testWise","dm-dashboard-testwise-malnutrition-aggrid-testWise",
					"/dm-dashboard-testwise-dehydration-drilldown-testWise","/dm-dashboard-testwise-dehydration-aggrid-testWise","/bpo/bpo-consultation","/bpo/bpo-consultation-getStateList","/bpo/bpo-consultation-getCityList","/bpo/bpo-consultation-getCityList","/bpo/bpo-consultation-getHospitalList","/bpo/bpo-consultation-through-more-thanone month-ajax","/bpo/bpo-consultation-through-ajax"
					,"/bpo/bpo-consultation-doctor-list-ehs","/bpo/bpo-consultation-save-rating","/bpo/bpo-consultation-doctor-profile","/bpo/bpo-consultation-check-slot","/bpo/bpo-consultation-get-doctor-availabilityDate","/bpo/bpo-consultation-add","/bpo/bpo-consultation-through-ajax","/bpo/bpo-consultation-through-more-thanone month-ajax","/bpo/bpo-consultation-doctor-list","/bpo/bpo-consultation-add-slotDetails"
					,"/bpo/bpo-consultation-get-time-slot","/bpo/bpo-consultation-avaibality" ,"/dm-dashboard-testwise-createnine","/dm-dashboard-testwise-createnine-drilldown","/dm-dashboard-testwise-createnine-aggrid"
					,"/dm-dashboard-testwise-urea","/dm-dashboard-testwise-urea-drilldown","/dm-dashboard-testwise-urea-aggrid"
					,"/dm-dashboard-testwise-uricacid","/dm-dashboard-testwise-uricacid-drilldown","/dm-dashboard-testwise-uricacid-aggrid"
					,"/dm-dashboard-testwise-bun","/dm-dashboard-testwise-bun-drilldown","/dm-dashboard-testwise-bun-aggrid"
					,"/dm-dashboard-testwise-egfr","/dm-dashboard-testwise-egfr-drilldown","/dm-dashboard-testwise-egfr-aggrid"
					,"/dm-dashboard-testwise-albumin","/dm-dashboard-testwise-albumin-drilldown","/dm-dashboard-testwise-albumin-aggrid"
					,"/dm-dashboard-testwise-alkaline","/dm-dashboard-testwise-alkaline-drilldown","/dm-dashboard-testwise-alkaline-aggrid"
					,"/dm-dashboard-testwise-indirectbilirubin","/dm-dashboard-testwise-indirectbilirubin-drilldown","/dm-dashboard-testwise-indirectbilirubin-aggrid"
					,"/dm-dashboard-testwise-directbilirubin","/dm-dashboard-testwise-directbilirubin-drilldown","/dm-dashboard-testwise-directbilirubin-aggrid"
					,"/dm-dashboard-testwise-bilirubin","/dm-dashboard-testwise-bilirubin-drilldown","/dm-dashboard-testwise-bilirubin-aggrid"
					,"/dm-dashboard-testwise-ast","/dm-dashboard-testwise-ast-drilldown","/dm-dashboard-testwise-ast-aggrid"
					,"/dm-dashboard-testwise-alt","/dm-dashboard-testwise-alt-drilldown","/dm-dashboard-testwise-alt-aggrid"
					,"/dm-dashboard-testwise-creatinine","/dm-dashboard-testwise-agratio","/dm-dashboard-testwise-agratio-drilldown","/dm-dashboard-testwise-agratio-aggrid"
					,"/dm-dashboard-testwise-protein","dm-dashboard-testwise-totalprotein","/dm-dashboard-testwise-protein-drilldown","/dm-dashboard-testwise-protein-aggrid"
					,"/dm-dashboard-testwise-globulin","/dm-dashboard-testwise-globulin-drilldown","/dm-dashboard-testwise-globulin-aggrid"
					,"/dm-dashboard-testwise-cholesterol","/dm-dashboard-testwise-cholesterol-drilldown","/dm-dashboard-testwise-cholesterol-aggrid"
					,"/dm-dashboard-testwise-triglycerides","dm-dashboard-testwise-triglycerides-drilldown","/dm-dashboard-testwise-triglycerides-aggrid"
					,"/dm-dashboard-testwise-vldl","/dm-dashboard-testwise-vldl-drilldown","/dm-dashboard-testwise-vldl-aggrid"
					,"/dm-dashboard-testwise-sodium","/dm-dashboard-testwise-sodium-drilldown","/dm-dashboard-testwise-sodium-aggrid"
					,"/dm-dashboard-testwise-potasium"
					,"/dm-dashboard-testwise-chloride","/dm-dashboard-testwise-chloride-drilldown","/dm-dashboard-testwise-chloride-aggrid"
					,"/dm-dashboard-testwise-calcium","/dm-dashboard-testwise-calcium-drilldown","/dm-dashboard-testwise-calcium-aggrid"
					,"/dm-dashboard-testwise-magnesium","/dm-dashboard-testwise-magnesium-drilldown","/dm-dashboard-testwise-magnesium-aggrid"
					,"/dm-dashboard-testwise-phosphorus","/dm-dashboard-testwise-phosphorus-drilldown","/dm-dashboard-testwise-phosphorus-aggrid"
					,"/dm-dashboard-testwise-hemoglobin","/dm-dashboard-testwise-hemoglobin-drilldown","/dm-dashboard-testwise-hemoglobin-aggrid"
					,"/dm-dashboard-testwise-rbc","/dm-dashboard-testwise-rbc-drilldown","/dm-dashboard-testwise-rbc-aggrid"
					,"/dm-dashboard-testwise-pcv","/dm-dashboard-testwise-pcv-drilldown","/dm-dashboard-testwise-pcv-aggrid"
					,"/dm-dashboard-testwise-mcv","/dm-dashboard-testwise-mcv-drilldown","/dm-dashboard-testwise-mcv-aggrid"
					,"/dm-dashboard-testwise-mch","/dm-dashboard-testwise-mch-drilldown","/dm-dashboard-testwise-mch-aggrid"
					,"/dm-dashboard-testwise-mchc","/dm-dashboard-testwise-mchc-drilldown","/dm-dashboard-testwise-mchc-aggrid"
					,"/dm-dashboard-testwise-sugar","/dm-dashboard-testwise-sugar-drilldown","/dm-dashboard-testwise-sugar-aggrid"
					,"/dm-dashboard-testwise-bloodpressure","/dm-dashboard-testwise-bloodpressure-drilldown","/dm-dashboard-testwise-bloodpressure-aggrid"
					,"/dm-dashboard-testwise-bmi","/dm-dashboard-testwise-bmi-drilldown","/dm-dashboard-testwise-bmi-aggrid"
					
					,"/dm-dashboard-testwise-count-currentdatedate","/dm-dashboard-testwise-currentdatedate-tested","/dm-dashboard-testwise-count-normalYear"
					,"/dm-dashboard-testwise-count-BothScreeningYear","/dm-dashboard-testwise-count-HighRiskYear","/dm-dashboard-testwise-count-TodayRegYear"
					,"/dm-dashboard-testwise-count-ScreeningYear","/dm-dashboard-testwise-count-ChkupYear","/dm-dashboard-testwise-count-testDetails","/dm-dashboard-testwise-count-tested"
					,"/dm-dashboard-testwise-count-normal","/dm-dashboard-testwise-count-bothscreeningchckup","/dm-dashboard-testwise-count-highrisk","/dm-dashboard-testwise-count-todayregd",
					"/dm-dashboard-testwise-count-screening","/dm-dashboard-testwise-count-chkup","/dm-dashboard-testwise-count-all","/dm-dashboard-testwise-all-tested","/dm-dashboard-testwise-count-normalall",
					"/dm-dashboard-testwise-count-BothScreeningAll","/dm-dashboard-testwise-count-HighRiskAll","/dm-dashboard-testwise-count-TodayRegAll","/dm-dashboard-testwise-count-ScreeningAll",
					"/dm-dashboard-testwise-count-ChkupAll","/dm-dashboard-testwise-getMonthonchangeList",
					"/dm-dashboard-testwise-count-all","/dm-dashboard-testwise-all-tested","/dm-dashboard-testwise-count-normalall","/dm-dashboard-testwise-count-BothScreeningAll",
					"/dm-dashboard-testwise-count-HighRiskAll","/dm-dashboard-testwise-count-TodayRegAll","/dm-dashboard-testwise-count-ScreeningAll","/dm-dashboard-testwise-count-ChkupAll"
,"/dm-dashboard-testwise-view-regd-healthchkup","/dm-dashboard-testwise-view-regd-healthscreening","/dm-dashboard-testwise-view-regd-todayregd",
"/dm-dashboard-testwise-view-regd-totalhighrisk","/dm-dashboard-testwise-view-regd-bothscreeningchkup","/dm-dashboard-testwise-view-regd-totalnormal",
"/dm-dashboard-testwise-view-regd-totaltested","/dm-dashboard-testwise-view-regd","/dm-dashboard-testwise-potasium-drilldown","/dm-dashboard-testwise-totaltriglycerides-drilldown","/dm-dashboard-testwise-vldl","/dm-dashboard-testwise-potasium-aggrid",
"/user/view-patient-test-report-nadi-download","/user/view-patient-test-report-pdf-download-digital","/user/abhaIdCard-download-pdf","/customlogin","/syndicateregd","/syndicateregd-registeruser-getStateList"
,"/syndicateregd-registeruser-getDistList","/syndicateregd-registeruser-getCityList",
"/syndicateregd-registeruser-add-user","/syndicateregd-registeruser-getAddress",
"/syndicateregd-registeruser-profileImage","/syndicateregd-registeruser-delete-profileImage",
"/syndicateregd-registeruser-add-user-clone", "/syndicateregd-registeruser", "/syndicateregd-registeruser-user","/user/create-order-web","/user/mobile-payment-gateway-regd","/user/save-payment-status-web-regd","/user/thankyou"

);;
	}
	
}
