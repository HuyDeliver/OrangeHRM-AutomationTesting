package com.hrm.Util;

import java.io.ByteArrayInputStream;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.qameta.allure.Allure;

public class componentLocator {
    // Đếm theo giá trị nguyên ô; không nhầm tên gần giống khi kiểm tra/cleanup.
    public static int countTableRows(WebDriver driver, String value) {
        waitUtils.waitForTable(driver);
        Duration original = driver.manage().timeouts().getImplicitWaitTimeout();
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        try {
            List<WebElement> rows = driver.findElements(By.cssSelector(".oxd-table-card"));
            String summary = driver.findElement(By.xpath(
                    "//div[contains(@class,'orangehrm-horizontal-padding')]/child::span")).getText();
            int total;
            if (summary.equals("No Records Found")) total = 0;
            else if (summary.matches("\\(\\d+\\) Records? Found")) total = Integer.parseInt(summary.replaceAll("\\D", ""));
            else throw new IllegalStateException("Không đọc được tổng record: " + summary);
            if (rows.size() != total) throw new IllegalStateException("Chưa đọc đủ bảng; cần lọc hoặc xử lý phân trang");
            int matches = 0;
            for (WebElement row : rows) {
                if (row.findElements(By.cssSelector(".oxd-table-cell")).stream()
                        .anyMatch(cell -> cell.getText().trim().equals(value))) matches++;
            }
            return matches;
        } finally {
            driver.manage().timeouts().implicitlyWait(original);
        }
    }


    public static void clickSideBar(WebDriver driver, String tab) {
        Log.info("Click vào tab " + tab);
        WebElement Tab = driver
                .findElement(By.xpath("//ul[@class='oxd-main-menu']/child::li[contains(.,'" + tab + "')]"));
        waitUtils.waitElementClick(driver, Tab);
    }

    public static void fillInput(WebDriver driver, String label, String value) {
        Log.info("Nhập " + label + "=" + (label.toLowerCase().contains("password") ? "[hidden]" : value));

        By inputLocator = By.xpath("//label[contains(text(),'" + label + "')]/following::input[1]");

        WebElement input = driver.findElement(inputLocator);
        input.click();
        input.sendKeys(Keys.chord(Keys.CONTROL, "a"));

        input.sendKeys(Keys.BACK_SPACE);

        if (value != null && !value.isEmpty()) {
            input.sendKeys(value);
        }
        input.sendKeys(Keys.TAB);
    }

    public static void fillInputNoLabel(WebDriver driver, String label, String value) {
        Log.info("Nhập " + label + "=" + value);

        By inputLocator = By.xpath("//div[contains(@class,'oxd-input-group')]/following::input[1]");

        WebElement input = driver.findElement(inputLocator);
        input.click();
        input.sendKeys(Keys.chord(Keys.CONTROL, "a"));

        input.sendKeys(Keys.BACK_SPACE);

        if (value != null && !value.isEmpty()) {
            input.sendKeys(value);
        }
        input.sendKeys(Keys.TAB);
    }

    public static void fillFile(WebDriver driver, String label, String value) {
        Log.info("Nhập " + label + "=" + value);

        By inputLocator = By.xpath("//label[contains(text(),'" + label + "')]/following::input[@type='file'][1]");

        WebElement input = driver.findElement(inputLocator);
        input.sendKeys(value);
    }

    public static void fillTexArea(WebDriver driver, String label, String value) {
        Log.info("Nhập " + label + "=" + value);

        By textLocator = By.xpath("//label[text()='" + label + "']/following::textarea[1]");

        WebElement input = driver.findElement(textLocator);
        input.click();
        input.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        input.sendKeys(Keys.BACK_SPACE);
        if (value != null && !value.isEmpty()) {
            input.sendKeys(value);
        }
        input.sendKeys(Keys.TAB);
    }

    public static void fillTexAreaNoLabel(WebDriver driver, String label, String value) {
        Log.info("Nhập " + label + "=" + value);

        By textLocator = By.xpath("//div[contains(@class,'oxd-input-group')]/following::textarea[1]");

        WebElement input = driver.findElement(textLocator);
        input.click();
        input.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        input.sendKeys(Keys.BACK_SPACE);
        if (value != null && !value.isEmpty()) {
            input.sendKeys(value);
        }
        input.sendKeys(Keys.TAB);
    }

    public static void buttonSave(WebDriver driver) {
        Log.info("Click save");

        By buttonLocator = By.xpath("//div[@class='oxd-form-actions']/child::button[@type='submit']");

        WebElement button = driver.findElement(buttonLocator);
        waitUtils.waitElementClick(driver, button);
    }

    public static boolean checkTitleH6(WebDriver driver, String title) {
        Log.info("Kiểm tra đã vào được " + title + " Hay chưa");

        WebElement webTitle = driver
                .findElement(
                        By.cssSelector(".oxd-text.oxd-text--h6"));
        return new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOf(webTitle))
                .isDisplayed();
    }

    public static boolean checkTitleH5(WebDriver driver, String title) {
        Log.info("Kiểm tra đã vào được " + title + " Hay chưa");

        WebElement webTitle = driver
                .findElement(
                        By.cssSelector(".oxd-text.oxd-text--h5"));
        return new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOf(webTitle))
                .isDisplayed();
    }

    public static boolean checkToasstSuccess(
            WebDriver driver, String toast) {

        Log.info("Kiểm tra " + toast + " thành công hay chưa");

        try {
            WebElement toastSuccess = new WebDriverWait(
                    driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOfElementLocated(
                            By.cssSelector(
                                    ".oxd-toast.oxd-toast--success.oxd-toast-container--toast")));

            return toastSuccess.isDisplayed();

        } catch (TimeoutException e) {
            return false;
        }
    }

    public static void editButtonTable(WebDriver driver, String input) {
        Log.info("Chọn edit: " + input);
        List<WebElement> rows = driver.findElements(By.cssSelector(".oxd-table-card"));

        WebElement edit = rows.stream().filter(e -> e.getText().contains(input)).findFirst()
                .orElseThrow(() -> new RuntimeException("Không tìm thấy " + input))
                .findElement(By.xpath(".//button[i[contains(@class,'bi-pencil')]]"));
        waitUtils.waitElementClick(driver, edit);
    }

    public static void evaluateButtonTable(WebDriver driver, String input) {
        Log.info("Chọn write: " + input);
        List<WebElement> rows = driver.findElements(By.cssSelector(".oxd-table-card"));

        WebElement evaluate = rows.stream().filter(e -> e.getText().contains(input)).findFirst()
                .orElseThrow(() -> new RuntimeException("Không tìm thấy " + input))
                .findElement(By.xpath(".//button[i[contains(@class,'bi-file-text-fill')]]"));
        waitUtils.waitElementClick(driver, evaluate);
    }

    public static void deleteButtonTable(WebDriver driver, String input) {
        Log.info("Chọn xóa: " + input);
        List<WebElement> rows = driver.findElements(By.cssSelector(".oxd-table-card"));
        WebElement delete = rows.stream().filter(e -> e.getText().contains(input)).findFirst()
                .orElseThrow(() -> new RuntimeException("Không tìm thấy " + input))
                .findElement(By.xpath(".//button[i[contains(@class,'bi-trash')]]"));
        waitUtils.waitElementClick(driver, delete);
        By deleteModal = By
                .cssSelector(".oxd-dialog-container-default .oxd-sheet");
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(deleteModal));

        Log.info("Xác nhận xóa");
        WebElement confirmDelete = driver.findElement(By.cssSelector(".orangehrm-modal-footer>button:nth-child(2)"));
        waitUtils.waitElementClick(driver, confirmDelete);
    }

    public static void chooseSelect(WebDriver driver, String label, String option) {
        Log.info("Chọn " + label + " = " + option);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        Actions actions = new Actions(driver);

        By selectInput = By.xpath("//label[text()='" + label + "']/following::div[contains(@class,'oxd-select-text')]");

        if (option != null && !option.trim().isEmpty()) {

            WebElement input = wait.until(ExpectedConditions.elementToBeClickable(selectInput));
            js.executeScript("arguments[0].click();", input);

            By listbox = By.xpath("//div[@role='listbox']");
            wait.until(ExpectedConditions.visibilityOfElementLocated(listbox));

            By optionLocator = By
                    .xpath("//div[@role='listbox' and contains(@class,'oxd-select-dropdown')]//span[normalize-space(.)='"
                            + option + "']");
            WebElement optionEl = wait.until(ExpectedConditions.presenceOfElementLocated(optionLocator));
            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", optionEl);

            wait.until(ExpectedConditions.elementToBeClickable(optionEl)).click();

        } else {
            actions.sendKeys(Keys.TAB).perform();
        }
    }

    public static void clickDropdownNavi(WebDriver driver, String nameNavi, String option) {
        Log.info("Click vào: " + nameNavi);
        By navi = By.xpath("//li[contains(@class, 'oxd-topbar-body-nav-tab') and contains(., '" + nameNavi + "')]");

        waitUtils.waitElementClick(driver, driver.findElement(navi));

        if (!option.isEmpty() && option != null) {
            By dropdown = By.cssSelector(".oxd-topbar-body-nav-tab .oxd-dropdown-menu");
            waitUtils.waitElementVisibility(driver, driver.findElement(dropdown));
            Log.info("Chọn: " + option);
            By optionChoose = By.xpath("//a[@class='oxd-topbar-body-nav-tab-link' and contains(.,'" + option + "')]");
            waitUtils.waitElementClick(driver, driver.findElement(optionChoose));
        }
    }

    public static void clickSideBarMyInfo(WebDriver driver, String tab) {
        Log.info("Click vào tab " + tab);
        By tabLink = By.xpath("//div[@class='orangehrm-tabs']//a[contains(normalize-space(),'" + tab + "')]");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        for (int attempt = 0; attempt < 2; attempt++) {
            WebElement link = wait.until(ExpectedConditions.elementToBeClickable(tabLink));
            waitUtils.waitElementClick(driver, link);
            try {
                new WebDriverWait(driver, Duration.ofSeconds(5)).until(d -> {
                    String cls = d.findElement(tabLink).getAttribute("class");
                    return cls != null && cls.contains("--active");
                });
                return;
            } catch (Exception ignored) {
                Log.info("Tab " + tab + " chưa active, thử click lại...");
            }
        }
    }

    public static void clickButtonAdd(WebDriver driver) {
        By button = By.cssSelector(".orangehrm-paper-container .orangehrm-header-container button");
        waitUtils.waitElementClick(driver, driver.findElement(button));
    }

    public static void clickSearch(WebDriver driver) {
        Log.info("Click Search");
        WebElement buttonSearch = driver
                .findElement(By.xpath("//div[@class='oxd-form-actions']/child::button[@type='submit']"));
        waitUtils.waitElementClick(driver, buttonSearch);
        Duration implicitWait = driver.manage().timeouts().getImplicitWaitTimeout();
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.invisibilityOfElementLocated(
                    By.cssSelector(".oxd-form-loader, .oxd-loading-spinner")));
        } finally {
            driver.manage().timeouts().implicitlyWait(implicitWait);
        }
    }

    public static boolean checkNoRecordFound(WebDriver driver) {
        return driver.findElement(By.xpath("//span[normalize-space()='No Records Found']")).isDisplayed();
    }

    public static boolean checkSearch(WebDriver driver, String nameSearch, String name, String city, String country) {
        Log.info(
                String.format("Kiểm tra [%s] với Name='%s', City='%s', Country='%s'", nameSearch, name, city, country));

        List<WebElement> rows = driver.findElements(By.cssSelector(".oxd-table-card"));

        if (rows.isEmpty()) {
            Log.warn("Bảng kết quả rỗng!");
            return false;
        }

        return rows.stream().anyMatch(row -> {

            String rowText = row.getText();

            boolean matchName = (name == null || name.trim().isEmpty()) || rowText.contains(name.trim());
            boolean matchCity = (city == null || city.trim().isEmpty()) || rowText.contains(city.trim());
            boolean matchCountry = (country == null || country.trim().isEmpty()) || rowText.contains(country.trim());

            return matchName && matchCity && matchCountry;
        });
    }

    public static boolean checkTable(WebDriver driver, String nameCheck, Map<String, String> criteria) {
        Log.info(String.format("Verify [%s] có chứa keyword: %s", nameCheck, criteria));

        List<WebElement> rows = driver.findElements(By.cssSelector(".oxd-table-card"));

        if (rows.isEmpty()) {
            Log.warn("Bảng kết quả rỗng!");
            return false;
        }

        // Lọc lấy danh sách các value không null/rỗng
        List<String> validValues = criteria.values().stream()
                .filter(val -> val != null && !val.trim().isEmpty())
                .map(String::trim)
                .collect(Collectors.toList());

        if (validValues.isEmpty())
            return true;

        return rows.stream().anyMatch(row -> {
            String rowText = row.getText().replaceAll("\\s+", " ");
            return validValues.stream().allMatch(rowText::contains);
        });
    }

    public static void chooseSelectAction(WebDriver driver, String label, String option) {
        if (option == null || option.trim().isEmpty()) {
            return;
        }
        Log.info("Chọn " + label + " = " + option);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By dropdownLocator = By.xpath("//label[normalize-space()='" + label
                + "']/ancestor::div[contains(@class,'oxd-input-group')]//div[contains(@class,'oxd-select-text')]");

        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(dropdownLocator));

        By optionLocator = By
                .xpath("//div[@role='listbox' and contains(@class,'oxd-select-dropdown')]//span[normalize-space(.)='"
                        + option + "']");

        long deadline = System.currentTimeMillis() + 10000;
        WebElement optionEl = null;
        while (System.currentTimeMillis() < deadline) {
            try {
                dropdown.click();
                optionEl = new WebDriverWait(driver, Duration.ofSeconds(2))
                        .until(ExpectedConditions.visibilityOfElementLocated(optionLocator));
                break;
            } catch (Exception e) {
                try { Thread.sleep(500); } catch (InterruptedException ignored) {}
            }
        }
        if (optionEl == null) {
            dropdown.click();
            optionEl = wait.until(ExpectedConditions.visibilityOfElementLocated(optionLocator));
        }
        waitUtils.waitElementClick(driver, optionEl);
    }

    public static void buttonAddMyInfo(WebDriver driver, String title) {
        By locator = By.xpath(
                "//h6[normalize-space()='" + title + "']/following-sibling::button | " +
                "//h6[normalize-space()='" + title + "']/following-sibling::div//button | " +
                "//h6[normalize-space()='" + title + "']/..//button");
        WebElement buttonAdd = new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.elementToBeClickable(locator));
        waitUtils.waitElementClick(driver, buttonAdd);
    }

    public static void inputDropdown(WebDriver driver, String label, String keyword, String option) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return;
        }
        Log.info("Chọn " + label + " = " + keyword + " và chọn " + option);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By dropdownInput = By.xpath("//label[normalize-space()='" + label
                + "']/ancestor::div[contains(@class,'oxd-input-group')]//input[1]");
        WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(dropdownInput));

        dropdown.sendKeys(Keys.CONTROL + "a");
        dropdown.sendKeys(Keys.BACK_SPACE);
        dropdown.sendKeys(keyword);

        By optionLocator = By
                .xpath("//div[@role='listbox' and contains(@class,'oxd-autocomplete-dropdown')]//span[normalize-space()='"
                        + option + "']");
        WebElement optionEl = wait.until(ExpectedConditions.visibilityOfElementLocated(optionLocator));
        optionEl.click();

        try {
            wait.until(ExpectedConditions.invisibilityOf(optionEl));
        } catch (Exception ignored) {
        }
        try {
            Thread.sleep(300);
        } catch (InterruptedException ignored) {
        }
    }

    public static void viewButtonTable(WebDriver driver, String input) {
        Log.info("Chọn xem: " + input);
        List<WebElement> rows = driver.findElements(By.cssSelector(".oxd-table-card"));
        WebElement view = rows.stream().filter(e -> e.getText().contains(input)).findFirst()
                .orElseThrow(() -> new RuntimeException("Không tìm thấy " + input))
                .findElement(By.xpath(".//button[i[contains(@class,'bi-eye-fill')]]"));
        waitUtils.waitElementClick(driver, view);
    }

    public static void takeScreenshotTable(WebDriver driver, String testName) {
        Log.info("Chụp ảnh kết quả");
        WebElement record = driver.findElement(
                By.xpath("//div[contains(@class,'orangehrm-horizontal-padding')]/child::span"));

        // Cuộn phần tử vào giữa màn hình
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
                "arguments[0].scrollIntoView({behavior: 'auto', block: 'center'});",
                record);

        byte[] screenshotBytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        Allure.addAttachment("Screenshot - " + testName, new ByteArrayInputStream(screenshotBytes));
    }

    public static void takeScreenshotResult(WebDriver driver, String testName) {
        Log.info("Chụp ảnh kết quả");
        // Spinner có thể đã biến mất trước khi chụp; không tìm bắt buộc một element không còn tồn tại.
        Duration original = driver.manage().timeouts().getImplicitWaitTimeout();
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.invisibilityOfElementLocated(
                    By.cssSelector(".oxd-loading-spinner, .oxd-form-loader")));
        } finally { driver.manage().timeouts().implicitlyWait(original); }

        byte[] screenshotBytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        Allure.addAttachment("Screenshot - " + testName, new ByteArrayInputStream(screenshotBytes));
    }
}
