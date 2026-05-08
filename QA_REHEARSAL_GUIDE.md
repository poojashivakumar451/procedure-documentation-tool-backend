# Tool-32: Q&A Final Confidence Check (Day 18)
## Full Team | 90-Second Solo Rotations | No Notes

This is the **Final Confidence Check**. Every member must be prepared to handle their specific module and the general architecture questions without hesitation.

---

## ❓ Question 1: How does your system ensure data consistency and high performance during high traffic?
**Key Concept**: JPA Auditing + Redis Caching.
*   **Solo Presenter (Member 3)**: Mention `@Cacheable` for GETs and `@CacheEvict` for writes.

## ❓ Question 2: Can you explain your security architecture and how you protect against unauthorized access?
**Key Concept**: JWT Stateless Auth + RBAC.
*   **Solo Presenter (Member 4)**: Mention dual-token system and `@PreAuthorize` for Admin actions.

## ❓ Question 3: How does the automated notification system handle failures?
**Key Concept**: Scheduling + Error Resiliency.
*   **Solo Presenter (Member 3)**: Mention try-catch blocks in `NotificationScheduler` and the new **Deadline Alert** logic.

## ❓ Question 4: How did you ensure your system is production-ready and easy to deploy?
**Key Concept**: Docker Healthchecks + Lean Images.
*   **Solo Presenter (Member 2)**: Mention `depends_on: service_healthy` and the multi-stage `Dockerfile`.

## ❓ Question 5: What was your strategy for achieving 80%+ test coverage?
**Key Concept**: Mockito + H2 In-Memory.
*   **Solo Presenter (Member 4)**: Mention that we use H2 for tests to ensure they are independent of the live Postgres DB.

---

## ❓ Question 6: How does the system handle audit logging for compliance?
**Key Concept**: JPA Auditing and Entity Listeners.
*   **The Answer**: "Every procedure is tracked via **JPA Auditing** (`@EnableJpaAuditing`). We capture the `created_at`, `updated_at`, and the user responsible for the change automatically. This creates a permanent, tamper-proof audit trail that organizations can use for compliance reports and historical tracking."

## ❓ Question 7: Can you explain the Dashboard KPIs and how search/filtering works?
**Key Concept**: State Management and Aggregate Queries.
*   **The Answer**: "Our dashboard provides instant visibility into organizational health via **KPI cards** (Total, Active, Draft, and Audit coverage). We've implemented high-performance **Search and Filter** logic on the frontend that allows users to instantly find procedures by title, description, or status, ensuring that critical documents are always accessible even in large-scale environments."

---

## 🚀 Demo Day Strategy (Day 19)
1.  **Start with the Dashboard**: Show the KPIs first to establish the 'Big Picture'.
2.  **Live Search**: Type 'Safety' in the search bar to demonstrate the reactive filtering.
3.  **Audit Trail**: Open a procedure and point out the 'Last Updated' timestamp.
4.  **CSV Export**: Click the 'Export CSV' button to show the data portability feature.
5.  **Final Pitch**: Reiterate that Tool-32 is a complete, production-ready ecosystem.



