import java.util.Objects;

public class Photo {
    String name;
    int year;
    int size;

    public Photo(String name, int year, int size) {
        this.name = name;
        this.year = year;
        this.size = size;
    }

    @Override
    public boolean equals(Object obj) {
        Photo otherPhoto = (Photo) obj;

        if (name.equalsIgnoreCase(otherPhoto.name) && year == otherPhoto.year) {
            return true;
        }

        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, year);
    }

    @Override
    public String toString() {
        return String.format("Name: %s; Year: %d; Size: %d", name, year, size);
    }
}