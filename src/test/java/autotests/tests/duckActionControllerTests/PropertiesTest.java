package autotests.tests.duckActionControllerTests;

import autotests.clients.PropertiesClient;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import org.springframework.http.HttpStatus;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

public class PropertiesTest extends PropertiesClient {

    //    Баг: при запросе характеристик уточки высота уточки увеличивается в 100 раз
    //    В свагере в моделе предусмотрено, что в ответ на запрос должно приходить пустое тело (ошибка в свагере)
    @Test(description = "Проверка того, что в БД есть уточка с нечетным id и материалом material = rubber")
    @CitrusTest
    public void successfulPropertiesOddIdMaterialRubber(@Optional @CitrusResource TestCaseRunner runner) {
//        DuckPropertiesResponse expectedResponse = new DuckPropertiesResponse()
//                .color("yellow")
//                .height(3.0)
//                .material("rubber")
//                .sound("quack")
//                .wingsState("ACTIVE");
        duckProperties(runner, "1");
//        validateResponseString(runner, HttpStatus.OK, "{\n" +
//                "\"color\": \"" + "yellow" + "\",\n" +
//                "\"height\": " + 3.0 + ",\n" + // должно быть: 0.03
//                "\"material\": \"" + "rubber" + "\",\n" +
//                "\"sound\": \"" + "quack" + "\",\n" +
//                "\"wingsState\": \"" + "ACTIVE" + "\"\n" + "}");
//        validateResponsePayload(runner, HttpStatus.OK, expectedResponse);
        validateResponseResources(runner, HttpStatus.OK, "propertiesTest/DuckPropertiesResponse.json");
    }

    //    Баг: при запросе характеристик уточки с четным id характеристики уточки не выводятся
    @Test(description = "Проверка того, что в БД есть уточка с четным id и material = wood")
    @CitrusTest
    public void successfulPropertiesEvenIdMaterialWood(@Optional @CitrusResource TestCaseRunner runner) {
        duckProperties(runner, "2");
        validateResponseString(runner, HttpStatus.OK, "{" + "}");
    }
}
