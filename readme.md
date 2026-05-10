# Smart Park Parking Management System
### How to use APIs
There are 6 endpoints in this API. I'll list them below
- post /parking-lots
- post /vehicles
- post parking-lots/{lotid}/check-in
- post parking-lots/{lotid}/check-out idempotency
- get /parking-lots/{lotid}/occupancy
- get /parking-lots/{lotid}/vehicles

### How to run
To run the application just run the main class(SmartParkApplication) using the play button in IntelliJ

### Other things to note
You will have to use raw text with the plate number as the search item(ABC-123) no quotes
You need to register a vehicle first before it can be used




