package com.Neos.neosPage;

import com.Neos.utility.Utility;
import com.microsoft.playwright.Page;

import java.security.PublicKey;
import java.util.List;
import java.util.stream.Collectors;

public class UserManagementPrivilegePage {
    Page page;
    public UserManagementPrivilegePage(Page page) {
        this.page=page;
    }
    private String PrivilageSubMenu="//li[a//span[normalize-space()='Privilege']]";
    private String daterangePicker="//mat-label[normalize-space()='Date Range']";
    private String moveonMainframe="[role='main']";
    private String firstnameSearchBox="//input[@formcontrolname='name']";
    private String filterByDropdown ="//mat-select[@formcontrolname='searchCriteria']";
    private String searchButton="//button[@type='submit'][@class='btn btn-default']";
    private String resetButton="//button[@type='button'][@class='btn btn-default']";
    private String addPrivilageButton="//button[@class='btn btn-outline-inverse width-150 action-button']";
    private String historyPrivilageHeader="//th[@class='d-md-table-cell']";
    private String NewPrivilageHeadingFeature="//div[@class='heading']";
    private String newPrivilageName="//input[@formcontrolname='name']";
    private String newPrivilageDescription="//textarea[@formcontrolname='description']";
    private String submitNewPrivilageButton="(//button[@mat-ripple-loader-class-name='mat-mdc-button-ripple'])[1]";
    private String closeNewPrivilageButton="(//button[@mat-ripple-loader-class-name='mat-mdc-button-ripple'])[2]";
    private String historyPrivilageActionButton="(//button[@data-toggle='dropdown'])[1]";
    private String actionButtonMenu="//div[@class='dropdown-menu show']//a";
    private String privilageViewButton="(//div[@class='dropdown-menu show']//a)[1]";
    private String privilageEditButton="(//div[@class='dropdown-menu show']//a)[2]";
    private String actionButtonoptionsViewOrEdit="//span[@class='mdc-button__label']";

    public void clickOnPrivilageSubMenu() {
        page.waitForSelector(PrivilageSubMenu);
        page.click(PrivilageSubMenu);
        page.waitForSelector(moveonMainframe);
        page.hover(moveonMainframe);
    }
     public void privilageSearchOptions() {
         page.waitForSelector(daterangePicker).isVisible();
         page.waitForSelector(firstnameSearchBox).isVisible();
         page.waitForSelector(filterByDropdown).isVisible();
         page.waitForSelector(searchButton).isVisible();
         page.waitForSelector(resetButton).isVisible();
     }
     public void addPriviilageButtonIsVisible() {
         page.waitForSelector(addPrivilageButton).isVisible();
     }
     public void clickOnAddPrivilageButton() {
         page.waitForSelector(addPrivilageButton).isVisible();
         page.click(addPrivilageButton);
     }
      public List<String> historyPrivilageTableHeader() {
          page.waitForSelector(historyPrivilageHeader).isVisible();
          return Utility.getLocatorList(page,historyPrivilageHeader);
      }
       public List newPrivilageHeadingFeature() {
//           page.waitForSelector(NewPrivilageHeadingFeature).isVisible();
              return Utility.getLocatorList(page,NewPrivilageHeadingFeature);
       }
        public void addNewPrivilageDetails() {
            page.waitForSelector(newPrivilageName).isVisible();
            page.fill(newPrivilageName,"Test Privilage");
            page.waitForSelector(newPrivilageDescription).isVisible();
            page.fill(newPrivilageDescription,"This is test privilage description");
        }
        public void enterSerchName(String name) {
            page.waitForSelector(firstnameSearchBox).isVisible();
            page.fill(firstnameSearchBox, name);
        }
        public void clickOnSearchButton() {
            page.waitForSelector(searchButton).isVisible();
            page.click(searchButton);
        }

          public void clickOnHistoryPrivilageActionButton() {
              page.waitForSelector(historyPrivilageActionButton).isVisible();
              page.click(historyPrivilageActionButton);
          }
           public void actionButtonMenu() {
               page.waitForSelector(actionButtonMenu).isVisible();
           }
            public void clickOnViewPrivilage() {
                page.waitForSelector(privilageViewButton).isVisible();
                page.click(privilageViewButton);
            }
                public void clickOnEditPrivilage() {
                page.waitForSelector(privilageEditButton).isVisible();
                page.click(privilageEditButton);
            }
             public List actionButtonOptionsViewOrEdit() {
                 page.waitForSelector(actionButtonoptionsViewOrEdit).isVisible();
                    return Utility.getLocatorList(page,actionButtonoptionsViewOrEdit);
             }
}
