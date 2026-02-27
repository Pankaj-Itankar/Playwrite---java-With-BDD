    package com.Neos.neosPage;

    import com.Neos.base.BaseTest;
    import com.Neos.utility.Utility;
    import com.microsoft.playwright.Download;
    import com.microsoft.playwright.Locator;
    import com.microsoft.playwright.Page;
    import com.microsoft.playwright.options.WaitForSelectorState;
    import org.testng.Assert;

    import java.util.List;

    public class Consent_submenu {
        private final Page page;

        public Consent_submenu(Page page) {

            this.page = page;
        }

        public String input = null;
        private String consentTrackingId;
        private String consentSubMenu = "//li[a/span[normalize-space()='Consent']]";
        private String consentHistoryDateRange = "text =Date Range";
        private String consentHistoryTrackingIDsearch = "text= Tracking Id";
        private String consentHistoryFilterBy = "text=Filter By";
        private String consentHistryTableHeader = "//th[@_ngcontent-ng-c2671029759]";
        private String consentSearchSubmitbutton = "//button[@type='submit'][@class='btn btn-default']";
        private String consentSerchResetbutton = "//button[@type='button'][@class='btn btn-default']";
        private String consentCreateButton = "//button[@class='btn btn-outline-inverse width-150 action-button']";
        private String newConsentTrackingId = "text=  Tracking Id ";
        private String newConsentTempalateName = "text= Template Name ";
        private String newConsentMobileNumber = "text= Mobile No ";
        private String newConsentVuaid = "text= Vuaid ";
        private String newConsentPAN = "text= PAN ";
        private String newConsentEmailID = "text= Email Id ";
        private String NewConsentredirectionURL = "text= Redirection Back Url ";
        private String newConsentfinantialProvider = "//mat-label[text()='Financial Information Provider']";
        private String submitConsentButton = "//button[.//i[contains(@class,'fa-check')] and .//span[contains(normalize-space(),'Submit')]]";
        private String cancleConsentButton = "//button[.//i[contains(@class,'fa-times')]]//span[contains(normalize-space(),'Close')]";
        private String newConsentPushManagerCheckbox = "text=Push Data to Finance Manager?";
        private String newConsentBureuCheckBox = "text=Bureau?";
        private String newConsentAdditionaDetailCheckBox = "text=Additional Information";
        private String newConsentAAdropdown = "//mat-label[text()=' Account Aggregator ']";
        private String dropdownValue = "mat-option .mdc-list-item__primary-text";
        private String consentSubmitConfirmationYes = "//button[@class='swal2-confirm swal2-styled']";
        private String consentPresentinCOnsentHisory = "table tbody td";
        private String ConsentActionMenu = "div.dropdown-menu.show a.dropdown-item";
        private String RedirctioURLPopUPbuttons = "//span[@class='btn-text']";
        private String viewConsentHeader = "//label[@class='bold']";
        private String ViewConsnettabs = "(//div[contains(@class,'tabs-wrapper')]//ul[contains(@class,'nav-pills')])[1]//a[contains(@class,'nav-link')]";
        private String viewConsentAccountLink = "//a[@href='#accounts']";
        private String viewConsentAnalyicsTab = "//a[@href='#analytic']";
        private String viewconsentTimelink = "//a[@href='#timeline']";
        private String refreshButtonofAnalytic="(//button[@title='Refresh'][@class='btn btn-outline-inverse mr-2'])[2]";
        private String downloadAnalytics = "//button[@title='Download Analytics']";
        private String downloadAnalyticsOptions = "a.dropdown-item";
        private String downloadExcelAnalyic = "//a[@title='Download Excel']";
        private String downlaodJSONAnalyic = "//a[@title='Download JSON']";

        public void clickOn_consent_submenu() {
            page.waitForSelector(consentSubMenu);
            page.click(consentSubMenu);
            page.waitForSelector("[role='main']").isVisible();
            page.hover("[role='main']");
        }

        public boolean consenthistoryUI() {
            page.waitForSelector(consentHistoryDateRange);
            page.waitForSelector(consentHistoryTrackingIDsearch);
            page.waitForSelector(consentHistoryFilterBy);
            page.waitForSelector(consentSearchSubmitbutton);
            page.waitForSelector(consentSerchResetbutton);
            page.waitForSelector(consentCreateButton);
            return true;
        }

        public List<String> validateHeaderOfraisedCosnent() {
            page.waitForSelector(consentHistryTableHeader);
            return Utility.getLocatorList(page, consentHistryTableHeader);
        }

        public void clickOnCreateConsent() {
            page.waitForSelector(consentCreateButton);
            page.click(consentCreateButton);
        }

        public boolean validtionofUINewConsentCreate() {
            page.waitForSelector(newConsentTrackingId);
            page.waitForSelector(newConsentTempalateName);
            page.waitForSelector(newConsentMobileNumber);
            page.waitForSelector(newConsentVuaid);
            page.waitForSelector(newConsentPAN);
            page.waitForSelector(newConsentEmailID);
            page.waitForSelector(newConsentfinantialProvider);
            page.waitForSelector(NewConsentredirectionURL);
            page.waitForSelector(submitConsentButton);
            page.waitForSelector(newConsentAdditionaDetailCheckBox);
            page.waitForSelector(newConsentAAdropdown);
            page.waitForSelector(cancleConsentButton);
            page.waitForSelector(newConsentPushManagerCheckbox);
            page.waitForSelector(newConsentBureuCheckBox);
            return true;
        }

        public String insertTrackingID(String input) {
            String trackID = input + Utility.textWithDateandTime();
            page.fill(newConsentTrackingId, trackID);
            this.consentTrackingId = trackID;
            return trackID;
        }

        public String getLastGeneratedTrackingId() {
            return consentTrackingId;
        }

        public void insertMobileNo(String input) {
            page.fill(newConsentMobileNumber, input);
        }

        public void selectAA(String input) {
            page.waitForSelector(newConsentAAdropdown);
            page.click(newConsentAAdropdown);
            page.waitForSelector(dropdownValue);
            BaseTest.selectValueFromDropdown(dropdownValue, input);
        }

        public void selectTemplateName(String input) {
            page.waitForSelector(newConsentTempalateName);
            page.click(newConsentTempalateName);
            page.waitForSelector(dropdownValue);
            BaseTest.selectValueFromDropdown(dropdownValue, input);
        }

        public void clickOnsubmitConsent() {
            page.waitForSelector(submitConsentButton);
            page.click(submitConsentButton);
        }

        public void confirmationOfConsent() {
            page.waitForSelector(consentSubmitConfirmationYes);
            page.click(consentSubmitConfirmationYes);
        }

        public Locator getConsentRowByTrackingId(String trackingId) {
            // Example XPath; adjust to your actual table structure
            //        return page.locator("//table[@id='consentHistory']//tr[td[contains(.,'" + trackingId + "')]]");
            // for only one exisitng return page.locator("//td[normalize-space(text())='" + trackingId + "']");
            return page.locator("//td[(text())=' "+trackingId+" ']");

        }

        public void waitForConsentToAppearInHistory(String trackingId) {
            page.waitForSelector(consentHistoryTrackingIDsearch);
            page.fill(consentHistoryTrackingIDsearch, trackingId);
            page.click(consentSearchSubmitbutton);
            Locator row = getConsentRowByTrackingId(trackingId);
            row.waitFor();
        }

        public String getStatusForConsent(String trackingId) {
            Locator row = getConsentRowByTrackingId(trackingId);
            Locator statusCell = row.
                    locator("(//td[text()=' "+trackingId+" ']/following-sibling::td[contains(@class,'text-center')]//span)[2]"
                    );
            return statusCell.innerText().trim();
        }

        public String getFIStatus(String trackingId) {
            Locator row = getConsentRowByTrackingId(trackingId);
            // Assuming FI status is in, say, 5th column. Adjust index as needed.
            Locator fiStatusCell = row.
                    locator("(//td[text()=' "+trackingId+" ']/following-sibling::td[contains(@class,'text-center')]//span)[5]"
                    );

            return fiStatusCell.innerText().trim();
        }

        public void clickActionDropdownForConsent(String trackingId) {
            //        Thread.sleep(6000);
            Locator row = getConsentRowByTrackingId(trackingId);
            // Assuming there is an Action button in the row
            Locator actionButton = row.locator("(//td[text()=' "+trackingId+" ']/following-sibling::td[contains(@class,'text-center')]//button)");
            actionButton.click();
            //        Thread.sleep(6000);
        }

        public List<String> ConsentActionAvailable() {
            //        this.clickActionDropdownForConsent(String trackingId);
            page.waitForSelector(ConsentActionMenu);
            return Utility.getLocatorList(page, ConsentActionMenu);
        }

        public void clickDropdownActionOption(String optionText) {
            // Ensure dropdown is visible
            //        Thread.sleep(6000);
            Locator menu = page.locator("div.dropdown-menu.show");
            menu.waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE)
                    .setTimeout(5000));

            // Find <a> inside the dropdown with the given text
            Locator option = menu.getByText(optionText,
                    new Locator.GetByTextOptions().setExact(true));

            Assert.assertTrue(option.count() > 0,
                    "Dropdown option not found: " + optionText);

            option.first().click();
            //        Thread.sleep(6000);
        }

        public List<String> validatingRedirectionUrlPopup() {
            page.waitForSelector(RedirctioURLPopUPbuttons);
            return Utility.getLocatorList(page, RedirctioURLPopUPbuttons);
        }

        public void clickOnRedirctonPop() {
            Locator redirectButton = page.locator("//span[@class='btn-text' and normalize-space()='Redirect']");
            redirectButton.click();
        }

        public void closeRedirctonPop() {
            Locator closeButton = page.locator("//button[@aria-label='Close']");
            closeButton.click();
        }

        public List<String> validateViewConsentHeader() {
            page.waitForSelector(viewConsentHeader);
            return Utility.getLocatorList(page, viewConsentHeader);
        }

        public List<String> validateViewConstTab() {
//            page.waitForSelector(ViewConsnettabs);
//            return Utility.getLocatorList(page, ViewConsnettabs);

            Locator tabs = page.locator(ViewConsnettabs);

            // wait until at least 4 items appear OR timeout happens
            page.waitForCondition(() -> tabs.count() >= 4);

            // safety wait: wait until all are visible+stable
            tabs.last().waitFor();

            return tabs.allInnerTexts().stream()
                    .map(String::trim)
                    .toList();
    }

        public void clickonViewConsentAccountLink() {
            page.waitForSelector(viewConsentAccountLink);
            page.click(viewConsentAccountLink);
        }

        public void clickOnViewConsentAnalyticsTab() {
            page.waitForSelector(viewConsentAnalyicsTab);
            page.click(viewConsentAnalyicsTab);
        }

        public void clickOnViewConsentTimelineTab() {
            page.waitForSelector(viewconsentTimelink);
            page.click(viewconsentTimelink);
        }

        public void clickOnDownloadAnalytics() {
//            page.waitForSelector(downloadAnalytics);
//            page.click(downloadAnalytics);

            int maxAttempts = 20;            // how many times to poll
            int attempt = 0;
            int waitMs = 9000;               // 9 seconds

            long startTime = System.currentTimeMillis();

//            String fiStatus = pdf_flexAnalytics.getpdfStatus(trackingIdForPDF);

            while (!page.locator(downloadAnalytics).isVisible() && attempt < maxAttempts) {
                attempt++;

//                System.out.println("Attempt " + attempt + ": current status = " + fiStatus);

                page.waitForTimeout(waitMs);
                page.click(refreshButtonofAnalytic);
            }

            long endTime = System.currentTimeMillis();
            long totalSeconds = (endTime - startTime) / 1000;

            if (page.locator(downloadAnalytics).isVisible()) {
                page.click(downloadAnalytics);
                System.out.println("PDF status became COMPLETED after " + attempt
                        + " attempts, total time = " + totalSeconds + " seconds.");
            } else {
                System.out.println("PDF status is still NOT COMPLETED after " + attempt
                        + " attempts, total time = " + totalSeconds + " seconds. Last status = " + "button is visble");
                // optionally fail the test
                Assert.fail("PDF status did not become COMPLETED within expected time. Last status = " + "button is visble");
            }

//
//            int maxAttempts = 5;          // how many times you want to try
//            int waitMs = 5000;            // wait between retries (5 seconds)
//
//            for (int attempt = 1; attempt <= maxAttempts; attempt++) {
//                System.out.println("Attempt " + attempt + " to click Download Analytics button");
//
//                // Check if button is visible
//                if (page.locator(downloadAnalytics).isVisible()) {
//                    page.click(downloadAnalytics);
//                    System.out.println("Clicked on Download Analytics button on attempt " + attempt);
//                    return; // ✅ success, exit the method
//                }
//
//                // If not visible and we still have attempts left -> refresh
//                if (attempt < maxAttempts) {
//                    System.out.println("Download Analytics button not visible. Refreshing page...");
//                    page.click(refreshButtonofAnalytic);                        // refresh page
////                    page.waitForLoadState();                 // wait for load complete
////                    page.waitForTimeout(waitMs);             // optional wait for UI to stabilize
//                }
//            }

//            // If we reach here, all attempts failed
//            throw new RuntimeException("Download Analytics button not visible after "
//                    + maxAttempts + " attempts, even after refresh.");
//

    }

        public List<String> validateDownloadAnalyticsOptions() {
            page.waitForSelector(downloadAnalyticsOptions);

            Locator menu = page.locator("div.dropdown-menu.show");
            menu.waitFor();

            Locator options = page.locator(downloadAnalyticsOptions);
            return options.
                    allInnerTexts()
                    .stream()
                    .map(String::trim)
                    .toList();
        }

        public Download DownloadExcelAnalytics() {
            Download download = page.waitForDownload(() -> {
                page.click(downloadExcelAnalyic);
            });

            System.out.println("Downloaded file (suggested): " + download.suggestedFilename());
            return download;

        }
        public Download DownloadJSONAnalytics() {
            page.waitForSelector(downloadAnalytics);
            page.click(downloadAnalytics);
            Download download = page.waitForDownload(() -> {
                page.click(downlaodJSONAnalyic);
            });

            System.out.println("Downloaded file (suggested): " + download.suggestedFilename());
            return download;

//            page.click(downlaodJSONAnalyic);
        }
    }

