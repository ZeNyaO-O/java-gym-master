package ru.yandex.practicum.gym;

public class CountByCoach implements Comparable<CountByCoach> {
    private final Coach coach;
    private final int count;

    public CountByCoach(Coach coach, int count) {
        this.coach = coach;
        this.count = count;
    }

    public Coach getCoach() {
        return coach;
    }

    public int getCount() {
        return count;
    }

    @Override
    public int compareTo(CountByCoach o) {
        return this.count - o.count;
    }
}
