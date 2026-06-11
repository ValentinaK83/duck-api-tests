package autotests.tests.duckActionControllerTests;

import autotests.clients.DuckClient;
import autotests.payloads.request.DuckProperties;
import autotests.payloads.response.DuckPropertiesResponse;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import com.consol.citrus.http.client.HttpClient;
import com.consol.citrus.message.MessageType;
import com.consol.citrus.message.builder.ObjectMappingPayloadBuilder;
import com.consol.citrus.testng.CitrusParameters;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

import static com.consol.citrus.container.FinallySequence.Builder.doFinally;
import static com.consol.citrus.http.actions.HttpActionBuilder.http;
import static com.consol.citrus.validation.DelegatingPayloadVariableExtractor.Builder.fromBody;

@Epic("Тесты на duck-action-controller")
@Feature("Эндпоинт /api/duck/action/properties")
public class PropertiesParameterTest extends DuckClient {

    DuckProperties properties1 = new DuckProperties()
            .color("yellow")
            .height(0.03)
            .material("rubber")
            .sound("quack")
            .wingsState("ACTIVE");

    DuckProperties properties2 = new DuckProperties()
            .color("yellow")
            .height(0.5)
            .material("rubber")
            .sound("quack")
            .wingsState("ACTIVE");

    DuckProperties properties3 = new DuckProperties()
            .color("yellow")
            .height(0.03)
            .material("wood")
            .sound("quack")
            .wingsState("ACTIVE");

    DuckProperties properties4 = new DuckProperties()
            .color("yellow")
            .height(0.03)
            .material("rubber")
            .sound("moo")
            .wingsState("ACTIVE");

    DuckProperties properties5 = new DuckProperties()
            .color("yellow")
            .height(0.03)
            .material("rubber")
            .sound("quack")
            .wingsState("FIXED");

    DuckPropertiesResponse expectedResponse1 = new DuckPropertiesResponse()
            .color("yellow")
            .height(3.0)
            .material("rubber")
            .sound("quack")
            .wingsState("ACTIVE");

    DuckPropertiesResponse expectedResponse2 = new DuckPropertiesResponse()
            .color("yellow")
            .height(50.0)
            .material("rubber")
            .sound("quack")
            .wingsState("ACTIVE");

    DuckPropertiesResponse expectedResponse3 = new DuckPropertiesResponse()
            .color("yellow")
            .height(3.0)
            .material("wood")
            .sound("quack")
            .wingsState("ACTIVE");

    DuckPropertiesResponse expectedResponse4 = new DuckPropertiesResponse()
            .color("yellow")
            .height(3.0)
            .material("rubber")
            .sound("moo")
            .wingsState("ACTIVE");

    DuckPropertiesResponse expectedResponse5 = new DuckPropertiesResponse()
            .color("yellow")
            .height(3.0)
            .material("rubber")
            .sound("quack")
            .wingsState("FIXED");


    //    Баг: при запросе характеристик уточки высота уточки увеличивается в 100 раз
    //    Баг: при запросе характеристик уточки с материалом, отличным от "rubber", характеристики уточки не выводятся
    @Test(description = "Проверка ...", dataProvider = "ducks")
    @CitrusTest
    @CitrusParameters({"properties", "expectedResponse", "runner"})
    public void successfulPropertiesParameter(DuckProperties properties, DuckPropertiesResponse expectedResponse, @Optional @CitrusResource TestCaseRunner runner) {
        runner.$(doFinally().actions(context ->
                updateDatabase(runner, "delete from duck where id = ${duckId}")));
        createDuck(runner, properties);
        String id = getDuckId(runner);
        duckProperties(runner, id);
        validateResponsePayload(runner, HttpStatus.OK, duckService, expectedResponse);
    }

    @DataProvider(name = "ducks")
    public Object[][] duckProvider() {
        return new Object[][]{
                {properties1, expectedResponse1, null},
                {properties2, expectedResponse2, null},
                {properties3, expectedResponse3, null},
                {properties4, expectedResponse4, null},
                {properties5, expectedResponse5, null}};
    }

    public void createDuck(TestCaseRunner runner, Object userData) {
        String path = "/api/duck/create";
        runner.$(http()
                .client(duckService)
                .send()
                .post(path)
                .message()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .type(MessageType.JSON)
                .body(new ObjectMappingPayloadBuilder(userData, new ObjectMapper())));
    }

    public String getDuckId(TestCaseRunner runner) {
        runner.$(http()
                .client(duckService)
                .receive()
                .response()
                .message()
                .extract(fromBody().expression("$.id", "duckId")));
        return "${duckId}";
    }

    public void validateResponsePayload(TestCaseRunner runner, HttpStatus status, HttpClient httpClient, Object expectedPayload) {
        runner.$(http()
                .client(httpClient)
                .receive()
                .response(status)
                .message()
                .type(MessageType.JSON)
                .body(new ObjectMappingPayloadBuilder(expectedPayload, new ObjectMapper())));
    }
}
