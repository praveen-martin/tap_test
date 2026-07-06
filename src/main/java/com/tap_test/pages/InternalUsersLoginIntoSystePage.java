package com.tap_test.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.tap_test.utils.ElementUtils;
import org.junit.Assert;

public class InternalUsersLoginIntoSystePage {
    private WebDriver driver;
    private ElementUtils elementUtils;

    @FindBy(id = "loginPage")
    private WebElement loginPage;

    @FindBy(id = "loginButton")
    private WebElement loginButton;

    @FindBy(id = "usernameField")
    private WebElement usernameField;

    @FindBy(id = "passwordField")
    private WebElement passwordField;

    @FindBy(id = "submitButton")
    private WebElement submitButton;

    @FindBy(id = "dashboard")
    private WebElement dashboard;

    @FindBy(id = "welcomeMessage")
    private WebElement welcomeMessage;

    @FindBy(id = "errorMessage")
    private WebElement errorMessage;

    @FindBy(id = "ssoButton")
    private WebElement ssoButton;

    @FindBy(id = "ssoUsernameField")
    private WebElement ssoUsernameField;

    @FindBy(id = "ssoPasswordField")
    private WebElement ssoPasswordField;

    public InternalUsersLoginIntoSystePage(WebDriver driver) {
        this.driver = driver;
        this.elementUtils = new ElementUtils(driver);
        PageFactory.initElements(driver, this);
    }

    public void navigateToLoginPage() {
        try {
            driver.get("http://localhost");
            elementUtils.isElementDisplayed(loginPage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void clickLoginButton(String buttonName) {
        try {
            if (buttonName.equalsIgnoreCase("login")) {
                elementUtils.clickElement(loginButton);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void enterUsername(String username) {
        try {
            elementUtils.clearAndSendKeys(usernameField, username);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void enterPassword(String password) {
        try {
            elementUtils.clearAndSendKeys(passwordField, password);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void clickSubmitButton(String buttonLocation) {
        try {
            if (buttonLocation.equalsIgnoreCase("submit")) {
                elementUtils.clickElement(submitButton);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void isRedirectedToDashboard() {
        try {
            Assert.assertTrue("Not redirected to dashboard", elementUtils.isElementDisplayed(dashboard));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void isWelcomeMessageDisplayed() {
        try {
            Assert.assertTrue("Welcome message not displayed", elementUtils.isElementDisplayed(welcomeMessage));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void isErrorMessageDisplayed() {
        try {
            Assert.assertFalse("Error message displayed", elementUtils.isElementDisplayed(errorMessage));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void clickLoginWithSSOButton(String buttonLocation) {
        try {
            if (buttonLocation.equalsIgnoreCase("sso")) {
                elementUtils.clickElement(ssoButton);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void enterSSOUsername(String validUsername) {
        try {
            elementUtils.clearAndSendKeys(ssoUsernameField, validUsername);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void enterSSOPassword(String validPassword) {
        try {
            elementUtils.clearAndSendKeys(ssoPasswordField, validPassword);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void loginWithValidSSO() {
        try {
            elementUtils.clickElement(ssoButton);
            // Additional steps to log in with SSO can be added here
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void navigateToDifferentFeature() {
        try {
            WebElement featureButton = driver.findElement(By.id("featureButtonId")); // Replace with actual locator
            elementUtils.clickElement(featureButton);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void navigateToSystem() {
        try {
            driver.get("http://localhost");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void isLoginTimestampRecorded() {
        try {
            WebElement timestampElement = driver.findElement(By.id("loginTimestamp"));
            Assert.assertTrue("Login timestamp is not displayed.", elementUtils.isElementDisplayed(timestampElement));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void areBothSessionsActive() {
        try {
            WebElement sessionStatusElement1 = driver.findElement(By.id("sessionStatus1"));
            WebElement sessionStatusElement2 = driver.findElement(By.id("sessionStatus2"));
            Assert.assertTrue("Both sessions are not active.", 
                elementUtils.isElementDisplayed(sessionStatusElement1) && 
                elementUtils.isElementDisplayed(sessionStatusElement2));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void isRelevantInformationDisplayed() {
        try {
            WebElement infoElement = driver.findElement(By.id("relevantInfo"));
            Assert.assertTrue("Relevant information is not displayed.", elementUtils.isElementDisplayed(infoElement));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void isSessionCreated() {
        try {
            WebElement sessionElement = driver.findElement(By.id("sessionCreated"));
            Assert.assertTrue("Session is not created.", elementUtils.isElementDisplayed(sessionElement));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void isLoginAttemptLogged() {
        try {
            WebElement loginLogElement = driver.findElement(By.id("loginAttemptLog"));
            Assert.assertTrue("Login attempt is not logged.", elementUtils.isElementDisplayed(loginLogElement));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void isLoginPromptDisplayed() {
        try {
            WebElement loginPromptElement = driver.findElement(By.id("loginPrompt"));
            Assert.assertTrue("Login prompt is not displayed.", elementUtils.isElementDisplayed(loginPromptElement));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void isUrlMatchingExpected() {
        try {
            String currentUrl = driver.getCurrentUrl();
            String expectedUrl = "http://localhost";
            Assert.assertEquals("URL does not match expected.", currentUrl, expectedUrl);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void canAccessAllFeaturesInBothBrowsers() {
        try {
            WebElement featureElement1 = driver.findElement(By.id("featureBrowser1"));
            WebElement featureElement2 = driver.findElement(By.id("featureBrowser2"));
            Assert.assertTrue("Cannot access all features in both browsers.", 
                elementUtils.isElementDisplayed(featureElement1) && 
                elementUtils.isElementDisplayed(featureElement2));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void verifyMobileInterfaceResponsiveness() {
        try {
            WebElement mobileElement = driver.findElement(By.id("mobileInterface"));
            Assert.assertTrue("Mobile interface is not responsive.", elementUtils.isElementDisplayed(mobileElement));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void isPersonalizedGreetingDisplayed() {
        try {
            WebElement greetingElement = driver.findElement(By.id("personalizedGreeting"));
            Assert.assertTrue("Personalized greeting is not displayed.", elementUtils.isElementDisplayed(greetingElement));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void isUserStillLoggedIn() {
        try {
            WebElement userStatusElement = driver.findElement(By.id("userStatus"));
            Assert.assertTrue("User is not logged in.", elementUtils.isElementDisplayed(userStatusElement));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void hasAccessToAuthorizedFeatures() {
        try {
            WebElement authFeatureElement = driver.findElement(By.id("authorizedFeature"));
            Assert.assertTrue("User does not have access to authorized features.", elementUtils.isElementDisplayed(authFeatureElement));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void canNavigateFreely() {
        try {
            WebElement navigationElement = driver.findElement(By.id("navigationMenu"));
            Assert.assertTrue("User cannot navigate freely.", elementUtils.isElementDisplayed(navigationElement));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void isSessionTimeoutTriggered() {
        try {
            WebElement timeoutElement = driver.findElement(By.id("sessionTimeout"));
            Assert.assertTrue("Session timeout is not triggered.", elementUtils.isElementDisplayed(timeoutElement));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void isRedirectedToLandingPage() {
        try {
            String currentUrl = driver.getCurrentUrl();
            String expectedUrl = "http://localhost/landingPage";
            Assert.assertEquals("Not redirected to landing page.", currentUrl, expectedUrl);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void canAccessPreviouslyAvailableFeatures() {
        try {
            WebElement featureElement = driver.findElement(By.id("previouslyAvailableFeature"));
            Assert.assertTrue("Cannot access previously available features.", elementUtils.isElementDisplayed(featureElement));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void isSessionActive() {
        try {
            WebElement activeSessionElement = driver.findElement(By.id("activeSession"));
            Assert.assertTrue("Session is not active.", elementUtils.isElementDisplayed(activeSessionElement));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void isUserNameDisplayedInHeader() {
        try {
            WebElement usernameElement = driver.findElement(By.id("usernameHeader"));
            Assert.assertTrue("Username is not displayed in the header.", elementUtils.isElementDisplayed(usernameElement));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}