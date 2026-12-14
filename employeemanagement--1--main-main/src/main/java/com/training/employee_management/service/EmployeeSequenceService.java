
package com.training.employee_management.service;

import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

@Service
public class EmployeeSequenceService {

    private final MongoOperations mongoOperations;

    public EmployeeSequenceService(MongoOperations mongoOperations) {
        this.mongoOperations = mongoOperations;
    }

    public Integer generateNextEmployeeId() {

        Query query = new Query(
                Criteria.where("_id").is("employee_sequence")
        );

        Update update = new Update().inc("sequence", 1);

        FindAndModifyOptions options = FindAndModifyOptions.options()
                .returnNew(true)
                .upsert(true);

        Sequence sequence = mongoOperations.findAndModify(
                query,
                update,
                options,
                Sequence.class
        );

       if (sequence == null || sequence.getSequence() == null) {
    throw new IllegalStateException("Unable to generate employee ID");
}

return sequence.getSequence();
    }

    public static class Sequence {
        private String id;
        private Integer sequence;

        public Sequence() {}

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public Integer getSequence() {
            return sequence;
        }

        public void setSequence(Integer sequence) {
            this.sequence = sequence;
        }
    }
}
