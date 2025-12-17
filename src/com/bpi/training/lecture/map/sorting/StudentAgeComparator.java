package com.bpi.training.lecture.map.sorting;

import java.util.Comparator;

public class StudentAgeComparator implements Comparator<Student> {

    @Override
    public int compare(Student s1, Student s2) {
        return s1.getAge() - s2.getAge(); // ascending order by age
    }
}
