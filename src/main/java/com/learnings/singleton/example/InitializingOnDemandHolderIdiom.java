package com.learnings.singleton.example;

public final class InitializingOnDemandHolderIdiom {

    private InitializingOnDemandHolderIdiom(){
        if(Helper.INSTANCE !=null){
            throw new IllegalStateException("Already initialized...");
        }
    }

    // public method to return instance
    public static InitializingOnDemandHolderIdiom getInstance(){
        return Helper.INSTANCE;
    }

    // provides lazy loaded singleton instance
    private static class Helper{
        private static final InitializingOnDemandHolderIdiom INSTANCE = new InitializingOnDemandHolderIdiom();
    }
}
