package autotests;

import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.http.client.HttpClient;
import com.consol.citrus.message.MessageType;
import com.consol.citrus.message.builder.ObjectMappingPayloadBuilder;
import com.consol.citrus.testng.spring.TestNGCitrusSpringSupport;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.qameta.allure.Step;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.jdbc.datasource.SingleConnectionDataSource;
import org.springframework.test.context.ContextConfiguration;

import static com.consol.citrus.actions.ExecuteSQLAction.Builder.sql;
import static com.consol.citrus.http.actions.HttpActionBuilder.http;

@ContextConfiguration(classes = {EndpointConfig.class})
public class BaseTest extends TestNGCitrusSpringSupport {

    @Autowired
    protected HttpClient duckService;
    @Autowired
    protected SingleConnectionDataSource testDb;

    @Step("Создание или обновление, или удаление уточки через БД")
    public void updateDatabase(TestCaseRunner runner, String query) {
        runner.$(sql(testDb).statement(query));
    }

    @Step("Метод Get")
    public void sendGetMethod(TestCaseRunner runner, String path, HttpClient httpClient) {
        runner.$(http()
                .client(httpClient)
                .send()
                .get(path)
                .message()
                .contentType(MediaType.APPLICATION_JSON_VALUE));
    }

    @Step("Метод Create")
    public void sendCreateMethod(TestCaseRunner runner, Object userData, String path, HttpClient httpClient) {
        runner.$(http()
                .client(httpClient)
                .send()
                .post(path)
                .message()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .body(new ObjectMappingPayloadBuilder(userData, new ObjectMapper())));
    }

    @Step("Метод Delete")
    public void sendDeleteMethod(TestCaseRunner runner, String path, HttpClient httpClient) {
        runner.$(http()
                .client(httpClient)
                .send()
                .delete(path)
                .message()
                .contentType(MediaType.APPLICATION_JSON_VALUE));
    }

    @Step("Метод Put")
    public void sendPutMethod(TestCaseRunner runner, String path, HttpClient httpClient) {
        runner.$(http()
                .client(httpClient)
                .send()
                .put(path)
                .message()
                .contentType(MediaType.APPLICATION_JSON_VALUE));
    }

    @Step("Валидация методом String")
    public void validateResponseStringGeneralMethod(TestCaseRunner runner, HttpStatus status, HttpClient httpClient, String responseMessage) {
        runner.$(http()
                .client(httpClient)
                .receive()
                .response(status)
                .message()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .body(responseMessage));
    }

    @Step("Валидация методом Payload")
    public void validateResponsePayloadGeneralMethod(TestCaseRunner runner, HttpStatus status, HttpClient httpClient, Object expectedPayload) {
        runner.$(http()
                .client(httpClient)
                .receive()
                .response(status)
                .message()
                .type(MessageType.JSON)
                .body(new ObjectMappingPayloadBuilder(expectedPayload, new ObjectMapper())));
    }

    @Step("Валидация методом Resources")
    public void validateResponseResourcesGeneralMethod(TestCaseRunner runner, HttpStatus status, HttpClient httpClient, String expectedPayload) {
        runner.$(http()
                .client(httpClient)
                .receive()
                .response(status)
                .message()
                .type(MessageType.JSON)
                .body(new ClassPathResource(expectedPayload)));
    }
}
