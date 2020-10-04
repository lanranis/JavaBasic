package four.访问控制权限;
/*
private 表示私有的，只能在本类中访问
default 表示默认的，在同包下访问
protected 表示保护的，在同包和子类下访问
public 表示公开的，在任何位置都可以使用

修饰符         同类      同包      子类      任意位置
----------------------------------------------------
private       可以       不        不         不
default       可以      可以       不         不
protected     可以      可以      可以        不
public        可以      可以      可以       可以

默认从小到大排序：public > protected > default > private

访问控制权限修饰符可以修饰什么？
    属性和方法：4个都可以使用
    接口和类：public 和 default能使用，另外两个不行
 */


public class ControlAccess {
}
