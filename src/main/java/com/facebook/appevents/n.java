package com.facebook.appevents;

import E4.b0;
import K9.F;
import Va.A;
import android.app.Application;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.AbstractC0766i0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.N;
import c7.AbstractC1079d;
import com.example.shortsky.Config;
import com.example.shortsky.ad.model.AdInfoModel;
import com.google.gson.u;
import com.google.gson.w;
import com.google.gson.y;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import fa.C3484d;
import g7.C3517a;
import g7.C3520d;
import g7.EnumC3518b;
import i6.C3682a;
import ja.C3716d;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.StringReader;
import java.lang.reflect.Proxy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipException;
import ka.InterfaceC3811f;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Boolean f19529a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static N3.b f19530b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f19531c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static long f19532d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f19533e = -1;

    public static void a(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }

    public static final Ia.b b(String str) {
        Ia.c cVar = Ia.i.f4126a;
        Ia.c cVar2 = Ia.i.f4126a;
        Ia.f fVarE = Ia.f.e(str);
        Intrinsics.checkNotNullExpressionValue(fVarE, "identifier(...)");
        return new Ia.b(cVar2, fVarE);
    }

    public static final Ia.b c(String str) {
        Ia.c cVar = Ia.i.f4126a;
        Ia.c cVar2 = Ia.i.f4128c;
        Ia.f fVarE = Ia.f.e(str);
        Intrinsics.checkNotNullExpressionValue(fVarE, "identifier(...)");
        return new Ia.b(cVar2, fVarE);
    }

    public static final void d(LinkedHashMap linkedHashMap) {
        Set<Map.Entry> setEntrySet = linkedHashMap.entrySet();
        int iA = F.A(K9.q.k0(setEntrySet, 10));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA);
        for (Map.Entry entry : setEntrySet) {
            linkedHashMap2.put(entry.getValue(), entry.getKey());
        }
    }

    public static final Ia.b e(Ia.f fVar) {
        Ia.c cVar = Ia.i.f4126a;
        Ia.b bVar = Ia.i.k;
        Ia.c cVar2 = bVar.f4102a;
        Ia.f fVarE = Ia.f.e(fVar.c().concat(bVar.f().c()));
        Intrinsics.checkNotNullExpressionValue(fVarE, "identifier(...)");
        return new Ia.b(cVar2, fVarE);
    }

    public static final void f(String str) {
        Ia.c cVar = Ia.i.f4126a;
        Ia.c packageFqName = Ia.i.f4129d;
        Ia.f topLevelName = Ia.f.e(str);
        Intrinsics.checkNotNullExpressionValue(topLevelName, "identifier(...)");
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(topLevelName, "topLevelName");
        Ia.c relativeClassName = Ia.c.j(topLevelName);
        Intrinsics.checkNotNullExpressionValue(relativeClassName, "topLevel(...)");
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(relativeClassName, "relativeClassName");
        relativeClassName.d();
    }

    public static final Ia.b g(String str) {
        Ia.c cVar = Ia.i.f4126a;
        Ia.c cVar2 = Ia.i.f4127b;
        Ia.f fVarE = Ia.f.e(str);
        Intrinsics.checkNotNullExpressionValue(fVarE, "identifier(...)");
        return new Ia.b(cVar2, fVarE);
    }

    public static final Ia.b h(Ia.b bVar) {
        Ia.c cVar = Ia.i.f4126a;
        Ia.c cVar2 = Ia.i.f4126a;
        Ia.f fVarE = Ia.f.e("U".concat(bVar.f().c()));
        Intrinsics.checkNotNullExpressionValue(fVarE, "identifier(...)");
        return new Ia.b(cVar2, fVarE);
    }

    public static int i(long j) {
        int i7 = (int) j;
        if (((long) i7) == j) {
            return i7;
        }
        throw new IllegalArgumentException(Yb.d.f0("Out of range: %s", Long.valueOf(j)));
    }

    public static int j(int i7, int i9) {
        if (i9 <= 1073741823) {
            return Math.min(Math.max(i7, i9), 1073741823);
        }
        throw new IllegalArgumentException(Yb.d.f0("min (%s) must be less than or equal to max (%s)", Integer.valueOf(i9), 1073741823));
    }

    public static final Object k(Class annotationClass, Map values, List methods) {
        Intrinsics.checkNotNullParameter(annotationClass, "annotationClass");
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(methods, "methods");
        J9.n nVarL = C8.a.l(new Ka.g(values, 19));
        Object objNewProxyInstance = Proxy.newProxyInstance(annotationClass.getClassLoader(), new Class[]{annotationClass}, new C3484d(annotationClass, values, C8.a.l(new A(6, annotationClass, values)), nVarL, methods));
        Intrinsics.checkNotNull(objNewProxyInstance, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt.createAnnotationInstance");
        return objNewProxyInstance;
    }

    public static U.b l(String type, String str) {
        Exception excA;
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            U.a aVar = new U.a(new V.a(26), (CharSequence) null);
            if (Intrinsics.areEqual(type, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_ABORT_ERROR")) {
                excA = i.a(new V.a(0), str, aVar);
            } else if (Intrinsics.areEqual(type, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_CONSTRAINT_ERROR")) {
                excA = i.a(new V.a(1), str, aVar);
            } else if (Intrinsics.areEqual(type, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_DATA_CLONE_ERROR")) {
                excA = i.a(new V.a("androidx.credentials.TYPE_DATA_CLONE_ERROR"), str, aVar);
            } else if (Intrinsics.areEqual(type, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_DATA_ERROR")) {
                excA = i.a(new V.a(3), str, aVar);
            } else if (Intrinsics.areEqual(type, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_ENCODING_ERROR")) {
                excA = i.a(new V.a(4), str, aVar);
            } else if (Intrinsics.areEqual(type, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_HIERARCHY_REQUEST_ERROR")) {
                excA = i.a(new V.a("androidx.credentials.TYPE_HIERARCHY_REQUEST_ERROR"), str, aVar);
            } else if (Intrinsics.areEqual(type, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_IN_USE_ATTRIBUTE_ERROR")) {
                excA = i.a(new V.a("androidx.credentials.TYPE_IN_USE_ATTRIBUTE_ERROR"), str, aVar);
            } else if (Intrinsics.areEqual(type, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_INVALID_CHARACTER_ERROR")) {
                excA = i.a(new V.a("androidx.credentials.TYPE_INVALID_CHARACTER_ERROR"), str, aVar);
            } else if (Intrinsics.areEqual(type, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_INVALID_MODIFICATION_ERROR")) {
                excA = i.a(new V.a("androidx.credentials.TYPE_INVALID_MODIFICATION_ERROR"), str, aVar);
            } else if (Intrinsics.areEqual(type, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_INVALID_NODE_TYPE_ERROR")) {
                excA = i.a(new V.a("androidx.credentials.TYPE_INVALID_NODE_TYPE_ERROR"), str, aVar);
            } else if (Intrinsics.areEqual(type, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_INVALID_STATE_ERROR")) {
                excA = i.a(new V.a(10), str, aVar);
            } else if (Intrinsics.areEqual(type, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NAMESPACE_ERROR")) {
                excA = i.a(new V.a("androidx.credentials.TYPE_NAMESPACE_ERROR"), str, aVar);
            } else if (Intrinsics.areEqual(type, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NETWORK_ERROR")) {
                excA = i.a(new V.a(12), str, aVar);
            } else if (Intrinsics.areEqual(type, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NO_MODIFICATION_ALLOWED_ERROR")) {
                excA = i.a(new V.a("androidx.credentials.TYPE_NO_MODIFICATION_ALLOWED_ERROR"), str, aVar);
            } else if (Intrinsics.areEqual(type, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NOT_ALLOWED_ERROR")) {
                excA = i.a(new V.a(14), str, aVar);
            } else if (Intrinsics.areEqual(type, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NOT_FOUND_ERROR")) {
                excA = i.a(new V.a("androidx.credentials.TYPE_NOT_FOUND_ERROR"), str, aVar);
            } else if (Intrinsics.areEqual(type, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NOT_READABLE_ERROR")) {
                excA = i.a(new V.a(16), str, aVar);
            } else if (Intrinsics.areEqual(type, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NOT_SUPPORTED_ERROR")) {
                excA = i.a(new V.a(17), str, aVar);
            } else if (Intrinsics.areEqual(type, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_OPERATION_ERROR")) {
                excA = i.a(new V.a("androidx.credentials.TYPE_OPERATION_ERROR"), str, aVar);
            } else if (Intrinsics.areEqual(type, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_OPT_OUT_ERROR")) {
                excA = i.a(new V.a("androidx.credentials.TYPE_OPT_OUT_ERROR"), str, aVar);
            } else if (Intrinsics.areEqual(type, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_QUOTA_EXCEEDED_ERROR")) {
                excA = i.a(new V.a("androidx.credentials.TYPE_QUOTA_EXCEEDED_ERROR"), str, aVar);
            } else if (Intrinsics.areEqual(type, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_READ_ONLY_ERROR")) {
                excA = i.a(new V.a("androidx.credentials.TYPE_READ_ONLY_ERROR"), str, aVar);
            } else if (Intrinsics.areEqual(type, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_SECURITY_ERROR")) {
                excA = i.a(new V.a(22), str, aVar);
            } else if (Intrinsics.areEqual(type, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_SYNTAX_ERROR")) {
                excA = i.a(new V.a("androidx.credentials.TYPE_SYNTAX_ERROR"), str, aVar);
            } else if (Intrinsics.areEqual(type, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_TIMEOUT_ERROR")) {
                excA = i.a(new V.a(24), str, aVar);
            } else if (Intrinsics.areEqual(type, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_TRANSACTION_INACTIVE_ERROR")) {
                excA = i.a(new V.a("androidx.credentials.TYPE_TRANSACTION_INACTIVE_ERROR"), str, aVar);
            } else if (Intrinsics.areEqual(type, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_UNKNOWN_ERROR")) {
                excA = i.a(new V.a(26), str, aVar);
            } else if (Intrinsics.areEqual(type, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_VERSION_ERROR")) {
                excA = i.a(new V.a("androidx.credentials.TYPE_VERSION_ERROR"), str, aVar);
            } else {
                if (!Intrinsics.areEqual(type, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_WRONG_DOCUMENT_ERROR")) {
                    throw new X.a();
                }
                excA = i.a(new V.a("androidx.credentials.TYPE_WRONG_DOCUMENT_ERROR"), str, aVar);
            }
            return (U.b) excA;
        } catch (X.a unused) {
            return new U.a(type, str);
        }
    }

    public static final Q9.b m(Enum[] entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        return new Q9.b(entries);
    }

    public static ec.e n(RandomAccessFile randomAccessFile) throws IOException {
        long length = randomAccessFile.length();
        long j = length - 22;
        if (j < 0) {
            throw new ZipException("File too short to be a zip file: " + randomAccessFile.length());
        }
        long j9 = length - 65558;
        long j10 = j9 >= 0 ? j9 : 0L;
        int iReverseBytes = Integer.reverseBytes(101010256);
        do {
            randomAccessFile.seek(j);
            if (randomAccessFile.readInt() == iReverseBytes) {
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                ec.e eVar = new ec.e();
                eVar.f31650b = ((long) Integer.reverseBytes(randomAccessFile.readInt())) & 4294967295L;
                eVar.f31649a = ((long) Integer.reverseBytes(randomAccessFile.readInt())) & 4294967295L;
                return eVar;
            }
            j--;
        } while (j >= j10);
        throw new ZipException("End Of Central Directory signature not found");
    }

    public static final int o(TextView textView, String string) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(string, "string");
        Rect rect = new Rect();
        textView.getPaint().getTextBounds(string, 0, string.length(), rect);
        return rect.width();
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean p(android.app.Application r12) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.n.p(android.app.Application):boolean");
    }

    public static void q() {
        Config config = Config.INSTANCE;
        if (!config.getShowOpenScreenAd() && !config.getShowOpenScreenAdHot()) {
            Intrinsics.checkNotNullParameter("AdOpenTool Config is false", "msg");
            Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
            return;
        }
        if (Yb.l.f8713b == null) {
            Intrinsics.checkNotNullParameter("AdOpenTool KpPro.adInfo == null", "msg");
            Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
            return;
        }
        N3.b bVar = f19530b;
        if (bVar == null) {
            Intrinsics.checkNotNullParameter("AdOpenTool loadKp kpAd == null", "msg");
            Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
            return;
        }
        if (bVar.c()) {
            Intrinsics.checkNotNullParameter("AdOpenTool loadKp kpAd?.hasAd() == true", "msg");
            Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
            return;
        }
        b0 b0Var = b0.f2232a;
        if (b0.n()) {
            Intrinsics.checkNotNullParameter("AdOpenTool UserTools.isVip", "msg");
            Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
            return;
        }
        Intrinsics.checkNotNullParameter("AdOpenTool loadKp()", "msg");
        Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
        N3.b bVar2 = f19530b;
        if (bVar2 != null) {
            Application applicationA = com.example.shortsky.b.a();
            AdInfoModel adInfoModel = Yb.l.f8713b;
            Intrinsics.checkNotNull(adInfoModel);
            bVar2.b(applicationA, adInfoModel, new N6.e(11));
        }
    }

    public static String r(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb2 = new StringBuilder(str2.length() + str.length());
        for (int i7 = 0; i7 < str.length(); i7++) {
            sb2.append(str.charAt(i7));
            if (str2.length() > i7) {
                sb2.append(str2.charAt(i7));
            }
        }
        return sb2.toString();
    }

    public static com.google.gson.s v(C3517a c3517a) {
        int i7 = c3517a.f32361o;
        if (i7 == 2) {
            c3517a.f32361o = 1;
        }
        try {
            try {
                return AbstractC1079d.j(c3517a);
            } catch (OutOfMemoryError e2) {
                throw new w("Failed parsing JSON source: " + c3517a + " to Json", e2);
            } catch (StackOverflowError e10) {
                throw new w("Failed parsing JSON source: " + c3517a + " to Json", e10);
            }
        } finally {
            c3517a.c0(i7);
        }
    }

    public static com.google.gson.s w(String str) {
        try {
            C3517a c3517a = new C3517a(new StringReader(str));
            com.google.gson.s sVarV = v(c3517a);
            sVarV.getClass();
            if (!(sVarV instanceof u) && c3517a.Z() != EnumC3518b.j) {
                throw new y("Did not consume the entire document.");
            }
            return sVarV;
        } catch (C3520d e2) {
            throw new y(e2);
        } catch (IOException e10) {
            throw new com.google.gson.t(e10);
        } catch (NumberFormatException e11) {
            throw new y(e11);
        }
    }

    public static q0.b x(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i7 = byteBufferDuplicate.getShort() & 65535;
        if (i7 > 100) {
            throw new IOException("Cannot read metadata.");
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i9 = 0;
        while (true) {
            if (i9 >= i7) {
                j = -1;
                break;
            }
            int i10 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i10) {
                break;
            }
            i9++;
        }
        if (j != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j - ((long) byteBufferDuplicate.position()))));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j9 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            for (int i11 = 0; i11 < j9; i11++) {
                int i12 = byteBufferDuplicate.getInt();
                long j10 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
                byteBufferDuplicate.getInt();
                if (1164798569 == i12 || 1701669481 == i12) {
                    byteBufferDuplicate.position((int) (j10 + j));
                    q0.b bVar = new q0.b();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    bVar.f5383d = byteBufferDuplicate;
                    bVar.f5380a = iPosition;
                    int i13 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    bVar.f5381b = i13;
                    bVar.f5382c = ((ByteBuffer) bVar.f5383d).getShort(i13);
                    return bVar;
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    public static final String y(InterfaceC3811f classDescriptor, String jvmDescriptor) {
        String internalName;
        Intrinsics.checkNotNullParameter(Ba.g.f607e, "<this>");
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        Intrinsics.checkNotNullParameter(jvmDescriptor, "jvmDescriptor");
        Intrinsics.checkNotNullParameter(classDescriptor, "<this>");
        String str = C3716d.f33449a;
        Ia.e eVarI = Pa.e.g(classDescriptor).i();
        Intrinsics.checkNotNullExpressionValue(eVarI, "toUnsafe(...)");
        Ia.b bVarF = C3716d.f(eVarI);
        if (bVarF != null) {
            internalName = Qa.b.e(bVarF);
            Intrinsics.checkNotNullExpressionValue(internalName, "internalNameByClassId(...)");
        } else {
            internalName = com.bumptech.glide.e.g(classDescriptor, Ba.g.f608f);
        }
        Intrinsics.checkNotNullParameter(internalName, "internalName");
        Intrinsics.checkNotNullParameter(jvmDescriptor, "jvmDescriptor");
        return internalName + '.' + jvmDescriptor;
    }

    public static int[] z(Collection collection) {
        if (collection instanceof C3682a) {
            C3682a c3682a = (C3682a) collection;
            return Arrays.copyOfRange(c3682a.f33234a, c3682a.f33235b, c3682a.f33236c);
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i7 = 0; i7 < length; i7++) {
            Object obj = array[i7];
            obj.getClass();
            iArr[i7] = ((Number) obj).intValue();
        }
        return iArr;
    }

    public void s(AbstractC0766i0 abstractC0766i0, Fragment fragment, N n10) {
    }

    public void t(AbstractC0766i0 abstractC0766i0, Fragment fragment) {
    }

    public void u(AbstractC0766i0 abstractC0766i0, Fragment fragment, View view) {
    }
}
