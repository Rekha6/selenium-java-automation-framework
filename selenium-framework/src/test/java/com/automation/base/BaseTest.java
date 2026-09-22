public class BasetTest{

    @BeforeMethod
    public void setUp{
        DriverFactory.initializeDriver();
    }

    @AfterMethod
    public void tearDown(){
        DriverFactory.quitDriver();
    }

}