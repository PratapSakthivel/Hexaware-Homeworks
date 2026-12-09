# Set 3: Defect Reproduction & Fix – Test Strategy Note

- **@BeforeAll vs @BeforeEach:** `@BeforeAll` runs once per test class (ideal for expensive DB containers or Spark contexts); `@BeforeEach` runs before every `@Test` method to guarantee test isolation.
- **Manual vs Automated Testing:** Automated unit/integration tests guard regression and business logic; manual exploratory testing catches UX/visual issues; performance testing (JMeter/Gatling) validates throughput and latency SLAs under load.
