package com.kivilev.utils;

import java.lang.reflect.Method;

public class StudentClassLoader {

    // Загружаем класс студента один раз
    public static Object newInstance(String className) {
        try {
            Class<?> clazz = Class.forName(className);
            return clazz.getDeclaredConstructor().newInstance();
        } catch (ClassNotFoundException e) {
            throw new AssertionError(
                    "Класс '" + className + "' не найден. Создайте его в пакете com.kivilev.", e);
        } catch (Exception e) {
            throw new AssertionError(
                    "Не удалось создать экземпляр класса '" + className + "'.", e);
        }
    }

    // Вызываем метод с аргументами
    public static Object invoke(Object instance, String methodName, Object... args) {
        try {
            Class<?>[] argTypes = new Class<?>[args.length];
            for (int i = 0; i < args.length; i++) {
                argTypes[i] = args[i].getClass();
            }
            Method method = instance.getClass().getMethod(methodName, argTypes);
            return method.invoke(instance, args);
        } catch (NoSuchMethodException e) {
            throw new AssertionError(
                    "Метод '" + methodName + "' не найден в классе '" +
                            instance.getClass().getSimpleName() + "'. Проверьте название и параметры.", e);
        } catch (Exception e) {
            throw new AssertionError(
                    "Ошибка при вызове метода '" + methodName + "'.", e);
        }
    }
}