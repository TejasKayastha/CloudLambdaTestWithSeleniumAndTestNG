package com.LTtest;

import java.awt.Desktop;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.util.Properties;

public class LTExample {
	
	

	@Parameters({"browserName","browserVersion","OSVersion"})
    @Test
    public void login(String browserName,String browserVersion, String OSVersion) throws Exception {
        
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream("config.properties");
		prop.load(fis);

		String username = prop.getProperty("LT_USERNAME");
		String accessKey = prop.getProperty("LT_ACCESS_KEY");
		
//        String username = "tejaskayastha2023";
//        String accessKey = "LT_wwQDKWswP5UlVLP1Xl8jP8HLZ0PRg4jlxfYlWWCA4wyg0Fe";
        
        HashMap<String, Object> ltOptions = new HashMap<>();
        ltOptions.put("username", username);
        ltOptions.put("accessKey", accessKey);
        ltOptions.put("build", "SeleniumTest");
        ltOptions.put("project", "LambdaTestWithSelenium");
        ltOptions.put("w3c", true);
        
        RemoteWebDriver driver = null;
        if(browserName.equalsIgnoreCase("Chrome")) {
        	ChromeOptions browserOptions = new ChromeOptions();
            browserOptions.setPlatformName(OSVersion);
            browserOptions.setBrowserVersion(browserVersion);
            browserOptions.setCapability("LT:Options", ltOptions);
            driver = new RemoteWebDriver(
                    new URL("https://" + username + ":" + accessKey + "@hub.lambdatest.com/wd/hub"),browserOptions);
            
            String sessionId = driver.getSessionId().toString();
            String liveViewUrl = "https://automation.lambdatest.com/logs/?sessionID=" + sessionId;

            // ✅ Open the live session in your default browser
            try {
                Desktop.getDesktop().browse(new URI(liveViewUrl));
            } catch (Exception e) {
                System.out.println("Could not open live view: " + e.getMessage());
            }
        }else if(browserName.equalsIgnoreCase("FireFox")) {
        	FirefoxOptions browserOptions = new FirefoxOptions();
            browserOptions.setPlatformName(OSVersion);
            browserOptions.setBrowserVersion(browserVersion);
            browserOptions.setCapability("LT:Options", ltOptions);
            driver = new RemoteWebDriver(
                    new URL("https://" + username + ":" + accessKey + "@hub.lambdatest.com/wd/hub"),browserOptions);
            
            String sessionId = driver.getSessionId().toString();
            String liveViewUrl = "https://automation.lambdatest.com/logs/?sessionID=" + sessionId;

            // ✅ Open the live session in your default browser
            try {
                Desktop.getDesktop().browse(new URI(liveViewUrl));
            } catch (Exception e) {
                System.out.println("Could not open live view: " + e.getMessage());
            }
        }else if(browserName.equalsIgnoreCase("Edge")) {
        	EdgeOptions browserOptions = new EdgeOptions();
            browserOptions.setPlatformName(OSVersion);
            browserOptions.setBrowserVersion(browserVersion);
            browserOptions.setCapability("LT:Options", ltOptions);
            driver = new RemoteWebDriver(
                    new URL("https://" + username + ":" + accessKey + "@hub.lambdatest.com/wd/hub"),browserOptions);
            
            String sessionId = driver.getSessionId().toString();
            String liveViewUrl = "https://automation.lambdatest.com/logs/?sessionID=" + sessionId;

            // ✅ Open the live session in your default browser
            try {
                Desktop.getDesktop().browse(new URI(liveViewUrl));
            } catch (Exception e) {
                System.out.println("Could not open live view: " + e.getMessage());
            }
        }
        

//
//        RemoteWebDriver driver = new RemoteWebDriver(
//                new URL("https://" + username + ":" + accessKey + "@hub.lambdatest.com/wd/hub"),browserOptions);

        // ✅ Get the Session ID so we can generate live URL
//        String sessionId = driver.getSessionId().toString();
//        String liveViewUrl = "https://automation.lambdatest.com/logs/?sessionID=" + sessionId;
//
//        // ✅ Open the live session in your default browser
//        try {
//            Desktop.getDesktop().browse(new URI(liveViewUrl));
//        } catch (Exception e) {
//            System.out.println("Could not open live view: " + e.getMessage());
//        }

        // Test steps
        driver.get("https://freelance-learn-automation.vercel.app/login");
        Assert.assertTrue(driver.getTitle().contains("Automation"));

        driver.findElement(By.name("email1")).sendKeys("User123");
        driver.findElement(By.name("password1")).sendKeys("User@123");
        driver.findElement(By.xpath("//button[@class='submit-btn']")).click();

        driver.quit();
    }
}
