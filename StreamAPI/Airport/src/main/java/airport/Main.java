package airport;

import com.skillbox.airport.Airport;
import com.skillbox.airport.Flight;
import com.skillbox.airport.Terminal;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.*;
import java.util.stream.Collectors;


public class Main {

    public static long findCountAircraftWithModelAirbus(Airport airport, String model) {
        return airport.getTerminals().stream()
            .flatMap(terminal -> terminal.getParkedAircrafts().stream()) // Получаем припаркованные самолёты
            .filter(aircraft -> aircraft.getModel().startsWith(model)) // Фильтруем по модели
            .count(); // Подсчитываем количество
    }

    public static Map<String, Integer> findMapCountParkedAircraftByTerminalName(Airport airport) {
        return airport.getTerminals().stream()
            .collect(Collectors.toMap(
                Terminal::getName, // Ключ — имя терминала
                terminal -> terminal.getParkedAircrafts().size() // Значение — количество припаркованных самолётов
            ));
    }

    public static List<Flight> findFlightsLeavingInTheNextHours(Airport airport, int hours) {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime maxTime = now.plusHours(hours);

        return airport.getTerminals().stream()
            .flatMap(terminal -> terminal.getFlights().stream())
            .filter(flight -> flight.getType() == Flight.Type.DEPARTURE)
            .filter(flight -> {
                Instant flightInstant = flight.getDate();  // Получаем объект Instant
                if (flightInstant != null) {
                    // Преобразуем Instant в LocalDateTime
                    LocalDateTime departureTime = flightInstant.atZone(ZoneId.systemDefault()).toLocalDateTime();
                    return !departureTime.isBefore(now) && departureTime.isBefore(maxTime); // Проверяем, что рейс в пределах времени
                } else {
                    return false;
                }
            })
            .collect(Collectors.toList());
    }

    public static Optional<Flight> findFirstFlightArriveToTerminal(Airport airport, String terminalName) {
        return airport.getTerminals().stream()
            .filter(terminal -> terminal.getName().equals(terminalName)) // Ищем нужный терминал
            .flatMap(terminal -> terminal.getFlights().stream()) // Получаем все рейсы этого терминала
            .filter(flight -> flight.getType() == Flight.Type.ARRIVAL) // Оставляем только прилетающие рейсы
            .min(Comparator.comparing(Flight::getDate)); // Находим ближайший по времени прилет
    }

    public static void main(String[] args) {
        Airport airport = Airport.getInstance();

        // Пример использования метода
        System.out.println("Самолёты Airbus: " + findCountAircraftWithModelAirbus(airport, "Airbus"));
        System.out.println("Припаркованные самолёты по терминалам: " + findMapCountParkedAircraftByTerminalName(airport));
        System.out.println("Рейсы, вылетающие в ближайшие 3 часа: " + findFlightsLeavingInTheNextHours(airport, 3));
        System.out.println("Ближайший прилетающий рейс в терминал A: " + findFirstFlightArriveToTerminal(airport, "A"));
    }
}
