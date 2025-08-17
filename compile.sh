# Create output directories
mkdir -p mods/com.example.api
mkdir -p mods/com.example.provider

# First compile the API module
javac -d mods/com.example.api \
    src/modules/com.example.api/module-info.java \
    src/modules/com.example.api/com/example/api/service/MessageService.java

# Then compile the provider module using the API module
javac -d mods/com.example.provider \
    --module-path mods \
    src/modules/com.example.provider/module-info.java \
    src/modules/com.example.provider/com/example/provider/service/SimpleMessageService.java
