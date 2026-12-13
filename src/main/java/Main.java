import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

public class Main {
    static void main() throws IOException {
        List<Country> allData = Service.findAll();
        System.out.println("Cтрана с самым высоким показателем экономики среди \"Latin America and Caribbean\" и \"Eastern Asia\" : " + ConsoleTask.economyMostLatinAmericaAsia(allData));
        System.out.println("Cтранa с \"самыми средними показателями\" среди \"Western Europe\" и \"North America\" : " +ConsoleTask.getMostAveragePropertiesCountry(allData));
    }
}
