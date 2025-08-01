package com.cts.miniproject.pageobjects;

import com.cts.miniproject.seleniumutils.ActionsUtil;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage  extends BasePage{

    @FindBy(xpath="//input[@id='twotabsearchtextbox']")
    WebElement searchBox;
//    @FindBy(xpath="//input[@id='nav-search-submit-button']")
//    WebElement searchBtn;

    public HomePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver,this);
    }

    public void search(String searchText){
        searchBox.sendKeys(searchText);
        //searchBtn.click();
        ActionsUtil au=new ActionsUtil();
        au.pressEnter(driver);
    }

}
