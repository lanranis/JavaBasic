package com.zzw.bean;

public class UserService {

    /**
     * 登录的方法
     * @param name 用户名
     * @param password 密码
     * @return true表示登录成功，false表示登录失败
     */
    public boolean login(String name,String password) {
        if("admin".equals(name) && "123".equals(password))
            return true;
        return false;
    }

    public int login(int age){
        return age;
    }

    /**
     * 退出登录的方法
     */
    public void logout() {
        System.out.println("退出！");
    }
}
