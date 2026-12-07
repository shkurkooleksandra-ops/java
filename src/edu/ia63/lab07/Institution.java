package edu.ia63.lab07;

import java.util.*;

import static java.util.Objects.requireNonNull;

public class Institution {
    private final String name;
    private final Set<Faculty> faculties = new TreeSet<>(new Comparator<>() {

        @Override
        public int compare(Faculty f1, Faculty f2) {
            return f1.getName().compareTo(f2.getName());
        }

    });

    public Institution(String name, List<Faculty> faculties) {
        this.name = requireNonNull(name);
        this.faculties.addAll(requireNonNull(faculties));
    }

    public String getName() {
        return name;
    }

    public Set<Faculty> getFaculties() {
        return Collections.unmodifiableSet(faculties);
    }

}
