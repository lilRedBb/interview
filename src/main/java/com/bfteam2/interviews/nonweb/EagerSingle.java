package com.bfteam2.interviews.nonweb;

public class EagerSingle {
    private static EagerSingle instance = new EagerSingle();

    private EagerSingle(){};

    public static EagerSingle getInstance(){return instance;}
}
