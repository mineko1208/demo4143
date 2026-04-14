package com.example.demo.runner;

import com.example.demo.model.User;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class ValidationRunner implements CommandLineRunner
{
	private final Validator validator;

	public ValidationRunner(Validator validator)
	{
		this.validator = validator;
	}

	@Override
	public void run(String... args)
	{
		User okUser = new User("张三","男");
		User badUser = new User("李四","未知");

		validateAndPrint(okUser);
		validateAndPrint(badUser);
	}

	private void validateAndPrint(User user)
	{
		Set<ConstraintViolation<User>> violations = validator.validate(user);
		System.out.println("校验对象: " + user);
		if(violations.isEmpty())
		{
			System.out.println("结果: 校验通过");
		}
		else
		{
			System.out.println("结果: 校验失败");
			for(ConstraintViolation<User> violation : violations)
			{
				System.out.println(" - 字段: " + violation.getPropertyPath() + ", 原因: " + violation.getMessage());
			}
		}
		System.out.println();
	}
}
