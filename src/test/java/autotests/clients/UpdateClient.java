package autotests.clients;

import autotests.EndpointConfig;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.http.client.HttpClient;
import com.consol.citrus.message.MessageType;
import com.consol.citrus.message.builder.ObjectMappingPayloadBuilder;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.qameta.allure.Step;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;

import static com.consol.citrus.http.actions.HttpActionBuilder.http;

@ContextConfiguration(classes = {EndpointConfig.class})
public class UpdateClient extends DuckClient {

    @Autowired
    protected HttpClient duckService;

    @Step("Меняем характеристики уточки через сервис")
    public void duckUpdate(TestCaseRunner runner, String duckId, String color, String height, String material, String sound, String wingsState) {
        String path = "/api/duck/update?id=" + duckId + "&color=" + color + "&height=" + height + "&material=" + material + "&sound=" + sound + "&wingsState=" + wingsState;
        runner.$(http()
                .client(duckService)
                .send()
                .put(path)
                .message()
                .contentType(MediaType.APPLICATION_JSON_VALUE));
    }

    @Step("Валидируем, что характеристики уточки изменены через сервис методом String")
    public void validateResponseString(TestCaseRunner runner, String responseMessage) {
        runner.$(http()
                .client(duckService)
                .receive()
                .response(HttpStatus.OK)
                .message()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .body(responseMessage));
    }

    @Step("Валидируем, что характеристики уточки изменены через сервис методом Payload")
    public void validateResponsePayload(TestCaseRunner runner, Object expectedPayload) {
        runner.$(http()
                .client(duckService)
                .receive()
                .response(HttpStatus.OK)
                .message()
                .type(MessageType.JSON)
                .body(new ObjectMappingPayloadBuilder(expectedPayload, new ObjectMapper())));
    }

    @Step("Валидируем, что характеристики уточки изменены через сервис методом Resources")
    public void validateResponseResources(TestCaseRunner runner, String expectedPayload) {
        runner.$(http()
                .client(duckService)
                .receive()
                .response(HttpStatus.OK)
                .message()
                .type(MessageType.JSON)
                .body(new ClassPathResource(expectedPayload)));
    }
}
