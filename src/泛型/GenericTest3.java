package 泛型;
/*
自定义泛型:
    自定义泛型的时候，<>尖括号中的标识符可以随便写
    java源代码中经常出现的是：
        <E>和<T>
        E是Element单词首字母
        T是Type单词首字母

    <? extends T>
    <? super T>
 */
public class GenericTest3<标识符随便写> {
    public void doSome(标识符随便写 o){
        System.out.println(o);
    }

    public void doThing(){
        System.out.println("aaa");
    }

    public static void main(String[] args) {
        //new对象的时候指定了泛型是：String类型
        GenericTest3<String> gt = new GenericTest3<>();
        gt.doSome("abc");

        //类型不匹配
        //gt.doSome(100);

        GenericTest3<Integer> gt2 = new GenericTest3<>();
        gt2.doSome(100);

        MyIterator<String> mi1 = new MyIterator<>();
        String s1 = mi1.get();

        MyIterator<Animal> mi2 = new MyIterator<>();
        Animal a = mi2.get();

        //不使用泛型就是Object类型
        GenericTest3 gt3 = new GenericTest3();
        gt3.doSome(new Object());
    }
}

class MyIterator<T>{
    public T get(){
        return null;
    }
}
