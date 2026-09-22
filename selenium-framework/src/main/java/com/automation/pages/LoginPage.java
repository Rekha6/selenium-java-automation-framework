public class LoginPage{

    private WebDriver driver;

    private username = By.xpath("//input[@name='username']");
    private password = By.xpath("//input[@name='password']");
    private loginButton = By.xpath("//button[@type='submit']");
    
    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    public void setUsername(String usernameValue){
        driver.findElement(username).sendKeys("Admin");
        driver.findElement(password).sendKeys("admin123");
    }

    public void setPassword(String usernameValue){
        driver.findElement(password).sendKeys("admin123");
    }

    public void clickLogin(String loginButton){
        driver.findElement(loginButton).click();
    }
}