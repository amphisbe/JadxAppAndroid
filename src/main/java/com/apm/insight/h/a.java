package com.apm.insight.h;

import android.util.Log;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<Class<?>, Class<?>> f13038a;

    /* JADX INFO: renamed from: com.apm.insight.h.a$a, reason: collision with other inner class name */
    public static class C0013a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<? extends T> f13039a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final T f13040b;
    }

    static {
        HashMap map = new HashMap();
        f13038a = map;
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

    public static <T> T a(String str, String str2, Object... objArr) {
        Method method;
        Class<?>[] parameterTypes;
        try {
            Class<?> cls = Class.forName(str);
            Class<?>[] clsArr = new Class[4];
            for (int i7 = 0; i7 < 4; i7++) {
                Object obj = objArr[i7];
                clsArr[i7] = (obj == null || !(obj instanceof C0013a)) ? obj == null ? null : obj.getClass() : ((C0013a) obj).f13039a;
            }
            while (true) {
                Method[] declaredMethods = cls.getDeclaredMethods();
                int length = declaredMethods.length;
                int i9 = 0;
                while (true) {
                    if (i9 >= length) {
                        method = null;
                        break;
                    }
                    method = declaredMethods[i9];
                    if (method.getName().equals(str2) && (parameterTypes = method.getParameterTypes()) != null && parameterTypes.length == 4) {
                        for (int i10 = 0; i10 < parameterTypes.length; i10++) {
                            if (!parameterTypes[i10].isAssignableFrom(clsArr[i10])) {
                                Map<Class<?>, Class<?>> map = f13038a;
                                if (map.containsKey(parameterTypes[i10]) && map.get(parameterTypes[i10]).equals(map.get(clsArr[i10]))) {
                                }
                            }
                        }
                        break;
                    }
                    i9++;
                }
                if (method != null) {
                    method.setAccessible(true);
                    Object[] objArr2 = new Object[4];
                    for (int i11 = 0; i11 < 4; i11++) {
                        Object obj2 = objArr[i11];
                        if (obj2 == null || !(obj2 instanceof C0013a)) {
                            objArr2[i11] = obj2;
                        } else {
                            objArr2[i11] = ((C0013a) obj2).f13040b;
                        }
                    }
                    return (T) method.invoke(null, objArr2);
                }
                if (cls.getSuperclass() == null) {
                    throw new NoSuchMethodException();
                }
                cls = cls.getSuperclass();
            }
        } catch (Exception e2) {
            Log.w("JavaCalls", AbstractC4549a.h("Meet exception when call Method '", str2, "' in ", str), e2);
            return null;
        }
    }
}
