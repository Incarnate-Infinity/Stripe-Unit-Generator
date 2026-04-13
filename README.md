# Stripe Unit Generator

Factory program that generates Stripe Unit objects with randomized metadata every second.
Encodes said objects as payloads for MQTT messages, which are published to an MQTT Broker on port 1883, aligning with the default port for a local Mosquitto MQTT broker.

### How to Run

Once the project is built, the generator can be run simply with the following bash command:
>java -jar \<name and location of .jar>

The default maven build with dependencies create a .jar named "StripeGenerator-1.0-SNAPSHOT-jar-with-dependencies.jar", located in the `.\target` directory
