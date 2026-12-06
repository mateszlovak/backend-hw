# Implementation notes

## Task 10

Alerts created are deliberately not published to Kafka, as only saving it to database was mentioned. For Kafka publishing, I would use the @TransactionalEventListener(AFTER_COMMIT) annotated method to make sure to only publish after a successful save.