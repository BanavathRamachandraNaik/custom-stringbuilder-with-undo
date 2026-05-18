package com.stringBuffer;

public class Test {

    public static void main(String[] args) {

        MyStringBuilder sb = new MyStringBuilder();

        sb.append("Hello");

        sb.append(" Java");

        System.out.println(sb);

        sb.undo();

        System.out.println(sb);

        sb.reverse();

        System.out.println(sb);

        sb.undo();

        System.out.println(sb);
    }
}