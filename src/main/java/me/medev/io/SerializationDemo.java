package me.medev.io;

import java.io.*;
import java.time.LocalDate;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * Product class for serialization demo
 */
class Product implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private double price;
    private transient LocalDate expiryDate; // transient field won't be serialized

    public Product(String name, double price, LocalDate expiryDate) {
        this.name = name;
        this.price = price;
        this.expiryDate = expiryDate;
    }

    @Override
    public String toString() {
        return String.format("Product[name=%s, price=%.2f, expiry=%s]",
                name, price, expiryDate);
    }
}

/**
 * Demonstrates object serialization and deserialization
 */
public class SerializationDemo {
    private static final Logger LOGGER = Logger.getLogger(SerializationDemo.class.getName());

    private SerializationDemo() {
        // Private constructor to prevent instantiation
    }

    public static void demonstrateSerialization() {
        String fileName = "product.ser";
        Product product = new Product("Example Product", 29.99,
                LocalDate.now().plusMonths(6));

        // Serialize object
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(fileName))) {
            oos.writeObject(product);
            LOGGER.info(() -> "Product serialized: " + product);
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Error during serialization", e);
        }

        // Deserialize object
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(fileName))) {
            Product deserializedProduct = (Product) ois.readObject();
            LOGGER.info(() -> "Deserialized product: " + deserializedProduct);
        } catch (IOException | ClassNotFoundException e) {
            LOGGER.log(Level.SEVERE, "Error during deserialization", e);
        }
    }

    public static void demonstrateCustomSerialization() {
        // Example of custom serialization with writeObject and readObject methods
        String fileName = "custom_product.ser";

        class CustomProduct implements Serializable {
            private static final long serialVersionUID = 1L;
            private String name;
            private double price;
            private transient String cachedData;

            public CustomProduct(String name, double price) {
                this.name = name;
                this.price = price;
                this.cachedData = "Cached " + name;
            }

            private void writeObject(ObjectOutputStream out) throws IOException {
                out.defaultWriteObject(); // Write default serializable fields
                out.writeUTF(cachedData.substring(7)); // Write custom data
            }

            private void readObject(ObjectInputStream in)
                    throws IOException, ClassNotFoundException {
                in.defaultReadObject(); // Read default serializable fields
                this.cachedData = "Cached " + in.readUTF(); // Reconstruct cached data
            }

            @Override
            public String toString() {
                return String.format("CustomProduct[name=%s, price=%.2f, cached=%s]",
                        name, price, cachedData);
            }
        }

        CustomProduct customProduct = new CustomProduct("Custom Example", 49.99);

        // Serialize custom object
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(fileName))) {
            oos.writeObject(customProduct);
            LOGGER.info(() -> "Custom product serialized: " + customProduct);
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Error during custom serialization", e);
        }

        // Deserialize custom object
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(fileName))) {
            CustomProduct deserializedProduct = (CustomProduct) ois.readObject();
            LOGGER.info(() -> "Deserialized custom product: " + deserializedProduct);
        } catch (IOException | ClassNotFoundException e) {
            LOGGER.log(Level.SEVERE, "Error during custom deserialization", e);
        }
    }

    public static void demonstrateAll() {
        demonstrateSerialization();
        demonstrateCustomSerialization();
    }
}
