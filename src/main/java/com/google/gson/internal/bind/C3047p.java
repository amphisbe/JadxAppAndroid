package com.google.gson.internal.bind;

import a.AbstractC0687a;
import g7.C3517a;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: renamed from: com.google.gson.internal.bind.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3047p extends AbstractC3044m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HashMap f20617e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Constructor f20618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f20619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f20620d;

    static {
        HashMap map = new HashMap();
        map.put(Byte.TYPE, (byte) 0);
        map.put(Short.TYPE, (short) 0);
        map.put(Integer.TYPE, 0);
        map.put(Long.TYPE, 0L);
        map.put(Float.TYPE, Float.valueOf(0.0f));
        map.put(Double.TYPE, Double.valueOf(0.0d));
        map.put(Character.TYPE, (char) 0);
        map.put(Boolean.TYPE, Boolean.FALSE);
        f20617e = map;
    }

    public C3047p(Class cls, C3046o c3046o) {
        super(c3046o);
        this.f20620d = new HashMap();
        AbstractC0687a abstractC0687a = e7.c.f31467a;
        Constructor constructorK = abstractC0687a.k(cls);
        this.f20618b = constructorK;
        e7.c.f(constructorK);
        String[] strArrL = abstractC0687a.l(cls);
        for (int i7 = 0; i7 < strArrL.length; i7++) {
            this.f20620d.put(strArrL[i7], Integer.valueOf(i7));
        }
        Class<?>[] parameterTypes = this.f20618b.getParameterTypes();
        this.f20619c = new Object[parameterTypes.length];
        for (int i9 = 0; i9 < parameterTypes.length; i9++) {
            this.f20619c[i9] = f20617e.get(parameterTypes[i9]);
        }
    }

    @Override // com.google.gson.internal.bind.AbstractC3044m
    public final Object a() {
        return (Object[]) this.f20619c.clone();
    }

    @Override // com.google.gson.internal.bind.AbstractC3044m
    public final Object b(Object obj) {
        Object[] objArr = (Object[]) obj;
        Constructor constructor = this.f20618b;
        try {
            return constructor.newInstance(objArr);
        } catch (IllegalAccessException e2) {
            AbstractC0687a abstractC0687a = e7.c.f31467a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.11.0). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e2);
        } catch (IllegalArgumentException e10) {
            e = e10;
            throw new RuntimeException("Failed to invoke constructor '" + e7.c.b(constructor) + "' with args " + Arrays.toString(objArr), e);
        } catch (InstantiationException e11) {
            e = e11;
            throw new RuntimeException("Failed to invoke constructor '" + e7.c.b(constructor) + "' with args " + Arrays.toString(objArr), e);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException("Failed to invoke constructor '" + e7.c.b(constructor) + "' with args " + Arrays.toString(objArr), e12.getCause());
        }
    }

    @Override // com.google.gson.internal.bind.AbstractC3044m
    public final void c(Object obj, C3517a c3517a, C3043l c3043l) {
        Object[] objArr = (Object[]) obj;
        HashMap map = this.f20620d;
        String str = c3043l.f20605c;
        Integer num = (Integer) map.get(str);
        if (num == null) {
            throw new IllegalStateException("Could not find the index in the constructor '" + e7.c.b(this.f20618b) + "' for field with name '" + str + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
        }
        int iIntValue = num.intValue();
        Object obj2 = c3043l.f20609g.read(c3517a);
        if (obj2 != null || !c3043l.f20610h) {
            objArr[iIntValue] = obj2;
        } else {
            StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("null is not allowed as value for record component '", str, "' of primitive type; at path ");
            sbK.append(c3517a.p());
            throw new com.google.gson.w(sbK.toString());
        }
    }
}
