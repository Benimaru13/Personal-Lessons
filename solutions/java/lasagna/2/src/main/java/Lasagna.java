public class Lasagna {

    public int expectedMinutesInOven() {
        return 40;
    }

    
    public int remainingMinutesInOven(int timeSpent) {
        return expectedMinutesInOven() - timeSpent;
    }


    public int preparationTimeInMinutes(int numLayers) {
        return 2 * numLayers;
    }

    public int totalTimeInMinutes(int numLayers, int timeSpent) {
        int prepTime = preparationTimeInMinutes(numLayers);
        int totalTime = prepTime + timeSpent;
        return totalTime;
    }
}
