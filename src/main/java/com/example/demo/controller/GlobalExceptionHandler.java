package com.example.demo.controller;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler
{
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public Map<String,Object> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex)
	{
		String message = ex.getBindingResult()
			.getFieldErrors()
			.stream()
			.findFirst()
			.map(error -> error.getField() + ": " + error.getDefaultMessage())
			.orElse("请求参数校验失败");

		Map<String,Object> result = new LinkedHashMap<>();
		result.put("code",400);
		result.put("message",message);
		return result;
	}
}
