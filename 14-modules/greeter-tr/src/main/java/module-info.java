module greeter.tr {
    requires greeter.api;

    provides greeter.api.Greeter with greeter.tr.TurkishGreeter;
}
