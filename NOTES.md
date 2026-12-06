# Implementation notes

## Task 1

For task 1, I could have used @Enumerated(EnumType.STRING), however in the tasks.md I saw that ATMOSPHERIC_PRESSURE should have value PRESSURE, that is why I chose this approach to have a converter.

## Task 10

Alerts created are deliberately not published to Kafka, as only saving it to database was mentioned. For Kafka publishing, I would use the @TransactionalEventListener(AFTER_COMMIT) annotated method to make sure to only publish after a successful save.