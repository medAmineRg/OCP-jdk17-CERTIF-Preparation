module com.example.provider {
    requires com.example.api;

    provides com.example.api.service.MessageService
            with com.example.provider.service.SimpleMessageService;
}
