# Agent Guidelines

## Code Style

- All data beans should be generated as **records** unless it is a JPA entity.
- JPA `@Entity` classes must remain regular classes, as the JPA specification requires them to be mutable with a no-arg constructor.
