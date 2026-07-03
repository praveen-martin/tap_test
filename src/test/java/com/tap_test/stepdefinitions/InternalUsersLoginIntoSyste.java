package com.tap_test.stepdefinitions;
import com.tap_test.utils.ElementUtils;
import org.junit.Assert;
import com.tap_test.driverfactory.DriverFactory;
import com.tap_test.pages.InternalUsersLoginIntoSystePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
public class InternalUsersLoginIntoSyste extends DriverFactory {
InternalUsersLoginIntoSystePage internalUsersLoginIntoSystePage = new InternalUsersLoginIntoSystePage(driver);
@Given("the user is on the login page of the system")
public void the_user_is_on_the_login_page_of_the_system() {
internalUsersLoginIntoSystePage.navigateToLoginPage();
}
@When("the user clicks on the {string} button")
public void the_user_clicks_on_the_button(String buttonName) {
internalUsersLoginIntoSystePage.clickLoginButton(buttonName);
}
@When("the user enters {string}")
public void the_user_enters_username(String username) {
internalUsersLoginIntoSystePage.enterUsername(username);
}
// DUPLICATE: @When("the user enters {string}")
// DUPLICATE: public void the_user_enters_password(String password) {
// DUPLICATE: internalUsersLoginIntoSystePage.enterPassword(password);
// DUPLICATE: }
// DUPLICATE: @When("the user clicks on the {string} button")
// DUPLICATE: public void the_user_clicks_on_the_submit_button(String buttonName) {
// DUPLICATE: internalUsersLoginIntoSystePage.clickSubmitButton(buttonName);
// DUPLICATE: }
@Then("the user should be redirected to the dashboard/homepage")
public void the_user_should_be_redirected_to_the_dashboard_homepage() {
internalUsersLoginIntoSystePage.isRedirectedToDashboard();
}
@Then("a welcome message is displayed with the user's name")
public void a_welcome_message_is_displayed_with_the_users_name() {
internalUsersLoginIntoSystePage.isWelcomeMessageDisplayed();
}
@Then("the user has access to all authorized features")
public void the_user_has_access_to_all_authorized_features() {
internalUsersLoginIntoSystePage.hasAccessToAuthorizedFeatures();
}
@Then("the session is created successfully")
public void the_session_is_created_successfully() {
internalUsersLoginIntoSystePage.isSessionCreated();
}
@Then("the login timestamp is recorded in the user activity log")
public void the_login_timestamp_is_recorded_in_the_user_activity_log() {
internalUsersLoginIntoSystePage.isLoginTimestampRecorded();
}
@Then("no error messages are displayed")
public void no_error_messages_are_displayed() {
internalUsersLoginIntoSystePage.isErrorMessageDisplayed();
}
@Then("the user is redirected to the designated landing page based on their role")
public void the_user_is_redirected_to_the_designated_landing_page_based_on_their_role() {
internalUsersLoginIntoSystePage.isRedirectedToLandingPage();
}
@Then("the landing page displays relevant information and features")
public void the_landing_page_displays_relevant_information_and_features() {
internalUsersLoginIntoSystePage.isRelevantInformationDisplayed();
}
@Then("the URL in the browser matches the expected landing page URL")
public void the_url_in_the_browser_matches_the_expected_landing_page_url() {
internalUsersLoginIntoSystePage.isUrlMatchingExpected();
}
@Then("the user sees a personalized greeting on the landing page")
public void the_user_sees_a_personalized_greeting_on_the_landing_page() {
internalUsersLoginIntoSystePage.isPersonalizedGreetingDisplayed();
}
@Then("the user is still logged in upon returning to the system")
public void the_user_is_still_logged_in_upon_returning_to_the_system() {
internalUsersLoginIntoSystePage.isUserStillLoggedIn();
}
@Then("the user can access all previously available features")
public void the_user_can_access_all_previously_available_features() {
internalUsersLoginIntoSystePage.canAccessPreviouslyAvailableFeatures();
}
@Then("the session timeout is not triggered")
public void the_session_timeout_is_not_triggered() {
internalUsersLoginIntoSystePage.isSessionTimeoutTriggered();
}
@Then("the user’s name is displayed in the header")
public void the_users_name_is_displayed_in_the_header() {
internalUsersLoginIntoSystePage.isUserNameDisplayedInHeader();
}
@Then("the user can navigate freely without re-authentication")
public void the_user_can_navigate_freely_without_re_authentication() {
internalUsersLoginIntoSystePage.canNavigateFreely();
}
@Then("both sessions are active and valid")
public void both_sessions_are_active_and_valid() {
internalUsersLoginIntoSystePage.areBothSessionsActive();
}
@Then("the login attempts are logged in the system")
public void the_login_attempts_are_logged_in_the_system() {
internalUsersLoginIntoSystePage.isLoginAttemptLogged();
}

@Given("the mobile interface is responsive user-friendly")
public void the_mobile_interface_is_responsive_user_friendly() {
// Implementation logic to verify mobile interface responsiveness
internalUsersLoginIntoSystePage.verifyMobileInterfaceResponsiveness();
}
@When("the user clicks on the login with sso button in {string}")
public void the_user_clicks_on_the_login_with_sso_button_in(String buttonLocation) {
internalUsersLoginIntoSystePage.clickLoginWithSSOButton(buttonLocation);
}
@When("the user enters valid sso username {string}")
public void the_user_enters_valid_sso_username(String validUsername) {
internalUsersLoginIntoSystePage.enterSSOUsername(validUsername);
}
@When("the user enters valid sso password {string}")
public void the_user_enters_valid_sso_password(String validPassword) {
internalUsersLoginIntoSystePage.enterSSOPassword(validPassword);
}
@When("the user clicks on the submit button in {string}")
public void the_user_clicks_on_the_submit_button_in(String buttonLocation) {
internalUsersLoginIntoSystePage.clickSubmitButton(buttonLocation);
}
@Then("the user should see a welcome message with the user's name")
public void the_user_should_see_a_welcome_message_with_the_users_name() {
internalUsersLoginIntoSystePage.isWelcomeMessageDisplayed();
}
@Then("the user should have access to all authorized features")
public void the_user_should_have_access_to_all_authorized_features() {
internalUsersLoginIntoSystePage.hasAccessToAuthorizedFeatures();
}
@Then("the session is active valid")
public void the_session_is_active_valid() {
internalUsersLoginIntoSystePage.isSessionActive();
}
@Then("the session should be created successfully")
public void the_session_should_be_created_successfully() {
internalUsersLoginIntoSystePage.isSessionCreated();
}
@Then("the login timestamp should be recorded in the user activity log")
public void the_login_timestamp_should_be_recorded_in_the_user_activity_log() {
internalUsersLoginIntoSystePage.isLoginTimestampRecorded();
}
@Then("the user is redirected to the dashboard/homepage")
public void the_user_is_redirected_to_the_dashboard_homepage() {
internalUsersLoginIntoSystePage.isRedirectedToDashboard();
}
@Then("the user can access all features in both browsers")
public void the_user_can_access_all_features_in_both_browsers() {
internalUsersLoginIntoSystePage.canAccessAllFeaturesInBothBrowsers();
}
@Then("no error messages should be displayed")
public void no_error_messages_should_be_displayed() {
internalUsersLoginIntoSystePage.isErrorMessageDisplayed();
}
@Then("no login prompt is displayed")
public void no_login_prompt_is_displayed() {
internalUsersLoginIntoSystePage.isLoginPromptDisplayed();
}
@When("i close the browser without logging out")
public void i_close_the_browser_without_logging_out() {
driver.quit();
}
@When("i log in to the system using valid sso credentials")
public void i_log_in_to_the_system_using_valid_sso_credentials() {
internalUsersLoginIntoSystePage.loginWithValidSSO();
}
@When("i navigate to a different feature or page within the system")
public void i_navigate_to_a_different_feature_or_page_within_the_system() {
internalUsersLoginIntoSystePage.navigateToDifferentFeature();
}
@When("i reopen the browser navigate back to the system")
public void i_reopen_the_browser_navigate_back_to_the_system() {
driver = DriverFactory.getDriver();
internalUsersLoginIntoSystePage.navigateToSystem();
}
}