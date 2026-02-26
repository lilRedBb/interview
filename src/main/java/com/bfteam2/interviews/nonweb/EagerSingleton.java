package com.bfteam2.interviews.nonweb;

import javax.persistence.criteria.CriteriaBuilder;

public class EagerSingleton {

    private static EagerSingleton INSTANCE = new EagerSingleton();

    private EagerSingleton(){};

    public static EagerSingleton getInstance(){
        return INSTANCE;
    }

}
