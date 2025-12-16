package com.tcs.boot.aop;


import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import com.tcs.boot.Loan;

import lombok.extern.slf4j.Slf4j;

//@Aspect
@Component
@Slf4j
//this will execute only for get methods

public class RecourceInterceptorAscpect2 {
	
	  @AfterReturning(value="execution(  * com.tcs.boot.*.*(..))"
			  
	  ,returning="loan")
	  
	  public void afterRet(JoinPoint joinPoint, Loan loan) {
	  
	 
	  log.info("After Returning method invoked :: "+loan);
	  
	  }
	  
	  @AfterThrowing
	  (value="execution( * com.tcs.boot .*.*(..))",throwing= "e") 
	  public void afterThrow(JoinPoint joinPoint, Exception e) {
	  
	  log.info("After method invoked :: "+e);
	  
	  }
	 
	  
	 
}

