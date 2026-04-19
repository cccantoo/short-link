package com.nageoffer.shortlink.admin.test;

public class UserTableShardingTest {
    public static final String sql = "ALTER TABLE `short_link`.`t_link_%d` \n" +
            "ADD COLUMN `del_time` datetime NULL COMMENT '删除时间' AFTER `del_flag`;";
    public static void main(String[] args) {
        for(int i=0;i<16;i++){
            System.out.printf(String.format(sql,i));
        }
    }
}
