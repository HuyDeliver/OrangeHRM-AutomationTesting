package com.hrm.TestCase.TestAPI.PIMAPI;

import static io.restassured.RestAssured.given;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.hrm.Base.TestBaseAPI;
import com.hrm.Util.Log;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.restassured.response.Response;

@Epic("API Testing")
@Feature("PIM API")
public class APIGetEmployeeListTest extends TestBaseAPI {
    @Test(description = "OHR75: PIM API - Phân trang danh sách employee với limit và offset")
    public void getPaginatedEmployeeListAPI() {
        Response response = given()
                .auth().oauth2(token)
                .queryParam("limit", 5)
                .queryParam("offset", 0)
                .when()
                .get("/api/v2/pim/employees");

        Log.info("OHR75 Status: " + response.statusCode());
        Log.info(response.asPrettyString());
        Assert.assertEquals(response.statusCode(), 200, "Không lấy được danh sách employee phân trang");
        List<?> data = response.jsonPath().getList("data");
        Assert.assertNotNull(data, "Response thiếu danh sách data");
        Assert.assertTrue(data.size() <= 5, "Số lượng bản ghi trả về vượt quá limit=5");
    }

    @Test(description = "OHR108: PIM API - Kiểm tra meta.total trong danh sách employee")
    public void getEmployeeListMetaTotalAPI() {
        Response response = given()
                .auth().oauth2(token)
                .queryParam("limit", 5)
                .queryParam("offset", 0)
                .when()
                .get("/api/v2/pim/employees");

        Log.info("OHR108 Status: " + response.statusCode());
        Assert.assertEquals(response.statusCode(), 200, "Không lấy được danh sách employee");
        List<?> data = response.jsonPath().getList("data");
        Integer total = response.jsonPath().getInt("meta.total");
        Assert.assertNotNull(data, "Response thiếu danh sách data");
        Assert.assertNotNull(total, "Response thiếu meta.total");
        Assert.assertTrue(total >= data.size(), "meta.total nhỏ hơn số phần tử trả về");
    }

    @Test(description = "OHR109: PIM API - Phân trang danh sách employee với limit=1")
    public void getEmployeeListSingleLimitAPI() {
        Response response = given()
                .auth().oauth2(token)
                .queryParam("limit", 1)
                .queryParam("offset", 0)
                .when()
                .get("/api/v2/pim/employees");

        Log.info("OHR109 Status: " + response.statusCode());
        Assert.assertEquals(response.statusCode(), 200, "Không lấy được danh sách employee với limit=1");
        List<?> data = response.jsonPath().getList("data");
        Assert.assertNotNull(data, "Response thiếu danh sách data");
        Assert.assertTrue(data.size() <= 1, "Số lượng bản ghi trả về vượt quá limit=1");
    }

    @Test(description = "OHR110: PIM API - Tìm kiếm employee không tồn tại trả về mảng rỗng")
    public void searchNonExistentEmployeeAPI() {
        Response response = given()
                .auth().oauth2(token)
                .queryParam("nameOrId", "NON_EXISTENT_EMP_999999")
                .when()
                .get("/api/v2/pim/employees");

        Log.info("OHR110 Status: " + response.statusCode());
        Assert.assertEquals(response.statusCode(), 200, "API tìm kiếm employee không trả về 200");
        List<?> data = response.jsonPath().getList("data");
        Assert.assertNotNull(data, "Response thiếu danh sách data");
        Assert.assertEquals(data.size(), 0, "Tìm kiếm tên không tồn tại nhưng vẫn trả về bản ghi");
    }

    @Test(description = "OHR111: PIM API - Truyền limit âm (-1) bị từ chối với HTTP 422")
    public void getEmployeeListNegativeLimitAPI() {
        Response response = given()
                .auth().oauth2(token)
                .queryParam("limit", -1)
                .queryParam("offset", 0)
                .when()
                .get("/api/v2/pim/employees");

        Log.info("OHR111 Status: " + response.statusCode());
        Assert.assertEquals(response.statusCode(), 422, "limit=-1 phải bị từ chối với HTTP 422");
    }
}
