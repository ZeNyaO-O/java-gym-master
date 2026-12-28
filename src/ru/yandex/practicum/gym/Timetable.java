package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private Map<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> timetable = new HashMap<>();

    public void addNewTrainingSession(TrainingSession trainingSession) {
        DayOfWeek day = trainingSession.getDayOfWeek();
        TimeOfDay time = trainingSession.getTimeOfDay();
        TreeMap<TimeOfDay, List<TrainingSession>> dailySchedule = timetable.get(day);


        if (dailySchedule == null) {
            dailySchedule = new TreeMap<>();
            timetable.put(day, dailySchedule);
        }

        List<TrainingSession> sessionsAtTime = dailySchedule.get(time);

        if (sessionsAtTime == null) {
            sessionsAtTime = new ArrayList<>();
            dailySchedule.put(time, sessionsAtTime);
        }

        sessionsAtTime.add(trainingSession);
    }

    public TreeMap<TimeOfDay, List<TrainingSession>> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        TreeMap<TimeOfDay, List<TrainingSession>> dailySchedule = timetable.get(dayOfWeek);
        if (dailySchedule == null) {
            dailySchedule = new TreeMap<>();
        }
        return dailySchedule;
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        List<TrainingSession> sessionsAtTime = getTrainingSessionsForDay(dayOfWeek).get(timeOfDay);
        if (sessionsAtTime == null) {
            sessionsAtTime = new ArrayList<>();
        }
        return sessionsAtTime;
    }

    public List<CountByCoach> getCountByCoaches() {
        Map<Coach, Integer> coachCounts = new HashMap<>();
        for (TreeMap<TimeOfDay, List<TrainingSession>> dailySchedule : timetable.values()) {
            for (List<TrainingSession> sessionsAtTime : dailySchedule.values()) {
                for (TrainingSession trainingSession : sessionsAtTime) {
                    Coach coach = trainingSession.getCoach();
                    coachCounts.put(coach, coachCounts.getOrDefault(coach, 0) + 1);
                }
            }
        }
        List<CountByCoach> sortedCoachCounts = new ArrayList<>();
        for (Map.Entry<Coach, Integer> entry: coachCounts.entrySet()) {
            CountByCoach countByCoach = new CountByCoach(entry.getKey(), entry.getValue());
            sortedCoachCounts.add(countByCoach);
        }
        sortedCoachCounts.sort(Comparator.reverseOrder());
        return sortedCoachCounts;
    }
}
