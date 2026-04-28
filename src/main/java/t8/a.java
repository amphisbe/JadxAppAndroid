package T8;

import Cb.g;
import Cb.m;
import Da.e0;
import K2.x;
import K9.AbstractC0528l;
import M.q0;
import Pb.C;
import Pb.D;
import Pb.J;
import Pb.K;
import Pb.L;
import Pb.V;
import U8.b;
import V4.d;
import W9.l;
import Y1.h;
import Y9.e;
import Y9.f;
import aa.C0710f;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.Window;
import androidx.view.Lifecycle;
import ba.C0987D;
import ba.EnumC0988E;
import ba.InterfaceC0984A;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.facebook.internal.C3012t;
import com.facebook.internal.r;
import com.facebook.v;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.unity3d.services.core.properties.MadeWithUnityDetector;
import dc.C3334e;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import mb.u;
import nb.C4088a;
import nb.c;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Class f7602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f7603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h f7604c;

    public static final f a(long j) {
        int i7 = (int) j;
        int i9 = (int) (j >> 32);
        int i10 = ~i7;
        f fVar = new f();
        fVar.f8661c = i7;
        fVar.f8662d = i9;
        fVar.f8663e = 0;
        fVar.f8664f = 0;
        fVar.f8665g = i10;
        fVar.f8666h = (i7 << 10) ^ (i9 >>> 4);
        if ((i9 | i7 | i10) == 0) {
            throw new IllegalArgumentException("Initial state must have at least one non-zero element.");
        }
        for (int i11 = 0; i11 < 64; i11++) {
            fVar.b();
        }
        return fVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v3, types: [T, java.lang.Throwable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0084 -> B:25:0x0067). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0087 -> B:25:0x0067). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(java.util.List r6, k0.C r7, P9.c r8) throws java.lang.Throwable {
        /*
            boolean r0 = r8 instanceof k0.C3740f
            if (r0 == 0) goto L13
            r0 = r8
            k0.f r0 = (k0.C3740f) r0
            int r1 = r0.f33619d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f33619d = r1
            goto L18
        L13:
            k0.f r0 = new k0.f
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f33618c
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f33619d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L42
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            java.util.Iterator r6 = r0.f33617b
            java.io.Serializable r7 = r0.f33616a
            kotlin.jvm.internal.Ref$ObjectRef r7 = (kotlin.jvm.internal.Ref.ObjectRef) r7
            I4.d.u(r8)     // Catch: java.lang.Throwable -> L30
            goto L67
        L30:
            r8 = move-exception
            goto L80
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            java.io.Serializable r6 = r0.f33616a
            java.util.List r6 = (java.util.List) r6
            I4.d.u(r8)
            goto L5c
        L42:
            I4.d.u(r8)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            k0.h r2 = new k0.h
            r5 = 0
            r2.<init>(r6, r8, r5)
            r0.f33616a = r8
            r0.f33619d = r4
            java.lang.Object r6 = r7.a(r2, r0)
            if (r6 != r1) goto L5b
            goto L9a
        L5b:
            r6 = r8
        L5c:
            kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
            r7.<init>()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L67:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L92
            java.lang.Object r8 = r6.next()
            W9.l r8 = (W9.l) r8
            r0.f33616a = r7     // Catch: java.lang.Throwable -> L30
            r0.f33617b = r6     // Catch: java.lang.Throwable -> L30
            r0.f33619d = r3     // Catch: java.lang.Throwable -> L30
            java.lang.Object r8 = r8.invoke(r0)     // Catch: java.lang.Throwable -> L30
            if (r8 != r1) goto L67
            goto L9a
        L80:
            T r2 = r7.element
            if (r2 != 0) goto L87
            r7.element = r8
            goto L67
        L87:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            T r2 = r7.element
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            y6.u0.b(r2, r8)
            goto L67
        L92:
            T r6 = r7.element
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            if (r6 != 0) goto L9b
            J9.A r1 = J9.A.f4453a
        L9a:
            return r1
        L9b:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: T8.a.b(java.util.List, k0.C, P9.c):java.lang.Object");
    }

    public static C3334e c() throws InterruptedException {
        C3334e c3334e = C3334e.f31216l;
        Intrinsics.checkNotNull(c3334e);
        C3334e c3334e2 = c3334e.f31218f;
        if (c3334e2 == null) {
            long jNanoTime = System.nanoTime();
            C3334e.f31215i.await(C3334e.j, TimeUnit.MILLISECONDS);
            C3334e c3334e3 = C3334e.f31216l;
            Intrinsics.checkNotNull(c3334e3);
            if (c3334e3.f31218f != null || System.nanoTime() - jNanoTime < C3334e.k) {
                return null;
            }
            return C3334e.f31216l;
        }
        long jNanoTime2 = c3334e2.f31219g - System.nanoTime();
        if (jNanoTime2 > 0) {
            C3334e.f31215i.await(jNanoTime2, TimeUnit.NANOSECONDS);
            return null;
        }
        C3334e c3334e4 = C3334e.f31216l;
        Intrinsics.checkNotNull(c3334e4);
        c3334e4.f31218f = c3334e2.f31218f;
        c3334e2.f31218f = null;
        return c3334e2;
    }

    public static final String d(Number from, Number until) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(until, "until");
        return "Random range is empty: [" + from + ", " + until + ").";
    }

    public static final Cb.h e(String serialName, g[] typeParameters, l builderAction) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(typeParameters, "typeParameters");
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        if (u.R(serialName)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        Cb.a aVar = new Cb.a(serialName);
        builderAction.invoke(aVar);
        return new Cb.h(serialName, m.f1095c, aVar.f1060b.size(), AbstractC0528l.F0(typeParameters), aVar);
    }

    public static final Cb.h f(String serialName, b kind, g[] typeParameters, l builder) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(typeParameters, "typeParameters");
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (u.R(serialName)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        if (Intrinsics.areEqual(kind, m.f1095c)) {
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
        }
        Cb.a aVar = new Cb.a(serialName);
        builder.invoke(aVar);
        return new Cb.h(serialName, kind, aVar.f1060b.size(), AbstractC0528l.F0(typeParameters), aVar);
    }

    public static Fa.h g(e0 table) {
        Intrinsics.checkNotNullParameter(table, "table");
        if (table.f1836b.size() == 0) {
            return Fa.h.f3076b;
        }
        List list = table.f1836b;
        Intrinsics.checkNotNullExpressionValue(list, "getRequirementList(...)");
        return new Fa.h(list);
    }

    public static K h(String name, String str, V body) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("form-data; name=");
        J j = L.f6429e;
        P4.f.g(name, sb2);
        if (str != null) {
            sb2.append("; filename=");
            P4.f.g(str, sb2);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        C c5 = new C(0);
        c5.d("Content-Disposition", string);
        D dE = c5.e();
        Intrinsics.checkNotNullParameter(body, "body");
        if (dE.b(CommonGatewayClient.HEADER_CONTENT_TYPE) != null) {
            throw new IllegalArgumentException("Unexpected header: Content-Type");
        }
        if (dE.b("Content-Length") == null) {
            return new K(dE, body);
        }
        throw new IllegalArgumentException("Unexpected header: Content-Length");
    }

    public static boolean i(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static final void j(Throwable th) {
        HashMap map;
        r feature;
        if (!f7603b || th == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        StackTraceElement[] stackTrace = th.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "e.stackTrace");
        for (StackTraceElement stackTraceElement : stackTrace) {
            C3012t c3012t = C3012t.f19738a;
            String className = stackTraceElement.getClassName();
            Intrinsics.checkNotNullExpressionValue(className, "it.className");
            Intrinsics.checkNotNullParameter(className, "className");
            synchronized (C3012t.f19738a) {
                map = C3012t.f19739b;
                if (map.isEmpty()) {
                    map.put(r.AAM, new String[]{"com.facebook.appevents.aam."});
                    map.put(r.CodelessEvents, new String[]{"com.facebook.appevents.codeless."});
                    map.put(r.CloudBridge, new String[]{"com.facebook.appevents.cloudbridge."});
                    map.put(r.ErrorReport, new String[]{"com.facebook.internal.instrument.errorreport."});
                    map.put(r.AnrReport, new String[]{"com.facebook.internal.instrument.anrreport."});
                    map.put(r.PrivacyProtection, new String[]{"com.facebook.appevents.ml."});
                    map.put(r.SuggestedEvents, new String[]{"com.facebook.appevents.suggestedevents."});
                    map.put(r.RestrictiveDataFiltering, new String[]{"com.facebook.appevents.restrictivedatafilter.RestrictiveDataManager"});
                    map.put(r.IntelligentIntegrity, new String[]{"com.facebook.appevents.integrity.IntegrityManager"});
                    map.put(r.ProtectedMode, new String[]{"com.facebook.appevents.integrity.ProtectedModeManager"});
                    map.put(r.MACARuleMatching, new String[]{"com.facebook.appevents.integrity.MACARuleMatchingManager"});
                    map.put(r.BlocklistEvents, new String[]{"com.facebook.appevents.integrity.BlocklistEventsManager"});
                    map.put(r.FilterRedactedEvents, new String[]{"com.facebook.appevents.integrity.RedactedEventsManager"});
                    map.put(r.FilterSensitiveParams, new String[]{"com.facebook.appevents.integrity.SensitiveParamsManager"});
                    map.put(r.EventDeactivation, new String[]{"com.facebook.appevents.eventdeactivation."});
                    map.put(r.OnDeviceEventProcessing, new String[]{"com.facebook.appevents.ondeviceprocessing."});
                    map.put(r.IapLogging, new String[]{"com.facebook.appevents.iap."});
                    map.put(r.Monitoring, new String[]{"com.facebook.internal.logging.monitor"});
                }
            }
            Iterator it = map.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    feature = r.Unknown;
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                feature = (r) entry.getKey();
                String[] strArr = (String[]) entry.getValue();
                int length = strArr.length;
                int i7 = 0;
                while (i7 < length) {
                    String str = strArr[i7];
                    i7++;
                    if (u.g0(className, str, false)) {
                        break;
                    }
                }
            }
            if (feature != r.Unknown) {
                C3012t c3012t2 = C3012t.f19738a;
                Intrinsics.checkNotNullParameter(feature, "feature");
                SharedPreferences.Editor editorEdit = v.a().getSharedPreferences("com.facebook.internal.FEATURE_MANAGER", 0).edit();
                feature.getClass();
                editorEdit.putString(Intrinsics.stringPlus("FBSDKFeature", feature), "17.0.1").apply();
                hashSet.add(feature.toString());
            }
        }
        v vVar = v.f19952a;
        if (!com.facebook.L.c() || hashSet.isEmpty()) {
            return;
        }
        JSONArray features = new JSONArray((Collection) hashSet);
        Intrinsics.checkNotNullParameter(features, "features");
        d dVar = new d();
        dVar.f7937b = V4.b.f7929b;
        Long lValueOf = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
        dVar.f7942g = lValueOf;
        dVar.f7938c = features;
        StringBuffer stringBuffer = new StringBuffer("analysis_log_");
        stringBuffer.append(String.valueOf(lValueOf));
        stringBuffer.append(".json");
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuffer()\n            .append(InstrumentUtility.ANALYSIS_REPORT_PREFIX)\n            .append(timestamp.toString())\n            .append(\".json\")\n            .toString()");
        dVar.f7936a = string;
        dVar.b();
    }

    public static final int k(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (Exception unused) {
                int height = bitmap.getHeight() * bitmap.getWidth();
                Bitmap.Config config = bitmap.getConfig();
                return (config == Bitmap.Config.ALPHA_8 ? 1 : (config == Bitmap.Config.RGB_565 || config == Bitmap.Config.ARGB_4444) ? 2 : config == Bitmap.Config.RGBA_F16 ? 8 : 4) * height;
            }
        }
        throw new IllegalStateException(("Cannot obtain size for recycled bitmap: " + bitmap + " [" + bitmap.getWidth() + " x " + bitmap.getHeight() + "] + " + bitmap.getConfig()).toString());
    }

    public static S3.f l(Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        HashMap map = S3.f.f7278c;
        S3.f fVar = (S3.f) map.get(lifecycle);
        if (fVar != null) {
            return fVar;
        }
        S3.f fVar2 = new S3.f(lifecycle);
        map.put(lifecycle, fVar2);
        return fVar2;
    }

    public static int m(E2.f fVar, InputStream inputStream, ArrayList arrayList) throws IOException {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new x(inputStream, fVar);
        }
        inputStream.mark(5242880);
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            try {
                int iC = ((B2.d) arrayList.get(i7)).c(inputStream, fVar);
                if (iC != -1) {
                    return iC;
                }
            } finally {
                inputStream.reset();
            }
        }
        return -1;
    }

    public static ImageHeaderParser$ImageType n(E2.f fVar, InputStream inputStream, ArrayList arrayList) throws IOException {
        if (inputStream == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new x(inputStream, fVar);
        }
        inputStream.mark(5242880);
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            try {
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeB = ((B2.d) arrayList.get(i7)).b(inputStream);
                inputStream.reset();
                if (imageHeaderParser$ImageTypeB != ImageHeaderParser$ImageType.UNKNOWN) {
                    return imageHeaderParser$ImageTypeB;
                }
            } catch (Throwable th) {
                inputStream.reset();
                throw th;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    public static final long o(long j) {
        if (j < 0) {
            nb.g gVar = C4088a.f35201b;
            return C4088a.f35203d;
        }
        nb.g gVar2 = C4088a.f35201b;
        return C4088a.f35202c;
    }

    public static C0987D p(InterfaceC0984A type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new C0987D(EnumC0988E.f11829a, type);
    }

    public static final int q(Y9.d dVar, C0710f range) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        if (range.isEmpty()) {
            throw new IllegalArgumentException("Cannot get random in empty range: " + range);
        }
        int i7 = range.f9126a;
        int i9 = range.f9127b;
        if (i9 < Integer.MAX_VALUE) {
            dVar.getClass();
            return e.f8660b.d(i7, i9 + 1);
        }
        if (i7 <= Integer.MIN_VALUE) {
            dVar.getClass();
            return e.f8660b.b();
        }
        dVar.getClass();
        return e.f8660b.d(i7 - 1, i9) + 1;
    }

    public static final long r(long j, long j9, c cVar) {
        long j10 = j - j9;
        if (((j10 ^ j) & (~(j10 ^ j9))) >= 0) {
            return M4.l.G(j10, cVar);
        }
        c cVar2 = c.f35207c;
        if (cVar.compareTo(cVar2) >= 0) {
            return C4088a.j(o(j10));
        }
        long jM = P4.f.m(1L, cVar2, cVar);
        long j11 = (j / jM) - (j9 / jM);
        long j12 = (j % jM) - (j9 % jM);
        nb.g gVar = C4088a.f35201b;
        return C4088a.g(M4.l.G(j11, cVar2), M4.l.G(j12, cVar));
    }

    public static final void s(String str, String str2) {
        try {
            if (f7602a == null) {
                Class<?> cls = Class.forName(MadeWithUnityDetector.UNITY_PLAYER_CLASS_NAME);
                Intrinsics.checkNotNullExpressionValue(cls, "forName(UNITY_PLAYER_CLASS)");
                f7602a = cls;
            }
            Class cls2 = f7602a;
            if (cls2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("unityPlayer");
                throw null;
            }
            Method method = cls2.getMethod("UnitySendMessage", String.class, String.class, String.class);
            Class cls3 = f7602a;
            if (cls3 != null) {
                method.invoke(cls3, "UnityFacebookSDKPlugin", str, str2);
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("unityPlayer");
                throw null;
            }
        } catch (Exception e2) {
            Log.e("T8.a", "Failed to send message to Unity", e2);
        }
    }

    public static void t(Window window, boolean z3) {
        if (Build.VERSION.SDK_INT >= 30) {
            q0.a(window, z3);
            return;
        }
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z3 ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
    }
}
