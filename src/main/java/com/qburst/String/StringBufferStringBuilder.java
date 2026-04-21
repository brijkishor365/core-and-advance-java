package com.qburst.String;

public class StringBufferStringBuilder
{
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Brij");
        sb.append(" Kishor");
        sb.insert(5, "Ram");
        System.out.println(sb);
    }
}
