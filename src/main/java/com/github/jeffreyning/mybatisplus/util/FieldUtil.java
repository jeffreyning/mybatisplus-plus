package com.github.jeffreyning.mybatisplus.util;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class FieldUtil {
    public static List<Field> getDeclaredAndParentFields(Class<?> clazz) {
        Map<String, Field> fieldMap = new LinkedHashMap<String, Field>();
        Class<?> current = clazz;
        while (current != null && current != Object.class) {
            Field[] fields = current.getDeclaredFields();
            if (fields != null) {
                for (Field field : fields) {
                    if (!fieldMap.containsKey(field.getName())) {
                        fieldMap.put(field.getName(), field);
                    }
                }
            }
            current = current.getSuperclass();
        }
        List<Field> result = new ArrayList<Field>();
        for (Field field : fieldMap.values()) {
            int modifiers = field.getModifiers();
            if (Modifier.isStatic(modifiers) || Modifier.isTransient(modifiers) || field.isSynthetic()) {
                continue;
            }
            result.add(field);
        }
        return result;
    }

    public static Field getField(Class<?> clazz, String fieldName) {
        Class<?> current = clazz;
        while (current != null && current != Object.class) {
            try {
                return current.getDeclaredField(fieldName);
            } catch (NoSuchFieldException e) {
                current = current.getSuperclass();
            }
        }
        return null;
    }
}
