package com.kwai.network.a;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class j7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map<Class<?>, Class<?>> f22419a;

    public static class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<? extends T> f22420a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final T f22421b;
    }

    static {
        HashMap map = new HashMap();
        f22419a = map;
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

    public static Class<?>[] a(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return null;
        }
        Class<?>[] clsArr = new Class[objArr.length];
        for (int i7 = 0; i7 < objArr.length; i7++) {
            Object obj = objArr[i7];
            if (obj == null || !(obj instanceof a)) {
                clsArr[i7] = obj == null ? null : obj.getClass();
            } else {
                clsArr[i7] = ((a) obj).f22420a;
            }
        }
        return clsArr;
    }

    public static <T> T b(Class<?> cls, String str, Object... objArr) {
        return (T) a(cls, str, a(objArr)).invoke(null, b(objArr));
    }

    public static <T> T a(Object obj, String str, Object... objArr) {
        try {
            return (T) a(obj.getClass(), str, a(objArr)).invoke(obj, b(objArr));
        } catch (Throwable th) {
            gc.a(th);
            return null;
        }
    }

    public static Object[] b(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return null;
        }
        Object[] objArr2 = new Object[objArr.length];
        for (int i7 = 0; i7 < objArr.length; i7++) {
            Object obj = objArr[i7];
            if (obj == null || !(obj instanceof a)) {
                objArr2[i7] = obj;
            } else {
                objArr2[i7] = ((a) obj).f22421b;
            }
        }
        return objArr2;
    }

    public static <T> T a(Class<?> cls, String str, Object... objArr) {
        try {
            return (T) b(cls, str, objArr);
        } catch (Throwable th) {
            gc.a(th);
            return null;
        }
    }

    public static <T> T a(String str, String str2, Object... objArr) {
        try {
            return (T) b(Class.forName(str), str2, objArr);
        } catch (Throwable th) {
            gc.a(th);
            return null;
        }
    }

    public static Method a(Class<?> cls, String str, Class<?>... clsArr) throws NoSuchMethodException {
        Method method;
        Method[] declaredMethods = cls.getDeclaredMethods();
        C3139f.a(str, "");
        int length = declaredMethods.length;
        int i7 = 0;
        loop0: while (true) {
            if (i7 >= length) {
                method = null;
                break;
            }
            method = declaredMethods[i7];
            if (method.getName().equals(str)) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes == null) {
                    if (clsArr == null || clsArr.length == 0) {
                        break;
                    }
                } else if (clsArr == null) {
                    if (parameterTypes.length == 0) {
                        break;
                    }
                } else {
                    if (parameterTypes.length == clsArr.length) {
                        for (int i9 = 0; i9 < parameterTypes.length; i9++) {
                            if (!parameterTypes[i9].isAssignableFrom(clsArr[i9])) {
                                Map<Class<?>, Class<?>> map = f22419a;
                                if (!map.containsKey(parameterTypes[i9]) || !map.get(parameterTypes[i9]).equals(map.get(clsArr[i9]))) {
                                    break;
                                }
                            }
                        }
                        break loop0;
                    }
                    continue;
                }
            }
            i7++;
        }
        if (method != null) {
            method.setAccessible(true);
            return method;
        }
        if (cls.getSuperclass() != null) {
            return a((Class<?>) cls.getSuperclass(), str, clsArr);
        }
        throw new NoSuchMethodException();
    }

    public static <T> T a(Object obj, String str) {
        try {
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
            return (T) declaredField.get(obj);
        } catch (Throwable th) {
            gc.a(th);
            return null;
        }
    }
}
