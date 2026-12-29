# Day-07: Monolithic architecture

    ```mermaid
    flowchart TD
      HTTP[HTTP client] --> App[Single Spring Boot process :8080]
      App --> StudentController
      App --> CourseController
      App --> MarkController
      App --> DepartmentController
      StudentController --> Service[ManagementService]
      CourseController --> Service
      MarkController --> Service
      DepartmentController --> Service
      Service --> Store[Shared in-memory maps]
      Student[Student] --> Department
      Course --> Department
      Mark --> Student
      Mark --> Course
    ```

    All modules deploy in one process and share service logic and storage. Student and Course require a valid Department; Mark requires a valid Student and Course. In a monolith a local method call suffices. Microservices split deployment and storage, replacing local calls with network calls; they scale independently but require discovery, service-level failure handling and eventual consistency.
