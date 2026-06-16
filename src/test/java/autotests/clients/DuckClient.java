package autotests.clients;

import autotests.BaseTest;
import autotests.payloads.response.DuckMessageResponse;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.http.client.HttpClient;
import com.consol.citrus.message.MessageType;
import com.consol.citrus.message.builder.ObjectMappingPayloadBuilder;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.qameta.allure.Step;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;

import static com.consol.citrus.actions.ExecuteSQLQueryAction.Builder.query;
import static com.consol.citrus.http.actions.HttpActionBuilder.http;
import static com.consol.citrus.validation.DelegatingPayloadVariableExtractor.Builder.fromBody;

public class DuckClient extends BaseTest {

    // Действия
    // Fly
    @Step("Даем команду лететь уточке через сервис")
    public void duckFly(TestCaseRunner runner, String duckId) {
        String path = "/api/duck/action/fly?id=" + duckId;
        sendGetMethod(runner, path, duckService);
    }

    // Swim
    @Step("Даем команду плыть уточке через сервис")
    public void duckSwim(TestCaseRunner runner, String duckId) {
        String path = "/api/duck/action/swim?id=" + duckId;
        sendGetMethod(runner, path, duckService);
    }

    // Properties
    @Step("Получаем характеристики уточки через сервис")
    public void duckProperties(TestCaseRunner runner, String duckId) {
        String path = "/api/duck/action/properties?id=" + duckId;
        sendGetMethod(runner, path, duckService);
    }

    // Quack
    @Step("Даем команду крякать уточке через сервис")
    public void duckQuack(TestCaseRunner runner, String duckId, String repetitionCount, String soundCount) {
        String path = "/api/duck/action/quack?id=" + duckId + "&repetitionCount=" + repetitionCount + "&soundCount=" + soundCount;
        sendGetMethod(runner, path, duckService);
    }

    // Сreate
    @Step("Создаём уточку через сервис")
    public void createDuck(TestCaseRunner runner, Object userData) {
        String path = "/api/duck/create";
        sendCreateMethod(runner, userData, path, duckService);
    }

    // getDuckId
    @Step("Метод getDuckId")
    public String getDuckId(TestCaseRunner runner) {
        runner.$(http()
                .client(duckService)
                .receive()
                .response()
                .message()
                .extract(fromBody().expression("$.id", "duckId")));
        return "${duckId}";
    }

    // Delete
    @Step("Удаляем уточку через сервис")
    public void duckDelete(TestCaseRunner runner, String duckId) {
        String path = "/api/duck/delete?id=" + duckId;
        sendDeleteMethod(runner, path, duckService);
    }

    // Update
    @Step("Меняем характеристики уточки через сервис")
    public void duckUpdate(TestCaseRunner runner, String duckId, String color, String height, String material, String sound, String wingsState) {
        String path = "/api/duck/update?id=" + duckId + "&color=" + color + "&height=" + height + "&material=" + material + "&sound=" + sound + "&wingsState=" + wingsState;
        sendPutMethod(runner, path, duckService);
    }

    // Валидация
    // Fly - уточка полетела
    @Step("Валидируем, что уточка полетела через сервис методом Payload")
    public void validateResponseWingsStateActivePayload(TestCaseRunner runner, String textReceive) {
        DuckMessageResponse expectedResponse = new DuckMessageResponse()
                .message("I am flying :)");
        validateResponsePayloadGeneralMethod(runner, HttpStatus.OK, duckService, expectedResponse);
    }

    // Fly - уточка не полетела
    @Step("Валидируем, что уточка не полетела через сервис методом Payload")
    public void validateResponseWingsStateFixedPayload(TestCaseRunner runner, String textReceive) {
        DuckMessageResponse expectedResponse = new DuckMessageResponse()
                .message("I can not fly :C");
        validateResponsePayloadGeneralMethod(runner, HttpStatus.OK, duckService, expectedResponse);
    }

    // Fly - у уточки не обнаружены крылья
    @Step("Валидируем, что у уточки с крыльями в неопределенном состоянии крылья не будут обнаружены через сервис методом Payload")
    public void validateResponseWingsStateUndefinedPayload(TestCaseRunner runner, String textReceive) {
        DuckMessageResponse expectedResponse = new DuckMessageResponse()
                .message("Wings are not detected :(");
        validateResponsePayloadGeneralMethod(runner, HttpStatus.OK, duckService, expectedResponse);
    }

    // PropertiesParameter - параметризованный тест
    @Step("Валидируем параметризованный тест")
    public void validateResponsePropertiesParameterPayload(TestCaseRunner runner, HttpStatus status, HttpClient httpClient, Object expectedPayload) {
        runner.$(http()
                .client(httpClient)
                .receive()
                .response(status)
                .message()
                .type(MessageType.JSON)
                .body(new ObjectMappingPayloadBuilder(expectedPayload, new ObjectMapper())));
    }

    // Properties - уточка с нечетным id
    @Step("Валидируем, что в БД есть уточка с нечетным id и материалом material = rubber через сервис методом Resources")
    public void validateResponsePropertiesResources(TestCaseRunner runner, String expectedPayload) {
        validateResponseResourcesGeneralMethod(runner, HttpStatus.OK, duckService, "propertiesTest/DuckPropertiesResponse.json");
    }

    // Properties - уточка с четным id
    @Step("Валидируем, что в БД есть уточка с четным id и материалом material = wood через сервис методом String")
    public void validateResponsePropertiesString(TestCaseRunner runner, String textReceive) {
        String responseMessage = "{" + "}";
        validateResponseStringGeneralMethod(runner, HttpStatus.OK, duckService, responseMessage);
    }

    // Quack - уточка c нечётным id
    @Step("Валидируем, что уточка c нечётным id произносит корректный звук через сервис методом String")
    public void validateResponseQuackOddIdString(TestCaseRunner runner, String textReceive) {
        String responseMessage = "{\n" + " \"sound\": \"quack-quack, quack-quack, quack-quack\"\n" + "}";
        validateResponseStringGeneralMethod(runner, HttpStatus.OK, duckService, responseMessage);
    }

    // Quack - уточка c чётным id
    @Step("Валидируем, что уточка c чётным id произносит корректный звук через сервис методом String")
    public void validateResponseQuackEvenIdString(TestCaseRunner runner, String textReceive) {
        String responseMessage = "{\n" + " \"sound\": \"moo-moo-moo, moo-moo-moo\"\n" + "}";
        validateResponseStringGeneralMethod(runner, HttpStatus.OK, duckService, responseMessage);
    }

    // Swim
    @Step("Валидируем, что уточка поплыла через сервис методом String")
    public void validateResponseSwimString(TestCaseRunner runner, String textReceive) {
        String responseMessage = "{\n" + " \"message\": \"Paws are not found ((((\"\n" + "}";
        validateResponseStringGeneralMethod(runner, HttpStatus.NOT_FOUND, duckService, responseMessage);
    }

    // Create
    @Step("Валидируем, что уточка создана через сервис методом String")
    public void validateResponseCreateString(TestCaseRunner runner, String duckId, String color, double height, String material, String sound, String wingsState) {
        String body = "{\n" +
                "\"id\": \"" + duckId + "\",\n" +
                "\"color\": \"" + color + "\",\n" +
                "\"height\": " + height + ",\n" +
                "\"material\": \"" + material + "\",\n" +
                "\"sound\": \"" + sound + "\",\n" +
                "\"wingsState\": \"" + wingsState + "\"\n" + "}";
        runner.$(http()
                .client(duckService)
                .receive()
                .response(HttpStatus.OK)
                .message()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .type(MessageType.JSON)
                .extract(fromBody().expression("$.id", "duckId"))
                .body(body));
    }

    // Delete
    @Step("Валидируем, что уточка удалена через сервис методом String")
    public void validateResponseDeleteString(TestCaseRunner runner, String textReceive) {
        String responseMessage = "{\n" + " \"message\": \"Duck is deleted\"\n" + "}";
        validateResponseStringGeneralMethod(runner, HttpStatus.OK, duckService, responseMessage);
    }

    // Delete
    @Step("Валидируем, что уточка удалена из БД через БД")
    public void validateResponseDeleteInDataBase(TestCaseRunner runner, String id) {
        String sqlQuery = "select count(*) as quantity from duck where id = " + id;
        runner.$(query(testDb)
                .statement(sqlQuery)
                .validate("quantity", "0"));
    }

    // Update
    @Step("Валидируем изменение характеристик уточки через сервис методом String")
    public void validateResponseUpdateString(TestCaseRunner runner, String textReceive) {
        String responseMessage = "{\n" + " \"message\": \"Duck with id = ${duckId} is updated\"\n" + "}";
        validateResponseStringGeneralMethod(runner, HttpStatus.OK, duckService, responseMessage);
    }

    // Create, Update
    @Step("Валидируем, что внесены изменния об уточке через БД")
    public void validateDataInDataBase(TestCaseRunner runner,
                                       String id,
                                       String color,
                                       String height,
                                       String material,
                                       String sound,
                                       String wingsState) {
        String sqlQuery = "select color, height, material, sound, wings_state from duck where id = " + id;
        runner.$(query(testDb)
                .statement(sqlQuery)
                .validate("color", color)
                .validate("height", height)
                .validate("material", material)
                .validate("sound", sound)
                .validate("wings_state", wingsState));
    }
}

