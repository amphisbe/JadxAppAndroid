package Yb;

import Eb.b0;
import Fb.q;
import Fb.z;
import Pb.d0;
import Sa.o;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.applovin.impl.N;
import com.facebook.C;
import com.facebook.internal.L;
import com.facebook.v;
import dc.A;
import dc.C3337h;
import dc.C3340k;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import ka.InterfaceC3792G;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import ka.InterfaceC3817l;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import m.AbstractC3879d;
import mb.AbstractC3930a;
import na.C4084v;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import qb.EnumC4291a;
import qb.u;
import sa.EnumC4419c;
import w1.AbstractC4549a;
import y0.AbstractC4653o;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d implements Db.c, Db.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f8697a = true;

    public static qb.j F(int i7, int i9, EnumC4291a enumC4291a) {
        qb.j uVar;
        if ((i9 & 2) != 0) {
            enumC4291a = EnumC4291a.f36456a;
        }
        if (i7 != -2) {
            if (i7 == -1) {
                if (enumC4291a == EnumC4291a.f36456a) {
                    return new u(1, EnumC4291a.f36457b, null);
                }
                throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
            }
            if (i7 != 0) {
                return i7 != Integer.MAX_VALUE ? enumC4291a == EnumC4291a.f36456a ? new qb.j(i7, null) : new u(i7, enumC4291a, null) : new qb.j(Integer.MAX_VALUE, null);
            }
            uVar = enumC4291a == EnumC4291a.f36456a ? new qb.j(0, null) : new u(1, enumC4291a, null);
        } else if (enumC4291a == EnumC4291a.f36456a) {
            qb.n.f36508l8.getClass();
            uVar = new qb.j(qb.m.f36507b, null);
        } else {
            uVar = new u(1, enumC4291a, null);
        }
        return uVar;
    }

    public static final z G(Number number) {
        return new q(number, false);
    }

    public static final z H(String str) {
        return str == null ? Fb.u.f3127a : new q(str, true);
    }

    public static List I(Object[] objArr) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        List listAsList = Arrays.asList(objArr);
        Intrinsics.checkNotNullExpressionValue(listAsList, "asList(...)");
        return listAsList;
    }

    public static void J(long j, C3337h c3337h, int i7, ArrayList arrayList, int i9, int i10, ArrayList arrayList2) {
        int i11;
        int i12;
        int i13;
        int i14;
        C3337h c3337h2;
        int i15 = i7;
        if (i9 >= i10) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        for (int i16 = i9; i16 < i10; i16++) {
            if (((C3340k) arrayList.get(i16)).d() < i15) {
                throw new IllegalArgumentException("Failed requirement.");
            }
        }
        C3340k c3340k = (C3340k) arrayList.get(i9);
        C3340k c3340k2 = (C3340k) arrayList.get(i10 - 1);
        int i17 = -1;
        if (i15 == c3340k.d()) {
            int iIntValue = ((Number) arrayList2.get(i9)).intValue();
            int i18 = i9 + 1;
            C3340k c3340k3 = (C3340k) arrayList.get(i18);
            i11 = i18;
            i12 = iIntValue;
            c3340k = c3340k3;
        } else {
            i11 = i9;
            i12 = -1;
        }
        if (c3340k.i(i15) == c3340k2.i(i15)) {
            int iMin = Math.min(c3340k.d(), c3340k2.d());
            int i19 = 0;
            for (int i20 = i15; i20 < iMin && c3340k.i(i20) == c3340k2.i(i20); i20++) {
                i19++;
            }
            long j9 = 4;
            long j10 = (c3337h.f31223b / j9) + j + ((long) 2) + ((long) i19) + 1;
            c3337h.Y(-i19);
            c3337h.Y(i12);
            int i21 = i19 + i15;
            while (i15 < i21) {
                c3337h.Y(c3340k.i(i15) & 255);
                i15++;
            }
            if (i11 + 1 == i10) {
                if (i21 != ((C3340k) arrayList.get(i11)).d()) {
                    throw new IllegalStateException("Check failed.");
                }
                c3337h.Y(((Number) arrayList2.get(i11)).intValue());
                return;
            } else {
                C3337h c3337h3 = new C3337h();
                c3337h.Y(((int) ((c3337h3.f31223b / j9) + j10)) * (-1));
                J(j10, c3337h3, i21, arrayList, i11, i10, arrayList2);
                c3337h.B(c3337h3);
                return;
            }
        }
        int i22 = 1;
        for (int i23 = i11 + 1; i23 < i10; i23++) {
            if (((C3340k) arrayList.get(i23 - 1)).i(i15) != ((C3340k) arrayList.get(i23)).i(i15)) {
                i22++;
            }
        }
        long j11 = 4;
        long j12 = (c3337h.f31223b / j11) + j + ((long) 2) + ((long) (i22 * 2));
        c3337h.Y(i22);
        c3337h.Y(i12);
        for (int i24 = i11; i24 < i10; i24++) {
            int i25 = ((C3340k) arrayList.get(i24)).i(i15);
            if (i24 == i11 || i25 != ((C3340k) arrayList.get(i24 - 1)).i(i15)) {
                c3337h.Y(i25 & 255);
            }
        }
        C3337h c3337h4 = new C3337h();
        int i26 = i11;
        while (i26 < i10) {
            byte bI = ((C3340k) arrayList.get(i26)).i(i15);
            int i27 = i26 + 1;
            int i28 = i27;
            while (true) {
                if (i28 >= i10) {
                    i13 = i10;
                    break;
                } else {
                    if (bI != ((C3340k) arrayList.get(i28)).i(i15)) {
                        i13 = i28;
                        break;
                    }
                    i28++;
                }
            }
            if (i27 == i13 && i15 + 1 == ((C3340k) arrayList.get(i26)).d()) {
                c3337h.Y(((Number) arrayList2.get(i26)).intValue());
                i14 = i13;
                c3337h2 = c3337h4;
            } else {
                c3337h.Y(((int) ((c3337h4.f31223b / j11) + j12)) * i17);
                i14 = i13;
                c3337h2 = c3337h4;
                J(j12, c3337h4, i15 + 1, arrayList, i26, i13, arrayList2);
            }
            c3337h4 = c3337h2;
            i26 = i14;
            i17 = -1;
        }
        c3337h.B(c3337h4);
    }

    public static void K(byte[] bArr, int i7, int i9, byte[] destination, int i10) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        System.arraycopy(bArr, i9, destination, i7, i10 - i9);
    }

    public static void L(Object[] objArr, int i7, Object[] destination, int i9, int i10) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        System.arraycopy(objArr, i9, destination, i7, i10 - i9);
    }

    public static byte[] M(int i7, int i9, byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        O(i9, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i7, i9);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOfRange, "copyOfRange(...)");
        return bArrCopyOfRange;
    }

    public static Object[] N(Object[] objArr, int i7, int i9) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        O(i9, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i7, i9);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }

    public static final void O(int i7, int i9) {
        if (i7 > i9) {
            throw new IndexOutOfBoundsException(AbstractC4549a.f("toIndex (", i7, ") is greater than size (", i9, ")."));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static c4.C1061i P(com.example.shortsky.data.UpgradeData r10) {
        /*
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            boolean r0 = r10.getUpdate()
            r1 = 0
            if (r0 == 0) goto L61
            c4.i r0 = new c4.i
            java.lang.String r3 = r10.getTitle()
            java.lang.String r4 = r10.getUpdateLog()
            boolean r5 = r10.getConstraint()
            android.app.Application r2 = com.example.shortsky.b.a()
            java.lang.String r6 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r6)
            java.lang.String r7 = "com.google.market"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r6)
            r8 = 0
            android.content.pm.PackageManager r9 = r2.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L35
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L35
            android.content.pm.PackageInfo r7 = r9.getPackageInfo(r7, r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L35
            goto L3a
        L35:
            r7 = move-exception
            r7.printStackTrace()
            r7 = r1
        L3a:
            if (r7 == 0) goto L3d
            goto L54
        L3d:
            java.lang.String r7 = "com.android.vending"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r6)
            android.content.pm.PackageManager r2 = r2.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4e
            android.content.pm.PackageInfo r1 = r2.getPackageInfo(r7, r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4e
            goto L52
        L4e:
            r2 = move-exception
            r2.printStackTrace()
        L52:
            if (r1 == 0) goto L57
        L54:
            r1 = 1
            r6 = r1
            goto L58
        L57:
            r6 = r8
        L58:
            java.lang.String r7 = r10.getUrl()
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7)
            r1 = r0
        L61:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Yb.d.P(com.example.shortsky.data.UpgradeData):c4.i");
    }

    public static B5.c Q(Bundle data) throws B5.d {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            String string = data.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID");
            String string2 = data.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID_TOKEN");
            String string3 = data.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_DISPLAY_NAME");
            String string4 = data.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_FAMILY_NAME");
            String string5 = data.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_GIVEN_NAME");
            Uri uri = Build.VERSION.SDK_INT >= 33 ? (Uri) data.getParcelable("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PROFILE_PICTURE_URI", Uri.class) : (Uri) data.getParcelable("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PROFILE_PICTURE_URI");
            String string6 = data.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PHONE_NUMBER");
            Intrinsics.checkNotNull(string);
            Intrinsics.checkNotNull(string2);
            return new B5.c(string, string2, string3, string4, string5, uri, string6);
        } catch (Exception e2) {
            throw new B5.d(e2);
        }
    }

    public static final void S(dc.n nVar, A a3) throws IOException {
        try {
            IOException iOException = null;
            for (A path : nVar.d(a3)) {
                try {
                    if (nVar.e(path).f31233c) {
                        S(nVar, path);
                    }
                    Intrinsics.checkNotNullParameter(path, "path");
                    nVar.a(path);
                } catch (IOException e2) {
                    if (iOException == null) {
                        iOException = e2;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    public static final void T(String str) {
        File fileA0 = a0();
        if (fileA0 == null || str == null) {
            return;
        }
        new File(fileA0, str).delete();
    }

    public static final void U(Fb.j jVar, String str) {
        throw new IllegalArgumentException("Element " + Reflection.getOrCreateKotlinClass(jVar.getClass()) + " is not a " + str);
    }

    public static void V(Object obj, Object[] objArr, int i7, int i9) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        Arrays.fill(objArr, i7, i9, obj);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static d0 X(String javaName) {
        Intrinsics.checkNotNullParameter(javaName, "javaName");
        int iHashCode = javaName.hashCode();
        if (iHashCode != 79201641) {
            if (iHashCode != 79923350) {
                switch (iHashCode) {
                    case -503070503:
                        if (javaName.equals("TLSv1.1")) {
                            return d0.TLS_1_1;
                        }
                        break;
                    case -503070502:
                        if (javaName.equals("TLSv1.2")) {
                            return d0.TLS_1_2;
                        }
                        break;
                    case -503070501:
                        if (javaName.equals("TLSv1.3")) {
                            return d0.TLS_1_3;
                        }
                        break;
                }
            } else if (javaName.equals("TLSv1")) {
                return d0.TLS_1_0;
            }
        } else if (javaName.equals("SSLv3")) {
            return d0.SSL_3_0;
        }
        throw new IllegalArgumentException("Unexpected TLS version: ".concat(javaName));
    }

    public static final Boolean Y(z zVar) {
        Intrinsics.checkNotNullParameter(zVar, "<this>");
        String strB = zVar.b();
        String[] strArr = Gb.z.f3483a;
        Intrinsics.checkNotNullParameter(strB, "<this>");
        if (mb.u.J(strB, "true")) {
            return Boolean.TRUE;
        }
        if (mb.u.J(strB, "false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static final File a0() {
        File file = new File(v.a().getCacheDir(), "instrument");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    public static final InterfaceC3814i b0(InterfaceC3817l interfaceC3817l) {
        Intrinsics.checkNotNullParameter(interfaceC3817l, "<this>");
        InterfaceC3817l interfaceC3817lD = interfaceC3817l.d();
        if (interfaceC3817lD == null || (interfaceC3817l instanceof InterfaceC3792G)) {
            return null;
        }
        Intrinsics.checkNotNullParameter(interfaceC3817lD, "<this>");
        if (!(interfaceC3817lD.d() instanceof InterfaceC3792G)) {
            return b0(interfaceC3817lD);
        }
        if (interfaceC3817lD instanceof InterfaceC3814i) {
            return (InterfaceC3814i) interfaceC3817lD;
        }
        return null;
    }

    public static final boolean c0(StackTraceElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        String className = element.getClassName();
        Intrinsics.checkNotNullExpressionValue(className, "element.className");
        if (!mb.u.g0(className, "com.facebook", false)) {
            String className2 = element.getClassName();
            Intrinsics.checkNotNullExpressionValue(className2, "element.className");
            if (!mb.u.g0(className2, "com.meta", false)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean d0(Thread thread) {
        StackTraceElement[] stackTrace = thread.getStackTrace();
        if (stackTrace != null) {
            for (StackTraceElement element : stackTrace) {
                Intrinsics.checkNotNullExpressionValue(element, "element");
                if (c0(element)) {
                    String className = element.getClassName();
                    Intrinsics.checkNotNullExpressionValue(className, "element.className");
                    if (!mb.u.g0(className, "com.facebook.appevents.codeless", false)) {
                        String className2 = element.getClassName();
                        Intrinsics.checkNotNullExpressionValue(className2, "element.className");
                        if (!mb.u.g0(className2, "com.facebook.appevents.suggestedevents", false)) {
                            return true;
                        }
                    }
                    String methodName = element.getMethodName();
                    Intrinsics.checkNotNullExpressionValue(methodName, "element.methodName");
                    if (mb.u.g0(methodName, "onClick", false)) {
                        continue;
                    } else {
                        String methodName2 = element.getMethodName();
                        Intrinsics.checkNotNullExpressionValue(methodName2, "element.methodName");
                        if (mb.u.g0(methodName2, "onItemClick", false)) {
                            continue;
                        } else {
                            String methodName3 = element.getMethodName();
                            Intrinsics.checkNotNullExpressionValue(methodName3, "element.methodName");
                            if (!mb.u.g0(methodName3, "onTouch", false)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public static boolean e0() {
        return e.f8698d;
    }

    public static String f0(String str, Object... objArr) {
        int iIndexOf;
        String string;
        int i7 = 0;
        for (int i9 = 0; i9 < objArr.length; i9++) {
            Object obj = objArr[i9];
            if (obj == null) {
                string = "null";
            } else {
                try {
                    string = obj.toString();
                } catch (Exception e2) {
                    String name = obj.getClass().getName();
                    String hexString = Integer.toHexString(System.identityHashCode(obj));
                    StringBuilder sb2 = new StringBuilder(AbstractC3879d.g(name.length() + 1, hexString));
                    sb2.append(name);
                    sb2.append('@');
                    sb2.append(hexString);
                    String string2 = sb2.toString();
                    Logger logger = Logger.getLogger("com.google.common.base.Strings");
                    Level level = Level.WARNING;
                    String strValueOf = String.valueOf(string2);
                    logger.log(level, strValueOf.length() != 0 ? "Exception during lenientFormat for ".concat(strValueOf) : new String("Exception during lenientFormat for "), (Throwable) e2);
                    String name2 = e2.getClass().getName();
                    StringBuilder sbB = AbstractC4653o.b(name2.length() + AbstractC3879d.g(9, string2), "<", string2, " threw ", name2);
                    sbB.append(">");
                    string = sbB.toString();
                }
            }
            objArr[i9] = string;
        }
        StringBuilder sb3 = new StringBuilder((objArr.length * 16) + str.length());
        int i10 = 0;
        while (i7 < objArr.length && (iIndexOf = str.indexOf("%s", i10)) != -1) {
            sb3.append((CharSequence) str, i10, iIndexOf);
            sb3.append(objArr[i7]);
            i10 = iIndexOf + 2;
            i7++;
        }
        sb3.append((CharSequence) str, i10, str.length());
        if (i7 < objArr.length) {
            sb3.append(" [");
            sb3.append(objArr[i7]);
            for (int i11 = i7 + 1; i11 < objArr.length; i11++) {
                sb3.append(", ");
                sb3.append(objArr[i11]);
            }
            sb3.append(']');
        }
        return sb3.toString();
    }

    public static float g0(float f5, float f10, float f11) {
        return (f11 * f10) + ((1.0f - f11) * f5);
    }

    public static final JSONObject h0(String str) {
        File fileA0 = a0();
        if (fileA0 != null && str != null) {
            try {
                return new JSONObject(L.L(new FileInputStream(new File(fileA0, str))));
            } catch (Exception unused) {
                T(str);
            }
        }
        return null;
    }

    public static final InterfaceC3811f i0(na.z zVar, Ia.c fqName) {
        InterfaceC3814i interfaceC3814iG;
        o oVarH;
        EnumC4419c lookupLocation = EnumC4419c.f37287a;
        Intrinsics.checkNotNullParameter(zVar, "<this>");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(lookupLocation, "lookupLocation");
        if (fqName.d()) {
            return null;
        }
        Ia.c cVarE = fqName.e();
        Intrinsics.checkNotNullExpressionValue(cVarE, "parent(...)");
        C4084v c4084v = (C4084v) zVar.d0(cVarE);
        Ia.f fVarF = fqName.f();
        Intrinsics.checkNotNullExpressionValue(fVarF, "shortName(...)");
        InterfaceC3814i interfaceC3814iG2 = c4084v.f35187g.g(fVarF, lookupLocation);
        InterfaceC3811f interfaceC3811f = interfaceC3814iG2 instanceof InterfaceC3811f ? (InterfaceC3811f) interfaceC3814iG2 : null;
        if (interfaceC3811f != null) {
            return interfaceC3811f;
        }
        Ia.c cVarE2 = fqName.e();
        Intrinsics.checkNotNullExpressionValue(cVarE2, "parent(...)");
        InterfaceC3811f interfaceC3811fI0 = i0(zVar, cVarE2);
        if (interfaceC3811fI0 == null || (oVarH = interfaceC3811fI0.H()) == null) {
            interfaceC3814iG = null;
        } else {
            Ia.f fVarF2 = fqName.f();
            Intrinsics.checkNotNullExpressionValue(fVarF2, "shortName(...)");
            interfaceC3814iG = oVarH.g(fVarF2, lookupLocation);
        }
        if (interfaceC3814iG instanceof InterfaceC3811f) {
            return (InterfaceC3811f) interfaceC3814iG;
        }
        return null;
    }

    public static o1.g j0(o1.g gVar, String[] strArr, Map map) {
        int i7 = 0;
        if (gVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (o1.g) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                o1.g gVar2 = new o1.g();
                int length = strArr.length;
                while (i7 < length) {
                    gVar2.a((o1.g) map.get(strArr[i7]));
                    i7++;
                }
                return gVar2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                gVar.a((o1.g) map.get(strArr[0]));
                return gVar;
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i7 < length2) {
                    gVar.a((o1.g) map.get(strArr[i7]));
                    i7++;
                }
            }
        }
        return gVar;
    }

    public static final void k0(String str, JSONArray reports, com.facebook.z zVar) {
        Intrinsics.checkNotNullParameter(reports, "reports");
        if (reports.length() == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(str, reports.toString());
            JSONObject jSONObjectP = L.p();
            if (jSONObjectP != null) {
                Iterator<String> itKeys = jSONObjectP.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObjectP.get(next));
                }
            }
            String str2 = C.j;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Rb.c.L(null, N.m("%s/instruments", "java.lang.String.format(format, *args)", 1, new Object[]{v.b()}), jSONObject, zVar).d();
        } catch (JSONException unused) {
        }
    }

    public static final void l0(String str, String str2) {
        File fileA0 = a0();
        if (fileA0 == null || str == null || str2 == null) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(fileA0, str));
            byte[] bytes = str2.getBytes(AbstractC3930a.f34522a);
            Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
            fileOutputStream.write(bytes);
            fileOutputStream.close();
        } catch (Exception unused) {
        }
    }

    @Override // Db.a
    public Db.c A(b0 descriptor, int i7) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return w(descriptor.g(i7));
    }

    @Override // Db.c
    public boolean B() {
        return true;
    }

    @Override // Db.a
    public long C(Cb.g descriptor, int i7) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return k();
    }

    @Override // Db.c
    public abstract byte D();

    @Override // Db.a
    public float E(Cb.g descriptor, int i7) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return q();
    }

    public void R() {
        throw new Ab.i(Reflection.getOrCreateKotlinClass(getClass()) + " can't retrieve untyped values");
    }

    public abstract void Z(Z5.u uVar, float f5, float f10);

    @Override // Db.c
    public Db.a b(Cb.g descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this;
    }

    public void c(Cb.g descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    @Override // Db.c
    public int e(Cb.g enumDescriptor) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        R();
        throw null;
    }

    @Override // Db.a
    public short f(b0 descriptor, int i7) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return p();
    }

    @Override // Db.c
    public Object g(Ab.c deserializer) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return deserializer.deserialize(this);
    }

    @Override // Db.c
    public abstract int i();

    @Override // Db.c
    public abstract long k();

    @Override // Db.a
    public double l(b0 descriptor, int i7) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return r();
    }

    public Object m(Cb.g descriptor, int i7, Ab.c deserializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return g(deserializer);
    }

    @Override // Db.a
    public boolean n(Cb.g descriptor, int i7) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return t();
    }

    @Override // Db.a
    public Object o(Cb.g descriptor, int i7, Ab.c deserializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        if (!deserializer.getDescriptor().b() && !B()) {
            return null;
        }
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return g(deserializer);
    }

    @Override // Db.c
    public abstract short p();

    @Override // Db.c
    public float q() {
        R();
        throw null;
    }

    @Override // Db.c
    public double r() {
        R();
        throw null;
    }

    @Override // Db.a
    public int s(Cb.g descriptor, int i7) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return i();
    }

    @Override // Db.c
    public boolean t() {
        R();
        throw null;
    }

    @Override // Db.c
    public char u() {
        R();
        throw null;
    }

    @Override // Db.a
    public char v(b0 descriptor, int i7) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return u();
    }

    @Override // Db.c
    public Db.c w(Cb.g descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this;
    }

    @Override // Db.a
    public String x(Cb.g descriptor, int i7) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return y();
    }

    @Override // Db.c
    public String y() {
        R();
        throw null;
    }

    @Override // Db.a
    public byte z(b0 descriptor, int i7) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return D();
    }
}
