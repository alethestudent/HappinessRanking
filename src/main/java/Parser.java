import com.opencsv.CSVReader;
import com.opencsv.bean.ColumnPositionMappingStrategy;
import com.opencsv.bean.CsvToBeanBuilder;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.List;

public class Parser {
    public static List<Country> parseAll() throws FileNotFoundException {
        CSVReader csvReader = new CSVReader(new FileReader("C:\\Users\\Ale\\Desktop\\happiness_ranking_2015.csv"));
        return new CsvToBeanBuilder<Country>(csvReader).withType(Country.class).build().parse();
    }
}
