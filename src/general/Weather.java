package general;

public enum Weather {
    SUNNY,
    DANGEROUS,
    RAINY;


    public static Weather getWeather() {
        double rand = Math.random();
        if (rand < 0.01) {
            return Weather.DANGEROUS;
        } else if (rand < 0.49) {
            return Weather.SUNNY;
        } else {
            return Weather.RAINY;
        }
    }
}
