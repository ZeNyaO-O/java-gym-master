package ru.yandex.practicum.gym;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.*;

public class TimetableTest {

    @Test
    void testGetTrainingSessionsForDaySingleSession() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        Assertions.assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).get(singleTrainingSession.getTimeOfDay()).size());
        Assertions.assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).size());
        Assertions.assertTrue(timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY).isEmpty());
        //Проверить, что за понедельник вернулось одно занятие
        //Проверить, что за вторник не вернулось занятий
    }

    @Test
    void testGetTrainingSessionsForDayMultipleSessions() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        TrainingSession thursdayAdultTrainingSession = new TrainingSession(groupAdult, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));

        timetable.addNewTrainingSession(thursdayAdultTrainingSession);

        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);
        TrainingSession mondayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession thursdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0));
        TrainingSession saturdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.SATURDAY, new TimeOfDay(10, 0));

        timetable.addNewTrainingSession(mondayChildTrainingSession);
        timetable.addNewTrainingSession(thursdayChildTrainingSession);
        timetable.addNewTrainingSession(saturdayChildTrainingSession);

        Assertions.assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).get(mondayChildTrainingSession.getTimeOfDay()).size());
        Assertions.assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).size());
        Assertions.assertEquals(2, timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY).size());
        Assertions.assertEquals(thursdayAdultTrainingSession.getTimeOfDay(),timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY).lastKey());
        Assertions.assertEquals(thursdayChildTrainingSession.getTimeOfDay(),timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY).firstKey());
        Assertions.assertTrue(timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY).isEmpty());
        // Проверить, что за понедельник вернулось одно занятие
        // Проверить, что за четверг вернулось два занятия в правильном порядке: сначала в 13:00, потом в 20:00
        // Проверить, что за вторник не вернулось занятий
    }

    @Test
    void testGetTrainingSessionsForDayAndTime() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(
                group, coach, DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        Assertions.assertEquals(1, timetable.getTrainingSessionsForDayAndTime(
                DayOfWeek.MONDAY, new TimeOfDay(13, 0)).size());

        Assertions.assertTrue(timetable.getTrainingSessionsForDayAndTime(
                DayOfWeek.MONDAY, new TimeOfDay(14, 0)).isEmpty());
    }

    @Test
    void testMultipleSessionsAtSameTime() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика", Age.CHILD, 60);
        Coach coach1 = new Coach("Иванов", "Иван", "Иванович");
        Coach coach2 = new Coach("Петров", "Пётр", "Петрович");

        TimeOfDay time = new TimeOfDay(13, 0);

        TrainingSession session1 = new TrainingSession(
                group, coach1, DayOfWeek.MONDAY, time);
        TrainingSession session2 = new TrainingSession(
                group, coach2, DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(session1);
        timetable.addNewTrainingSession(session2);

        List<TrainingSession> sessions = timetable.getTrainingSessionsForDayAndTime(
                DayOfWeek.MONDAY, time);

        Assertions.assertEquals(2, sessions.size());
        Assertions.assertTrue(sessions.contains(session1));
        Assertions.assertTrue(sessions.contains(session2));
        Assertions.assertEquals(1, timetable.getTrainingSessionsForDay(
                DayOfWeek.MONDAY).size());
    }

    @Test
    void testEmptyTimetable() {
        Timetable timetable = new Timetable();

        Assertions.assertTrue(timetable.getTrainingSessionsForDay(
                DayOfWeek.MONDAY).isEmpty());

        Assertions.assertTrue(timetable.getTrainingSessionsForDayAndTime(
                DayOfWeek.MONDAY, new TimeOfDay(10, 0)).isEmpty());
    }

    @Test
    void testTrainingSessionsSortedByTime() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика", Age.ADULT, 60);
        Coach coach = new Coach("Иванов", "Иван", "Иванович");

        TimeOfDay time1 = new TimeOfDay(12, 55);
        TimeOfDay time2 = new TimeOfDay(13, 15);
        TimeOfDay time3 = new TimeOfDay(13, 45);

        timetable.addNewTrainingSession(
                new TrainingSession(group, coach, DayOfWeek.FRIDAY, time3));
        timetable.addNewTrainingSession(
                new TrainingSession(group, coach, DayOfWeek.FRIDAY, time1));
        timetable.addNewTrainingSession(
                new TrainingSession(group, coach, DayOfWeek.FRIDAY, time2));

        List<TimeOfDay> actualOrder = new ArrayList<>(
                timetable.getTrainingSessionsForDay(DayOfWeek.FRIDAY).keySet());

        Assertions.assertEquals(List.of(time1, time2, time3), actualOrder);
    }

    @Test
    void testGetCountByCoachesEmptyTimetable() {
        Timetable timetable = new Timetable();

        Assertions.assertTrue(timetable.getCountByCoaches().isEmpty());
    }

    @Test
    void testGetCountByCoachesSameCoach() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика", Age.CHILD, 60);

        Coach coach1 = new Coach("Иванов", "Иван", "Иванович");
        Coach coach2 = new Coach("Иванов", "Иван", "Иванович");

        timetable.addNewTrainingSession(
                new TrainingSession(group, coach1,
                        DayOfWeek.MONDAY, new TimeOfDay(10, 0)));

        timetable.addNewTrainingSession(
                new TrainingSession(group, coach2,
                        DayOfWeek.FRIDAY, new TimeOfDay(15, 0)));

        List<Map.Entry<Coach, Integer>> result = timetable.getCountByCoaches();

        Assertions.assertEquals(1, result.size());
        Assertions.assertEquals(coach1, result.get(0).getKey());
        Assertions.assertEquals(2, result.get(0).getValue().intValue());
    }

    @Test
    void testGetCountByCoachesSortedDescending() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика", Age.ADULT, 60);

        Coach coach1 = new Coach("Иванов", "Иван", "Иванович");
        Coach coach2 = new Coach("Петров", "Пётр", "Петрович");
        Coach coach3 = new Coach("Сидоров", "Олег", "Сергеевич");
        Coach coach4 = new Coach("Смирнов", "Алексей", "Андреевич");

        TimeOfDay time = new TimeOfDay(10, 0);

        timetable.addNewTrainingSession(
                new TrainingSession(group, coach1, DayOfWeek.MONDAY, time));
        timetable.addNewTrainingSession(
                new TrainingSession(group, coach1, DayOfWeek.TUESDAY, time));
        timetable.addNewTrainingSession(
                new TrainingSession(group, coach1, DayOfWeek.WEDNESDAY, time));

        timetable.addNewTrainingSession(
                new TrainingSession(group, coach2, DayOfWeek.MONDAY, time));
        timetable.addNewTrainingSession(
                new TrainingSession(group, coach2, DayOfWeek.FRIDAY, time));

        timetable.addNewTrainingSession(
                new TrainingSession(group, coach3, DayOfWeek.SATURDAY, time));
        timetable.addNewTrainingSession(
                new TrainingSession(group, coach4, DayOfWeek.SUNDAY, time));

        List<Map.Entry<Coach, Integer>> result = timetable.getCountByCoaches();

        Assertions.assertEquals(4, result.size());

        Assertions.assertEquals(coach1, result.get(0).getKey());
        Assertions.assertEquals(3, result.get(0).getValue().intValue());

        Assertions.assertEquals(coach2, result.get(1).getKey());
        Assertions.assertEquals(2, result.get(1).getValue().intValue());

        Assertions.assertEquals(1, result.get(2).getValue().intValue());
        Assertions.assertEquals(1, result.get(3).getValue().intValue());

        Assertions.assertEquals(
                Set.of(coach3, coach4),
                Set.of(result.get(2).getKey(), result.get(3).getKey()));
    }
}
