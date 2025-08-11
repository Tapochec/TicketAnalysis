package org.example.Entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Ticket {

    private String carrier;
    private String origin_name;
    private String destination_name;
    private String departure_date;
    private String departure_time;
    private String arrival_date;
    private String arrival_time;
    private int price;

    private LocalDateTime departureDateTime;
    private LocalDateTime arrivalDateTime;

    private static final String DATE_TIME_FORMAT = "dd.MM.yy H:mm";

    public Ticket() {

    }

    public String getCarrier() {
        return carrier;
    }

    public void setCarrier(String carrier) {
        this.carrier = carrier;
    }

    public String getOrigin_name() {
        return origin_name;
    }

    public void setOrigin_name(String origin_name) {
        this.origin_name = origin_name;
    }

    public String getDestination_name() {
        return destination_name;
    }

    public void setDestination_name(String destination_name) {
        this.destination_name = destination_name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public LocalDateTime getDepartureDateTime() {
        return departureDateTime;
    }

    public LocalDateTime getArrivalDateTime() {
        return arrivalDateTime;
    }

    public String getDeparture_date() {
        return departure_date;
    }

    public void setDeparture_date(String departure_date) {
        this.departure_date = departure_date;
        updateDepartureDateTime();
    }

    public String getDeparture_time() {
        return departure_time;
    }

    public void setDeparture_time(String departure_time) {
        this.departure_time = departure_time;
        updateDepartureDateTime();
    }

    public String getArrival_date() {
        return arrival_date;
    }

    public void setArrival_date(String arrival_date) {
        this.arrival_date = arrival_date;
        updateArrivalDateTime();
    }

    public String getArrival_time() {
        return arrival_time;
    }

    public void setArrival_time(String arrival_time) {
        this.arrival_time = arrival_time;
        updateArrivalDateTime();
    }

    private void updateDepartureDateTime() {
        departureDateTime = parseDateTime(departure_date, departure_time, "departureDateTime");
    }

    private void updateArrivalDateTime() {
        arrivalDateTime = parseDateTime(arrival_date, arrival_time, "arrivalDateTime");
    }

    // Метод для разбора даты и времени с обработкой ошибок
    private LocalDateTime parseDateTime(String date, String time, String fieldName) {
        if (date != null && time != null) {
            String dateTimeString = date + " " + time;
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DATE_TIME_FORMAT);
            try {
                return LocalDateTime.parse(dateTimeString, formatter);
            } catch (DateTimeParseException e) {
                System.err.println("Ошибка при парсинге " + fieldName + ": " + dateTimeString);
                e.printStackTrace();
                return null;
            }
        }
        return null;
    }


    public Duration calculateFlightDuration() {
        if (departureDateTime == null || arrivalDateTime == null) {
            System.out.println("Невозможно вычислить продолжительность полета: одна из дат равна null.");
            return null;
        }
        return Duration.between(departureDateTime, arrivalDateTime);
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "carrier='" + carrier + '\'' +
                ", origin_name='" + origin_name + '\'' +
                ", destination_name='" + destination_name + '\'' +
                ", price=" + price +
                ", departureDateTime=" + departureDateTime +
                ", arrivalDateTime=" + arrivalDateTime +
                '}';
    }
}
