package com.hrm.TestCase.AdminTab;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.hrm.Base.TestBase;
import com.hrm.Base.TestUtil;
import com.hrm.Pages.AdminPage.AddJobTitlePage;
import com.hrm.Pages.AdminPage.JobTitlePage;
import com.hrm.Util.Log;
import com.hrm.Util.TestConfig;
import com.hrm.Util.TestDataShare;
import com.hrm.Util.componentLocator;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;

@Epic("Module AdminTab")
@Feature("Quản lý Job")
public class AddJobTitlesFunctionality extends TestBase {

    @Test(description = "OHR9: Add new job title")
    public void addJobTitleSuccess() {
        TestUtil.jobUtil();

        JobTitlePage jobTitlePage = new JobTitlePage(driver);
        Assert.assertTrue(jobTitlePage.isJobtitleVisible(), "Không vào được job title");

        AddJobTitlePage addJobTitlePage = jobTitlePage.addUserPage();
        Assert.assertTrue(addJobTitlePage.isTitleAddJobTitleVisible(), "Không vào được add job");
        addJobTitlePage.addTitleJob(TestDataShare.JOB_TITLE, TestConfig.jobDescription, TestConfig.jobSpecification,
                TestConfig.jobNote);

        Assert.assertTrue(addJobTitlePage.isAddTitleJobSuccess(), "Add không thành công");
        TestDataShare.markCreated("job");
        Assert.assertEquals(jobTitlePage.countJobTitles(TestDataShare.JOB_TITLE), 1, "Không thấy Job Title vừa tạo");
        componentLocator.takeScreenshotTable(driver, "Add job title success");
        Log.info("Add job title thành công");
    }
}
