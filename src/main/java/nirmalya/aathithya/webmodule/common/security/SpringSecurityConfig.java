/**
 *  Configures Web Security
 */
package nirmalya.aathithya.webmodule.common.security;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import nirmalya.aathithya.webmodule.user.service.CustomAuthenticationSuccessHandler;
import nirmalya.aathithya.webmodule.user.service.CustomUserDetailsService;
import nirmalya.aathithya.webmodule.user.service.CustomAuthenticationFailureHandler;

/**
 * @author Nirmalya Labs
 *
 */
@Configuration
@EnableWebSecurity
public class SpringSecurityConfig extends WebSecurityConfigurerAdapter {

	@Autowired
	PasswordEncoder passwordEncoder;

	@Autowired
	private CustomUserDetailsService customUserDetailsService;

	@Autowired
	CustomAuthenticationSuccessHandler customAuthenticationSuccessHandler;

	@Autowired
	HttpSession session;

	@Bean
	@Override
	public AuthenticationManager authenticationManagerBean() throws Exception {
		return super.authenticationManagerBean();
	}

//	@Autowired
//	public void globalUserDetails(AuthenticationManagerBuilder auth) throws Exception {
//		auth.userDetailsService(customUserDetailsService).passwordEncoder(passwordEncoder);
//	}

	@Autowired
	public void configure(AuthenticationManagerBuilder authenticationManagerBuilder) throws Exception {
		authenticationManagerBuilder.userDetailsService(customUserDetailsService).passwordEncoder(passwordEncoder);
	}

	@Override
	public void configure(WebSecurity web) throws Exception {
		web.ignoring().antMatchers(HttpMethod.OPTIONS, "/**");
	}

	public void urlCheck() {

	}

	@Autowired
	CustomAuthenticationFailureHandler CustomAuthenticationFailureHandler;

	public SimpleAuthenticationFilter authenticationFilter() throws Exception {
		SimpleAuthenticationFilter filter = new SimpleAuthenticationFilter();
		filter.setAuthenticationManager(authenticationManagerBean());
		filter.setAuthenticationFailureHandler(CustomAuthenticationFailureHandler);
		filter.setAuthenticationSuccessHandler(customAuthenticationSuccessHandler);
		return filter;
	}

	@Override
	protected void configure(HttpSecurity http) throws Exception {

		http.cors().and().csrf().disable()
				.addFilterBefore(authenticationFilter(), UsernamePasswordAuthenticationFilter.class).authorizeRequests()
				.antMatchers("/oauth/token").permitAll().antMatchers("/api-docs/**").permitAll()
				.antMatchers("/index-assets/**").permitAll().antMatchers("/login").permitAll().antMatchers("/about-us")
				.permitAll().antMatchers("/offering-vaccineTracker").permitAll()
				.antMatchers("/offering-preventive-healthCheckup").permitAll()
				.antMatchers("/offering-mother-childTracking").permitAll().antMatchers("/offering-healthInformation")
				.permitAll().antMatchers("/offering-covid19").permitAll().antMatchers("/offering-advanceStemCell")
				.permitAll().antMatchers("/offering-singleIdentity-digitalSmartCard").permitAll()
				.antMatchers("/offering-hivc").permitAll().antMatchers("/offering-hdms").permitAll()
				.antMatchers("/medical-in-bag").permitAll().antMatchers("/leadership").permitAll()
				.antMatchers("/what-we-offer").permitAll().antMatchers("/faq").permitAll().antMatchers("/news")
				.permitAll().antMatchers("/contact-us").permitAll().antMatchers("/termcondition").permitAll()
				.antMatchers("/privacy-policy").permitAll().antMatchers("/forgot-password").permitAll()
				.antMatchers("/get-otp").permitAll().antMatchers("/save-new-password").permitAll()
				.antMatchers("/address-wise-registration").permitAll().antMatchers("/register").permitAll()
				.antMatchers("/register-add-user").permitAll().antMatchers("/register-planCard").permitAll()
				.antMatchers("/user-getSpecialityList").permitAll().antMatchers("/register-getStateList").permitAll()
				.antMatchers("/register-getCountryCode").permitAll().antMatchers("/register-getDistList").permitAll()
				.antMatchers("/register-getCityList").permitAll().antMatchers("/register-autoSearch-organization")
				.permitAll().antMatchers("/register-add-Professional").permitAll()
				.antMatchers("/register-add-details-upload-profileImage").permitAll()
				.antMatchers("/register-add-details-delete-profileImage").permitAll()
				.antMatchers("/register-add-details-upload-file").permitAll()
				.antMatchers("/user/view-patient-test-report-pdf-download").permitAll().antMatchers("/order-status")
				.permitAll().antMatchers("/restaurant/kitchen-staff-order-details").permitAll()
				.antMatchers("/restaurant/kitchen-staff-order-details-modal").permitAll().antMatchers("/assets/**")
				.permitAll().antMatchers("/extend/**").permitAll().antMatchers("/css/**").permitAll()
				.antMatchers("/datatables/**").permitAll().antMatchers("/FileUpload/**").permitAll()
				.antMatchers("/document/**").permitAll().antMatchers("/js/**").permitAll()
				.antMatchers("/index-get-function-list/**").permitAll().antMatchers("/index-get-function-list-resp")
				.permitAll().antMatchers("/index-get-activity-list").permitAll().antMatchers("/").permitAll()
				.antMatchers("/get-district-list").permitAll().antMatchers("/get-city-list").permitAll()
				.antMatchers("/register-organisation-add").permitAll().antMatchers("/register-getStateList-org")
				.permitAll().antMatchers("/register-getDistList-org").permitAll()
				.antMatchers("/register-getCityList-org").permitAll().antMatchers("/download-ehealthcard").permitAll()

				.antMatchers("/download-abhaidcard").permitAll()

				.antMatchers("/dm-dashboard").permitAll().antMatchers("/dm-dashboard-genderWise-patientno").permitAll()
				.antMatchers("/dm-dashboard-areaWise-patientno").permitAll()
				.antMatchers("/dm-dashboard-ageWise-patientno").permitAll()
				.antMatchers("/dm-dashboard-diseaseWise-patientno").permitAll()
				.antMatchers("/dm-dashboard-high-risk-data-location-wise").permitAll()
				.antMatchers("/dm-dashboard-total-health-checkup-statuss").permitAll()
				.antMatchers("/dm-dashboard-healthchkup-status-drilldown").permitAll()
				.antMatchers("/dm-dashboard-healthchkup-diseasewise-drilldown").permitAll()
				.antMatchers("/dm-dashboard-view-healthChkupStatusagGrid").permitAll()
				.antMatchers("/dm-dashboard-dieaseWise-patientno").permitAll()
				.antMatchers("/dm-dashboard-top-treanding-disease").permitAll()
				.antMatchers("/dm-dashboard-count-testDetails").permitAll()
				.antMatchers("/dm-dashboard-count-testDetails-normal").permitAll()
				.antMatchers("/dm-dashboard-disease-lists").permitAll()
				.antMatchers("/dm-dashboard-areaWise-bodyanalyzer").permitAll()
				.antMatchers("/dm-dashboard-total-getTotalCopronaryDisease").permitAll()
				.antMatchers("/dm-dashboard-total-getTotalHeartDisease").permitAll()
				.antMatchers("/dm-dashboard-total-getTotalKidney").permitAll()
				.antMatchers("/dm-dashboard-total-getTotalLiverDisease").permitAll()
				.antMatchers("/dm-dashboard-total-thyroid-disease").permitAll()
				.antMatchers("/dm-dashboard-total-bp-piechart").permitAll()
				.antMatchers("/dm-dashboard-total-bmi-piechart").permitAll()
				.antMatchers("/dm-dashboard-total-getTotalCardioVascularDisease").permitAll()
				.antMatchers("/dm-dashboard-view-regd").permitAll().antMatchers("/dm-dashboard-total-getTotalSugar")
				.permitAll().antMatchers("/dm-dashboard-total-getTotalMyeloma").permitAll()
				.antMatchers("/dm-dashboard-areaWise-hlthchkup-drilldown").permitAll()
				.antMatchers("/dm-dashboard-view-arawiseHealthChkupagGrid").permitAll()
				.antMatchers("/dm-dashboard-agewise-total-healthchkup-drilldown").permitAll()
				.antMatchers("/dm-dashboard-ageWise-health-aggrid").permitAll()
				.antMatchers("/dm-dashboard-view-ageWise-healthchkup-aggrid").permitAll()
				.antMatchers("/dm-dashboard-high-risk-data-location-wise-drilldown").permitAll()
				.antMatchers("/dm-dashboard-high-risk-data-location-wise-aggrid").permitAll()
				.antMatchers("/dm-dashboard-testwise-health-checkup-drilldown").permitAll()
				.antMatchers("/dm-dashboard-testwise-health-checkup-aggrid").permitAll()
				.antMatchers("/dm-dashboard-top-trending-disease-drilldown").permitAll()
				.antMatchers("/dm-dashboard-top-trending-disease-aggrid").permitAll()
				.antMatchers("/dm-dashboard-total_bp_-drilldown").permitAll()
				.antMatchers("/dm-dashboard-total-bp-aggrid").permitAll()
				.antMatchers("/dm-dashboard-total_bmi_-drilldown").permitAll()
				.antMatchers("/dm-dashboard-total-bmi-aggrid").permitAll()
				.antMatchers("/dm-dashboard-total_cardiovascular_-drilldown").permitAll()
				.antMatchers("/dm-dashboard-total_cardiovascular-aggrid").permitAll()
				.antMatchers("/dm-dashboard-total_coronary-disease-drilldown").permitAll()
				.antMatchers("/dm-dashboard-total-coronary-disease-aggrid").permitAll()
				.antMatchers("/dm-dashboard-total_heart-disease-drilldown").permitAll()
				.antMatchers("/dm-dashboard-total-heart-disease-aggrid").permitAll()
				.antMatchers("/dm-dashboard-total_kidney-disease-drilldown").permitAll()
				.antMatchers("/dm-dashboard-total-kidney-disease-aggrid").permitAll()
				.antMatchers("/dm-dashboard-total_liver-disease-drilldown").permitAll()
				.antMatchers("/dm-dashboard-total-liver-disease-aggrid").permitAll()
				.antMatchers("/dm-dashboard-total_thyroid-disease-drilldown").permitAll()
				.antMatchers("/dm-dashboard-total-thyroid-disease-aggrid").permitAll()
				.antMatchers("/dm-dashboard-gender-patient-drilldown").permitAll()
				.antMatchers("/dm-dashboard-gender-patient-aggrid").permitAll()
				.antMatchers("/dm-dashboard-disease-male/female-drilldown").permitAll()
				.antMatchers("/dm-dashboard-disease-male/female-aggrid").permitAll()
				.antMatchers("/dm-dashboard-sugar-drilldown").permitAll().antMatchers("/dm-dashboard-sugar-aggrid")
				.permitAll().antMatchers("/dm-dashboard-myeloma-drilldown").permitAll()
				.antMatchers("/dm-dashboard-myeloma-aggrid").permitAll()
				.antMatchers("/dm-dashboard-total-getTotalMalnutrition").permitAll()
				.antMatchers("/dm-dashboard-total-getTotalDehydration").permitAll()
				.antMatchers("/dm-dashboard-malnutrition-drilldown").permitAll()
				.antMatchers("/dm-dashboard-malnutrition-aggrid").permitAll()
				.antMatchers("/dm-dashboard-dehydration-drilldown").permitAll()
				.antMatchers("/dm-dashboard-dehydration-aggrid").permitAll()
				.antMatchers("/dm-dashboard-genderWise-sidenav").permitAll()
				.antMatchers("/dm-dashboard-areaWise-sidenav").permitAll().antMatchers("/dm-dashboard-ageWise-sidenavs")
				.permitAll().antMatchers("/dm-dashboard-highriskdata-sidenav").permitAll()
				.antMatchers("/dm-dashboard-gender-patient-drilldown-sidenav").permitAll()
				.antMatchers("/dm-dashboard-ageWise-patientno-agewisesidenav").permitAll()
				.antMatchers("/dm-dashboard-high-risk").permitAll().antMatchers("/dm-dashboard").permitAll()
				.antMatchers("/dm-dashboard-genderWise-patientno").permitAll()
				.antMatchers("/dm-dashboard-areaWise-patientno").permitAll()
				.antMatchers("/dm-dashboard-ageWise-patientno").permitAll()
				.antMatchers("/dm-dashboard-diseaseWise-patientno").permitAll()
				.antMatchers("/dm-dashboard-high-risk-data-location-wise").permitAll()
				.antMatchers("/dm-dashboard-total-health-checkup-statuss").permitAll()
				.antMatchers("/dm-dashboard-healthchkup-status-drilldown").permitAll()
				.antMatchers("/dm-dashboard-healthchkup-diseasewise-drilldown").permitAll()
				.antMatchers("/dm-dashboard-view-healthChkupStatusagGrid").permitAll()
				.antMatchers("/dm-dashboard-total-health-checkup-status").permitAll()
				.antMatchers("/dm-dashboard-dieaseWise-patientno").permitAll()
				.antMatchers("/dm-dashboard-top-treanding-disease").permitAll()
				.antMatchers("/dm-dashboard-count-testDetails").permitAll().antMatchers("/dm-dashboard-disease-lists")
				.permitAll().antMatchers("/dm-dashboard-areaWise-bodyanalyzer").permitAll()
				.antMatchers("/dm-dashboard-total-getTotalCopronaryDisease").permitAll()
				.antMatchers("/dm-dashboard-total-getTotalCardio").permitAll()
				.antMatchers("/dm-dashboard-total-getTotalCoronary").permitAll()
				.antMatchers("/dm-dashboard-total-getHeartDiseaseTotal").permitAll()
				.antMatchers("/dm-dashboard-total-liver-disease").permitAll()
				.antMatchers("/dm-dashboard-total-thyroid-disease").permitAll()
				.antMatchers("/dm-dashboard-total-bp-disease").permitAll()
				.antMatchers("/dm-dashboard-total-bmi-disease").permitAll()
				.antMatchers("/dm-dashboard-total-getKidney-disease").permitAll()
				.antMatchers("/dm-dashboard-total-getTotalHeartDisease").permitAll()
				.antMatchers("/dm-dashboard-total-getTotalKidney").permitAll()
				.antMatchers("/dm-dashboard-total-getTotalLiverDisease").permitAll()
				.antMatchers("/dm-dashboard-total-bp-piechart").permitAll()
				.antMatchers("/dm-dashboard-total-bmi-piechart").permitAll()
				.antMatchers("/dm-dashboard-total-getTotalCardioVascularDisease").permitAll()
				.antMatchers("/dm-dashboard-view-regd").permitAll().antMatchers("/dm-dashboard-total-getTotalSugar")
				.permitAll().antMatchers("/dm-dashboard-total-getTotalMyeloma").permitAll()
				.antMatchers("/dm-dashboard-areaWise-hlthchkup-drilldown").permitAll()
				.antMatchers("/dm-dashboard-view-arawiseHealthChkupagGrid").permitAll()
				.antMatchers("/dm-dashboard-agewise-total-healthchkup-drilldown").permitAll()
				.antMatchers("/dm-dashboard-ageWise-health-aggrid").permitAll()
				.antMatchers("/dm-dashboard-view-ageWise-healthchkup-aggrid").permitAll()
				.antMatchers("/dm-dashboard-high-risk-data-location-wise-drilldown").permitAll()
				.antMatchers("/dm-dashboard-high-risk-data-location-wise-aggrid").permitAll()
				.antMatchers("/dm-dashboard-testwise-health-checkup-drilldown").permitAll()
				.antMatchers("/dm-dashboard-testwise-health-checkup-aggrid").permitAll()
				.antMatchers("/dm-dashboard-top-trending-disease-drilldown").permitAll()
				.antMatchers("/dm-dashboard-top-trending-disease-aggrid").permitAll()
				.antMatchers("/dm-dashboard-total_bp_-drilldown").permitAll()
				.antMatchers("/dm-dashboard-total-bp-aggrid").permitAll()
				.antMatchers("/dm-dashboard-total_bmi_-drilldown").permitAll()
				.antMatchers("/dm-dashboard-total-bmi-aggrid").permitAll()
				.antMatchers("/dm-dashboard-total_cardiovascular_-drilldown").permitAll()
				.antMatchers("/dm-dashboard-total_cardiovascular-aggrid").permitAll()
				.antMatchers("/dm-dashboard-total_coronary-disease-drilldown").permitAll()
				.antMatchers("/dm-dashboard-total-coronary-disease-aggrid").permitAll()
				.antMatchers("/dm-dashboard-total_heart-disease-drilldown").permitAll()
				.antMatchers("/dm-dashboard-total-heart-disease-aggrid").permitAll()
				.antMatchers("/dm-dashboard-total_kidney-disease-drilldown").permitAll()
				.antMatchers("/dm-dashboard-total-kidney-disease-aggrid").permitAll()
				.antMatchers("/dm-dashboard-total_liver-disease-drilldown").permitAll()
				.antMatchers("/dm-dashboard-total-liver-disease-aggrid").permitAll()
				.antMatchers("/dm-dashboard-total_thyroid-disease-drilldown").permitAll()
				.antMatchers("/dm-dashboard-total-thyroid-disease-aggrid").permitAll()
				.antMatchers("/dm-dashboard-gender-patient-drilldown").permitAll()
				.antMatchers("/dm-dashboard-gender-patient-aggrid").permitAll()
				.antMatchers("/dm-dashboard-disease-male/female-drilldown").permitAll()
				.antMatchers("/dm-dashboard-disease-male/female-aggrid").permitAll()
				.antMatchers("/dm-dashboard-sugar-drilldown").permitAll().antMatchers("/dm-dashboard-sugar-aggrid")
				.permitAll().antMatchers("/dm-dashboard-myeloma-drilldown").permitAll()
				.antMatchers("/dm-dashboard-myeloma-aggrid").permitAll()
				.antMatchers("/dm-dashboard-total-getTotalMalnutrition").permitAll()
				.antMatchers("/dm-dashboard-total-getTotalDehydration").permitAll()
				.antMatchers("/dm-dashboard-malnutrition-drilldown").permitAll()
				.antMatchers("/dm-dashboard-malnutrition-aggrid").permitAll()
				.antMatchers("/dm-dashboard-dehydration-drilldown").permitAll()
				.antMatchers("/dm-dashboard-dehydration-aggrid").permitAll().antMatchers("/dm-dashboard-count-tested")
				.permitAll().antMatchers("/dm-dashboard-count-normal").permitAll()
				.antMatchers("/dm-dashboard-count-bothscreeningchckup").permitAll()
				.antMatchers("/dm-dashboard-count-highrisk").permitAll().antMatchers("/dm-dashboard-count-todayregd")
				.permitAll().antMatchers("/dm-dashboard-count-screening").permitAll()
				.antMatchers("/dm-dashboard-count-chkup").permitAll().antMatchers("/dm-dashboard-count-currentdatedate")
				.permitAll().antMatchers("/dm-dashboard-currentdatedate-tested").permitAll()
				.antMatchers("/dm-dashboard-count-normalYear").permitAll()
				.antMatchers("/dm-dashboard-count-BothScreeningYear").permitAll()
				.antMatchers("/dm-dashboard-count-HighRiskYear").permitAll()
				.antMatchers("/dm-dashboard-count-TodayRegYear").permitAll()
				.antMatchers("/dm-dashboard-count-ScreeningYear").permitAll()
				.antMatchers("/dm-dashboard-count-ChkupYear").permitAll().antMatchers("/dm-dashboard-view-regd-year")
				.permitAll().antMatchers("/dm-dashboard-view-regd-totaltested").permitAll()
				.antMatchers("/dm-dashboard-count-all").permitAll().antMatchers("/dm-dashboard-all-tested").permitAll()
				.antMatchers("/dm-dashboard-count-normalall").permitAll()
				.antMatchers("/dm-dashboard-count-BothScreeningAll").permitAll()
				.antMatchers("/dm-dashboard-count-HighRiskAll").permitAll()
				.antMatchers("/dm-dashboard-count-TodayRegAll").permitAll()
				.antMatchers("/dm-dashboard-count-ScreeningAll").permitAll().antMatchers("/dm-dashboard-count-ChkupAll")
				.permitAll().antMatchers("/dm-dashboard-getMonthonchangeList").permitAll()

				.antMatchers("/dm-dashboard-view-regd-totalnormal").permitAll()
				.antMatchers("/dm-dashboard-view-regd-bothscreeningchkup").permitAll()
				.antMatchers("/dm-dashboard-view-regd-totalhighrisk").permitAll()
				.antMatchers("/dm-dashboard-view-regd-todayregd").permitAll()
				.antMatchers("/dm-dashboard-view-regd-healthscreening").permitAll()
				.antMatchers("/dm-dashboard-view-regd-healthchkup").permitAll()
				.antMatchers("/dm-dashboard-count-currentdatedate").permitAll()
				.antMatchers("/dm-dashboard-currentdatedate-tested").permitAll()
				.antMatchers("/dm-dashboard-count-normalYear").permitAll()
				.antMatchers("/dm-dashboard-count-BothScreeningYear").permitAll()
				.antMatchers("/dm-dashboard-count-HighRiskYear").permitAll()
				.antMatchers("/dm-dashboard-count-TodayRegYear").permitAll()
				.antMatchers("/dm-dashboard-count-ScreeningYear").permitAll()
				.antMatchers("/dm-dashboard-count-ChkupYear").permitAll().antMatchers("/dm-dashboard-count-tested")
				.permitAll().antMatchers("/dm-dashboard-count-normal").permitAll()
				.antMatchers("/dm-dashboard-count-bothscreeningchckup").permitAll()
				.antMatchers("/dm-dashboard-count-highrisk").permitAll().antMatchers("/dm-dashboard-count-todayregd")
				.permitAll().antMatchers("/dm-dashboard-count-screening").permitAll()
				.antMatchers("/dm-dashboard-count-chkup").permitAll().antMatchers("/dm-dashboard-view-regd-totaltested")
				.permitAll().antMatchers("/dm-dashboard-view-regd-year").permitAll()
				.antMatchers("/dm-dashboard-count-all").permitAll().antMatchers("/dm-dashboard-all-tested").permitAll()
				.antMatchers("/dm-dashboard-count-normalall").permitAll()
				.antMatchers("/dm-dashboard-count-BothScreeningAll").permitAll()
				.antMatchers("/dm-dashboard-count-HighRiskAll").permitAll()
				.antMatchers("/dm-dashboard-count-TodayRegAll").permitAll()
				.antMatchers("/dm-dashboard-count-ScreeningAll").permitAll().antMatchers("/dm-dashboard-count-ChkupAll")
				.permitAll().antMatchers("/dm-dashboard-getMonthonchangeList").permitAll()
				.antMatchers("/dm-dashboard-view-regd-totalnormal").permitAll()
				.antMatchers("/dm-dashboard-view-regd-bothscreeningchkup").permitAll()
				.antMatchers("/dm-dashboard-view-regd-totalhighrisk").permitAll()
				.antMatchers("/dm-dashboard-view-regd-todayregd").permitAll()
				.antMatchers("/dm-dashboard-view-regd-healthscreening").permitAll()
				.antMatchers("/dm-dashboard-view-regd-healthchkup").permitAll()
				.antMatchers("/dm-dashboard-totalhealthcheckupstatus-highrisk").permitAll()
				.antMatchers("/dm-dashboard-totalhealthcheckupstatus-highrisk-drilldown").permitAll()
				.antMatchers("/dm-dashboard-totalhealthcheckupstatus-highrisk-aggrid").permitAll()
				.antMatchers("/dm-dashboard-count-testDetails-after").permitAll()
				.antMatchers("/dm-dashboard-count-tested-after").permitAll()
				.antMatchers("/dm-dashboard-count-normal-after").permitAll()
				.antMatchers("/dm-dashboard-count-bothscreeningchckup-after").permitAll()
				.antMatchers("/dm-dashboard-count-highrisk-after").permitAll()
				.antMatchers("/dm-dashboard-count-todayregd-after").permitAll()
				.antMatchers("/dm-dashboard-count-screening-after").permitAll()
				.antMatchers("/dm-dashboard-count-chkup-after").permitAll()
				// .antMatchers("/dm-dashboard-getMonthonchangeList").permitAll()
				.antMatchers("/user/view-patient-test-report-pdf-download-dashboard").permitAll()
				.antMatchers("/user/view-patient-test-report-merge-dashboard").permitAll()
				.antMatchers("/bpo/bpo-consultation").permitAll()

				.antMatchers("/user/mobile-view-patient-health-chart").permitAll()
				.antMatchers("/user/mobile-view-patient-health-chart-graph").permitAll()
				.antMatchers("/user/mobile-view-patient-health-chart-details").permitAll()
				.antMatchers("/user/mobile-view-patient-health-chart-forHematology").permitAll()
				.antMatchers("/user/mobile-view-patient-health-chart-forKidneyTest").permitAll()
				.antMatchers("/user/mobile-view-patient-health-chart-forLipidProfile").permitAll()
				.antMatchers("/user/mobile-view-patient-health-chart-forBloodSugar").permitAll()
				.antMatchers("/user/mobile-view-patient-health-chart-forElectrolyte").permitAll()
				.antMatchers("/user/mobile-view-patient-health-chart-forLiverTest").permitAll()
				.antMatchers("/user/mobile-ehealthcard-download-pdf").permitAll()

				.antMatchers("/user/mobile-abhaIdCard-download-pdf").permitAll()

				.antMatchers("/user/ehealthcard-download-pdf").permitAll()
				.antMatchers("/user/mobile-organ-donation-pdf-download").permitAll().antMatchers("/guest-register")
				.permitAll().antMatchers("/guest-register-generate-otp").permitAll()
				.antMatchers("/guest-register-doctor-regd").permitAll().antMatchers("/login-swap").permitAll()
				.antMatchers("/get-profile-swap").permitAll()
				.antMatchers("/user/view-patient-medication-view-prescription").permitAll()
				.antMatchers("/user/govt-scheme-content").permitAll().antMatchers("/user/patient-organ-donation-card")
				.permitAll().antMatchers("/user/patient-organ-donation-card-download").permitAll()
				.antMatchers("/user/patient-organ-donation-pdf-download").permitAll()
				.antMatchers("/user/view-patient-test-report-merge").permitAll()

				.antMatchers("/register-view-interest").permitAll().antMatchers("/login-clear-otp-column").permitAll()
				.antMatchers("/login-send-otp").permitAll()

				.antMatchers("/user/view-patient-test-report-nadi-download").permitAll()

				.antMatchers("/get-generate-otp-aadhaar").permitAll().antMatchers("/get-txnid-for-otp-verification")
				.permitAll().antMatchers("/get-txnid-for-otp-verification").permitAll()
				.antMatchers("/get-txnid-for-mobile-verification").permitAll()
				.antMatchers("/get-txnid-for-mobile-verification-otp").permitAll()
				
				.antMatchers("/syndicateregd").permitAll()
				.antMatchers("/syndicateregd-registeruser-getStateList").permitAll()
				.antMatchers("/syndicateregd-registeruser-getDistList").permitAll()
				.antMatchers("/syndicateregd-registeruser-getCityList").permitAll()
				.antMatchers("/syndicateregd-registeruser-add-user").permitAll()
				.antMatchers("/syndicateregd-registeruser-getAddress").permitAll()
				.antMatchers("/syndicateregd-registeruser-profileImage").permitAll()
				.antMatchers("/syndicateregd-registeruser-delete-profileImage").permitAll()
				.antMatchers("/syndicateregd-registeruser").permitAll()
				.antMatchers("/syndicateregd-registeruser-user").permitAll()
				.antMatchers("/user/create-order-web").permitAll()
				.antMatchers("/user/mobile-payment-gateway-regd").permitAll()
				.antMatchers("//user/save-payment-status-web-regd").permitAll()
				.antMatchers("//user/thankyou").permitAll()

				.antMatchers("/user/view-patient-test-report-pdf-download-digital").permitAll()

				.antMatchers("/user/view-patient-test-report-nadi-download-mobile").permitAll()
				.antMatchers("/customlogin").permitAll().and().formLogin().loginPage("/login").permitAll()
				.successHandler(customAuthenticationSuccessHandler).and().authorizeRequests().antMatchers("/**")
				.authenticated();

		http.sessionManagement().sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED).maximumSessions(1)
				.expiredUrl("/login?expired");

	}

//	@Bean
//	public TokenStore tokenStore() {
//		return new InMemoryTokenStore();
//	}

//	@SuppressWarnings({ "rawtypes", "unchecked" })
//	@Bean
//	public FilterRegistrationBean corsFilter() {
//		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
//		CorsConfiguration config = new CorsConfiguration();
//		config.setAllowCredentials(true);
//		config.addAllowedOrigin("*");
//		config.addAllowedHeader("*");
//		config.addAllowedMethod("*");
//		source.registerCorsConfiguration("/**", config);
//		FilterRegistrationBean bean = new FilterRegistrationBean(new CorsFilter(source));
//		bean.setOrder(0);
//		return bean;
//	}

}
