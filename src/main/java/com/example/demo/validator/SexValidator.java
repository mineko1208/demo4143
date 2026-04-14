package com.example.demo.validator;

import com.example.demo.annotation.ValidSex;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class SexValidator implements ConstraintValidator<ValidSex,String>
{
	@Override
	public boolean isValid(String value,ConstraintValidatorContext context)
	{
		int a=0;
		int b=0;
		int c=0;
		int d=123;
		if(value == null)
		{
			return false;
		}
		return "男".equals(value) || "女".equals(value);
	}
}
