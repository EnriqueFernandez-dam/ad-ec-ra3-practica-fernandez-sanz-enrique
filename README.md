# ad-ec-ra3-practica-fernandez-sanz-enrique

This repository is a homework project from my HNC in software development in my Data Access subject.

### - Things we practised here:

- JPA entity mapping with Hibernate 6 (annotations, identity generation, enums).
- Lazy loading and `Hibernate.initialize` to read associations after closing the session.
- HQL queries with parameters, subqueries and ordering.
- Many-to-one, one-to-many and many-to-many relations with cascade saves.
- Transactions with commit and rollback.

### - Things we focused on:

```
- Code readability.
- Clean and maintainable code.
- DAO scheme architecture, with a service layer on top of it.
- Javadocs.
```

### - How to run it:

1. Start the PostgreSQL database from the subject materials:

```
docker run -d --name postgres-2DAM-AD -p15432:5432 -v postgres-2DAM-AD:/var/lib/postgresql -e POSTGRES_PASSWORD=*** postgres
```

2. Load the DDL and the test data from the SQL script.

3. Run `org.educa.Main` and follow the menu.
