import java.io.FileNotFoundException;
import java.util.List;

public class Main {
    static void main() throws FileNotFoundException {
        List<Country> allData = Parser.parseAll();
        Service.saveAll(allData);
    }
}
