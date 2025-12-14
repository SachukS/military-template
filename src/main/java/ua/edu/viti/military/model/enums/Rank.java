package ua.edu.viti.military.model.enums;

/**
 * Military rank enumeration.
 */
public enum Rank {
    PRIVATE("Рядовий"),
    SENIOR_PRIVATE("Старший рядовий"),
    CORPORAL("Капрал"),
    SENIOR_CORPORAL("Старший капрал"),
    SERGEANT("Сержант"),
    SENIOR_SERGEANT("Старший сержант"),
    MASTER_SERGEANT("Майстер-сержант"),
    LIEUTENANT("Лейтенант"),
    SENIOR_LIEUTENANT("Старший лейтенант"),
    CAPTAIN("Капітан"),
    MAJOR("Майор"),
    LIEUTENANT_COLONEL("Підполковник"),
    COLONEL("Полковник");

    private final String ukrainianName;

    Rank(String ukrainianName) {
        this.ukrainianName = ukrainianName;
    }

    public String getUkrainianName() {
        return ukrainianName;
    }
}
