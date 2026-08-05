Feature: Customer Tracking

Background:
  * url 'http://localhost:' + java.lang.System.getProperty('server.port')

Scenario: Create customer and verify Kafka message
  Given path '/customers/123'
  And request { name: 'Alice' }
  When method post
  Then status 201
  And match response == { id: '123', message: 'Customer 123 created' }

  * def KafkaHelper = Java.type('com.myco.customertracking.karate.KafkaHelper')
  * def helper = new KafkaHelper()
  * def message = helper.consumeMessage('customer-created')
  * match message != null
  * def result = karate.fromString(message)
  * match result == { customerId: '123', name: 'Alice' }
