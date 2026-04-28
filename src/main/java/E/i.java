package E;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class i extends android.support.v4.media.session.a {
    public static Class j = null;
    public static Constructor k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Method f2039l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static Method f2040m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static boolean f2041n = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class f2042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Constructor f2043d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Method f2044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Method f2045f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Method f2046g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Method f2047h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Method f2048i;

    public i() throws NoSuchMethodException {
        Method methodE0;
        Constructor<?> constructor;
        Method methodD0;
        Method method;
        Method method2;
        Method method3;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            methodD0 = d0(cls2);
            Class cls3 = Integer.TYPE;
            method = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method2 = cls2.getMethod("freeze", null);
            method3 = cls2.getMethod("abortCreation", null);
            methodE0 = e0(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e2) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e2.getClass().getName()), e2);
            methodE0 = null;
            constructor = null;
            methodD0 = null;
            method = null;
            method2 = null;
            method3 = null;
        }
        this.f2042c = cls;
        this.f2043d = constructor;
        this.f2044e = methodD0;
        this.f2045f = method;
        this.f2046g = method2;
        this.f2047h = method3;
        this.f2048i = methodE0;
    }

    public static boolean X(String str, boolean z3, int i7, Object obj) throws NoSuchMethodException {
        a0();
        try {
            return ((Boolean) f2039l.invoke(obj, str, Integer.valueOf(i7), Boolean.valueOf(z3))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static void a0() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (f2041n) {
            return;
        }
        f2041n = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e2) {
            Log.e("TypefaceCompatApi21Impl", e2.getClass().getName(), e2);
            method = null;
            cls = null;
            method2 = null;
        }
        k = constructor;
        j = cls;
        f2039l = method2;
        f2040m = method;
    }

    public static Method d0(Class cls) {
        Class cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    public final void V(Object obj) {
        try {
            this.f2047h.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public final boolean W(Context context, Object obj, String str, int i7, int i9, int i10, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f2044e.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i7), Integer.valueOf(i9), Integer.valueOf(i10), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface Y(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f2042c, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f2048i.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean Z(Object obj) {
        try {
            return ((Boolean) this.f2046g.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final boolean b0() {
        Method method = this.f2044e;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return method != null;
    }

    public final Object c0() {
        try {
            return this.f2043d.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    public Method e0(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    @Override // android.support.v4.media.session.a
    public final Typeface n(Context context, D.f fVar, Resources resources, int i7) throws NoSuchMethodException {
        if (b0()) {
            Object objC0 = c0();
            if (objC0 == null) {
                return null;
            }
            for (D.g gVar : fVar.f1113a) {
                if (!W(context, objC0, gVar.f1114a, gVar.f1118e, gVar.f1115b, gVar.f1116c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(gVar.f1117d))) {
                    V(objC0);
                    return null;
                }
            }
            if (Z(objC0)) {
                return Y(objC0);
            }
            return null;
        }
        a0();
        try {
            Object objNewInstance = k.newInstance(null);
            for (D.g gVar2 : fVar.f1113a) {
                File fileB = S3.b.B(context);
                if (fileB == null) {
                    return null;
                }
                try {
                    if (S3.b.o(fileB, resources, gVar2.f1119f)) {
                        if (X(fileB.getPath(), gVar2.f1116c, gVar2.f1115b, objNewInstance)) {
                            fileB.delete();
                        }
                    }
                } catch (RuntimeException unused) {
                } catch (Throwable th) {
                    fileB.delete();
                    throw th;
                }
                fileB.delete();
                return null;
            }
            a0();
            try {
                Object objNewInstance2 = Array.newInstance((Class<?>) j, 1);
                Array.set(objNewInstance2, 0, objNewInstance);
                return (Typeface) f2040m.invoke(null, objNewInstance2);
            } catch (IllegalAccessException | InvocationTargetException e2) {
                throw new RuntimeException(e2);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // android.support.v4.media.session.a
    public final Typeface o(Context context, J.g[] gVarArr, int i7) {
        Typeface typefaceY;
        boolean zBooleanValue;
        if (gVarArr.length < 1) {
            return null;
        }
        if (!b0()) {
            J.g gVarR = r(gVarArr, i7);
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(gVarR.f4177a, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(gVarR.f4179c).setItalic(gVarR.f4180d).build();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceBuild;
                } finally {
                }
            } catch (IOException unused) {
                return null;
            }
        }
        HashMap map = new HashMap();
        for (J.g gVar : gVarArr) {
            if (gVar.f4181e == 0) {
                Uri uri = gVar.f4177a;
                if (!map.containsKey(uri)) {
                    map.put(uri, S3.b.G(context, uri));
                }
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
        Object objC0 = c0();
        if (objC0 == null) {
            return null;
        }
        int length = gVarArr.length;
        int i9 = 0;
        boolean z3 = false;
        while (i9 < length) {
            J.g gVar2 = gVarArr[i9];
            ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(gVar2.f4177a);
            if (byteBuffer != null) {
                try {
                    zBooleanValue = ((Boolean) this.f2045f.invoke(objC0, byteBuffer, Integer.valueOf(gVar2.f4178b), null, Integer.valueOf(gVar2.f4179c), Integer.valueOf(gVar2.f4180d ? 1 : 0))).booleanValue();
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                    zBooleanValue = false;
                }
                if (!zBooleanValue) {
                    V(objC0);
                    return null;
                }
                z3 = true;
            }
            i9++;
            z3 = z3;
        }
        if (!z3) {
            V(objC0);
            return null;
        }
        if (Z(objC0) && (typefaceY = Y(objC0)) != null) {
            return Typeface.create(typefaceY, i7);
        }
        return null;
    }

    @Override // android.support.v4.media.session.a
    public final Typeface q(Context context, Resources resources, int i7, String str, int i9) {
        if (!b0()) {
            return super.q(context, resources, i7, str, i9);
        }
        Object objC0 = c0();
        if (objC0 == null) {
            return null;
        }
        if (!W(context, objC0, str, 0, -1, -1, null)) {
            V(objC0);
            return null;
        }
        if (Z(objC0)) {
            return Y(objC0);
        }
        return null;
    }
}
