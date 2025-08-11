package org.example.Entity;
import java.time.Duration;
import java.util.*;
import java.util.stream.Collectors;

public class FlightData {

    public static Map<String, Duration> findMinFlightTimes(List<Ticket> tickets) {
        Map<String, Duration> minFlightTimes = new HashMap<>();

        for (Ticket ticket : tickets) {
            String carrier = ticket.getCarrier();
            Duration flightDuration = ticket.calculateFlightDuration();

            if (flightDuration != null) {
                if (!minFlightTimes.containsKey(carrier) || flightDuration.compareTo(minFlightTimes.get(carrier)) < 0) {
                    minFlightTimes.put(carrier, flightDuration);
                }
            }
        }

        return minFlightTimes;
    }

    public static double calculateAveragePriceDifference(List<Ticket> tickets) {
        if (tickets == null || tickets.isEmpty()) {
            System.out.println("Список билетов пуст или null. Невозможно вычислить разницу цен.");
            return 0.0;
        }


        List<Integer> prices = tickets.stream()
                .map(Ticket::getPrice)
                .collect(Collectors.toList());


        DoubleSummaryStatistics stats = prices.stream().mapToDouble(Integer::doubleValue).summaryStatistics();
        double averagePrice = stats.getAverage();


        Collections.sort(prices);
        double medianPrice;
        int size = prices.size();
        if (size % 2 == 0) {

            medianPrice = (prices.get(size / 2 - 1) + prices.get(size / 2)) / 2.0;
        } else {

            medianPrice = prices.get(size / 2);
        }


        return averagePrice - medianPrice;
    }
}
