package com.example.demo.controller;

import com.example.demo.model.User;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/users")
public class UserController
{
	private final AtomicLong idGenerator = new AtomicLong(1);

	@PostMapping
	public Map<String,Object> addUser(@Valid @RequestBody User user)
	{
		long id = idGenerator.getAndIncrement();
		Map<String,Object> result = new LinkedHashMap<>();
		result.put("id",id);
		result.put("name",user.getName());
		result.put("sex",user.getSex());
		result.put("message","添加成功");
		return result;
	}
}
