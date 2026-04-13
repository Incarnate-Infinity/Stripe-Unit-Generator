package org.castagno.devon;

import com.fasterxml.jackson.databind.json.JsonMapper;
import org.castagno.devon.model.StripeUnit;
import org.castagno.devon.service.RandomFactory;

import io.github.cdimascio.dotenv.Dotenv;
import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.eclipse.paho.client.mqttv3.MqttMessage;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws MqttException {
        Dotenv env = Dotenv.load();

        String broker = env.get("MQTT_BROKER", "tcp://localhost:1883");
        String topic = env.get("MQTT_TOPIC", "jenkins/stripeunits");

        try(MqttClient client = new MqttClient(broker, "generator")){
            client.connect();

            RandomFactory stripeGenerator = new RandomFactory("Jenkins");

            ObjectMapper mapper = JsonMapper.builder().findAndAddModules().build();

            ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

            scheduler.scheduleAtFixedRate(() -> {
                try {
                    StripeUnit stripeUnit = stripeGenerator.generate();

                    String output = mapper.writeValueAsString(stripeUnit);

                    MqttMessage message = new MqttMessage(output.getBytes());
                    message.setQos(1);

                    System.out.println(output);

                    client.publish(topic, message);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }, 0, 1, TimeUnit.SECONDS);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }


    }
}