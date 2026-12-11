package com.example.approvalflow;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
	"spring.data.mongodb.uri=mongodb://localhost:27017/approvalflow_test",
	"spring.data.mongodb.auto-index-creation=false"
})
class ApprovalflowApplicationTests {

	@Test
	void contextLoads() {
	}

}
