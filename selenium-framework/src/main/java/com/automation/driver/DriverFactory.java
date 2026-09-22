package com.automation

public class DriverFactory{
    private static WebDriver driver;

    public static void initializeDriver(String browser){
        Properties prop = new Properties();
        try{
        FileInputStream file = new FileInputStream("src/test/resources/config.properties");
        prop.load(file);
        }catch (IOException e) {
            throw new RuntimeException("Could not load config.properties file! Check the file path.");
        } 
        //Get the Details from the file
        String browser = file.getProperty("browser", "chrome").toLowerCase().trim();
        Boolean isHeadless = Boolean.parseBoolean(file.getProperty("headless", "false"));

        switch(browser){
            case "chrome":
                ChromeOptions chromeOptions = new ChromeOptions();
                if(isHeadless){
                    chromeOptions.addArguments("--headless=new"); 
                }
                driver = new ChromeDriver();
                break;

            case "firefox":
                FirefoxOptions firefoxOptions = new FireFoxOptions();
                if(isHeadless){
                    firefoxOptions.addArguments("--headless=new"); 
                }
                driver = new FirefoxDriver();
                break;

            case "edge":
                EdgeOptions edgeOptions = new EdgeOptions();
                if(isHeadless){
                    edgeOptions.addArguments("--headless=new"); 
                }
                driver = new EdgeDriver();
                break;

            default:
                throw new IllegalArgumentException("Browser not supported: " + browser);
        }
        driver.manage().window().maximize();

        public static WebDriver getDriver(){
            return driver;
        }
        public static void quitDriver(){
            if(driver!="null"){
                driver.quit();
                driver = null;
            }

        }  
    } 
}