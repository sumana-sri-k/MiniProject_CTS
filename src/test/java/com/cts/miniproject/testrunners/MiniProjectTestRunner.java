package com.cts.miniproject.testrunners;

import com.cts.miniproject.browserutils.BrowserFactory;
import com.cts.miniproject.fwutils.MiniProjectDataProvider;
import com.cts.miniproject.fwutils.PropertiesFileReader;
import com.cts.miniproject.pageobjects.HomePage;
import com.cts.miniproject.pageobjects.SearchPage;
import com.cts.miniproject.seleniumutils.ScreenShotUtil;
import com.cts.miniproject.seleniumutils.Wait;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MiniProjectTestRunner {
    private WebDriver driver = null;
    String bn = null;
    String url = null;
    String wr;
    String remoteip;

    @BeforeMethod
    public void preSetup() throws Exception {

        try {
            bn = PropertiesFileReader.getPropertyValue("config", "browsername");
            wr = PropertiesFileReader.getPropertyValue("config", "wheretorun");
            remoteip = PropertiesFileReader.getPropertyValue("config", "hubip");
            url = PropertiesFileReader.getPropertyValue("config", "url");

            driver = BrowserFactory.getBrowser(bn, wr, remoteip);
            BrowserFactory.openurl(url);

        } catch (Exception e) {
            throw e;
        }
    }

    @Test(dataProvider="mp",dataProviderClass= MiniProjectDataProvider.class ,priority = 0)
    public void verifySearchString(String searchText) throws Exception{
        try{
            HomePage hp=new HomePage(driver);
            String actualTitle=hp.getPageTitle();
            System.out.println(actualTitle);
            hp.search(searchText);
            SearchPage sp=new SearchPage(driver);
            Assert.assertTrue(sp.validate(searchText),"Invalid String");
        }
        catch(Exception e){
            ScreenShotUtil.takeScreenShot(driver);
            System.out.println(e.getMessage());
        }
    }

    @Test(dataProvider="mp",dataProviderClass= MiniProjectDataProvider.class ,priority = 1, dependsOnMethods = {"verifySearchString"})
    public void verifySortListSize(String expectedTitle,String sortListSize) throws Exception{
        try{
            SearchPage sp=new SearchPage(driver);
            Assert.assertEquals(sp.getPageTitle(),expectedTitle,"Doing the action in wrong page");
            Assert.assertEquals(Integer.parseInt(sortListSize), sp.sortListSize(), "String Invalid");
        }
        catch(Exception e){
            ScreenShotUtil.takeScreenShot(driver);
        }
    }

    @Test(dataProvider="mp",dataProviderClass= MiniProjectDataProvider.class ,priority = 2, dependsOnMethods = {"verifySearchString"})
    public void verifySortedBy(String expectedTitle,String sortedBy) throws Exception{
        try{
            SearchPage sp=new SearchPage(driver);
            Assert.assertEquals(sp.getPageTitle(),expectedTitle,"Doing the action in wrong page");
            Assert.assertEquals(sp.sort(),sortedBy,"Not sorted as Newest arrivals");
        }
        catch(Exception e){
            ScreenShotUtil.takeScreenShot(driver);
        }
    }

    @AfterClass
    public void postTest(){
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        driver.close();
        driver.quit();
    }

}
