package edu.course.lab05;

import java.util.List;

public final class LoadResult {
    private final List<ProjectTask> taskList ;
    private final List<ValidationError> validationErrorList ;
    public LoadResult(List<ProjectTask> taskList, List<ValidationError> validationErrorList ){
        if (taskList==null){
            throw new IllegalArgumentException("некоректный список задач");
        }
        if (validationErrorList == null){
            throw new IllegalArgumentException("Неккоректный список валидации ошибок");
        }
        this.taskList=taskList;
        this.validationErrorList=validationErrorList;

    }
    public List<ProjectTask> getTaskList(){
        return taskList;
    }
    public List<ValidationError> getValidationErrorList(){
        return validationErrorList;
    }
}
