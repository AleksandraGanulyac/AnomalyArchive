import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;

public class Main {
    public static void main(String[] args){
        List<Artifacts> artifactsList = new ArrayList<>();

        artifactsList.add(new Artifacts("sdfsd", "WEAPON", 1000,3, true));
        artifactsList.add(new Artifacts("pwppw", "TOOL", 1234,4, false));
        artifactsList.add(new Artifacts("smmm", "TOOL", 89,5, true));
        artifactsList.add(new Artifacts("qowi", "WEAPON", 890,1, true));
        artifactsList.add(new Artifacts("ppppo", "RELIC", 1234,2, false));
        artifactsList.add(new Artifacts("sshkd", "WEAPON", 154,4, false));
        artifactsList.add(new Artifacts("nvnvb", "JEWELRY", 1567,3, false));
        artifactsList.add(new Artifacts("zxmcm", "RELIC", 1763,5, true));
        artifactsList.add(new Artifacts("poii", "WEAPON", 1900,4, true));
        artifactsList.add(new Artifacts("iasa", "JEWELRY", 1800,2, true));
        artifactsList.add(new Artifacts("asdsd", "JEWELRY", 1700,1, false));
        artifactsList.add(new Artifacts("mmnn", "WEAPON", 1600,1, true));

        artifactsList.stream()
                .filter(Artifacts -> Artifacts.getRarity() >= 4)
                .forEach(System.out::println);

        System.out.println();

        artifactsList.stream()
                .filter(Artifacts -> Artifacts.isDangerous())
                .forEach(System.out::println);

        System.out.println();

        List<String> names =  artifactsList.stream()
                .map(artifacts -> artifacts.getName())
                .toList();

        names.stream()
                .forEach(System.out::println);

        System.out.println();

        artifactsList.stream()
                .sorted(Comparator.comparing(Artifacts::getDiscoverYear).reversed())
                .forEach(System.out::println);


        System.out.println();

        double averageRarity = artifactsList.stream()
                .mapToDouble(Artifacts::getRarity)
                .average()
                .orElse(0.0);

        System.out.println(averageRarity);

        System.out.println();
        boolean find = artifactsList.stream()
                .anyMatch(Artifacts -> Artifacts.getRarity() == 5);

        System.out.println(find);

        System.out.println();

        Map<String, List<Artifacts>> byCategory = artifactsList.stream()
                .collect(Collectors.groupingBy(Artifacts::getCategory));

        byCategory.forEach((category, item) -> {
            System.out.println(category);
            item.forEach(System.out::println);
        });

        }
    }


