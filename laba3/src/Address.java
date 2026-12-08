import java.util.Objects;

/**
 * Модель одной записи справочника: город, улица, дом, этаж.
 * Два адреса считаются одинаковыми, если совпадают все четыре поля.
 * Поэтому Address можно использовать как ключ в HashMap.
 */
public class Address {
    private final String city;
    private final String street;
    private final int house;
    private final int floor;

    public Address(String city, String street, int house, int floor) {
        this.city = city;
        this.street = street;
        this.house = house;
        this.floor = floor;
    }

    public String getCity() {
        return city;
    }

    public int getFloor() {
        return floor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Address other = (Address) o;
        return house == other.house
                && floor == other.floor
                && city.equals(other.city)
                && street.equals(other.street);
    }

    @Override
    public int hashCode() {
        return Objects.hash(city, street, house, floor);
    }

    @Override
    public String toString() {
        return city + ", " + street + ", д. " + house + ", этаж " + floor;
    }
}