package com.asset;

import com.asset.util.MD5Util;

public class MD5Test {
    public static void main(String[] args) {
        String password = "admin123";
        String md5 = MD5Util.md5(password);
        System.out.println("密码: " + password);
        System.out.println("MD5:  " + md5);
        System.out.println("预期: 0192023a7bbd73250516f069df18b500");
        System.out.println("匹配: " + md5.equals("0192023a7bbd73250516f069df18b500"));
    }
}

