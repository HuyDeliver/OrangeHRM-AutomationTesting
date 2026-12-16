package com.hrm.Base;

import org.testng.Assert;

import com.hrm.Pages.SideBar;
import com.hrm.Pages.AdminPage.AddJobTitlePage;
import com.hrm.Pages.AdminPage.AddLocationPage;
import com.hrm.Pages.AdminPage.AddSkillPage;
import com.hrm.Pages.AdminPage.AddUserPage;
import com.hrm.Pages.AdminPage.JobTitlePage;
import com.hrm.Pages.AdminPage.LocationPage;
import com.hrm.Pages.AdminPage.LoginPage;
import com.hrm.Pages.AdminPage.SkillPage;
import com.hrm.Pages.AdminPage.UserManagePage;
import com.hrm.Pages.MyInfoPage.DependentPage;
import com.hrm.Pages.MyInfoPage.EmergencyContactPage;
import com.hrm.Pages.MyInfoPage.PersonalDetailPage;
import com.hrm.Pages.PIMPage.AddEmployeePage;
import com.hrm.Pages.PIMPage.EditEmployeePage;
import com.hrm.Pages.PIMPage.EmployeeListPage;
import com.hrm.Pages.PerformancePage.AddReviewPage;
import com.hrm.Pages.PerformancePage.ManageReviewPage;
import com.hrm.Pages.RecruitmentPage.AddVancanciesPage;
import com.hrm.Pages.RecruitmentPage.CandidatesPage;
import com.hrm.Pages.RecruitmentPage.VacanciesPage;
import com.hrm.Util.Config;
import com.hrm.Util.Log;
import com.hrm.Util.TestConfig;
import com.hrm.Util.TestDataShare;

public class TestUtil extends TestBase {
    public static void userUtil() {
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isLoginTitleVisible(), "Không vào được trang Login");
        loginPage.loginToMainWeb(Config.get("username"), Config.get("password"));
        Log.info("Đăng nhập thành công");
        SideBar sideBar = new SideBar(driver);
        sideBar.clickAdminPage();
    }

    public static void jobUtil() {
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isLoginTitleVisible(), "Không vào được trang Login");
        loginPage.loginToMainWeb(Config.get("username"), Config.get("password"));
        Log.info("Đăng nhập thành công");
        SideBar sideBar = new SideBar(driver);
        UserManagePage userManagePage = sideBar.clickAdminPage();
        Assert.assertTrue(userManagePage.isUsserMangeTitleVisible(), "Không vào được trang Admin");
        userManagePage.clickJobNav();
        userManagePage.goToJobTitlePage();
    }

    public static void organizeUtil() {
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isLoginTitleVisible(), "Không vào được trang Login");
        loginPage.loginToMainWeb(Config.get("username"), Config.get("password"));
        Log.info("Đăng nhập thành công");
        SideBar sideBar = new SideBar(driver);
        UserManagePage userManagePage = sideBar.clickAdminPage();
        Assert.assertTrue(userManagePage.isUsserMangeTitleVisible(), "Không vào được trang Admin");
        userManagePage.goToLocationPage("Organization", "Locations");
    }

    public static void qualificationUtil() {
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isLoginTitleVisible(), "Không vào được trang Login");
        loginPage.loginToMainWeb(Config.get("username"), Config.get("password"));
        Log.info("Đăng nhập thành công");
        SideBar sideBar = new SideBar(driver);
        UserManagePage userManagePage = sideBar.clickAdminPage();
        Assert.assertTrue(userManagePage.isUsserMangeTitleVisible(), "Không vào được trang Admin");
        userManagePage.goToSkillPage();
    }

    public static void employeeUtil() {
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isLoginTitleVisible(), "Không vào được trang Login");
        loginPage.loginToMainWeb(Config.get("username"), Config.get("password"));
        Log.info("Đăng nhập thành công");
        SideBar sideBar = new SideBar(driver);
        sideBar.clickEmployeeListPage("PIM");

    }

    public static void recruitmentUtil() {
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isLoginTitleVisible(), "Không vào được trang Login");
        loginPage.loginToMainWeb(Config.get("username"), Config.get("password"));
        Log.info("Đăng nhập thành công");
        SideBar sideBar = new SideBar(driver);
        sideBar.clickRecruitmentPage("Recruitment");
    }

    public static void myInfoUtil() {
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isLoginTitleVisible(), "Không vào được trang Login");
        if (Boolean.getBoolean("cd.myinfo")) {
            loginPage.loginToMainWeb(TestDataShare.USERNAME, TestDataShare.USER_PASSWORD);
        } else {
            loginPage.loginToMainWeb(Config.get("username"), Config.get("password"));
        }
        Log.info("Đăng nhập thành công");
        SideBar sideBar = new SideBar(driver);
        sideBar.clickMyInfoPage("My Info");
    }

    public static void performanceUtil() {
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isLoginTitleVisible(), "Không vào được trang Login");
        loginPage.loginToMainWeb(Config.get("username"), Config.get("password"));
        Log.info("Đăng nhập thành công");
        SideBar sideBar = new SideBar(driver);
        sideBar.clickPerformancePage("Performance");
    }

    public static void timeUtil() {
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isLoginTitleVisible(), "Không vào được trang Login");
        loginPage.loginToMainWeb(Config.get("username"), Config.get("password"));
        Log.info("Đăng nhập thành công");
        SideBar sideBar = new SideBar(driver);
        sideBar.clickTimePage("Time");
    }

    public static void claimUtil() {
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isLoginTitleVisible(), "Không vào được trang Login");
        loginPage.loginToMainWeb(Config.get("username"), Config.get("password"));
        Log.info("Đăng nhập thành công");
        SideBar sideBar = new SideBar(driver);
        sideBar.clickClaimPage("Claim");
    }

    // --- Standalone fixture helpers (chỉ chạy khi Run lẻ 1 test ngoài suite) ---

    public static void ensureUser() {
        if (TestDataShare.isCreated("user")) {
            return;
        }
        Log.info("Standalone setup: tự động tạo User " + TestDataShare.USERNAME);
        UserManagePage userManagePage = new UserManagePage(driver);
        Assert.assertTrue(userManagePage.isUsserMangeTitleVisible(), "Không vào được trang Admin");
        AddUserPage addUserPage = userManagePage.addUserPage();
        addUserPage.addUserWithValidData(TestDataShare.USERNAME, TestConfig.userRole, TestConfig.employeeName,
                TestConfig.status, TestDataShare.USER_PASSWORD, TestDataShare.USER_PASSWORD);
        Assert.assertTrue(addUserPage.isAddUserSuccess(), "Standalone setup: tạo user không thành công");
        TestDataShare.markCreated("user");
    }

    public static void ensureJobTitle() {
        if (TestDataShare.isCreated("job")) {
            return;
        }
        Log.info("Standalone setup: tự động tạo Job Title " + TestDataShare.JOB_TITLE);
        JobTitlePage jobTitlePage = new JobTitlePage(driver);
        Assert.assertTrue(jobTitlePage.isJobtitleVisible(), "Không vào được job title");
        AddJobTitlePage addJobTitlePage = jobTitlePage.addUserPage();
        Assert.assertTrue(addJobTitlePage.isTitleAddJobTitleVisible(), "Không vào được add job");
        addJobTitlePage.addTitleJob(TestDataShare.JOB_TITLE, TestConfig.jobDescription, TestConfig.jobSpecification,
                TestConfig.jobNote);
        Assert.assertTrue(addJobTitlePage.isAddTitleJobSuccess(), "Standalone setup: tạo job title không thành công");
        TestDataShare.markCreated("job");
    }

    public static void ensureLocation() {
        if (TestDataShare.isCreated("location")) {
            return;
        }
        Log.info("Standalone setup: tự động tạo Location " + TestDataShare.LOCATION);
        LocationPage locationPage = new LocationPage(driver);
        Assert.assertTrue(locationPage.isTitleLocationVisible(), "Không vào được trang Location");
        AddLocationPage addLocationPage = locationPage.goToAddLocationPage();
        Assert.assertTrue(addLocationPage.isTitleAddLocationVisible(), "Không vào được trang Add Location");
        addLocationPage.fillLocatinSpecific(TestDataShare.LOCATION, TestConfig.cityName, TestConfig.provinceName,
                TestConfig.postalCode, TestConfig.countryName, TestConfig.phoneNumber, TestConfig.faxNumber,
                TestConfig.cityName, TestConfig.locationNote);
        addLocationPage.saveLocation();
        Assert.assertTrue(addLocationPage.isAddLocationSucess(), "Standalone setup: tạo location không thành công");
        TestDataShare.markCreated("location");
    }

    public static void ensureSkill() {
        if (TestDataShare.isCreated("skill")) {
            return;
        }
        Log.info("Standalone setup: tự động tạo Skill " + TestDataShare.SKILL);
        SkillPage skillPage = new SkillPage(driver);
        Assert.assertTrue(skillPage.isSkillTitleVisible(), "Không vào được trang Skill");
        AddSkillPage addSkillPage = skillPage.goToAddSkillPage();
        Assert.assertTrue(addSkillPage.isAddSkillPageVisible(), "Không vào được trang Add Skill");
        addSkillPage.addSkillFunction(TestDataShare.SKILL, "JavaCore, OOP, Selenium, TestNg");
        Assert.assertTrue(addSkillPage.isAddSkillSuccess(), "Standalone setup: tạo skill không thành công");
        TestDataShare.markCreated("skill");
    }

    public static void ensureEmployee() {
        if (TestDataShare.isCreated("employee")) {
            return;
        }
        Log.info("Standalone setup: tự động tạo Employee " + TestDataShare.IDEMPLOYEE);
        EmployeeListPage employeeListPage = new EmployeeListPage(driver);
        Assert.assertTrue(employeeListPage.isEmployeeListVisible(), "Không vào được employee list");
        AddEmployeePage addEmployeePage = employeeListPage.goToAddEmployee();
        Assert.assertTrue(addEmployeePage.isAddEmployeeVisible(), "Không vào được trang add employee");
        addEmployeePage.infoNewEmployee(TestConfig.image, TestConfig.firstName, TestDataShare.LASTNAME,
                TestConfig.middleName, TestDataShare.IDEMPLOYEE);
        addEmployeePage.createLoginDetail(TestDataShare.USERNAME, TestConfig.statusDisabled,
                TestDataShare.USER_PASSWORD, TestDataShare.USER_PASSWORD);
        Assert.assertTrue(addEmployeePage.isCreateNewEmployeeSuccess(), "Standalone setup: tạo employee không thành công");
        TestDataShare.markCreated("employee");
        new SideBar(driver).clickEmployeeListPage("PIM");
    }

    public static void ensureEmployeeJobAndSupervisor() {
        ensureEmployee();
        if (TestDataShare.isCreated("pim-job") && TestDataShare.isCreated("pim-supervisor")) {
            return;
        }
        Log.info("Standalone setup: cập nhật Job Detail & Supervisor cho " + TestDataShare.IDEMPLOYEE);
        EmployeeListPage employeeListPage = new EmployeeListPage(driver);
        Assert.assertEquals(employeeListPage.searchByEmployeeIdAndCount(TestDataShare.IDEMPLOYEE), 1,
                "Standalone setup: không tìm được employee");
        EditEmployeePage editEmployeePage = employeeListPage.goToeEditEmployeePage(TestDataShare.IDEMPLOYEE);
        Assert.assertTrue(editEmployeePage.isPersonalDetailVisible("Personal Details"),
                "Standalone setup: không vào được edit employee");
        if (!TestDataShare.isCreated("pim-job")) {
            editEmployeePage.goToJobDetail("Job");
            editEmployeePage.fillJobDetailInfo(TestConfig.joinedDate, TestConfig.jobTitleName,
                    TestConfig.jobCategorize, TestConfig.subUnit, TestConfig.locationName,
                    TestConfig.employmentStatus);
            editEmployeePage.saveInfo("Standalone setup job detail");
            Assert.assertTrue(editEmployeePage.isEditSuccess("Fill Job Detail"),
                    "Standalone setup: cập nhật job detail không thành công");
            TestDataShare.markCreated("pim-job");
        }
        if (!TestDataShare.isCreated("pim-supervisor")) {
            editEmployeePage.goToReportTo("Report-to");
            Assert.assertTrue(editEmployeePage.isReportToVisible("Report to"), "Không vào được trang report");
            editEmployeePage.addSupervisor("Assigned Supervisors");
            editEmployeePage.fillSupervisor(TestConfig.nameSupervisor.split("\\s+")[0],
                    TestConfig.nameSupervisor, TestConfig.reportMethod);
            editEmployeePage.saveInfo("Standalone setup supervisor");
            Assert.assertTrue(editEmployeePage.isEditSuccess("Fill Supervisor"),
                    "Standalone setup: cập nhật supervisor không thành công");
            TestDataShare.markCreated("pim-supervisor");
        }
        new SideBar(driver).clickEmployeeListPage("PIM");
    }

    public static void ensureEmergencyContact() {
        if (TestDataShare.isCreated("contact")) {
            return;
        }
        Log.info("Standalone setup: tự động tạo Emergency Contact " + TestDataShare.EMERGENCY_NAME);
        PersonalDetailPage personalDetailPage = new PersonalDetailPage(driver);
        Assert.assertTrue(personalDetailPage.isPersonalDetailVisible("Personal Details"), "Không vào đc trang");
        EmergencyContactPage emergencyContactPage = personalDetailPage.goToEmergencyContactPage("Emergency Contacts");
        Assert.assertTrue(emergencyContactPage.isEmergencyContactVisible("Assigned Emergency Contacts"),
                "Không vào được trang");
        if (emergencyContactPage.hasContact(TestDataShare.EMERGENCY_NAME)) {
            TestDataShare.markCreated("contact");
            new SideBar(driver).clickMyInfoPage("My Info");
            return;
        }
        emergencyContactPage.clickAdd("Assigned Emergency Contacts");
        emergencyContactPage.fillEmergencyContacts(TestDataShare.EMERGENCY_NAME, TestConfig.relationShip,
                TestConfig.homePhone, TestConfig.mobilePhone, TestConfig.workPhone);
        emergencyContactPage.clicksave();
        emergencyContactPage.isCallToActionSuccess("Add emergency contact");
        Assert.assertTrue(emergencyContactPage.hasContact(TestDataShare.EMERGENCY_NAME),
                "Standalone setup: tạo emergency contact không thành công");
        TestDataShare.markCreated("contact");
        new SideBar(driver).clickMyInfoPage("My Info");
    }

    public static void ensureDependent() {
        if (TestDataShare.isCreated("dependent")) {
            return;
        }
        Log.info("Standalone setup: tự động tạo Dependent " + TestDataShare.EMERGENCY_NAME);
        PersonalDetailPage personalDetailPage = new PersonalDetailPage(driver);
        Assert.assertTrue(personalDetailPage.isPersonalDetailVisible("Personal Details"), "Không vào đc trang");
        DependentPage dependentPage = personalDetailPage.goToDependentPage("Dependents");
        Assert.assertTrue(dependentPage.isDependentVisible("Assigned Dependents"), "Không vào được trang");
        dependentPage.clickAdd("Assigned Dependents");
        dependentPage.fillDependents(TestDataShare.EMERGENCY_NAME, "Child", TestConfig.dateOfBirth);
        dependentPage.clicksave();
        Assert.assertTrue(dependentPage.isCallToActionSuccess("Add Dependent"),
                "Standalone setup: tạo dependent không thành công");
        TestDataShare.markCreated("dependent");
        new SideBar(driver).clickMyInfoPage("My Info");
    }

    public static void ensureReview() {
        if (TestDataShare.isCreated("review")) {
            return;
        }
        Log.info("Standalone setup: tự động tạo Performance Review");
        ManageReviewPage manageReviewPage = new ManageReviewPage(driver);
        manageReviewPage.clickManageReview("Manage Reviews", "Manage Reviews");
        Assert.assertTrue(manageReviewPage.isEmployeeReviewsVisible("Employee review"), "Không vào được trang");
        String shortName = TestConfig.shortenName(TestConfig.surbordinate);
        while (manageReviewPage.countReviews(shortName) > 0) {
            manageReviewPage.deleteReview(shortName);
            manageReviewPage.isDeleteReviewSuccess();
        }
        AddReviewPage addReviewPage = manageReviewPage.clickButtonAdd();
        Assert.assertTrue(addReviewPage.isAddReviewsVisible("Add Review"), "Không vào được trang");
        addReviewPage.fillAddReview(TestConfig.surbordinate, TestConfig.performanceSupervisor, TestConfig.startDate,
                TestConfig.endDate, TestConfig.dueDate);
        addReviewPage.clickActivate();
        Assert.assertTrue(addReviewPage.isAddReviewSuccess("Activate"), "Standalone setup: tạo review không thành công");
        TestDataShare.markCreated("review");
        new SideBar(driver).clickPerformancePage("Performance");
    }

    public static void ensureVacancy() {
        if (TestDataShare.isCreated("vacancy")) {
            return;
        }
        Log.info("Standalone setup: tự động tạo Vacancy " + TestDataShare.VACANCY_NAME);
        CandidatesPage candidatesPage = new CandidatesPage(driver);
        Assert.assertTrue(candidatesPage.isCandidatePageVisisble("Candidates"), "Không vào được trang candidates");
        VacanciesPage vacanciesPage = candidatesPage.goToVacanciesPage("Vacancies", "");
        Assert.assertTrue(vacanciesPage.isVacanciesPageVisible("Vacancies"));
        AddVancanciesPage addVancanciesPage = vacanciesPage.openAddVancancies();
        Assert.assertTrue(addVancanciesPage.isAddVancanciesPageVisible("Add Vacancy"),
                "Không vào được trang add vacancies");
        addVancanciesPage.addVancanciesFunction(TestDataShare.VACANCY_NAME, TestConfig.jobTitleName,
                TestConfig.jobDescription, TestConfig.hiringManager, "2");
        addVancanciesPage.clickSave();
        addVancanciesPage.addAttachment(TestConfig.jobSpecification, "Nothing", "Attachments");
        Assert.assertTrue(addVancanciesPage.isAddvancanciesSuccess(), "Standalone setup: tạo vacancy không thành công");
        TestDataShare.markCreated("vacancy");
        new SideBar(driver).clickRecruitmentPage("Recruitment");
    }
}
