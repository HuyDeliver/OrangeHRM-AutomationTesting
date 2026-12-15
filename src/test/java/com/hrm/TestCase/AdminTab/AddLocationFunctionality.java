package com.hrm.TestCase.AdminTab;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.hrm.Base.TestBase;
import com.hrm.Base.TestUtil;
import com.hrm.Pages.AdminPage.AddLocationPage;
import com.hrm.Pages.AdminPage.LocationPage;
import com.hrm.Util.Log;
import com.hrm.Util.TestConfig;
import com.hrm.Util.TestDataShare;
import com.hrm.Util.componentLocator;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;

public class AddLocationFunctionality extends TestBase {

    @Epic("Module AdminTab")
    @Feature("Quản lý location")
    @Test(description = "OHR12: Add Location with valid data")
    public void addLocationSuccess() {
        TestUtil.organizeUtil();
        LocationPage locationPage = new LocationPage(driver);
        Assert.assertTrue(locationPage.isTitleLocationVisible(), "Không vào được trang Location");
        AddLocationPage addLocationPage = locationPage.goToAddLocationPage();
        Assert.assertTrue(addLocationPage.isTitleAddLocationVisible(), "Không vào được trang Add Location");
        addLocationPage.fillLocatinSpecific(TestDataShare.LOCATION, TestConfig.cityName, TestConfig.provinceName,
                TestConfig.postalCode, TestConfig.countryName, TestConfig.phoneNumber, TestConfig.faxNumber,
                TestConfig.cityName, TestConfig.locationNote);
        addLocationPage.saveLocation();
        Assert.assertTrue(addLocationPage.isAddLocationSucess(), "Add Location không thành công");
        TestDataShare.markCreated("location");
        Assert.assertEquals(locationPage.countLocations(TestDataShare.LOCATION), 1, "Không thấy Location vừa tạo");
        componentLocator.takeScreenshotTable(driver, "Add location success");
        Log.info("Add location thành công");
    }
}
