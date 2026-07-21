package com.interfacepractice;

public class newClassNoImp implements laptop {

    @Override
    public void processor() {
        throw new UnsupportedOperationException("Unimplemented method 'processor'");
    }

    @Override
    public void grphicCard() {

        throw new UnsupportedOperationException("Unimplemented method 'grphicCard'");
    }

    @Override
    public void ssd() {

        throw new UnsupportedOperationException("Unimplemented method 'ssd'");
    }

    @Override
    public void i5() {

        throw new UnsupportedOperationException("Unimplemented method 'i5'");
    }

}
