package edu.course.lab05;

public class ProjectTask {
    private final String id;
    private final String title;
    private final String category;
    private int estimatedHours;
    private TaskStatus status;



    public ProjectTask(String id, String title, String category, int estimatedHours, TaskStatus status){
        if (id == null || id.isBlank()){
            throw new IllegalArgumentException("Значение id не может быть пустым");
        }
        if (title == null || title.isBlank()){
            throw new IllegalArgumentException("Значение title не может быть пустым");
        }
        if (category == null || category.isBlank()){
            throw new IllegalArgumentException("Значение category не может быть пустым");
        }
        if (estimatedHours < 0 ){
            throw new IllegalArgumentException("Значение estimatedHours не может быть отрицательным");
        }
        if (status == null ){
            throw new IllegalArgumentException("Неккореткный status");
        }

        this.id = id;
        this.title = title;
        this.category = category;
        this.estimatedHours = estimatedHours;
        this.status = status;
    }

    public void changeStatus(TaskStatus newStatus){
        if (newStatus == null ){
            throw new IllegalArgumentException("Значение не может быть пустым");
        }
        else {
            this.status= newStatus;
        }
    }

    public boolean isTaskDone (){
        if (status == TaskStatus.DONE){
            return true;
        }
        else {
            return false;
        }
    }
    public void addEstimatedHours(int hours){
        if ( hours <= 0 ){
            throw new IllegalArgumentException("Значение олжно быть положительным");
        }
        else {
            this.estimatedHours += hours;
        }
    }
    public String getId (){
        return id;
    }
    public String getTitle(){
        return title;
    }
    public String getCategory(){
        return category;
    }
    public TaskStatus getStatus(){
        return status;
    }
    public int getEstimatedHours(){
        return estimatedHours;
    }

}
