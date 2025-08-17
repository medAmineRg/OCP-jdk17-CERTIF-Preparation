module com.example.consumer {
    // Requires the API module
    requires com.example.api;

    // Opens this package for reflection
    opens com.example.consumer.app;

    // Exports this package for normal access
    exports com.example.consumer.app;
}
