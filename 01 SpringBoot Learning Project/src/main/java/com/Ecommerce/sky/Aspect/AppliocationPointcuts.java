package com.Ecommerce.sky.Aspect;

import org.aspectj.lang.annotation.Pointcut;

public class AppliocationPointcuts {

    @Pointcut("within(com.Ecommerce.sky.Controller..*)")
    public void controllerLayer() {
        // empty body
    }

    @Pointcut("within(com.Ecommerce.sky.Service..*)")
    public void serviceLayer() {
        // empty body
    }


    @Pointcut("within(public * * (..))")
    public void publicMethod(){

    }

    @Pointcut("serviceLayer() && publicMethod()")
    public void publicServiceMethod() {
        // empty body
    }

    @Pointcut("execution(* *.get* (..))")
    public void getterMethod() {
        // empty body
    }

}
