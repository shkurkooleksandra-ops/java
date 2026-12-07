package edu.ia63.lab08;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import static java.util.Objects.requireNonNull;

public class Institution {

    private final String name;
    private final Set<Faculty> faculties = new HashSet<>();

    public Institution(String name, Set<Faculty> faculties) {
        this.name = requireNonNull(name);
        for (Faculty faculty : requireNonNull(faculties)) {
            this.faculties.add(requireNonNull(faculty));
        }
    }

    public String getName() {
        return name;
    }

    public Set<Faculty> getFaculties() {
        return Collections.unmodifiableSet(faculties);
    }
}
