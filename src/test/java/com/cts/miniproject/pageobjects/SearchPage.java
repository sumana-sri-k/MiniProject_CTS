package com.cts.miniproject.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class SearchPage extends BasePage{

    @FindBy(xpath="//span[contains(text(),'results for')]")
    WebElement resultEle;

    @FindBy(xpath="/html/body/div[1]/div[1]/span/div/h1/div/div[1]/div/div/div[2]/h2/span[3]")
    WebElement searchEle;

    @FindBy(xpath="//*[@id='a-autoid-0-announce']")
    WebElement sortList;

    @FindBy(xpath="//ul[@role='listbox' and @class='a-nostyle a-list-link']/li")
    List<WebElement> sortoptions;

    @FindBy(linkText="Newest Arrivals")
    WebElement sort;

    @FindBy(xpath="//span[@class='a-dropdown-prompt']")
    WebElement sortedBy;

    public SearchPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver,this);
    }

    public boolean validate(String searchText){
        String result=resultEle.getText();
        String search=searchEle.getText();
        boolean valid=true;
        if((result.matches("^1-\\d+ of (over )?\\d+(,\\d+)* results for")) && (search.equals("\""+searchText+"\""))){
            //System.out.println("String valid");
            return valid;
        }else{
            //System.out.println("String Invalid");
            valid=false;
            return valid;
        }
    }

    public int sortListSize(){
        sortList.click();
        return sortoptions.size();
    }

    public String sort(){
        sort.click();
        String sortedAs= sortedBy.getText();
        return sortedAs;
    }
}
