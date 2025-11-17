# Reproducer

## Works

```
$ ./mvnw spring-boot:run
$ http POST :8080/test?inner=foo,bar
```
Succeeds with a controller method invocation.

## Does not work
```
$ ./mvnw -Pnative native:compile
$ ./target/spring-reflective-binding
$ http POST :8080/test?inner=foo,bar
```
Fails with a binding error, because `foo,bar` cannot be converted to an instance of `Inner`.
