package com.company.security;

public class AccessModifierDemo {
    private int privateField;
    String defaultField;
    protected double protectedField;
    public boolean publicField;

    private void privateMethod() { System.out.println("Private method called"); }
    void defaultMethod() { System.out.println("Default method called"); }
    protected void protectedMethod() { System.out.println("Protected method called"); }
    public void publicMethod() { System.out.println("Public method called"); }

    public AccessModifierDemo(int p, String d, double pr, boolean pu) {
        this.privateField = p;
        this.defaultField = d;
        this.protectedField = pr;
        this.publicField = pu;
    }

    public void testInternalAccess() {
        System.out.println(privateField + " " + defaultField + " " + protectedField + " " + publicField);
        privateMethod(); defaultMethod(); protectedMethod(); publicMethod();
    }

    public static void main(String[] args) {
        AccessModifierDemo demo = new AccessModifierDemo(10,"test",20.5,true);
        demo.testInternalAccess();
    }
}