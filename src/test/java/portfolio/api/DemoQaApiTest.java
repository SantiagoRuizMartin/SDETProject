package portfolio.api;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.emptyOrNullString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.matchesPattern;
import static org.hamcrest.Matchers.not;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import java.util.Map;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DemoQaApiTest {
    private RequestSpecification api;

    @BeforeClass
    public void configureApi() {
        api = new RequestSpecBuilder()
                .setBaseUri(System.getProperty("api.baseUrl", "https://demoqa.com"))
                .setAccept(ContentType.JSON)
                .build();
    }

    @Test
    public void returnsBookCatalog() {
        given().spec(api)
                .when()
                .get("/BookStore/v1/Books")
                .then()
                .log()
                .ifValidationFails()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("books.size()", greaterThan(0))
                .body("books.isbn", everyItem(matchesPattern("[0-9]{13}")))
                .body("books.title", everyItem(not(emptyOrNullString())))
                .body("books.author", everyItem(not(emptyOrNullString())))
                .body("books.pages", everyItem(greaterThan(0)));
    }

    @Test
    public void returnsBookMatchingCatalogEntry() {
        Map<String, Object> book = given().spec(api)
                .when()
                .get("/BookStore/v1/Books")
                .then()
                .log()
                .ifValidationFails()
                .statusCode(200)
                .body("books.size()", greaterThan(0))
                .extract()
                .jsonPath()
                .getMap("books[0]");

        given().spec(api)
                .queryParam("ISBN", book.get("isbn"))
                .when()
                .get("/BookStore/v1/Book")
                .then()
                .log()
                .ifValidationFails()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("isbn", equalTo(book.get("isbn")))
                .body("title", equalTo(book.get("title")))
                .body("author", equalTo(book.get("author")))
                .body("pages", equalTo(book.get("pages")));
    }

    @DataProvider
    public Object[][] invalidIsbns() {
        return new Object[][] {{"0000000000000"}, {"not-an-isbn"}};
    }

    @Test(dataProvider = "invalidIsbns")
    public void rejectsUnknownIsbn(String isbn) {
        given().spec(api)
                .queryParam("ISBN", isbn)
                .when()
                .get("/BookStore/v1/Book")
                .then()
                .log()
                .ifValidationFails()
                .statusCode(400)
                .contentType(ContentType.JSON)
                .body("code", equalTo("1205"))
                .body("message", equalTo("ISBN supplied is not available in Books Collection!"));
    }

    @Test(groups = "known-defect")
    public void rejectsBookLookupWithoutIsbn() {
        given().spec(api)
                .when()
                .get("/BookStore/v1/Book")
                .then()
                .log()
                .ifValidationFails()
                .statusCode(400)
                .contentType(ContentType.JSON)
                .body("code", not(emptyOrNullString()))
                .body("message", not(emptyOrNullString()));
    }

    @Test
    public void rejectsAuthorizationWithoutCredentials() {
        given().spec(api)
                .contentType(ContentType.JSON)
                .body("{}")
                .when()
                .post("/Account/v1/Authorized")
                .then()
                .log()
                .ifValidationFails()
                .statusCode(400)
                .contentType(ContentType.JSON)
                .body("code", equalTo("1200"))
                .body("message", equalTo("UserName and Password required."));
    }
}
