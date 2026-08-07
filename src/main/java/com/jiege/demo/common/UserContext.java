package com.jiege.demo.common;

import java.util.Set;

/**
 * 用户上下文
 */
public class UserContext {
    private static final ThreadLocal<Long>
            USER_HOLDER =
            new ThreadLocal<>();

    private static final ThreadLocal<Set<String>>
            PERMISSION_HOLDER =
            new ThreadLocal<>();

    public static void setUserId(Long userId){

        USER_HOLDER.set(userId);

    }



    public static Long getUserId(){

        return USER_HOLDER.get();

    }



    public static void clear(){

        USER_HOLDER.remove();
        PERMISSION_HOLDER.remove();
    }

    public static void setPermissions(
            Set<String> permissions
    ){

        PERMISSION_HOLDER.set(
                permissions
        );

    }

    public static Set<String> getPermissions(){

        return PERMISSION_HOLDER.get();

    }

    public static boolean hasPermission(
            String permission
    ){

        Set<String> permissions =
                PERMISSION_HOLDER.get();


        return permissions != null
                &&
                permissions.contains(permission);

    }
}
