package edu.ia63.lab06;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static java.util.Objects.requireNonNull;

public class Institution {
    private final String name;
    private final List<Faculty> faculties = new ArrayList<>();

    public Institution(String name, List<Faculty> faculties) {
        this.name = requireNonNull(name);
        this.faculties.addAll(requireNonNull(faculties));
    }

    public String getName() {
        return name;
    }

    public List<Faculty> getFaculties() {
        return Collections.unmodifiableList(faculties);
    }

}
