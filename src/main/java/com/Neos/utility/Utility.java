package com.Neos.utility;
import com.Neos.base.BaseTest;
import com.microsoft.playwright.Download;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Properties;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Utility {
//    public static boolean compareLists;
    private static Page page;
    private static Properties prop;

    public Utility() {
        page = BaseTest.getPageInstance();
//        this.page = page;
    }
    public static Properties loadProperties() {
        try {
            FileInputStream file = new FileInputStream("./src/main/resources/prop.properties");
            prop = new Properties();
            prop.load(file);
        }
        catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return prop;
    }

    public static List<String> getLocatorList(Page page, String selector) {
        return page.locator(selector)
                .allTextContents()
                .stream()
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());
    }
    public static String textWithDateandTime(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("ddMMyyHHmm");
        return LocalDateTime.now().format(formatter);
    }
//    public static void selectValueFromDropdown(String selector,String optionSelect){
//        page.click(selector);
//        Locator pannel = page.locator("mat-option .mdc-list-item__primary-text");
//        pannel.waitFor();
//        Locator option = page.getByRole(AriaRole.OPTION,
//        new Page.GetByRoleOptions().setName(optionSelect));
//        if(option.count()==0){
//            page.keyboard().press("Escape");
//            throw new AssertionError("Exact option not found: " + optionSelect);
//        }
//        option.click();
//    }

    public static void selectDateRange(Page page, String datePickerSelector,
                                       String backMonthButtonSelector, String startDateLocatorPattern,
                                       String endDateLocatorPattern) {
        page.waitForSelector(datePickerSelector).isVisible();
        page.click(datePickerSelector);
        page.click(backMonthButtonSelector);
        LocalDate currentDate = LocalDate.now();
        LocalDate firstDateOfLastMonth = currentDate.minusMonths(1).withDayOfMonth(1);
        LocalDate lastDateOfLastMonth = currentDate.minusMonths(1).withDayOfMonth(currentDate.minusMonths(1).lengthOfMonth());
        DateTimeFormatter isoFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String firstDateAttr = firstDateOfLastMonth.format(isoFormatter);
        String lastDateAttr = lastDateOfLastMonth.format(isoFormatter);
        String firstDateLocator = String.format(startDateLocatorPattern, firstDateAttr);
        String lastDateLocator = String.format(endDateLocatorPattern, lastDateAttr);
        page.locator(firstDateLocator).click();
        page.locator(lastDateLocator).click();
    }
    public static Path cleanAndMoveDownload(Download download, String targetDir, String fileNameOverride)
            throws IOException {

        Path dir = Paths.get(targetDir);
        Files.createDirectories(dir);
        try (Stream<Path> files = Files.list(dir)) {
            files.filter(Files::isRegularFile)
                    .forEach(path -> {
                        try {
                            Files.delete(path);
                        } catch (IOException e) {
                            // Log and continue
                            System.err.println("Failed to delete old file: " + path + " - " + e.getMessage());
                        }
                    });
        }

        // 2️⃣ Get the downloaded file path from Playwright
        Path source = download.path();  // temporary location
        if (source == null) {
            throw new IllegalStateException("Download path is null. Is acceptDownloads enabled?");
        }

        // 3️⃣ Decide destination filename
        String finalName = (fileNameOverride != null && !fileNameOverride.isEmpty())
                ? fileNameOverride
                : download.suggestedFilename();

        Path dest = dir.resolve(finalName);

        // 4️⃣ Move (rename) the file
        Files.move(source, dest, StandardCopyOption.REPLACE_EXISTING);

        System.out.println("Download moved to: " + dest.toAbsolutePath());
        return dest;
    }

//    public class DownloadUtils {
//        public static Path downloadAndMove(Download download, String targetDir, String fileNameOverride) throws IOException {
//            Path dir = Paths.get(targetDir);
//            Files.createDirectories(dir);
//
//            Path source = download.path();
//            String finalName = (fileNameOverride != null) ? fileNameOverride : download.suggestedFilename();
//            Path dest = dir.resolve(finalName);
//
//            Files.move(source, dest, StandardCopyOption.REPLACE_EXISTING);
//            return dest;
//        }
//    public static boolean compareLists(DataTable dataTable, String Selector) {
//        List<String> ecpectedList = dataTable.asList();
//        List<String> actualList = getLocatorList(page, Selector);
//        Assert.assertEquals(actualList, ecpectedList, "List of selectors" + Selector + " is mismatch");
//        return true;
//    }
}