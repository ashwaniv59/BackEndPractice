package practice_ser_deser;


import java.io.File;
import java.io.IOException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;

public class Run3JacsonDeSerTest {
    public static void main(String[] args) throws StreamReadException, DatabindException, IOException {
        ObjectMapper ObjMap = new ObjectMapper();
        Project pObj = ObjMap.readValue(new File("./project.json"), Project.class);
        System.out.println("Project Name: " + pObj.getProjectName());
        System.	out.println("Created By: " + pObj.getCreatedBy());
        System.out.println("Status: " + pObj.getStaus());
        System.out.println("Team Size: " + pObj.getTeamSize());
    }
}
