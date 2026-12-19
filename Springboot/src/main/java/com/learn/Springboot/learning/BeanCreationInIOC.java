package com.learn.springboot.learning;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
class lazyBean {
    public lazyBean(){
        System.out.println("lazyBean created");
    }

    public void process(){
        System.out.println("processing");
    }
}

@Component
class EagerBean{

    public final lazyBean  lazyBean;

    @Autowired
    public EagerBean(lazyBean lazyBean){
        this.lazyBean = lazyBean;
        System.out.println("EagerBean created");
    }

    @PostConstruct
    public void afterCreation(){
        System.out.println("EagerBean created");
    }

    @PreDestroy
    public void preDestroy(){
        System.out.println("In PreDestroy");
    }

    public void process(){
        lazyBean.process();
    }
}

public class BeanCreationInIOC {
//    public static void main(String[] args) {
//        EagerBean eagerBean = new EagerBean();
//        eagerBean.process();
//    }
}
