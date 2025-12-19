package io.Spring.Start.Contador.Service;

public class Counter {
    private int num;

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public void runcounter(int num){
        for (int n = 1; n <= num; n++){
            System.out.print(n + " ");
        }
    }
}
