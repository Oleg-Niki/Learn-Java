# Java programming exercises

Coursework and practice programs for CIS 254.

## Course reference

[Think Java, 2nd edition](https://greenteapress.com/wp/think-java-2e/) by Allen Downey and Chris Mayfield.

## Database configuration

The Hangman, Minesweeper and JavaFX database examples read three environment variables. Set them in your IDE run configuration or shell before starting the application. Java does not load .env files automatically.

- **DB_URL** — full PostgreSQL JDBC URL with the TLS options required by your provider. Keep credentials out of the URL.
- **DB_USER** — application database role.
- **DB_PASSWORD** — password for that role.

See [.env.example](.env.example) for the format. Use a separate test database and synthetic records. These classroom examples are not production authentication systems.
