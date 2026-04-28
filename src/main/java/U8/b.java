package U8;

import Aa.s;
import Fb.q;
import Fb.u;
import Ia.c;
import K9.F;
import K9.t;
import K9.w;
import Pb.O;
import S4.e;
import U5.k;
import Ya.m;
import Yb.d;
import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import c2.C1032d;
import c2.h;
import c2.i;
import com.facebook.v;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.ss.texturerender.TextureRenderKeys;
import dc.C;
import dc.C3332c;
import dc.C3333d;
import dc.D;
import dc.H;
import dc.I;
import dc.J;
import dc.L;
import dc.x;
import dc.z;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import k6.C3778c;
import k6.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import m.AbstractC3879d;
import org.json.JSONArray;
import org.json.JSONObject;
import qa.AbstractC4285c;
import qa.C4286d;
import y0.AbstractC4653o;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f7848b = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7849a;

    public /* synthetic */ b(int i7) {
        this.f7849a = i7;
    }

    public static synchronized boolean A() {
        try {
            if (f7848b) {
                return true;
            }
            a.a();
            try {
                try {
                    System.loadLibrary("vcbasekit");
                    f7848b = true;
                } catch (UnsatisfiedLinkError e2) {
                    Log.e("vcbasekit", "Can't link vcbasekit:" + e2.getMessage());
                }
            } catch (Throwable th) {
                Log.e("vcbasekit", "Can't load vcbasekit:" + th.getMessage());
            }
            return f7848b;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static final void B(s sVar, String key, Boolean bool) {
        Intrinsics.checkNotNullParameter(sVar, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        sVar.b(bool == null ? u.f3127a : new q(bool, false), key);
    }

    public static final void C(s sVar, String key, Integer num) {
        Intrinsics.checkNotNullParameter(sVar, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        sVar.b(d.G(num), key);
    }

    public static final void D(s sVar, String key, String str) {
        Intrinsics.checkNotNullParameter(sVar, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        sVar.b(d.H(str), key);
    }

    public static final C3332c L(Socket socket) throws IOException {
        Logger logger = x.f31261a;
        Intrinsics.checkNotNullParameter(socket, "<this>");
        I i7 = new I(socket);
        OutputStream outputStream = socket.getOutputStream();
        Intrinsics.checkNotNullExpressionValue(outputStream, "getOutputStream(...)");
        z sink = new z(outputStream, i7);
        Intrinsics.checkNotNullParameter(sink, "sink");
        return new C3332c(i7, sink);
    }

    public static final z M(OutputStream outputStream) {
        Logger logger = x.f31261a;
        Intrinsics.checkNotNullParameter(outputStream, "<this>");
        return new z(outputStream, new L());
    }

    public static z N(File file) {
        Logger logger = x.f31261a;
        Intrinsics.checkNotNullParameter(file, "<this>");
        return M(new FileOutputStream(file, false));
    }

    public static final C3333d O(File file) {
        Logger logger = x.f31261a;
        Intrinsics.checkNotNullParameter(file, "<this>");
        return new C3333d(new FileInputStream(file), L.f31200d);
    }

    public static final C3333d P(InputStream inputStream) {
        Logger logger = x.f31261a;
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        return new C3333d(inputStream, new L());
    }

    public static final C3333d Q(Socket socket) throws IOException {
        Logger logger = x.f31261a;
        Intrinsics.checkNotNullParameter(socket, "<this>");
        I i7 = new I(socket);
        InputStream inputStream = socket.getInputStream();
        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
        C3333d source = new C3333d(inputStream, i7);
        Intrinsics.checkNotNullParameter(source, "source");
        return new C3333d(i7, source);
    }

    public static void R(Activity activity) {
        View viewB;
        Intrinsics.checkNotNullParameter(activity, "activity");
        int iHashCode = activity.hashCode();
        HashMap map = e.f7297d;
        HashMap map2 = null;
        if (!Y4.a.b(e.class)) {
            try {
                map2 = e.f7297d;
            } catch (Throwable th) {
                Y4.a.a(e.class, th);
            }
        }
        Integer numValueOf = Integer.valueOf(iHashCode);
        Object eVar = map2.get(numValueOf);
        if (eVar == null) {
            eVar = new e(activity);
            map2.put(numValueOf, eVar);
        }
        e eVar2 = (e) eVar;
        if (Y4.a.b(e.class)) {
            return;
        }
        try {
        } catch (Throwable th2) {
            Y4.a.a(e.class, th2);
        }
        if (Y4.a.b(eVar2)) {
            return;
        }
        try {
            if (!eVar2.f7300c.getAndSet(true) && (viewB = O4.e.b((Activity) eVar2.f7298a.get())) != null) {
                ViewTreeObserver viewTreeObserver = viewB.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.addOnGlobalLayoutListener(eVar2);
                    eVar2.a();
                    return;
                }
                return;
                Y4.a.a(e.class, th2);
            }
        } catch (Throwable th3) {
            Y4.a.a(eVar2, th3);
        }
    }

    public static void S(Activity activity) {
        View viewB;
        Intrinsics.checkNotNullParameter(activity, "activity");
        int iHashCode = activity.hashCode();
        HashMap map = e.f7297d;
        HashMap map2 = null;
        if (!Y4.a.b(e.class)) {
            try {
                map2 = e.f7297d;
            } catch (Throwable th) {
                Y4.a.a(e.class, th);
            }
        }
        e eVar = (e) map2.remove(Integer.valueOf(iHashCode));
        if (eVar == null || Y4.a.b(e.class)) {
            return;
        }
        try {
            if (!Y4.a.b(eVar)) {
                try {
                    if (eVar.f7300c.getAndSet(false) && (viewB = O4.e.b((Activity) eVar.f7298a.get())) != null) {
                        ViewTreeObserver viewTreeObserver = viewB.getViewTreeObserver();
                        if (viewTreeObserver.isAlive()) {
                            viewTreeObserver.removeOnGlobalLayoutListener(eVar);
                        }
                    }
                } catch (Throwable th2) {
                    Y4.a.a(eVar, th2);
                }
            }
        } catch (Throwable th3) {
            Y4.a.a(e.class, th3);
        }
    }

    public static final List T(List list) {
        int size = list.size();
        return size != 0 ? size != 1 ? Collections.unmodifiableList(new ArrayList(list)) : Collections.singletonList(t.C0(list)) : w.f4882a;
    }

    public static final Map U(Map map) {
        int size = map.size();
        if (size == 0) {
            F.x();
            return K9.x.f4883a;
        }
        if (size != 1) {
            return Collections.unmodifiableMap(new LinkedHashMap(map));
        }
        Map.Entry entry = (Map.Entry) t.B0(map.entrySet());
        return Collections.singletonMap(entry.getKey(), entry.getValue());
    }

    public static final Bundle V(String serverClientId) {
        Intrinsics.checkNotNullParameter(serverClientId, "serverClientId");
        Bundle bundle = new Bundle();
        bundle.putString("com.google.android.libraries.identity.googleid.siwg.BUNDLE_KEY_SERVER_CLIENT_ID", serverClientId);
        bundle.putString("com.google.android.libraries.identity.googleid.siwg.BUNDLE_KEY_NONCE", null);
        bundle.putString("com.google.android.libraries.identity.googleid.siwg.BUNDLE_KEY_HOSTED_DOMAIN_FILTER", null);
        bundle.putBoolean("com.google.android.libraries.identity.googleid.siwg.BUNDLE_KEY_AUTO_SELECT_ENABLED", true);
        bundle.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_GOOGLE_ID_TOKEN_SUBTYPE", "com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_SIWG_CREDENTIAL");
        return bundle;
    }

    public static final z a(File file) {
        Logger logger = x.f31261a;
        Intrinsics.checkNotNullParameter(file, "<this>");
        return M(new FileOutputStream(file, true));
    }

    public static String b(int i7, int i9, String str) {
        if (i7 < 0) {
            return d.f0("%s (%s) must not be negative", str, Integer.valueOf(i7));
        }
        if (i9 >= 0) {
            return d.f0("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i7), Integer.valueOf(i9));
        }
        throw new IllegalArgumentException(AbstractC4653o.a(26, i9, "negative size: "));
    }

    public static final C c(H h9) {
        Intrinsics.checkNotNullParameter(h9, "<this>");
        return new C(h9);
    }

    public static final D d(J j) {
        Intrinsics.checkNotNullParameter(j, "<this>");
        return new D(j);
    }

    public static final V4.d e(String str, String str2) {
        V4.d dVar = new V4.d();
        dVar.f7937b = V4.b.f7930c;
        Context contextA = v.a();
        String str3 = null;
        try {
            PackageInfo packageInfo = contextA.getPackageManager().getPackageInfo(contextA.getPackageName(), 0);
            if (packageInfo != null) {
                str3 = packageInfo.versionName;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        dVar.f7939d = str3;
        dVar.f7940e = str;
        dVar.f7941f = str2;
        Long lValueOf = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
        dVar.f7942g = lValueOf;
        StringBuffer stringBuffer = new StringBuffer("anr_log_");
        stringBuffer.append(String.valueOf(lValueOf));
        stringBuffer.append(".json");
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuffer()\n            .append(InstrumentUtility.ANR_REPORT_PREFIX)\n            .append(timestamp.toString())\n            .append(\".json\")\n            .toString()");
        dVar.f7936a = string;
        return dVar;
    }

    public static final V4.d f(Throwable th, V4.b t10) {
        PackageInfo packageInfo;
        Intrinsics.checkNotNullParameter(t10, "t");
        V4.d dVar = new V4.d();
        dVar.f7937b = t10;
        Context contextA = v.a();
        String string = null;
        Throwable th2 = null;
        try {
            packageInfo = contextA.getPackageManager().getPackageInfo(contextA.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
        }
        String str = packageInfo == null ? null : packageInfo.versionName;
        dVar.f7939d = str;
        dVar.f7940e = th == null ? null : th.getCause() == null ? th.toString() : String.valueOf(th.getCause());
        if (th != null) {
            JSONArray jSONArray = new JSONArray();
            while (th != null && th != th2) {
                StackTraceElement[] stackTrace = th.getStackTrace();
                Intrinsics.checkNotNullExpressionValue(stackTrace, "t.stackTrace");
                int length = stackTrace.length;
                int i7 = 0;
                while (i7 < length) {
                    StackTraceElement stackTraceElement = stackTrace[i7];
                    i7++;
                    jSONArray.put(stackTraceElement.toString());
                }
                th2 = th;
                th = th.getCause();
            }
            string = jSONArray.toString();
        }
        dVar.f7941f = string;
        Long lValueOf = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
        dVar.f7942g = lValueOf;
        StringBuffer stringBuffer = new StringBuffer();
        int iOrdinal = t10.ordinal();
        stringBuffer.append(iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? iOrdinal != 5 ? "Unknown" : "thread_check_log_" : "shield_log_" : "crash_log_" : "anr_log_" : "analysis_log_");
        stringBuffer.append(String.valueOf(lValueOf));
        stringBuffer.append(".json");
        String string2 = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "StringBuffer().append(t.logPrefix).append(timestamp.toString()).append(\".json\").toString()");
        dVar.f7936a = string2;
        return dVar;
    }

    public static void j(int i7, int i9) {
        String strF0;
        if (i7 < 0 || i7 >= i9) {
            if (i7 < 0) {
                strF0 = d.f0("%s (%s) must not be negative", TextureRenderKeys.KEY_IS_INDEX, Integer.valueOf(i7));
            } else {
                if (i9 < 0) {
                    throw new IllegalArgumentException(AbstractC4653o.a(26, i9, "negative size: "));
                }
                strF0 = d.f0("%s (%s) must be less than size (%s)", TextureRenderKeys.KEY_IS_INDEX, Integer.valueOf(i7), Integer.valueOf(i9));
            }
            throw new IndexOutOfBoundsException(strF0);
        }
    }

    public static void k(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void l(int i7, int i9) {
        if (i7 < 0 || i7 > i9) {
            throw new IndexOutOfBoundsException(b(i7, i9, TextureRenderKeys.KEY_IS_INDEX));
        }
    }

    public static void m(int i7, int i9, int i10) {
        if (i7 < 0 || i9 < i7 || i9 > i10) {
            throw new IndexOutOfBoundsException((i7 < 0 || i7 > i10) ? b(i7, i10, "start index") : (i9 < 0 || i9 > i10) ? b(i9, i10, "end index") : d.f0("end index (%s) must not be less than start index (%s)", Integer.valueOf(i9), Integer.valueOf(i7)));
        }
    }

    public static void n(int i7, int i9, int i10) {
        if (i7 < 0 || i9 > i10) {
            StringBuilder sbS = AbstractC3879d.s("fromIndex: ", i7, ", toIndex: ", i9, ", size: ");
            sbS.append(i10);
            throw new IndexOutOfBoundsException(sbS.toString());
        }
        if (i7 > i9) {
            throw new IllegalArgumentException(Z1.a.e(i7, i9, "fromIndex: ", " > toIndex: "));
        }
    }

    public static void o(boolean z3, String str) {
        if (!z3) {
            throw new IllegalStateException(str);
        }
    }

    public static final C4286d p(Annotation[] annotationArr, c fqName) {
        Annotation annotation;
        Intrinsics.checkNotNullParameter(annotationArr, "<this>");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        int length = annotationArr.length;
        int i7 = 0;
        while (true) {
            if (i7 >= length) {
                annotation = null;
                break;
            }
            annotation = annotationArr[i7];
            if (Intrinsics.areEqual(AbstractC4285c.a(com.bumptech.glide.d.y(com.bumptech.glide.d.v(annotation))).a(), fqName)) {
                break;
            }
            i7++;
        }
        if (annotation != null) {
            return new C4286d(annotation);
        }
        return null;
    }

    public static O q(String protocol) throws IOException {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        if (Intrinsics.areEqual(protocol, "http/1.0")) {
            return O.HTTP_1_0;
        }
        if (Intrinsics.areEqual(protocol, "http/1.1")) {
            return O.HTTP_1_1;
        }
        if (Intrinsics.areEqual(protocol, "h2_prior_knowledge")) {
            return O.H2_PRIOR_KNOWLEDGE;
        }
        if (Intrinsics.areEqual(protocol, "h2")) {
            return O.HTTP_2;
        }
        if (Intrinsics.areEqual(protocol, "spdy/3.1")) {
            return O.SPDY_3;
        }
        if (Intrinsics.areEqual(protocol, "quic")) {
            return O.QUIC;
        }
        throw new IOException("Unexpected protocol: ".concat(protocol));
    }

    public static final ArrayList r(Annotation[] annotationArr) {
        Intrinsics.checkNotNullParameter(annotationArr, "<this>");
        ArrayList arrayList = new ArrayList(annotationArr.length);
        for (Annotation annotation : annotationArr) {
            arrayList.add(new C4286d(annotation));
        }
        return arrayList;
    }

    public static final g s() {
        Intrinsics.checkNotNullParameter(C3778c.f33923b, "<this>");
        g gVarC = g.c();
        Intrinsics.checkNotNullExpressionValue(gVarC, "getInstance()");
        return gVarC;
    }

    public static final Object v(m mVar, ba.z p7) {
        Intrinsics.checkNotNullParameter(mVar, "<this>");
        Intrinsics.checkNotNullParameter(p7, "p");
        return mVar.invoke();
    }

    public static final boolean x(AssertionError assertionError) {
        Logger logger = x.f31261a;
        Intrinsics.checkNotNullParameter(assertionError, "<this>");
        if (assertionError.getCause() == null) {
            return false;
        }
        String message = assertionError.getMessage();
        return message != null ? mb.u.F(message, "getsockname failed", false) : false;
    }

    public static final V4.d z(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        V4.d dVar = new V4.d();
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "file.name");
        dVar.f7936a = name;
        dVar.f7937b = mb.u.g0(name, "crash_log_", false) ? V4.b.f7931d : mb.u.g0(name, "shield_log_", false) ? V4.b.f7932e : mb.u.g0(name, "thread_check_log_", false) ? V4.b.f7933f : mb.u.g0(name, "analysis_log_", false) ? V4.b.f7929b : mb.u.g0(name, "anr_log_", false) ? V4.b.f7930c : V4.b.f7928a;
        JSONObject jSONObjectH0 = d.h0(name);
        if (jSONObjectH0 != null) {
            dVar.f7942g = Long.valueOf(jSONObjectH0.optLong(CampaignEx.JSON_KEY_TIMESTAMP, 0L));
            dVar.f7939d = jSONObjectH0.optString("app_version", null);
            dVar.f7940e = jSONObjectH0.optString("reason", null);
            dVar.f7941f = jSONObjectH0.optString("callstack", null);
            dVar.f7938c = jSONObjectH0.optJSONArray("feature_names");
        }
        return dVar;
    }

    public abstract void E(h hVar, h hVar2);

    public abstract void F(h hVar, Thread thread);

    public abstract void G(boolean z3);

    public abstract void H(boolean z3);

    public abstract void I();

    public abstract void J(k kVar, float f5);

    public abstract void K();

    public abstract boolean g(i iVar, C1032d c1032d, C1032d c1032d2);

    public abstract boolean h(i iVar, Object obj, Object obj2);

    public int hashCode() {
        switch (this.f7849a) {
            case 2:
                return toString().hashCode();
            default:
                return super.hashCode();
        }
    }

    public abstract boolean i(i iVar, h hVar, h hVar2);

    public abstract int t();

    public String toString() {
        switch (this.f7849a) {
            case 2:
                String simpleName = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
                Intrinsics.checkNotNull(simpleName);
                return simpleName;
            default:
                return super.toString();
        }
    }

    public abstract float u(k kVar);

    public abstract void w(int i7);

    public abstract boolean y();
}
