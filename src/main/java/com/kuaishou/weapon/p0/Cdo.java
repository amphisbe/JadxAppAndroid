package com.kuaishou.weapon.p0;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.do, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public class Cdo {
    public static Field a(Object obj, String str) throws NoSuchFieldException {
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Field declaredField = superclass.getDeclaredField(str);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                return declaredField;
            } catch (Exception unused) {
            }
        }
        StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("Field ", str, " not found in ");
        sbK.append(obj.getClass());
        throw new NoSuchFieldException(sbK.toString());
    }

    public static Field b(Object obj, String str) throws NoSuchFieldException {
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Field declaredField = superclass.getDeclaredField(str);
                Field declaredField2 = Field.class.getDeclaredField("modifiers");
                declaredField2.setAccessible(true);
                declaredField2.setInt(declaredField, declaredField.getModifiers() & (-17));
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                return declaredField;
            } catch (Exception unused) {
            }
        }
        StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("Field ", str, " not found in ");
        sbK.append(obj.getClass());
        throw new NoSuchFieldException(sbK.toString());
    }

    public static Method a(Object obj, String str, Class<?>... clsArr) throws NoSuchMethodException {
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Method declaredMethod = superclass.getDeclaredMethod(str, clsArr);
                if (!declaredMethod.isAccessible()) {
                    declaredMethod.setAccessible(true);
                }
                return declaredMethod;
            } catch (NoSuchMethodException unused) {
            }
        }
        StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("Method ", str, " with parameters ");
        sbK.append(Arrays.asList(clsArr));
        sbK.append(" not found in ");
        sbK.append(obj.getClass());
        throw new NoSuchMethodException(sbK.toString());
    }
}
