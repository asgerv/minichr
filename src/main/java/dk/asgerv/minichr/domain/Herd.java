package dk.asgerv.minichr.domain;

import java.util.Objects;

public final class Herd {
    private final ChrNumber chrNumber;
    private final Species species;
    private final String municipalityCode;
    private Owner owner;
    private int animalCount;

    public Herd(ChrNumber chrNumber, Owner owner, Species species, String municipalityCode, int animalCount) {
        this.chrNumber = Objects.requireNonNull(chrNumber, "chrNumber");
        this.species = Objects.requireNonNull(species, "species");
        if (municipalityCode == null || !municipalityCode.matches("\\d{3}")) {
            throw new IllegalArgumentException("Invalid municipality code: " + municipalityCode);
        }
        this.municipalityCode = municipalityCode;
        setOwner(owner);
        setAnimalCount(animalCount);
    }

    public ChrNumber getChrNumber() {
        return chrNumber;
    }

    public Owner getOwner() {
        return owner;
    }

    public void setOwner(Owner owner) {
        this.owner = Objects.requireNonNull(owner, "owner");
    }

    public Species getSpecies() {
        return species;
    }

    public String getMunicipalityCode() {
        return municipalityCode;
    }

    public int getAnimalCount() {
        return animalCount;
    }

    public void setAnimalCount(int animalCount) {
        if (animalCount < 0) {
            throw new IllegalArgumentException("Animal count must not be negative");
        }
        this.animalCount = animalCount;
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Herd other && chrNumber.equals(other.chrNumber);
    }

    @Override
    public int hashCode() {
        return chrNumber.hashCode();
    }

    @Override
    public String toString() {
        return "Herd[chrNumber=" + chrNumber.value() + ", species=" + species
                + ", municipalityCode=" + municipalityCode + ", animalCount=" + animalCount + "]";
    }
}
