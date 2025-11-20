package ee.mistersmee.course_api_data.topic;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TopicService {
    
    @Autowired
    private TopicRepository topicRepository;
    
    //private List<Topic> topics = new ArrayList<>(Arrays.asList(
    //        new Topic("spring", "Spring Framework", "Spring Framework Description"),
    //        new Topic("java", "Core Java", "Core Java Description"),
    //       new Topic("javascript", "JavaScript", "JavaScript Description")
    //));

    public List<Topic> getAllTopics() {
        List<Topic> topics = new ArrayList<>();
        topicRepository.findAll()
        .forEach(topics::add);
   
        return topics;
    }

    public Topic getTopic(String id) {
        //return topics.stream().filter(t -> t.getId().equals(id)).findFirst().get();
        Topic topic = topicRepository.findById(id).orElseGet(null);
        return topic;

    }

    public void addTopic(Topic topic) {
        //topics.add(topic);
        topicRepository.save(topic);
    }

    public void updateTopic(Topic topic, String id) {
        //for (int i = 0; i < topics.size(); i++) {
        //    Topic t = topics.get(i);
        //    if (t.getId().equals(id)) {
        //        topics.set(i, topic);
        //        return;
        //    }
        //}
        topicRepository.save(topic);
    }

    public void deleteTopic(String id) {
        //topics.removeIf(t -> t.getId().equals(id));
        topicRepository.deleteById(id);
    }
}
