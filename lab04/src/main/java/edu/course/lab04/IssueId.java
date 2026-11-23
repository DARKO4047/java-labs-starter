package edu.course.lab04;

import java.util.Objects;

public class IssueId {
    private final String projectCode;
    private final int number;
    public IssueId (String projectCode, int number){
        if (projectCode == null || projectCode.isEmpty()){
            throw new IllegalArgumentException("Код не может быть пустым");
        }
        this.number=number;
        this.projectCode=projectCode;
    }

    @Override
    public boolean equals(Object obj){
        if (this == obj){
            return true;
        }
        if (obj == null){
            return false;
        }
        if (!(obj instanceof IssueId)){
            return false;
        }
        IssueId otherId = (IssueId) obj;
        if (this.projectCode.length() != otherId.projectCode.length()){
            return false;
        }
        for (int i = 0; i<otherId.projectCode.length(); i++){
            if (this.projectCode.charAt(i) != otherId.projectCode.charAt(i)){
                return false;
            }
        }
        if (this.number != otherId.number){
            return false;
        }
        return true;
    }
    @Override
    public int hashCode(){
        return Objects.hash(projectCode, number);
    }

    public String getProjectCode(){
        return this.projectCode;
    }
    public int getNumber(){
        return this.number;
    }
}
