import jakarta.persistence.*;
import lombok.*;
import com.opencsv.bean.CsvBindByName;


@Entity
@Table (name = "country_happiness")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString(includeFieldNames=true)
public class Country {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long countryId;
    @Column(name = "country")
    @CsvBindByName (column = "Country", required = true)
    private String countryName;
    @Column(name = "region")
    @CsvBindByName (column = "Region", required = true)
    private String region;
    @CsvBindByName (column = "Happiness Rank", required = true)
    @Column(name = "happiness_rank")
    private Long happinessRank;
    @Column(name = "happiness_score")
    @CsvBindByName (column = "Happiness Score", required = true)
    private double happinessScore;
    @Column(name = "standard_error")
    @CsvBindByName (column = "Standard Error", required = true)
    private double standardError;
    @Column(name = "economy")
    @CsvBindByName (column = "Economy (GDP per Capita)", required = true)
    private double economyLevel;
    @Column(name = "family")
    @CsvBindByName (column = "Family", required = true)
    private double family;
    @Column(name = "life_expectancy")
    @CsvBindByName (column = "Health (Life Expectancy)", required = true)
    private double lifeExpectancy;
    @Column(name = "freedom")
    @CsvBindByName (column = "Freedom", required = true)
    private double freedom;
    @Column(name = "trust")
    @CsvBindByName (column = "Trust (Government Corruption)", required = true)
    private double trust;
    @Column(name = "generosity")
    @CsvBindByName (column = "Generosity", required = true)
    private double generosity;
    @Column(name = "dystopia_residual")
    @CsvBindByName (column = "Dystopia Residual", required = true)
    private double dystopiaResidual;

}
