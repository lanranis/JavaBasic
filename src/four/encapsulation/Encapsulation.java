package four.encapsulation;

/**
 * 封裝的步驟；
 *
 * 1、所有属性私有化，使用private关键字进行修饰，修饰的所有数据只能在本类中访问
 *
 * 2、对外公开两个方法，外部程序通过这两个方法对属性进行访问
 *    修改属性，调用set方法
 *    读取属性，调用get方法
 *
 *    setter
 * 3、set方法命名规范：
 *      public void set属性名首字母大写（形参）{
 *          this.属性名 = 形参;
 *      }
 *
 *    getter
 * 4、get方法命名规范：
 *      public 返回数据类型 get属性名首字母大写（）{
 *          return this.属性名;
 *      }
 */
public class Encapsulation {
    private int age;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
