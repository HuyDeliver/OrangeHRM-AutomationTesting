package com.hrm.TestCase.PIMTab;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.hrm.Base.TestBase;
import com.hrm.Base.TestUtil;
import com.hrm.Pages.PIMPage.EditEmployeePage;
import com.hrm.Pages.PIMPage.EmployeeListPage;
import com.hrm.Util.Log;
import com.hrm.Util.TestConfig;
import com.hrm.Util.TestDataShare;
import com.hrm.Util.componentLocator;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;

public class EditSupervisorFunctionality extends TestBase {
        @Epic("PIM tab")
        @Feature("Quản lý employee")
        @Test(priority = 1, description = "OHR22: Assign supervisor to employee")
        public void editEmployeeSupervisor() {
                TestUtil.employeeUtil();
                TestUtil.ensureEmployee();
                EmployeeListPage employeeListPage = new EmployeeListPage(driver);
                Assert.assertTrue(employeeListPage.isEmployeeListVisible(), "Không vào được trang employeeList");
                Assert.assertEquals(employeeListPage.searchByEmployeeIdAndCount(TestDataShare.IDEMPLOYEE), 1, "Không tìm được employee của lượt chạy");
                EditEmployeePage editEmployeePage = employeeListPage.goToeEditEmployeePage(TestDataShare.IDEMPLOYEE);
                Assert.assertTrue(editEmployeePage.isPersonalDetailVisible("Personal Details"),
                                "Không vào được trang edit employee");
                editEmployeePage.goToReportTo("Report-to");
                Assert.assertTrue(editEmployeePage.isReportToVisible("Report to"),
                                "không vào được trang report");
                if (!editEmployeePage.hasSupervisor(TestConfig.nameSupervisor, TestConfig.reportMethod)) {
                        editEmployeePage.addSupervisor("Assigned Supervisors");
                        editEmployeePage.fillSupervisor(TestConfig.nameSupervisor, TestConfig.nameSupervisor, TestConfig.reportMethod);
                        editEmployeePage.saveInfo("Edit supervisor");

                        Assert.assertTrue(editEmployeePage.isEditSuccess("Fill Supervisor"),
                                        "Nhập Supervisor không thành công");
                }
                TestDataShare.markCreated("pim-supervisor");
                driver.navigate().refresh();
                Assert.assertTrue(editEmployeePage.hasSupervisor(TestConfig.nameSupervisor, TestConfig.reportMethod),
                                "Supervisor hoặc Reporting Method chưa được lưu đúng");
                componentLocator.takeScreenshotTable(driver, "Edit employee supervisor");
                Log.info("Edit supervisor thành công");
        }
}
