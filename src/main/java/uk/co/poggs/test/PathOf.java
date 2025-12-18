package uk.co.poggs.test;

import java.nio.file.Path;

public class PathOf {

    public PathOf() {
        var f = Path.of("resource.txt");
        System.out.println("Path.of() will return " + f.toAbsolutePath());
    }

}
