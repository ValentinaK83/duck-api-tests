package autotests.tests.duckActionController;

import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import com.consol.citrus.testng.spring.TestNGCitrusSpringSupport;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

import static com.consol.citrus.http.actions.HttpActionBuilder.http;

public class PropertiesTest extends TestNGCitrusSpringSupport {

//    Баг: при запросе характеристик уточки высота уточки увеличивается в 100 раз
    @Test(description = "Проверка того, что в БД есть уточка с нечетным id и материалом material = rubber")
    @CitrusTest
    public void successfulPropertiesOddIdMaterialRubber(@Optional @CitrusResource TestCaseRunner runner) {
        duckProperties(runner, "1");
        validateResponse(runner, "{\n" +
                "\"color\": \"" + "yellow" + "\",\n" +
                "\"height\": " + 0.03 + ",\n" +
                "\"material\": \"" + "rubber" + "\",\n" +
                "\"sound\": \"" + "quack" + "\",\n" +
                "\"wingsState\": \"" + "ACTIVE" + "\"\n" + "}");
    }

    //    Баг: при запросе характеристик уточки с четным id характеристики уточки не выводятся
    @Test(description = "Проверка того, что в БД есть уточка с четным id и материалом material = wood")
    @CitrusTest
    public void successfulPropertiesEvenIdMaterialWood(@Optional @CitrusResource TestCaseRunner runner) {
        duckProperties(runner, "2");
        validateResponse(runner, "{\n" +
                "\"color\": \"" + "yellow" + "\",\n" +
                "\"height\": " + 0.03 + ",\n" +
                "\"material\": \"" + "wood" + "\",\n" +
                "\"sound\": \"" + "quack" + "\",\n" +
                "\"wingsState\": \"" + "ACTIVE" + "\"\n" + "}");
    }

    public void duckProperties(TestCaseRunner runner, String id) {
        runner.$(
                http()
                        .client("http://localhost:2222")
                        .send()
                        .get("/api/duck/action/properties")
                        .queryParam("id", id));
    }

    public void validateResponse(TestCaseRunner runner, String responseMessage) {
        runner.$(
                http()
                        .client("http://localhost:2222")
                        .receive()
                        .response(HttpStatus.OK)
                        .message()
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .body(responseMessage));
    }
}
