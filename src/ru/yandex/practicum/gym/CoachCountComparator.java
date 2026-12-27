package ru.yandex.practicum.gym;

import java.util.Comparator;
import java.util.Map;

public class CoachCountComparator  implements Comparator<Map.Entry<Coach, Integer>> {
    @Override
    public int compare(Map.Entry<Coach, Integer> o1, Map.Entry<Coach, Integer> o2) {
        return o2.getValue() - o1.getValue();
    }
}
