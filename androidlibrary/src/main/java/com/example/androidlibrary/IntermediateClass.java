package com.example.androidlibrary;

import com.example.javalibrary.MyClass;

public class IntermediateClass {
    public String getGreeting() {
        MyClass myClass = new MyClass();
        return myClass.getGreeting();
    }

    private     String   uglyFormattedCode
            (

            ) {
        return "Is completely allowed here"     ;
    } // this passes both spotlessCheck and formatDiff!
}
