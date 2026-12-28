import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args){
        List<Artifacts> artifactsList = new ArrayList<>();

        artifactsList.add(new Artifacts("sdfsd", "akoo", 1000,3, true));
        artifactsList.add(new Artifacts("pwppw", "aqiw", 1234,4, false));
        artifactsList.add(new Artifacts("smmm", "mxmm", 89,5, true));
        artifactsList.add(new Artifacts("qowi", "sll", 890,1, true));
        artifactsList.add(new Artifacts("ppppo", "aslkk", 1234,2, false));
        artifactsList.add(new Artifacts("sshkd", "wejjf", 154,4, false));
        artifactsList.add(new Artifacts("nvnvb", "xcnvbb", 1567,3, false));
        artifactsList.add(new Artifacts("zxmcm", "bnm", 1763,5, true));
        artifactsList.add(new Artifacts("poii", "qqwie", 1900,4, true));
        artifactsList.add(new Artifacts("iasa", "yeue", 1800,2, true));
        artifactsList.add(new Artifacts("asdsd", "poiii", 1700,1, false));
        artifactsList.add(new Artifacts("mmnn", "iioop", 1600,1, true));

        artifactsList.stream()
                .filter(Artifacts -> Artifacts.getRarity() > 4)
                .forEach(System.out::println);
    }
}
