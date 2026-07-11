Design Decisions

1. Layered Architecture
   - Controller
   - Service
   - Repository

2. JWT Authentication
   - Stateless authentication
   - Secure API access

3. Priority Queue
   - High priority jobs execute first.

4. Retry Mechanism
   - Failed jobs retry up to three times.

5. Worker Assignment
   - Jobs are assigned to workers during execution.

6. Scheduler
   - Executes queued jobs every 10 seconds.