package ee.mistersmee.course_api_data.course;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CourseService {
    
    @Autowired
    private CourseRepository courseRepository;
    
    //private List<Topic> topics = new ArrayList<>(Arrays.asList(
    //        new Topic("spring", "Spring Framework", "Spring Framework Description"),
    //        new Topic("java", "Core Java", "Core Java Description"),
    //       new Topic("javascript", "JavaScript", "JavaScript Description")
    //));

    public List<Course> getAllCourses(String topicId) {
        List<Course> courses = new ArrayList<>();
        courseRepository.findByTopicId(topicId)
        .forEach(courses::add);
   
        return courses;
    }

    public Course getCourse(String id) {
        //return topics.stream().filter(t -> t.getId().equals(id)).findFirst().get();
        Course course = courseRepository.findById(id).orElseGet(null);
        return course;

    }

    public void addCourse(Course course) {
        //topics.add(topic);
        courseRepository.save(course);
    }

    public void updateCourse(Course course, String id) {
        //for (int i = 0; i < topics.size(); i++) {
        //    Topic t = topics.get(i);
        //    if (t.getId().equals(id)) {
        //        topics.set(i, topic);
        //        return;
        //    }
        //}
        courseRepository.save(course);
    }

    public void deleteCourse(String id) {
        //topics.removeIf(t -> t.getId().equals(id));
        courseRepository.deleteById(id);
    }
}
