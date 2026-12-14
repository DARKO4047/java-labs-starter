package edu.course.lab04;
import java.util.HashMap ;
public class IssueRegistry {
    private final HashMap<IssueId, ProjectTask> tasks = new HashMap<>();
    public void addOrReplaceTask (IssueId key, ProjectTask value){
        tasks.put(key,value);
    }
    public ProjectTask getTask(IssueId key){
        return tasks.get(key);
    }
    public ProjectTask removeTask(IssueId key){
        return tasks.remove(key);
    }
    public boolean containsTask(IssueId key){
        return tasks.containsKey(key);
    }
    public int getSize(){
        return tasks.size();
    }
}
