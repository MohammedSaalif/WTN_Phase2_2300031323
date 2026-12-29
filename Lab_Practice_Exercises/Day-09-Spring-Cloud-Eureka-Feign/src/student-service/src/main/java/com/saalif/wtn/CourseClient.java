package com.saalif.wtn;
        import java.util.List;
        import org.springframework.cloud.openfeign.FeignClient;
        import org.springframework.web.bind.annotation.GetMapping;
        @FeignClient(name="course-service")
        public interface CourseClient {
          @GetMapping("/courses") List<CourseView> getCourses();
          record CourseView(Long courseId,String courseName,int credits) {}
        }
