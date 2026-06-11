package autotests.tests.duckActionControllerTests;

import autotests.clients.DuckClient;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

@Epic("Тесты на duck-action-controller")
@Feature("Эндпоинт /api/duck/action/properties")
public class PropertiesTest extends DuckClient {

    //    Баг: при запросе характеристик уточки высота уточки увеличивается в 100 раз
    //    В свагере в моделе предусмотрено, что в ответ на запрос должно приходить пустое тело (ошибка в свагере)
    @Test(description = "Проверка того, что в БД есть уточка с нечетным id и материалом material = rubber")
    @CitrusTest
    public void successfulPropertiesOddIdMaterialRubber(@Optional @CitrusResource TestCaseRunner runner) {
        duckProperties(runner, "1");
        validateResponsePropertiesResources(runner, "expectedPayload");
    }

    //    Баг: при запросе характеристик уточки с материалом, отличным от "rubber", характеристики уточки не выводятся
    @Test(description = "Проверка того, что в БД есть уточка с четным id и материалом material = wood")
    @CitrusTest
    public void successfulPropertiesEvenIdMaterialWood(@Optional @CitrusResource TestCaseRunner runner) {
        duckProperties(runner, "2");
        validateResponsePropertiesString(runner, "responseMessage");
    }
}
