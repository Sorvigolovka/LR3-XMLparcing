package babynames;

/**
 * POJO-клас для зберігання інформації про ім'я з датасету.
 * Реалізує Comparable для сортування за рейтингом.
 */
public class BabyName implements Comparable<BabyName> {
    private String name;
    private String gender;
    private String ethnicity;
    private int count;
    private int rank;

    public BabyName() {}

    public BabyName(String name, String gender, String ethnicity, int count, int rank) {
        this.name = name;
        this.gender = gender;
        this.ethnicity = ethnicity;
        this.count = count;
        this.rank = rank;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getEthnicity() { return ethnicity; }
    public void setEthnicity(String ethnicity) { this.ethnicity = ethnicity; }

    public int getCount() { return count; }
    public void setCount(int count) { this.count = count; }

    public int getRank() { return rank; }
    public void setRank(int rank) { this.rank = rank; }

    @Override
    public int compareTo(BabyName other) {
        return Integer.compare(this.rank, other.rank);
    }

    @Override
    public String toString() {
        return String.format("Рейтинг: %-4d | Ім'я: %-12s | Стать: %-6s | Кількість: %d",
                rank, name, gender, count);
    }
}
