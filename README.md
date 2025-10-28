# Respify

A small, focused Java utility library for Spring Boot that makes creating consistent HTTP responses easy and readable.

## Features

- Standard response payload with `message`, `timestamp`, and `data` fields
- Fluent builder with convenience methods for common HTTP statuses (`ok`, `created`, `badRequest`, `internalError`) and custom `HttpStatus`
- Easy timestamp formatting via `TimeStampFormat` enum (DMY, MDY, YMD). Default is `DMY` if not provided
- Returns `ResponseEntity<Respify>` ready to be returned from controller methods

## Quick overview

Response shape example:

{
	"message": "User created",
	"timestamp": "dd.MM.yyyy - HH:mm:ss",
	"data": { /* your payload */ }
}

## Usage

Add Respify to your project. If you're using a packaged JAR, add it to your build. There are no published coordinates included here—add the library to your Maven/Gradle configuration or install the JAR to your local repository as needed.

Example in a Spring Boot controller:

```java
import de.bitbright.respify.Respify;
import de.bitbright.respify.RespifyBuilder;
import de.bitbright.respify.TimeStampFormat;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @PostMapping("/users")
    public ResponseEntity<Respify> createUser(UserRequest request) {
        User user = userService.create(request);

        return new RespifyBuilder()
                .created() // sets HttpStatus.CREATED
                .message("User created")
                .timestamp(TimeStampFormat.DMY) // optional, default is DMY
                .data(user)
                .build(); // returns ResponseEntity<Respify>
    }
}
```

You can also set an arbitrary status and a custom timestamp format:

```java
return new RespifyBuilder()
				.status(HttpStatus.ACCEPTED)
				.message("Processing started")
				.timestamp(TimeStampFormat.YMD)
				.data(Map.of("jobId", jobId))
				.build();
```

## API (short)

- Respify
	- getMessage()
	- getTimestamp()
	- getData()

- TimeStampFormat
	- DMY, MDY, YMD — helper enums exposing a `format` string

## Notes & edge cases

- If no timestamp is provided, `RespifyBuilder.build()` falls back to `DMY - HH:mm:ss`.
- `data` is kept as a generic `Object` to allow any serializable payload. Ensure the payload is JSON-serializable by your chosen message converter.
