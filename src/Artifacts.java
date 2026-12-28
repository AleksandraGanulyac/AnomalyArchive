public class Artifacts {
    private String name;
    private String category;
    private  int discoverYear;
    private int rarity;
    private boolean isDangerous;

    Artifacts(String name, String category, int discoverYear, int rarity, boolean isDangerous){
        this.name = name;
        this.category = category;
        this.discoverYear = discoverYear;
        this.rarity = rarity;
        this.isDangerous = isDangerous;
    }

    @Override
    public String toString(){
        return name + " " + category + " " + discoverYear + " " + rarity + " " + isDangerous;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public int getDiscoverYear() {
        return discoverYear;
    }

    public int getRarity() {
        return rarity;
    }

    public boolean isDangerous() {
        return isDangerous;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setDiscoverYear(int discoverYear) {
        this.discoverYear = discoverYear;
    }

    public void setDangerous(boolean dangerous) {
        isDangerous = dangerous;
    }

    public void setRarity(int rarity) {
        this.rarity = rarity;
    }

    public void setIsDangerous(boolean isDangerous){
        this.isDangerous = isDangerous;
    }
}


