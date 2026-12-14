module order.app {
    requires order.processing;
    requires order.storage;
    requires javafaker;

    exports com.example.order.app;
}