import org.example.HttpClientService;
import org.example.Result;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class HttpClientServiceTest {
    @Mock
    private HttpClient httpClient;

    @Mock
    private HttpResponse<String> httpResponse;


    @Test
    void shouldReturnSuccessWhenStatus() throws Exception{
        when(httpResponse.statusCode()).thenReturn(200);
        when(httpClient.send(any(HttpRequest.class),any(HttpResponse.BodyHandler.class)))
                .thenReturn(httpResponse);

        HttpClientService service= new HttpClientService(httpClient);
        Result result =service.sendRequest("https://test.com");

        assertTrue(result.isSuccess());
        assertTrue(result.getResponseTime()>=0);
    }
    @Test
    void shouldReturnErrorWhenExceptionThrown() throws Exception{
        when(httpClient.send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class)))
                .thenThrow(new RuntimeException("Connection error"));

        HttpClientService service = new HttpClientService(httpClient);

        Result result = service.sendRequest("https://test.com");

        assertFalse(result.isSuccess());
        assertEquals(0L,result.getResponseTime());
    }
}
