package dk.asgerv.minichr.domain;

public enum Species {
    PIG("Svin"),
    CATTLE("Kvæg"),
    SHEEP("Får"),
    CHICKEN("Kylling");

    private final String danishName;

    Species(String danishName) {
        this.danishName = danishName;
    }

    public String getDanishName() {
        return danishName;
    }
}
