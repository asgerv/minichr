package dk.asgerv.minichr.domain;

public final class Owner {
    private final String cvrNumber;
    private String name;

    public Owner(String cvrNumber, String name) {
        if (cvrNumber == null || !cvrNumber.matches("\\d{8}")) {
            throw new IllegalArgumentException("Invalid CVR number: " + cvrNumber);
        }
        this.cvrNumber = cvrNumber;
        setName(name);
    }

    public String getCvrNumber() {
        return cvrNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be blank");
        }
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Owner other && cvrNumber.equals(other.cvrNumber);
    }

    @Override
    public int hashCode() {
        return cvrNumber.hashCode();
    }

    @Override
    public String toString() {
        return "Owner[cvrNumber=" + cvrNumber + ", name=" + name + "]";
    }
}
