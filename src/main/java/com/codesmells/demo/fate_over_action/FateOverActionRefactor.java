package com.codesmells.demo.fate_over_action;

public class FateOverActionRefactor {

    private int width;
    private int height;

    public FateOverActionRefactor(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public int getArea() {
        return width * height;
    }
}
