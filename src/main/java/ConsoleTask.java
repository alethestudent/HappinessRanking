import java.util.List;
import java.util.Comparator;
import java.util.Set;

public class ConsoleTask {

    public static String economyMostLatinAmericaAsia(List<Country> countries)
    {
        return countries.stream()
                .filter(country -> "Latin America and Caribbean".equals(country.getRegion())
                        || "Eastern Asia".equals(country.getRegion()))
                .max(Comparator.comparingDouble(Country::getEconomyLevel))
                .map(Country::getCountryName)
                .orElse("Страна не найдена");
    }

    public static String getMostAveragePropertiesCountry(List<Country> countries)
    {
        List<Country> filtered = countries.stream()
                .filter(c -> "Western Europe".equals(c.getRegion()) || "North America".equals(c.getRegion()))
                .toList();

        if (filtered.isEmpty()) {
            return "Страна не найдена";
        }

        double avgHappiness = filtered.stream().mapToDouble(Country::getHappinessScore).average().orElse(0);
        double avgEconomy = filtered.stream().mapToDouble(Country::getEconomyLevel).average().orElse(0);
        double avgFamily = filtered.stream().mapToDouble(Country::getFamily).average().orElse(0);
        double avgHealth = filtered.stream().mapToDouble(Country::getLifeExpectancy).average().orElse(0);
        double avgFreedom = filtered.stream().mapToDouble(Country::getFreedom).average().orElse(0);
        double avgTrust = filtered.stream().mapToDouble(Country::getTrust).average().orElse(0);
        double avgGenerosity = filtered.stream().mapToDouble(Country::getGenerosity).average().orElse(0);
        double avgDystopia = filtered.stream().mapToDouble(Country::getDystopiaResidual).average().orElse(0);

        return filtered.stream()
                .min(Comparator.comparingDouble(c ->
                        Math.abs(c.getHappinessScore() - avgHappiness) +
                                Math.abs(c.getEconomyLevel() - avgEconomy) +
                                Math.abs(c.getFamily() - avgFamily) +
                                Math.abs(c.getLifeExpectancy() - avgHealth) +
                                Math.abs(c.getFreedom() - avgFreedom) +
                                Math.abs(c.getTrust() - avgTrust) +
                                Math.abs(c.getGenerosity() - avgGenerosity) +
                                Math.abs(c.getDystopiaResidual() - avgDystopia)
                ))
                .map(Country::getCountryName)
                .orElse("Страна не найдена");
    }
}
