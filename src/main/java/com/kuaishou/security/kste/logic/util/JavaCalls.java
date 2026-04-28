package com.kuaishou.security.kste.logic.util;

import Z1.a;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class JavaCalls {
    public static final Map PRIMITIVE_MAP;

    public class JavaParam {
        public final Class clazz;
        public final Object obj;

        public JavaParam(Class cls, Object obj) {
            this.clazz = cls;
            this.obj = obj;
        }
    }

    static {
        HashMap map = new HashMap();
        PRIMITIVE_MAP = map;
        Class cls = Boolean.TYPE;
        map.put(Boolean.class, cls);
        Class cls2 = Byte.TYPE;
        map.put(Byte.class, cls2);
        Class cls3 = Character.TYPE;
        map.put(Character.class, cls3);
        Class cls4 = Short.TYPE;
        map.put(Short.class, cls4);
        Class cls5 = Integer.TYPE;
        map.put(Integer.class, cls5);
        Class cls6 = Float.TYPE;
        map.put(Float.class, cls6);
        Class cls7 = Long.TYPE;
        map.put(Long.class, cls7);
        Class cls8 = Double.TYPE;
        map.put(Double.class, cls8);
        map.put(cls, cls);
        map.put(cls2, cls2);
        map.put(cls3, cls3);
        map.put(cls4, cls4);
        map.put(cls5, cls5);
        map.put(cls6, cls6);
        map.put(cls7, cls7);
        map.put(cls8, cls8);
    }

    public static Object callMethod(Object obj, String str, Object... objArr) {
        try {
            return callMethodOrThrow(obj, str, objArr);
        } catch (Throwable th) {
            throw wrapToRuntime(th);
        }
    }

    public static Object callMethodOrThrow(Object obj, String str, Object... objArr) {
        return getDeclaredMethod(obj.getClass(), str, getParameterTypes(objArr)).invoke(obj, getParameters(objArr));
    }

    public static Object callStaticMethod(String str, String str2, Object... objArr) {
        try {
            return callStaticMethodOrThrow(Class.forName(str), str2, objArr);
        } catch (Throwable th) {
            throw wrapToRuntime(th);
        }
    }

    public static Object callStaticMethodOrThrow(Class cls, String str, Object... objArr) {
        return getDeclaredMethod(cls, str, getParameterTypes(objArr)).invoke(null, getParameters(objArr));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean compareClassLists(Class[] clsArr, Class[] clsArr2) {
        if (clsArr == 0) {
            return clsArr2 == null || clsArr2.length == 0;
        }
        if (clsArr2 == null) {
            return clsArr.length == 0;
        }
        if (clsArr.length != clsArr2.length) {
            return false;
        }
        for (int i7 = 0; i7 < clsArr.length; i7++) {
            if (!clsArr[i7].isAssignableFrom(clsArr2[i7])) {
                Map map = PRIMITIVE_MAP;
                if (!map.containsKey(clsArr[i7]) || !((Class) map.get(clsArr[i7])).equals(map.get(clsArr2[i7]))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static Method findMethodByName(Method[] methodArr, String str, Class[] clsArr) {
        if (str == null) {
            throw new NullPointerException("Method name must not be null.");
        }
        for (Method method : methodArr) {
            if (method.getName().equals(str) && compareClassLists(method.getParameterTypes(), clsArr)) {
                return method;
            }
        }
        return null;
    }

    public static Method getDeclaredMethod(Class cls, String str, Class... clsArr) throws NoSuchMethodException {
        Method methodFindMethodByName = findMethodByName(cls.getDeclaredMethods(), str, clsArr);
        if (methodFindMethodByName != null) {
            methodFindMethodByName.setAccessible(true);
            return methodFindMethodByName;
        }
        if (cls.getSuperclass() != null) {
            return getDeclaredMethod(cls.getSuperclass(), str, clsArr);
        }
        throw new NoSuchMethodException();
    }

    public static Object getDefaultValue(Class cls) {
        if (Integer.TYPE.equals(cls) || Integer.class.equals(cls) || Byte.TYPE.equals(cls) || Byte.class.equals(cls) || Short.TYPE.equals(cls) || Short.class.equals(cls) || Long.TYPE.equals(cls) || Long.class.equals(cls) || Double.TYPE.equals(cls) || Double.class.equals(cls) || Float.TYPE.equals(cls) || Float.class.equals(cls)) {
            return 0;
        }
        return (Boolean.TYPE.equals(cls) || Boolean.class.equals(cls)) ? Boolean.FALSE : (Character.TYPE.equals(cls) || Character.class.equals(cls)) ? (char) 0 : null;
    }

    public static Object getField(Object obj, String str) {
        try {
            return getFieldOrThrow(obj, str);
        } catch (Throwable th) {
            throw wrapToRuntime(th);
        }
    }

    public static Object getFieldOrThrow(Object obj, String str) throws NoSuchFieldException {
        Class<?> superclass = obj.getClass();
        Field declaredField = null;
        while (declaredField == null) {
            try {
                declaredField = superclass.getDeclaredField(str);
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                superclass = superclass.getSuperclass();
            }
            if (superclass == null) {
                throw new NoSuchFieldException();
            }
        }
        declaredField.setAccessible(true);
        return declaredField.get(obj);
    }

    public static Class[] getParameterTypes(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return null;
        }
        Class[] clsArr = new Class[objArr.length];
        for (int i7 = 0; i7 < objArr.length; i7++) {
            Object obj = objArr[i7];
            if (obj == null || !(obj instanceof JavaParam)) {
                clsArr[i7] = obj == null ? null : obj.getClass();
            } else {
                clsArr[i7] = ((JavaParam) obj).clazz;
            }
        }
        return clsArr;
    }

    public static Object[] getParameters(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return null;
        }
        Object[] objArr2 = new Object[objArr.length];
        for (int i7 = 0; i7 < objArr.length; i7++) {
            Object obj = objArr[i7];
            if (obj == null || !(obj instanceof JavaParam)) {
                objArr2[i7] = obj;
            } else {
                objArr2[i7] = ((JavaParam) obj).obj;
            }
        }
        return objArr2;
    }

    public static Object getStaticField(Class cls, String str) {
        try {
            return getStaticFieldOrThrow(cls, str);
        } catch (Throwable th) {
            throw wrapToRuntime(th);
        }
    }

    public static Object getStaticFieldOrThrow(Class cls, String str) throws NoSuchFieldException {
        Field declaredField = cls.getDeclaredField(str);
        declaredField.setAccessible(true);
        return declaredField.get(null);
    }

    public static Object newEmptyInstance(Class cls) {
        try {
            return newEmptyInstanceOrThrow(cls);
        } catch (Throwable th) {
            throw wrapToRuntime(th);
        }
    }

    public static Object newEmptyInstanceOrThrow(Class cls) {
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        if (declaredConstructors == null || declaredConstructors.length == 0) {
            throw new IllegalArgumentException(a.i(cls, "Can't get even one available constructor for "));
        }
        Constructor<?> constructor = declaredConstructors[0];
        constructor.setAccessible(true);
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        if (parameterTypes == null || parameterTypes.length == 0) {
            return constructor.newInstance(null);
        }
        Object[] objArr = new Object[parameterTypes.length];
        for (int i7 = 0; i7 < parameterTypes.length; i7++) {
            objArr[i7] = getDefaultValue(parameterTypes[i7]);
        }
        return constructor.newInstance(objArr);
    }

    public static Object newInstance(Class cls, Object... objArr) {
        try {
            return newInstanceOrThrow(cls, objArr);
        } catch (Throwable th) {
            throw wrapToRuntime(th);
        }
    }

    public static Object newInstanceOrThrow(Class cls, Object... objArr) {
        return cls.getConstructor(getParameterTypes(objArr)).newInstance(getParameters(objArr));
    }

    public static void setField(Object obj, String str, Object obj2) {
        try {
            setFieldOrThrow(obj, str, obj2);
        } catch (Throwable th) {
            throw wrapToRuntime(th);
        }
    }

    public static void setFieldOrThrow(Object obj, String str, Object obj2) throws IllegalAccessException, NoSuchFieldException {
        Class<?> superclass = obj.getClass();
        Field declaredField = null;
        while (declaredField == null) {
            try {
                declaredField = superclass.getDeclaredField(str);
            } catch (NoSuchFieldException unused) {
                superclass = superclass.getSuperclass();
            }
            if (superclass == null) {
                throw new NoSuchFieldException();
            }
        }
        declaredField.setAccessible(true);
        declaredField.set(obj, obj2);
    }

    public static void setStaticField(Class cls, String str, Object obj) {
        try {
            setStaticFieldOrThrow(cls, str, obj);
        } catch (Throwable th) {
            throw wrapToRuntime(th);
        }
    }

    public static void setStaticFieldOrThrow(Class cls, String str, Object obj) throws IllegalAccessException, NoSuchFieldException {
        Field declaredField = null;
        while (declaredField == null) {
            try {
                declaredField = cls.getDeclaredField(str);
            } catch (NoSuchFieldException unused) {
                cls = cls.getSuperclass();
            }
            if (cls == null) {
                throw new NoSuchFieldException();
            }
        }
        declaredField.setAccessible(true);
        declaredField.set(null, obj);
    }

    public static RuntimeException wrapToRuntime(Throwable th) {
        return th instanceof RuntimeException ? (RuntimeException) th : new RuntimeException(th);
    }

    public static Object callStaticMethodOrThrow(String str, String str2, Object... objArr) {
        return callStaticMethodOrThrow(Class.forName(str), str2, objArr);
    }

    public static Object getStaticField(String str, String str2) {
        try {
            return getStaticFieldOrThrow(str, str2);
        } catch (Throwable th) {
            throw wrapToRuntime(th);
        }
    }

    public static Object getStaticFieldOrThrow(String str, String str2) {
        return getStaticFieldOrThrow(Class.forName(str), str2);
    }

    public static Object newInstance(String str, Object... objArr) {
        try {
            return newInstanceOrThrow(str, objArr);
        } catch (Throwable th) {
            throw wrapToRuntime(th);
        }
    }

    public static Object newInstanceOrThrow(String str, Object... objArr) {
        return newInstanceOrThrow(Class.forName(str), getParameters(objArr));
    }
}
