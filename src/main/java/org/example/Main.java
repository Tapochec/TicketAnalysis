package org.example;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.Entity.FlightData;
import org.example.Entity.Ticket;
import org.example.Entity.Mapper.TicketWrapper;

import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public class Main {
    public static void main(String[] args) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            InputStream inputStream = Main.class.getClassLoader().getResourceAsStream("tickets.json");
            TicketWrapper wrapper = mapper.readValue(inputStream, TicketWrapper.class);
            List<Ticket> tickets = wrapper.getTickets();

            List<Ticket> filteredTickets = tickets.stream()
                    .filter(ticket -> "Владивосток".equals(ticket.getOrigin_name()) && "Тель-Авив".equals(ticket.getDestination_name()))
                    .collect(Collectors.toList());

            Map<String, Duration> minFlightTimes = FlightData.findMinFlightTimes(filteredTickets);

            System.out.println("Минимальное время полета для каждого авиаперевозчика:");
            minFlightTimes.forEach((carrier, duration) -> {
                if (duration != null) {
                    long hours = duration.toHours();
                    long minutes = duration.toMinutesPart();
                    System.out.println(carrier + ": " + hours + "ч " + minutes + "м");
                } else {
                    System.out.println(carrier + ": Нет данных");
                }
            });

            double priceDifference = FlightData.calculateAveragePriceDifference(filteredTickets);
            System.out.println("Разница между средней ценой и медианой: " + priceDifference);

        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла tickets.json: " + e.getMessage());
        }

    }
}