package four.inheritance.override;

public class Eagle extends Bird {

    // 这里的方法覆盖的是父类 Bird 中的方法
    public void move() {
      //  super.move();//调用父类的方法
        System.out.println("老鹰捉小鸡~~");

    }
}
