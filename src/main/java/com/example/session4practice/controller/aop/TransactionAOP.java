package com.example.session4practice.controller.aop;

import com.example.session4practice.controller.utilitties.HibernateUtil;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class TransactionAOP {

    @Around("execution(* com.example.session4practice.controller.dao.*(..) )")
    public void transactionManager(ProceedingJoinPoint proceedingJoinPoint) {
        Session session = HibernateUtil.getSession();
        Transaction transaction = session.beginTransaction();

        try {
            proceedingJoinPoint.proceed();
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }

        transaction.commit();;
    }


}
