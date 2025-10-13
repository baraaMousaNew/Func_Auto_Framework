package api_handler;

public interface Responses<T> {

    void setResponse(T response);

    String extractString(String jsonPath, String key);

}
