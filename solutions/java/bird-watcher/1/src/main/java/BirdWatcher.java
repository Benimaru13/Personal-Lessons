
class BirdWatcher {
    private final int[] birdsPerDay;

    public BirdWatcher(int[] birdsPerDay) {
        this.birdsPerDay = birdsPerDay.clone();
    }

    public static int[] getLastWeek() {
        int[] lastWeek = {0, 2, 5, 3, 7, 8, 4};
        return lastWeek;
    }

    public int getToday() {
        int len = birdsPerDay.length;
        return birdsPerDay[len-1];
    }

    public void incrementTodaysCount() {
        int len = birdsPerDay.length;
        birdsPerDay[len - 1] += 1; 
    }

    public boolean hasDayWithoutBirds() {
        for (int val: birdsPerDay) {
            if (val == 0)
                return true;
        }
        return false;
    }

    public int getCountForFirstDays(int numberOfDays) {
        int total = 0;
        for (int i = 0; i < Math.min(numberOfDays, birdsPerDay.length); i++) {
            total += birdsPerDay[i];
        }
        return total;
    }

    public int getBusyDays() {
        int busyDayCount = 0;
        for (int birdCount: birdsPerDay) {
            if (birdCount >= 5) busyDayCount += 1;
        }
        return busyDayCount;
    }
}
