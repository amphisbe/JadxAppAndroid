package w2;

import Ab.c;
import Ba.m;
import Ba.n;
import C.h;
import Eb.G;
import Eb.U;
import Eb.l0;
import Ia.b;
import J4.d;
import J9.j;
import K9.AbstractC0528l;
import K9.q;
import K9.r;
import La.i;
import M.G0;
import Na.f;
import Pa.e;
import W9.l;
import Xa.w;
import Za.AbstractC0664c;
import Za.AbstractC0685y;
import Za.B;
import Za.c0;
import a5.AbstractC0702b;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.EditText;
import androidx.transition.K;
import com.facebook.C;
import com.facebook.C1135a;
import com.facebook.v;
import com.kuaishou.weapon.p0.am;
import ea.B0;
import ha.k;
import ha.o;
import ja.C3716d;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import ka.C3788C;
import ka.InterfaceC3800O;
import ka.InterfaceC3809d;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import ka.InterfaceC3816k;
import ka.InterfaceC3817l;
import ka.V;
import ka.X;
import ka.Z;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import mb.u;
import n.P0;
import na.C4082t;
import pa.AbstractC4228d;
import qa.AbstractC4285c;
import sa.EnumC4419c;
import y2.g;

/* JADX INFO: renamed from: w2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4550a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f38449a = true;

    public static void A(ViewGroup viewGroup, boolean z3) {
        if (Build.VERSION.SDK_INT >= 29) {
            K.b(viewGroup, z3);
        } else if (f38449a) {
            try {
                K.b(viewGroup, z3);
            } catch (NoSuchMethodError unused) {
                f38449a = false;
            }
        }
    }

    public static final Class B(AbstractC0685y abstractC0685y) {
        Class clsC = C(abstractC0685y.h0().d());
        if (clsC == null) {
            return null;
        }
        if (!c0.e(abstractC0685y)) {
            return clsC;
        }
        B bI = i.i(abstractC0685y);
        if (bI == null || c0.e(bI) || ha.i.F(bI)) {
            return null;
        }
        return clsC;
    }

    public static final Class C(InterfaceC3817l interfaceC3817l) {
        if (!(interfaceC3817l instanceof InterfaceC3811f) || !i.b(interfaceC3817l)) {
            return null;
        }
        InterfaceC3811f interfaceC3811f = (InterfaceC3811f) interfaceC3817l;
        Class clsK = B0.k(interfaceC3811f);
        if (clsK != null) {
            return clsK;
        }
        throw new V9.a("Class object for the class " + interfaceC3811f.getName() + " cannot be found (classId=" + e.f((InterfaceC3814i) interfaceC3817l) + ')');
    }

    public static /* synthetic */ void a(int i7) {
        Object[] objArr = new Object[3];
        if (i7 == 1 || i7 == 2) {
            objArr[0] = "companionObject";
        } else if (i7 != 3) {
            objArr[0] = "propertyDescriptor";
        } else {
            objArr[0] = "memberDescriptor";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/DescriptorsJvmAbiUtil";
        if (i7 == 1) {
            objArr[2] = "isClassCompanionObjectWithBackingFieldsInOuter";
        } else if (i7 == 2) {
            objArr[2] = "isMappedIntrinsicCompanionObject";
        } else if (i7 != 3) {
            objArr[2] = "isPropertyWithBackingFieldInOuterClass";
        } else {
            objArr[2] = "hasJvmFieldAnnotation";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static final G b(c valueSerializer) {
        l0 keySerializer = l0.f2514a;
        Intrinsics.checkNotNullParameter(keySerializer, "keySerializer");
        Intrinsics.checkNotNullParameter(valueSerializer, "valueSerializer");
        return new G(keySerializer, valueSerializer, 1);
    }

    public static void c(StringBuilder sb2, Object obj, l lVar) {
        Intrinsics.checkNotNullParameter(sb2, "<this>");
        if (lVar != null) {
            sb2.append((CharSequence) lVar.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb2.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb2.append(((Character) obj).charValue());
        } else {
            sb2.append((CharSequence) obj.toString());
        }
    }

    public static C d(String str, C1135a c1135a, String str2) {
        String str3;
        int i7 = 1;
        Intrinsics.checkNotNullParameter("app_indexing", "requestType");
        if (str == null) {
            return null;
        }
        String str4 = C.j;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str5 = String.format(Locale.US, "%s/app_indexing", Arrays.copyOf(new Object[]{str2}, 1));
        Intrinsics.checkNotNullExpressionValue(str5, "java.lang.String.format(locale, format, *args)");
        C cL = Rb.c.L(c1135a, str5, null, null);
        Bundle bundle = cL.f19389d;
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString("tree", str);
        Context contextA = v.a();
        try {
            str3 = contextA.getPackageManager().getPackageInfo(contextA.getPackageName(), 0).versionName;
            Intrinsics.checkNotNullExpressionValue(str3, "{\n      val packageInfo = context.packageManager.getPackageInfo(context.packageName, 0)\n      packageInfo.versionName\n    }");
        } catch (PackageManager.NameNotFoundException unused) {
            str3 = "";
        }
        bundle.putString("app_version", str3);
        bundle.putString("platform", "android");
        bundle.putString("request_type", "app_indexing");
        if (Intrinsics.areEqual("app_indexing", "app_indexing")) {
            bundle.putString("device_session_id", d.a());
        }
        Intrinsics.checkNotNullParameter(bundle, "<set-?>");
        cL.f19389d = bundle;
        cL.j(new I4.c(i7));
        return cL;
    }

    /* JADX WARN: Type inference failed for: r6v12, types: [J9.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v8, types: [J9.g, java.lang.Object] */
    public static f e(Class cls) {
        int i7 = 0;
        while (cls.isArray()) {
            i7++;
            cls = cls.getComponentType();
        }
        if (!cls.isPrimitive()) {
            b bVarA = AbstractC4285c.a(cls);
            String str = C3716d.f33449a;
            Ia.c fqName = bVarA.a();
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            b bVar = (b) C3716d.f33456h.get(fqName.i());
            if (bVar != null) {
                bVarA = bVar;
            }
            return new f(bVarA, i7);
        }
        if (Intrinsics.areEqual(cls, Void.TYPE)) {
            Ia.c topLevelFqName = o.f32893d.g();
            Intrinsics.checkNotNullExpressionValue(topLevelFqName, "toSafe(...)");
            Intrinsics.checkNotNullParameter(topLevelFqName, "topLevelFqName");
            Ia.c cVarE = topLevelFqName.e();
            return new f(new b(cVarE, com.mbridge.msdk.video.bt.component.e.c(cVarE, "parent(...)", topLevelFqName, "shortName(...)")), i7);
        }
        k kVarD = Qa.c.b(cls.getName()).d();
        Intrinsics.checkNotNullExpressionValue(kVarD, "getPrimitiveType(...)");
        if (i7 > 0) {
            Object value = kVarD.f32854d.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            Ia.c topLevelFqName2 = (Ia.c) value;
            Intrinsics.checkNotNullParameter(topLevelFqName2, "topLevelFqName");
            Ia.c cVarE2 = topLevelFqName2.e();
            return new f(new b(cVarE2, com.mbridge.msdk.video.bt.component.e.c(cVarE2, "parent(...)", topLevelFqName2, "shortName(...)")), i7 - 1);
        }
        Object value2 = kVarD.f32853c.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        Ia.c topLevelFqName3 = (Ia.c) value2;
        Intrinsics.checkNotNullParameter(topLevelFqName3, "topLevelFqName");
        Ia.c cVarE3 = topLevelFqName3.e();
        return new f(new b(cVarE3, com.mbridge.msdk.video.bt.component.e.c(cVarE3, "parent(...)", topLevelFqName3, "shortName(...)")), i7);
    }

    public static final Object f(Object obj, InterfaceC3809d descriptor) {
        AbstractC0685y abstractC0685yQ;
        Class clsB;
        Method methodR;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return (((descriptor instanceof InterfaceC3800O) && i.e((Z) descriptor)) || (abstractC0685yQ = q(descriptor)) == null || (clsB = B(abstractC0685yQ)) == null || (methodR = r(clsB, descriptor)) == null) ? obj : methodR.invoke(obj, null);
    }

    public static final void g(InterfaceC3811f interfaceC3811f, LinkedHashSet linkedHashSet, Sa.o oVar, boolean z3) {
        for (InterfaceC3817l interfaceC3817l : AbstractC0702b.r(oVar, Sa.f.f7347o, 2)) {
            if (interfaceC3817l instanceof InterfaceC3811f) {
                InterfaceC3811f interfaceC3811fF0 = (InterfaceC3811f) interfaceC3817l;
                if (interfaceC3811fF0.W()) {
                    Ia.f name = interfaceC3811fF0.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    InterfaceC3814i interfaceC3814iG = oVar.g(name, EnumC4419c.f37290d);
                    interfaceC3811fF0 = interfaceC3814iG instanceof InterfaceC3811f ? (InterfaceC3811f) interfaceC3814iG : interfaceC3814iG instanceof V ? ((w) ((V) interfaceC3814iG)).F0() : null;
                }
                if (interfaceC3811fF0 == null) {
                    continue;
                } else {
                    if (interfaceC3811f == null) {
                        La.e.a(27);
                        throw null;
                    }
                    int i7 = La.e.f5410a;
                    Iterator it = interfaceC3811fF0.l().e().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (La.e.p((AbstractC0685y) it.next(), interfaceC3811f.a())) {
                                linkedHashSet.add(interfaceC3811fF0);
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (z3) {
                        Sa.o oVarH = interfaceC3811fF0.H();
                        Intrinsics.checkNotNullExpressionValue(oVarH, "getUnsubstitutedInnerClassesScope(...)");
                        g(interfaceC3811f, linkedHashSet, oVarH, z3);
                    }
                }
            }
        }
    }

    public static final long h(InputStream inputStream, OutputStream out, int i7) throws IOException {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        byte[] bArr = new byte[i7];
        int i9 = inputStream.read(bArr);
        long j = 0;
        while (i9 >= 0) {
            out.write(bArr, 0, i9);
            j += (long) i9;
            i9 = inputStream.read(bArr);
        }
        return j;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final fa.InterfaceC3487g i(fa.InterfaceC3487g r3, ka.InterfaceC3827v r4, boolean r5) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r0 = La.i.a(r4)
            if (r0 != 0) goto L9c
            java.util.List r0 = r4.g0()
            java.lang.String r1 = "getContextReceiverParameters(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r1 = r0 instanceof java.util.Collection
            java.lang.String r2 = "getType(...)"
            if (r1 == 0) goto L2b
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L2b
            goto L49
        L2b:
            java.util.Iterator r0 = r0.iterator()
        L2f:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L49
            java.lang.Object r1 = r0.next()
            na.t r1 = (na.C4082t) r1
            Za.y r1 = r1.getType()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            boolean r1 = La.i.g(r1)
            if (r1 == 0) goto L2f
            goto L9c
        L49:
            java.util.List r0 = r4.w()
            java.lang.String r1 = "getValueParameters(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r1 = r0 instanceof java.util.Collection
            if (r1 == 0) goto L62
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L62
            goto L82
        L62:
            java.util.Iterator r0 = r0.iterator()
        L66:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L82
            java.lang.Object r1 = r0.next()
            na.Q r1 = (na.C4061Q) r1
            na.S r1 = (na.AbstractC4062S) r1
            Za.y r1 = r1.getType()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            boolean r1 = La.i.g(r1)
            if (r1 == 0) goto L66
            goto L9c
        L82:
            Za.y r0 = r4.getReturnType()
            r1 = 1
            if (r0 == 0) goto L90
            boolean r0 = La.i.c(r0)
            if (r0 != r1) goto L90
            goto L9c
        L90:
            Za.y r0 = q(r4)
            if (r0 == 0) goto La2
            boolean r0 = La.i.g(r0)
            if (r0 != r1) goto La2
        L9c:
            fa.D r0 = new fa.D
            r0.<init>(r3, r4, r5)
            r3 = r0
        La2:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.AbstractC4550a.i(fa.g, ka.v, boolean):fa.g");
    }

    public static InvocationHandler j() {
        ClassLoader classLoader;
        if (Build.VERSION.SDK_INT >= 28) {
            classLoader = R1.k.b();
        } else {
            try {
                Method declaredMethod = WebView.class.getDeclaredMethod("getFactory", null);
                declaredMethod.setAccessible(true);
                classLoader = declaredMethod.invoke(null, null).getClass().getClassLoader();
            } catch (IllegalAccessException e2) {
                throw new RuntimeException(e2);
            } catch (NoSuchMethodException e10) {
                throw new RuntimeException(e10);
            } catch (InvocationTargetException e11) {
                throw new RuntimeException(e11);
            }
        }
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, classLoader).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null);
    }

    public static ColorStateList k(Context context, a2.f fVar, int i7) {
        int resourceId;
        ColorStateList colorStateList;
        TypedArray typedArray = (TypedArray) fVar.f9077c;
        return (!typedArray.hasValue(i7) || (resourceId = typedArray.getResourceId(i7, 0)) == 0 || (colorStateList = h.getColorStateList(context, resourceId)) == null) ? fVar.r(i7) : colorStateList;
    }

    public static ColorStateList l(Context context, TypedArray typedArray, int i7) {
        int resourceId;
        ColorStateList colorStateList;
        return (!typedArray.hasValue(i7) || (resourceId = typedArray.getResourceId(i7, 0)) == 0 || (colorStateList = h.getColorStateList(context, resourceId)) == null) ? typedArray.getColorStateList(i7) : colorStateList;
    }

    public static ColorStateList m(Drawable drawable) {
        if (drawable instanceof ColorDrawable) {
            return ColorStateList.valueOf(((ColorDrawable) drawable).getColor());
        }
        if (Build.VERSION.SDK_INT < 29 || !G0.x(drawable)) {
            return null;
        }
        return G0.k(drawable).getColorStateList();
    }

    public static int n(Context context, TypedArray typedArray, int i7, int i9) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i7, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i7, i9);
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, i9);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    public static Drawable o(Context context, int i7) {
        return P0.b().c(context, i7);
    }

    public static Drawable p(Context context, TypedArray typedArray, int i7) {
        int resourceId;
        Drawable drawableO;
        return (!typedArray.hasValue(i7) || (resourceId = typedArray.getResourceId(i7, 0)) == 0 || (drawableO = o(context, resourceId)) == null) ? typedArray.getDrawable(i7) : drawableO;
    }

    public static final AbstractC0685y q(InterfaceC3809d interfaceC3809d) {
        C4082t c4082tC = interfaceC3809d.C();
        C4082t c4082tZ = interfaceC3809d.z();
        if (c4082tC != null) {
            return c4082tC.getType();
        }
        if (c4082tZ != null) {
            if (interfaceC3809d instanceof InterfaceC3816k) {
                return c4082tZ.getType();
            }
            InterfaceC3817l interfaceC3817lD = interfaceC3809d.d();
            InterfaceC3811f interfaceC3811f = interfaceC3817lD instanceof InterfaceC3811f ? (InterfaceC3811f) interfaceC3817lD : null;
            if (interfaceC3811f != null) {
                return interfaceC3811f.f();
            }
        }
        return null;
    }

    public static final Method r(Class cls, InterfaceC3809d descriptor) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        try {
            return cls.getDeclaredMethod("unbox-impl", null);
        } catch (NoSuchMethodException unused) {
            throw new V9.a("No unbox method found in inline class: " + cls + " (calling " + descriptor + ')');
        }
    }

    public static final ArrayList s(B type) {
        Intrinsics.checkNotNullParameter(type, "type");
        ArrayList arrayListT = t(AbstractC0664c.b(type));
        if (arrayListT == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(q.k0(arrayListT, 10));
        Iterator it = arrayListT.iterator();
        while (it.hasNext()) {
            arrayList.add("unbox-impl-" + ((String) it.next()));
        }
        InterfaceC3814i interfaceC3814iD = type.h0().d();
        Intrinsics.checkNotNull(interfaceC3814iD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        Class clsK = B0.k((InterfaceC3811f) interfaceC3814iD);
        Intrinsics.checkNotNull(clsK);
        ArrayList arrayList2 = new ArrayList(q.k0(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(clsK.getDeclaredMethod((String) it2.next(), null));
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    public static final ArrayList t(B b8) {
        ?? X9;
        ArrayList arrayList = null;
        if (i.h(b8)) {
            InterfaceC3814i interfaceC3814iD = b8.h0().d();
            Intrinsics.checkNotNull(interfaceC3814iD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            InterfaceC3811f interfaceC3811f = (InterfaceC3811f) interfaceC3814iD;
            int i7 = e.f6396a;
            X xI = interfaceC3811f != null ? interfaceC3811f.I() : null;
            C3788C c3788c = xI instanceof C3788C ? (C3788C) xI : null;
            Intrinsics.checkNotNull(c3788c);
            ArrayList<j> arrayList2 = c3788c.f33967a;
            arrayList = new ArrayList();
            for (j jVar : arrayList2) {
                Ia.f fVar = (Ia.f) jVar.f4471a;
                ArrayList arrayListT = t((B) jVar.f4472b);
                if (arrayListT != null) {
                    X9 = new ArrayList(q.k0(arrayListT, 10));
                    Iterator it = arrayListT.iterator();
                    while (it.hasNext()) {
                        X9.add(fVar.c() + '-' + ((String) it.next()));
                    }
                } else {
                    X9 = Yb.l.X(fVar.c());
                }
                r.o0((Iterable) X9, arrayList);
            }
        }
        return arrayList;
    }

    public static final c u(c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        return cVar.getDescriptor().b() ? cVar : new U(cVar);
    }

    public static boolean v(EditText editText) {
        return editText.getInputType() != 0;
    }

    public static boolean w(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    public static boolean x(Application context) {
        NetworkCapabilities networkCapabilities;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces != null) {
                ArrayList list = Collections.list(networkInterfaces);
                Intrinsics.checkNotNullExpressionValue(list, "list(...)");
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String name = ((NetworkInterface) it.next()).getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                    String lowerCase = name.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (!u.F(lowerCase, am.f21052a, false) && !u.F(lowerCase, "tap", false) && !u.F(lowerCase, "vpn", false)) {
                    }
                    g.a("isProxy: 检测到VPN网络接口");
                    return true;
                }
            }
            Object systemService = context.getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) != null && networkCapabilities.hasTransport(4)) {
                g.a("isProxy: 检测到VPN");
                return true;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return false;
    }

    public static void y(m mVar, Annotation annotation, Class cls) {
        Iterator it = ArrayIteratorKt.iterator(cls.getDeclaredMethods());
        while (it.hasNext()) {
            Method method = (Method) it.next();
            try {
                Object objInvoke = method.invoke(annotation, null);
                Intrinsics.checkNotNull(objInvoke);
                Ia.f fVarE = Ia.f.e(method.getName());
                Intrinsics.checkNotNullExpressionValue(fVarE, "identifier(...)");
                Class<?> enclosingClass = objInvoke.getClass();
                if (Intrinsics.areEqual(enclosingClass, Class.class)) {
                    Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type java.lang.Class<*>");
                    mVar.m(fVarE, e((Class) objInvoke));
                } else if (AbstractC4228d.f36095a.contains(enclosingClass)) {
                    mVar.s(fVarE, objInvoke);
                } else if (AbstractC4285c.e(enclosingClass)) {
                    if (!enclosingClass.isEnum()) {
                        enclosingClass = enclosingClass.getEnclosingClass();
                    }
                    Intrinsics.checkNotNull(enclosingClass);
                    b bVarA = AbstractC4285c.a(enclosingClass);
                    Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Enum<*>");
                    Ia.f fVarE2 = Ia.f.e(((Enum) objInvoke).name());
                    Intrinsics.checkNotNullExpressionValue(fVarE2, "identifier(...)");
                    mVar.u(fVarE, bVarA, fVarE2);
                } else if (Annotation.class.isAssignableFrom(enclosingClass)) {
                    Class<?>[] interfaces = enclosingClass.getInterfaces();
                    Intrinsics.checkNotNullExpressionValue(interfaces, "getInterfaces(...)");
                    Class cls2 = (Class) AbstractC0528l.D0(interfaces);
                    Intrinsics.checkNotNull(cls2);
                    m mVarK = mVar.k(AbstractC4285c.a(cls2), fVarE);
                    if (mVarK != null) {
                        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Annotation");
                        y(mVarK, (Annotation) objInvoke, cls2);
                    }
                } else {
                    if (!enclosingClass.isArray()) {
                        throw new UnsupportedOperationException("Unsupported annotation argument value (" + enclosingClass + "): " + objInvoke);
                    }
                    n nVarJ = mVar.j(fVarE);
                    if (nVarJ != null) {
                        Class<?> componentType = enclosingClass.getComponentType();
                        int i7 = 0;
                        if (componentType.isEnum()) {
                            Intrinsics.checkNotNull(componentType);
                            b bVarA2 = AbstractC4285c.a(componentType);
                            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
                            Object[] objArr = (Object[]) objInvoke;
                            int length = objArr.length;
                            while (i7 < length) {
                                Object obj = objArr[i7];
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Enum<*>");
                                Ia.f fVarE3 = Ia.f.e(((Enum) obj).name());
                                Intrinsics.checkNotNullExpressionValue(fVarE3, "identifier(...)");
                                nVarJ.m0(bVarA2, fVarE3);
                                i7++;
                            }
                        } else if (Intrinsics.areEqual(componentType, Class.class)) {
                            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
                            Object[] objArr2 = (Object[]) objInvoke;
                            int length2 = objArr2.length;
                            while (i7 < length2) {
                                Object obj2 = objArr2[i7];
                                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type java.lang.Class<*>");
                                nVarJ.c0(e((Class) obj2));
                                i7++;
                            }
                        } else if (Annotation.class.isAssignableFrom(componentType)) {
                            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
                            Object[] objArr3 = (Object[]) objInvoke;
                            int length3 = objArr3.length;
                            while (i7 < length3) {
                                Object obj3 = objArr3[i7];
                                Intrinsics.checkNotNull(componentType);
                                m mVarZ = nVarJ.Z(AbstractC4285c.a(componentType));
                                if (mVarZ != null) {
                                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Annotation");
                                    y(mVarZ, (Annotation) obj3, componentType);
                                }
                                i7++;
                            }
                        } else {
                            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
                            Object[] objArr4 = (Object[]) objInvoke;
                            int length4 = objArr4.length;
                            while (i7 < length4) {
                                nVarJ.b0(objArr4[i7]);
                                i7++;
                            }
                        }
                        nVarJ.i();
                    }
                }
            } catch (IllegalAccessException unused) {
            }
        }
        mVar.i();
    }

    public static final void z(StringCompanionObject stringCompanionObject) {
        Intrinsics.checkNotNullParameter(stringCompanionObject, "<this>");
        l0 l0Var = l0.f2514a;
    }
}
