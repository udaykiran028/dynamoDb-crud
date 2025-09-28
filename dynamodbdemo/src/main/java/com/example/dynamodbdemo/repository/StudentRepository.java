package com.example.dynamodbdemo.repository;

import com.example.dynamodbdemo.models.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;
import software.amazon.awssdk.core.pagination.sync.SdkIterable;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbIndex;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.Key;
import software.amazon.awssdk.enhanced.dynamodb.model.Page;
import software.amazon.awssdk.enhanced.dynamodb.model.QueryConditional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class StudentRepository {

    @Value("${dynamodb.gsi.name}")
    private String gsiName;


    private final DynamoDbTable<Student> studentDynamoDbTable;

    @Autowired
    public StudentRepository(DynamoDbTable<Student> studentDynamoDbTable) {
        this.studentDynamoDbTable = studentDynamoDbTable;
    }

    public void save(Student student){
        studentDynamoDbTable.putItem(student);
    }

    public Optional<Student> findById(String studentId, String courseId){
        Key key = Key.builder()
                .partitionValue(studentId)
                .sortValue(courseId)
                .build();
        Student s = studentDynamoDbTable.getItem(r -> r.key(key));
        return Optional.ofNullable(s);
    }

    public void delete(String studentId, String courseId){
        Key key = Key.builder()
                .partitionValue(studentId)
                .sortValue(courseId)
                .build();
        studentDynamoDbTable.deleteItem(r -> r.key(key));
    }

    public List<Student> findAll(){
        List<Student> res = new ArrayList<>();
        studentDynamoDbTable.scan().items().forEach(res::add);
        return res;
    }

    public List<Student> findByCourseId(String courseId) {
        DynamoDbIndex<Student> index = studentDynamoDbTable.index(gsiName);

        QueryConditional queryConditional = QueryConditional.keyEqualTo(
                Key.builder().partitionValue(courseId).build()
        );

        List<Student> result = new ArrayList<>();
        SdkIterable<Page<Student>> pages = index.query(r -> r.queryConditional(queryConditional));

        for (Page<Student> page : pages) {
            result.addAll(page.items());
        }
        return result;
    }

}
