Java Load File Example
======================

This project demonstrates the difference between ```java this.getClass().getClassLoader().getResource()```, ```java this.getClass().getResource()``` and ```java Path.of()```.

To compile:

```shell
mvn clean package assembly:single
```

To run:

```shell
java -jar target/load-file-example-1.0-SNAPSHOT-jar-with-dependencies.jar
```