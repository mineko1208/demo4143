package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class PostMappingExperimentTests
{
	@Autowired
	private MockMvc mockMvc;

	@Test
	void postUsers_shouldSuccess_whenJsonValid() throws Exception
	{
		String body = """
			{
			  "name": "张三",
			  "sex": "男"
			}
			""";

		mockMvc.perform(post("/users")
				.contentType(MediaType.APPLICATION_JSON)
				.content(body))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.name").value("张三"))
			.andExpect(jsonPath("$.sex").value("男"))
			.andExpect(jsonPath("$.message").value("添加成功"));
	}

	@Test
	void postUsers_shouldFail_whenSexInvalid() throws Exception
	{
		String body = """
			{
			  "name": "李四",
			  "sex": "未知"
			}
			""";

		mockMvc.perform(post("/users")
				.contentType(MediaType.APPLICATION_JSON)
				.content(body))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.code").value(400))
			.andExpect(jsonPath("$.message").value("sex: sex 只能是 男 或 女"));
	}
}
