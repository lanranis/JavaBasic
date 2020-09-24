package four.inheritance.override;

//猫类
public class Cat extends Animal{
    public void move(){
        System.out.println("猫在旋转跳跃");
    }

    //猫类特有的方法
    public void catchMouse(){
        System.out.println("猫捉老鼠！！");
    }
}
