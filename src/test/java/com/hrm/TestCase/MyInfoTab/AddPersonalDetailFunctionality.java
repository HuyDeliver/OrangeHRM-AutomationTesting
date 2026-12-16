package com.hrm.TestCase.MyInfoTab;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.hrm.Base.TestBase;
import com.hrm.Base.TestUtil;
import com.hrm.Pages.MyInfoPage.PersonalDetailPage;
import com.hrm.Util.Log;
import com.hrm.Util.TestConfig;
import com.hrm.Util.TestDataShare;
import com.hrm.Util.componentLocator;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;

public class AddPersonalDetailFunctionality extends TestBase {

    @Epic("MyInfo")
    @Feature("Personal Details")
    @Test(description = "OHR32: Add Personal Details")
    public void addPersonalDetails() {
        TestUtil.myInfoUtil();
        PersonalDetailPage personalDetailPage = new PersonalDetailPage(driver);
        Assert.assertTrue(personalDetailPage.isPersonalDetailVisible("Personal Details"),
                "KHông vào được personal detail");
        personalDetailPage.fillNewInfo(TestDataShare.MYINFO_OTHER_ID, TestConfig.license, TestConfig.licenseExpired,
                "Afghan", TestConfig.maritualStatus, TestConfig.dateOfBirth, TestConfig.gender);
        personalDetailPage.clicksave();
        boolean toastOk = personalDetailPage.isAddPersonalDetailSuccess("Add personal detail");
        if (!toastOk) {
            Log.warn("Không bắt kịp toast Add personal detail, tiếp tục xác minh dữ liệu sau refresh");
        }
        Assert.assertTrue(personalDetailPage.hasSavedIdentity(TestDataShare.MYINFO_OTHER_ID, TestConfig.dateOfBirth), "Dữ liệu personal detail không giữ sau refresh");
        componentLocator.takeScreenshotResult(driver, "Add personal details");
        Log.info("Add personal detail success");
    }
}
