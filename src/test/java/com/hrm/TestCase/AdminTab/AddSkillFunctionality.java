package com.hrm.TestCase.AdminTab;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.hrm.Base.TestBase;
import com.hrm.Base.TestUtil;
import com.hrm.Pages.AdminPage.AddSkillPage;
import com.hrm.Pages.AdminPage.SkillPage;
import com.hrm.Util.Log;
import com.hrm.Util.TestDataShare;
import com.hrm.Util.componentLocator;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;

public class AddSkillFunctionality extends TestBase {

    @Epic("Module AdminTab")
    @Feature("Quản lý qualification")
    @Test(description = "OHR16: Add Skill")
    public void addSkillSuccess() {
        TestUtil.qualificationUtil();
        SkillPage skillPage = new SkillPage(driver);
        Assert.assertTrue(skillPage.isSkillTitleVisible(), "Không vào được trang Skill");
        AddSkillPage addSkillPage = skillPage.goToAddSkillPage();
        Assert.assertTrue(addSkillPage.isAddSkillPageVisible(), "Không vào được trang Skill");
        addSkillPage.addSkillFunction(TestDataShare.SKILL, "JavaCore, OOP, Selenium, TestNg");
        Assert.assertTrue(addSkillPage.isAddSkillSuccess(), "Add skill không thành công");
        TestDataShare.markCreated("skill");
        Assert.assertEquals(skillPage.countSkills(TestDataShare.SKILL), 1, "Không thấy Skill vừa tạo");
        componentLocator.takeScreenshotTable(driver, "Add skill success");
        Log.info("Add skill thành công");
    }
}
