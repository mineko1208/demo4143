package com.example.demo.model;

import com.example.demo.annotation.ValidSex;
import jakarta.validation.constraints.NotBlank;

public class User
{
	@NotBlank(message = "name 不能为空")
	private String name;

	@ValidSex
	private String sex;

	public User()
	{
	}

	public User(String name,String sex)
	{
		this.name = name;
		this.sex = sex;
	}

	public String getName()
	{
		return name;
	}

	public void setName(String name)
	{
		this.name = name;
	}

	public String getSex()
	{
		return sex;
	}

	public void setSex(String sex)
	{
		this.sex = sex;
	}

	@Override
	public String toString()
	{
		return "User{" +
			"name='" + name + '\'' +
			", sex='" + sex + '\'' +
			'}';
	}
}
