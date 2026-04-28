package Rb;

import B.I;
import B.RunnableC0324a;
import J0.k;
import J0.l;
import J0.n;
import K2.E;
import K9.q;
import K9.w;
import Pb.O;
import R0.C0618a;
import R0.InterfaceC0623f;
import Ya.o;
import android.graphics.Bitmap;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.Surface;
import androidx.work.r;
import c0.RunnableC1022d;
import c7.m;
import com.adjust.sdk.Constants;
import com.android.installreferrer.api.InstallReferrerClient;
import com.applovin.impl.N;
import com.example.shortsky.ad.model.AdInfoModel;
import com.facebook.A;
import com.facebook.B;
import com.facebook.C;
import com.facebook.C1135a;
import com.facebook.C2986b;
import com.facebook.C2990f;
import com.facebook.G;
import com.facebook.H;
import com.facebook.appevents.j;
import com.facebook.internal.AbstractC3003j;
import com.facebook.internal.L;
import com.facebook.p;
import com.facebook.v;
import com.facebook.y;
import com.facebook.z;
import com.google.gson.internal.bind.C3037f;
import com.google.gson.x;
import com.hjq.toast.Toaster;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.kuaishou.weapon.p0.bg;
import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import com.vungle.ads.internal.signals.SignalManager;
import dc.C3337h;
import dc.C3340k;
import g7.C3517a;
import g7.EnumC3518b;
import h0.AbstractC3574m;
import h0.C3573l;
import h0.C3575n;
import h0.InterfaceC3563b;
import h7.EnumC3629a;
import java.io.File;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.ref.ReferenceQueue;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import k0.C3735a;
import k0.InterfaceC3736b;
import k7.C3783b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import mb.u;
import n4.C4019d;
import n6.C4034b;
import n7.C4039a;
import n7.C4040b;
import n7.C4041c;
import ob.AbstractC4133C;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import x0.C4584b;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements B1.c, N3.a, D6.f, E6.a, F2.a, k, E, Q2.k, InterfaceC0623f, m, InterfaceC3563b, InterfaceC3736b, h7.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile c f7083b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7084a;

    public /* synthetic */ c(int i7) {
        this.f7084a = i7;
    }

    public static HttpURLConnection A(URL url) throws IOException {
        URLConnection uRLConnectionOpenConnection = url.openConnection();
        if (uRLConnectionOpenConnection == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        if (C.f19385l == null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            C.f19385l = N.m("%s.%s", "java.lang.String.format(format, *args)", 2, new Object[]{"FBAndroidSDK", "17.0.1"});
        }
        httpURLConnection.setRequestProperty(Command.HTTP_HEADER_USER_AGENT, C.f19385l);
        httpURLConnection.setRequestProperty("Accept-Language", Locale.getDefault().toString());
        httpURLConnection.setChunkedStreamingMode(0);
        return httpURLConnection;
    }

    public static ArrayList B(com.facebook.E requests) throws Throwable {
        Exception exc;
        HttpURLConnection httpURLConnectionT;
        ArrayList arrayListC;
        Intrinsics.checkNotNullParameter(requests, "requests");
        AbstractC3003j.i(requests);
        HttpURLConnection httpURLConnection = null;
        try {
            httpURLConnectionT = T(requests);
            exc = null;
        } catch (Exception e2) {
            exc = e2;
            httpURLConnectionT = null;
        } catch (Throwable th) {
            th = th;
            L.l(httpURLConnection);
            throw th;
        }
        try {
            if (httpURLConnectionT != null) {
                arrayListC = C(requests, httpURLConnectionT);
            } else {
                ArrayList arrayListD = com.bumptech.glide.c.d(requests.f19412c, null, new p(exc));
                Q(requests, arrayListD);
                arrayListC = arrayListD;
            }
            L.l(httpURLConnectionT);
            return arrayListC;
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection = httpURLConnectionT;
            L.l(httpURLConnection);
            throw th;
        }
    }

    public static ArrayList C(com.facebook.E requests, HttpURLConnection connection) {
        ArrayList arrayListD;
        Intrinsics.checkNotNullParameter(connection, "connection");
        Intrinsics.checkNotNullParameter(requests, "requests");
        H h9 = H.f19423a;
        Intrinsics.checkNotNullParameter(connection, "connection");
        Intrinsics.checkNotNullParameter(requests, "requests");
        InputStream errorStream = null;
        try {
            try {
            } catch (p e2) {
                B8.c cVar = com.facebook.internal.E.f19623c;
                B8.c.p(h9, "Response", "Response <Error>: %s", e2);
                arrayListD = com.bumptech.glide.c.d(requests, connection, e2);
            } catch (Exception e10) {
                B8.c cVar2 = com.facebook.internal.E.f19623c;
                B8.c.p(h9, "Response", "Response <Error>: %s", e10);
                arrayListD = com.bumptech.glide.c.d(requests, connection, new p(e10));
            }
            if (!v.g()) {
                Log.e("com.facebook.F", "GraphRequest can't be used when Facebook SDK isn't fully initialized");
                throw new p("GraphRequest can't be used when Facebook SDK isn't fully initialized");
            }
            errorStream = connection.getResponseCode() >= 400 ? connection.getErrorStream() : connection.getInputStream();
            arrayListD = com.bumptech.glide.c.i(errorStream, connection, requests);
            L.e(errorStream);
            L.l(connection);
            int size = requests.f19412c.size();
            if (size != arrayListD.size()) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(Locale.US, "Received %d responses while expecting %d", Arrays.copyOf(new Object[]{Integer.valueOf(arrayListD.size()), Integer.valueOf(size)}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(locale, format, *args)");
                throw new p(str);
            }
            Q(requests, arrayListD);
            C2990f c2990fF = C2990f.f19573f.F();
            C1135a c1135a = c2990fF.f19577c;
            if (c1135a != null) {
                long time = new Date().getTime();
                if (c1135a.f19461f.f19588a && time - c2990fF.f19579e.getTime() > bg.f21111s && time - c1135a.f19462g.getTime() > SignalManager.TWENTY_FOUR_HOURS_MILLIS) {
                    if (Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
                        c2990fF.a();
                    } else {
                        new Handler(Looper.getMainLooper()).post(new RunnableC0324a(c2990fF, 23));
                    }
                }
            }
            return arrayListD;
        } catch (Throwable th) {
            L.e(null);
            throw th;
        }
    }

    public static j D() {
        j jVar;
        synchronized (com.facebook.appevents.k.c()) {
            jVar = null;
            if (!Y4.a.b(com.facebook.appevents.k.class)) {
                try {
                    jVar = j.f19519a;
                } catch (Throwable th) {
                    Y4.a.a(com.facebook.appevents.k.class, th);
                }
            }
        }
        return jVar;
    }

    public static String E() {
        N6.e callback = new N6.e(22);
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!v.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("is_referrer_updated", false)) {
            InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(v.a()).build();
            try {
                installReferrerClientBuild.startConnection(new V6.c(installReferrerClientBuild, callback));
            } catch (Exception unused) {
            }
        }
        return v.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getString(Constants.INSTALL_REFERRER, null);
    }

    public static void G() {
        synchronized (com.facebook.appevents.k.c()) {
            if (com.facebook.appevents.k.b() != null) {
                return;
            }
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
            if (!Y4.a.b(com.facebook.appevents.k.class)) {
                try {
                    com.facebook.appevents.k.f19522c = scheduledThreadPoolExecutor;
                } catch (Throwable th) {
                    Y4.a.a(com.facebook.appevents.k.class, th);
                }
            }
            H4.a aVar = new H4.a(16);
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutorB = com.facebook.appevents.k.b();
            if (scheduledThreadPoolExecutorB == null) {
                throw new IllegalStateException("Required value was null.");
            }
            scheduledThreadPoolExecutorB.scheduleAtFixedRate(aVar, 0L, 86400L, TimeUnit.SECONDS);
        }
    }

    public static boolean H() {
        return Intrinsics.areEqual("Dalvik", System.getProperty("java.vm.name"));
    }

    public static boolean I(Object obj) {
        return (obj instanceof Bitmap) || (obj instanceof byte[]) || (obj instanceof Uri) || (obj instanceof ParcelFileDescriptor) || (obj instanceof B);
    }

    public static boolean J(Object obj) {
        return (obj instanceof String) || (obj instanceof Boolean) || (obj instanceof Number) || (obj instanceof Date);
    }

    public static C K(C1135a c1135a, String str, z zVar) {
        return new C(c1135a, str, null, null, zVar);
    }

    public static C L(C1135a c1135a, String str, JSONObject jSONObject, z zVar) {
        C c5 = new C(c1135a, str, null, G.f19421b, zVar);
        c5.f19388c = jSONObject;
        return c5;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void M(org.json.JSONObject r7, java.lang.String r8, com.facebook.A r9) {
        /*
            java.util.regex.Pattern r0 = com.facebook.C.k
            java.util.regex.Matcher r0 = r0.matcher(r8)
            boolean r1 = r0.matches()
            r2 = 1
            if (r1 == 0) goto L17
            java.lang.String r0 = r0.group(r2)
            java.lang.String r1 = "matcher.group(1)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            goto L18
        L17:
            r0 = r8
        L18:
            java.lang.String r1 = "me/"
            r3 = 0
            boolean r1 = mb.u.g0(r0, r1, r3)
            if (r1 != 0) goto L2c
            java.lang.String r1 = "/me/"
            boolean r0 = mb.u.g0(r0, r1, r3)
            if (r0 == 0) goto L2a
            goto L2c
        L2a:
            r8 = r3
            goto L42
        L2c:
            java.lang.String r0 = ":"
            r1 = 6
            int r0 = mb.u.P(r8, r0, r3, r3, r1)
            java.lang.String r4 = "?"
            int r8 = mb.u.P(r8, r4, r3, r3, r1)
            r1 = 3
            if (r0 <= r1) goto L2a
            r1 = -1
            if (r8 == r1) goto L41
            if (r0 >= r8) goto L2a
        L41:
            r8 = r2
        L42:
            java.util.Iterator r0 = r7.keys()
        L46:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L71
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r4 = r7.opt(r1)
            if (r8 == 0) goto L62
            java.lang.String r5 = "image"
            boolean r5 = mb.u.J(r1, r5)
            if (r5 == 0) goto L62
            r5 = r2
            goto L63
        L62:
            r5 = r3
        L63:
            java.lang.String r6 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r6)
            java.lang.String r6 = "value"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r6)
            N(r1, r4, r9, r5)
            goto L46
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Rb.c.M(org.json.JSONObject, java.lang.String, com.facebook.A):void");
    }

    public static void N(String str, Object obj, A a3, boolean z3) {
        Class<?> cls = obj.getClass();
        if (JSONObject.class.isAssignableFrom(cls)) {
            JSONObject jSONObject = (JSONObject) obj;
            if (z3) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String strM = N.m("%s[%s]", "java.lang.String.format(format, *args)", 2, new Object[]{str, next});
                    Object objOpt = jSONObject.opt(next);
                    Intrinsics.checkNotNullExpressionValue(objOpt, "jsonObject.opt(propertyName)");
                    N(strM, objOpt, a3, z3);
                }
                return;
            }
            if (jSONObject.has("id")) {
                String strOptString = jSONObject.optString("id");
                Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(\"id\")");
                N(str, strOptString, a3, z3);
                return;
            } else if (jSONObject.has("url")) {
                String strOptString2 = jSONObject.optString("url");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "jsonObject.optString(\"url\")");
                N(str, strOptString2, a3, z3);
                return;
            } else {
                if (jSONObject.has("fbsdk:create_object")) {
                    String string = jSONObject.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "jsonObject.toString()");
                    N(str, string, a3, z3);
                    return;
                }
                return;
            }
        }
        if (!JSONArray.class.isAssignableFrom(cls)) {
            if (String.class.isAssignableFrom(cls) || Number.class.isAssignableFrom(cls) || Boolean.class.isAssignableFrom(cls)) {
                a3.a(str, obj.toString());
                return;
            }
            if (!Date.class.isAssignableFrom(cls)) {
                String str2 = C.j;
                v vVar = v.f19952a;
                return;
            } else {
                String str3 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) obj);
                Intrinsics.checkNotNullExpressionValue(str3, "iso8601DateFormat.format(date)");
                a3.a(str, str3);
                return;
            }
        }
        JSONArray jSONArray = (JSONArray) obj;
        int length = jSONArray.length();
        if (length <= 0) {
            return;
        }
        int i7 = 0;
        while (true) {
            int i9 = i7 + 1;
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str4 = String.format(Locale.ROOT, "%s[%d]", Arrays.copyOf(new Object[]{str, Integer.valueOf(i7)}, 2));
            Intrinsics.checkNotNullExpressionValue(str4, "java.lang.String.format(locale, format, *args)");
            Object objOpt2 = jSONArray.opt(i7);
            Intrinsics.checkNotNullExpressionValue(objOpt2, "jsonArray.opt(i)");
            N(str4, objOpt2, a3, z3);
            if (i9 >= length) {
                return;
            } else {
                i7 = i9;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    public static void O(com.facebook.E requests, com.facebook.internal.E e2, int i7, URL url, FilterOutputStream outputStream, boolean z3) throws JSONException {
        String strB;
        ?? r22 = 1;
        Intrinsics.checkNotNullParameter(outputStream, "outputStream");
        I.e eVar = new I.e();
        eVar.f3871c = outputStream;
        eVar.f3872d = e2;
        eVar.f3869a = true;
        eVar.f3870b = z3;
        if (i7 == 1) {
            C c5 = (C) requests.f19412c.get(0);
            HashMap map = new HashMap();
            for (String key : c5.f19389d.keySet()) {
                Object obj = c5.f19389d.get(key);
                if (I(obj)) {
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    map.put(key, new y(c5, obj));
                }
            }
            Intrinsics.checkNotNullParameter("  Parameters:\n", "string");
            e2.c();
            Bundle bundle = c5.f19389d;
            for (String key2 : bundle.keySet()) {
                Object obj2 = bundle.get(key2);
                if (J(obj2)) {
                    Intrinsics.checkNotNullExpressionValue(key2, "key");
                    eVar.m(key2, obj2, c5);
                }
            }
            Intrinsics.checkNotNullParameter("  Attachments:\n", "string");
            e2.c();
            R(map, eVar);
            JSONObject jSONObject = c5.f19388c;
            if (jSONObject != null) {
                String path = url.getPath();
                Intrinsics.checkNotNullExpressionValue(path, "url.path");
                M(jSONObject, path, eVar);
                return;
            }
            return;
        }
        requests.getClass();
        Iterator<E> it = requests.iterator();
        while (true) {
            if (it.hasNext()) {
                C1135a c1135a = ((C) it.next()).f19386a;
                if (c1135a != null) {
                    strB = c1135a.f19463h;
                    break;
                }
            } else {
                String str = C.j;
                strB = v.b();
                break;
            }
        }
        if (strB.length() == 0) {
            throw new p("App ID was not specified at the request or Settings.");
        }
        eVar.a("batch_app_id", strB);
        HashMap map2 = new HashMap();
        JSONArray requestJsonArray = new JSONArray();
        Iterator it2 = requests.iterator();
        while (it2.hasNext()) {
            C c8 = (C) it2.next();
            c8.getClass();
            JSONObject jSONObject2 = new JSONObject();
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str2 = String.format("https://graph.%s", Arrays.copyOf(new Object[]{v.e()}, (int) r22));
            Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(format, *args)");
            String strH = c8.h(str2);
            c8.a();
            Uri uri = Uri.parse(c8.b(strH, r22));
            String strM = N.m("%s?%s", "java.lang.String.format(format, *args)", 2, new Object[]{uri.getPath(), uri.getQuery()});
            jSONObject2.put("relative_url", strM);
            jSONObject2.put("method", c8.f19393h);
            C1135a c1135a2 = c8.f19386a;
            if (c1135a2 != null) {
                com.facebook.internal.E.f19623c.t(c1135a2.f19460e);
            }
            ArrayList arrayList = new ArrayList();
            Iterator<String> it3 = c8.f19389d.keySet().iterator();
            while (true) {
                boolean zHasNext = it3.hasNext();
                String str3 = C.j;
                if (!zHasNext) {
                    break;
                }
                Object obj3 = c8.f19389d.get(it3.next());
                if (I(obj3)) {
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                    String str4 = String.format(Locale.ROOT, "%s%d", Arrays.copyOf(new Object[]{"file", Integer.valueOf(map2.size())}, 2));
                    Intrinsics.checkNotNullExpressionValue(str4, "java.lang.String.format(locale, format, *args)");
                    arrayList.add(str4);
                    map2.put(str4, new y(c8, obj3));
                    it2 = it2;
                }
            }
            Iterator it4 = it2;
            if (!arrayList.isEmpty()) {
                jSONObject2.put("attached_files", TextUtils.join(",", arrayList));
            }
            JSONObject jSONObject3 = c8.f19388c;
            if (jSONObject3 != null) {
                ArrayList arrayList2 = new ArrayList();
                M(jSONObject3, strM, new P2.c(arrayList2));
                jSONObject2.put(TtmlNode.TAG_BODY, TextUtils.join("&", arrayList2));
            }
            requestJsonArray.put(jSONObject2);
            it2 = it4;
            r22 = 1;
        }
        Intrinsics.checkNotNullParameter("batch", "key");
        Intrinsics.checkNotNullParameter(requestJsonArray, "requestJsonArray");
        Intrinsics.checkNotNullParameter(requests, "requests");
        String string = requestJsonArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "requestJsonArray.toString()");
        eVar.a("batch", string);
        Intrinsics.checkNotNullParameter("  Attachments:\n", "string");
        e2.c();
        R(map2, eVar);
    }

    public static void P(C3517a c3517a) {
        if (c3517a instanceof C3037f) {
            C3037f c3037f = (C3037f) c3517a;
            c3037f.j0(EnumC3518b.f32366e);
            Map.Entry entry = (Map.Entry) ((Iterator) c3037f.n0()).next();
            c3037f.p0(entry.getValue());
            c3037f.p0(new x((String) entry.getKey()));
            return;
        }
        int iL = c3517a.f32355g;
        if (iL == 0) {
            iL = c3517a.l();
        }
        if (iL == 13) {
            c3517a.f32355g = 9;
        } else if (iL == 12) {
            c3517a.f32355g = 8;
        } else {
            if (iL != 14) {
                throw c3517a.i0("a name");
            }
            c3517a.f32355g = 10;
        }
    }

    public static void Q(com.facebook.E requests, ArrayList responses) {
        Intrinsics.checkNotNullParameter(requests, "requests");
        Intrinsics.checkNotNullParameter(responses, "responses");
        int size = requests.f19412c.size();
        ArrayList arrayList = new ArrayList();
        if (size > 0) {
            int i7 = 0;
            while (true) {
                int i9 = i7 + 1;
                C c5 = (C) requests.f19412c.get(i7);
                if (c5.f19392g != null) {
                    arrayList.add(new Pair(c5.f19392g, responses.get(i7)));
                }
                if (i9 >= size) {
                    break;
                } else {
                    i7 = i9;
                }
            }
        }
        if (arrayList.size() > 0) {
            RunnableC1022d runnableC1022d = new RunnableC1022d(11, arrayList, requests);
            Handler handler = requests.f19410a;
            if ((handler == null ? null : Boolean.valueOf(handler.post(runnableC1022d))) == null) {
                runnableC1022d.run();
            }
        }
    }

    public static void R(HashMap map, I.e eVar) {
        for (Map.Entry entry : map.entrySet()) {
            String str = C.j;
            if (I(((y) entry.getValue()).f19971b)) {
                eVar.m((String) entry.getKey(), ((y) entry.getValue()).f19971b, ((y) entry.getValue()).f19970a);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void S(com.facebook.E r13, java.net.HttpURLConnection r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 309
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Rb.c.S(com.facebook.E, java.net.HttpURLConnection):void");
    }

    public static HttpURLConnection T(com.facebook.E requests) throws Throwable {
        URL url;
        Intrinsics.checkNotNullParameter(requests, "requests");
        Intrinsics.checkNotNullParameter(requests, "requests");
        Iterator<E> it = requests.iterator();
        while (it.hasNext()) {
            C c5 = (C) it.next();
            if (G.f19420a == c5.f19393h && L.D(c5.f19389d.getString("fields"))) {
                B8.c cVar = com.facebook.internal.E.f19623c;
                H h9 = H.f19427e;
                StringBuilder sb2 = new StringBuilder("GET requests for /");
                String str = c5.f19387b;
                if (str == null) {
                    str = "";
                }
                sb2.append(str);
                sb2.append(" should contain an explicit \"fields\" parameter.");
                B8.c.q(h9, "Request", sb2.toString());
            }
        }
        try {
            if (requests.f19412c.size() == 1) {
                url = new URL(((C) requests.f19412c.get(0)).g());
            } else {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str2 = String.format("https://graph.%s", Arrays.copyOf(new Object[]{v.e()}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(format, *args)");
                url = new URL(str2);
            }
            HttpURLConnection httpURLConnectionA = null;
            try {
                httpURLConnectionA = A(url);
                S(requests, httpURLConnectionA);
                return httpURLConnectionA;
            } catch (IOException e2) {
                L.l(httpURLConnectionA);
                throw new p("could not construct request body", e2);
            } catch (JSONException e10) {
                L.l(httpURLConnectionA);
                throw new p("could not construct request body", e10);
            }
        } catch (MalformedURLException e11) {
            throw new p("could not construct URL for request", e11);
        }
    }

    public static final String n(byte[] bArr, byte[][] bArr2, int i7) {
        int i9;
        boolean z3;
        int i10;
        int i11;
        int i12 = -1;
        byte[] bArr3 = PublicSuffixDatabase.f35670e;
        int length = bArr.length;
        int i13 = 0;
        while (i13 < length) {
            int i14 = (i13 + length) / 2;
            while (i14 > i12 && bArr[i14] != 10) {
                i14 += i12;
            }
            int i15 = i14 + 1;
            int i16 = 1;
            while (true) {
                i9 = i15 + i16;
                if (bArr[i9] == 10) {
                    break;
                }
                i16++;
            }
            int i17 = i9 - i15;
            int i18 = i7;
            boolean z7 = false;
            int i19 = 0;
            int i20 = 0;
            while (true) {
                if (z7) {
                    i10 = 46;
                    z3 = false;
                } else {
                    byte b8 = bArr2[i18][i19];
                    byte[] bArr4 = Qb.c.f6778a;
                    int i21 = b8 & 255;
                    z3 = z7;
                    i10 = i21;
                }
                byte b10 = bArr[i15 + i20];
                byte[] bArr5 = Qb.c.f6778a;
                i11 = i10 - (b10 & 255);
                if (i11 != 0) {
                    break;
                }
                i20++;
                i19++;
                if (i20 == i17) {
                    break;
                }
                if (bArr2[i18].length != i19) {
                    z7 = z3;
                } else {
                    if (i18 == bArr2.length - 1) {
                        break;
                    }
                    i18++;
                    z7 = true;
                    i19 = -1;
                }
            }
            if (i11 >= 0) {
                if (i11 <= 0) {
                    int i22 = i17 - i20;
                    int length2 = bArr2[i18].length - i19;
                    int length3 = bArr2.length;
                    for (int i23 = i18 + 1; i23 < length3; i23++) {
                        length2 += bArr2[i23].length;
                    }
                    if (length2 >= i22) {
                        if (length2 <= i22) {
                            Charset UTF_8 = StandardCharsets.UTF_8;
                            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                            return new String(bArr, i15, i17, UTF_8);
                        }
                    }
                    length = i14;
                }
                i13 = i9 + 1;
            } else {
                length = i14;
            }
            i12 = -1;
        }
        return null;
    }

    public static final boolean p(dc.A a3) {
        dc.A a7 = ec.h.f31655e;
        a3.getClass();
        C3340k c3340k = ec.c.f31644a;
        C3340k c3340kP = a3.f31174a;
        int iK = C3340k.k(c3340kP, c3340k);
        if (iK == -1) {
            iK = C3340k.k(c3340kP, ec.c.f31645b);
        }
        if (iK != -1) {
            c3340kP = C3340k.p(c3340kP, iK + 1, 0, 2);
        } else if (a3.g() != null && c3340kP.d() == 2) {
            c3340kP = C3340k.f31224d;
        }
        return !u.H(c3340kP.r(), ".class", true);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void s(com.facebook.appevents.e r8, com.facebook.appevents.b r9) {
        /*
            D2.y r0 = com.facebook.appevents.h.f19512a
            java.lang.Class<com.facebook.appevents.h> r0 = com.facebook.appevents.h.class
            boolean r1 = Y4.a.b(r0)
            if (r1 == 0) goto Lb
            goto L26
        Lb:
            java.lang.String r1 = "accessTokenAppId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r1)     // Catch: java.lang.Throwable -> L22
            java.lang.String r1 = "appEvent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)     // Catch: java.lang.Throwable -> L22
            java.util.concurrent.ScheduledExecutorService r1 = com.facebook.appevents.h.f19513b     // Catch: java.lang.Throwable -> L22
            c0.d r2 = new c0.d     // Catch: java.lang.Throwable -> L22
            r3 = 12
            r2.<init>(r3, r9, r8)     // Catch: java.lang.Throwable -> L22
            r1.execute(r2)     // Catch: java.lang.Throwable -> L22
            goto L26
        L22:
            r1 = move-exception
            Y4.a.a(r0, r1)
        L26:
            com.facebook.internal.t r0 = com.facebook.internal.C3012t.f19738a
            com.facebook.internal.r r0 = com.facebook.internal.r.OnDevicePostInstallEventProcessing
            boolean r0 = com.facebook.internal.C3012t.b(r0)
            java.lang.String r1 = r8.f19510d
            boolean r2 = r8.f19508b
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L83
            boolean r0 = Q4.b.a()
            if (r0 == 0) goto L83
            java.lang.String r9 = r9.f19497a
            java.lang.Class<Q4.b> r0 = Q4.b.class
            boolean r5 = Y4.a.b(r0)
            if (r5 == 0) goto L47
            goto L83
        L47:
            java.lang.String r5 = "applicationId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r5)     // Catch: java.lang.Throwable -> L7f
            java.lang.String r5 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r5)     // Catch: java.lang.Throwable -> L7f
            Q4.b r5 = Q4.b.f6688a     // Catch: java.lang.Throwable -> L7f
            boolean r6 = Y4.a.b(r5)     // Catch: java.lang.Throwable -> L7f
            if (r6 == 0) goto L5a
            goto L83
        L5a:
            if (r2 == 0) goto L6b
            java.util.Set r6 = Q4.b.f6689b     // Catch: java.lang.Throwable -> L66
            boolean r5 = r6.contains(r1)     // Catch: java.lang.Throwable -> L66
            if (r5 == 0) goto L6b
            r5 = r3
            goto L6c
        L66:
            r8 = move-exception
            Y4.a.a(r5, r8)     // Catch: java.lang.Throwable -> L7f
            goto L83
        L6b:
            r5 = r4
        L6c:
            if (r2 == 0) goto L70
            if (r5 == 0) goto L83
        L70:
            java.util.concurrent.Executor r5 = com.facebook.v.c()     // Catch: java.lang.Throwable -> L7f
            A0.p r6 = new A0.p     // Catch: java.lang.Throwable -> L7f
            r7 = 18
            r6.<init>(r7, r9, r8)     // Catch: java.lang.Throwable -> L7f
            r5.execute(r6)     // Catch: java.lang.Throwable -> L7f
            goto L83
        L7f:
            r8 = move-exception
            Y4.a.a(r0, r8)
        L83:
            if (r2 != 0) goto Lb9
            java.lang.Class<com.facebook.appevents.k> r8 = com.facebook.appevents.k.class
            boolean r9 = Y4.a.b(r8)
            if (r9 == 0) goto L8e
            goto L95
        L8e:
            boolean r4 = com.facebook.appevents.k.f19525f     // Catch: java.lang.Throwable -> L91
            goto L95
        L91:
            r9 = move-exception
            Y4.a.a(r8, r9)
        L95:
            if (r4 != 0) goto Lb9
            java.lang.String r9 = "fb_mobile_activate_app"
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r9)
            if (r9 == 0) goto Lae
            boolean r9 = Y4.a.b(r8)
            if (r9 == 0) goto La6
            goto Lb9
        La6:
            com.facebook.appevents.k.f19525f = r3     // Catch: java.lang.Throwable -> La9
            goto Lb9
        La9:
            r9 = move-exception
            Y4.a.a(r8, r9)
            goto Lb9
        Lae:
            B8.c r8 = com.facebook.internal.E.f19623c
            com.facebook.H r8 = com.facebook.H.f19426d
            java.lang.String r9 = "AppEvents"
            java.lang.String r0 = "Warning: Please call AppEventsLogger.activateApp(...)from the long-lived activity's onResume() methodbefore logging other app events."
            B8.c.o(r8, r9, r0)
        Lb9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Rb.c.s(com.facebook.appevents.e, com.facebook.appevents.b):void");
    }

    public static final String u(Object obj) {
        String str = C.j;
        if (obj instanceof String) {
            return (String) obj;
        }
        if ((obj instanceof Boolean) || (obj instanceof Number)) {
            return obj.toString();
        }
        if (!(obj instanceof Date)) {
            throw new IllegalArgumentException("Unsupported parameter type.");
        }
        String str2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) obj);
        Intrinsics.checkNotNullExpressionValue(str2, "iso8601DateFormat.format(value)");
        return str2;
    }

    public static ArrayList x(List protocols) {
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        ArrayList arrayList = new ArrayList();
        for (Object obj : protocols) {
            if (((O) obj) != O.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(q.k0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((O) it.next()).f6498a);
        }
        return arrayList2;
    }

    public static byte[] y(List protocols) {
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        C3337h c3337h = new C3337h();
        for (String str : x(protocols)) {
            c3337h.U(str.length());
            c3337h.c0(str);
        }
        return c3337h.s(c3337h.f31223b);
    }

    public static MediaCodec z(A5.e eVar) throws IOException {
        ((n) eVar.f190b).getClass();
        String str = ((n) eVar.f190b).f4230a;
        String strValueOf = String.valueOf(str);
        A0.b.b(strValueOf.length() != 0 ? "createCodec:".concat(strValueOf) : new String("createCodec:"));
        MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
        A0.b.k();
        return mediaCodecCreateByCodecName;
    }

    public C2990f F() {
        C2990f c2990f;
        C2990f c2990f2 = C2990f.f19574g;
        if (c2990f2 != null) {
            return c2990f2;
        }
        synchronized (this) {
            c2990f = C2990f.f19574g;
            if (c2990f == null) {
                C4584b c4584bA = C4584b.a(v.a());
                Intrinsics.checkNotNullExpressionValue(c4584bA, "getInstance(applicationContext)");
                C2990f c2990f3 = new C2990f(c4584bA, new C2986b(0));
                C2990f.f19574g = c2990f3;
                c2990f = c2990f3;
            }
        }
        return c2990f;
    }

    @Override // F2.a
    public void a(B2.e eVar, com.facebook.applinks.a aVar) {
    }

    @Override // k0.InterfaceC3736b
    public Object b(C3735a c3735a) throws C3735a {
        throw c3735a;
    }

    @Override // B1.c
    public void c(int i7, Serializable serializable) {
    }

    @Override // c7.m
    public Object construct() {
        switch (this.f7084a) {
            case 18:
                return new ArrayDeque();
            default:
                return new LinkedHashMap();
        }
    }

    @Override // R0.InterfaceC0623f
    public long d(long j) {
        return j;
    }

    @Override // B1.c
    public void e() {
    }

    @Override // N3.a
    public void f(AdInfoModel ad) {
        switch (this.f7084a) {
            case 2:
                com.bumptech.glide.d.n0(ad);
                break;
            default:
                Intrinsics.checkNotNullParameter(ad, "ad");
                LiveEventBus.get("app_open").post(2);
                ad.setZhanshi(true);
                break;
        }
    }

    @Override // D6.f
    public D6.c g(C4034b c4034b, JSONObject jSONObject) throws JSONException {
        jSONObject.optInt("settings_version", 0);
        int iOptInt = jSONObject.optInt("cache_duration", 3600);
        double dOptDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double dOptDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int iOptInt2 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        r rVar = jSONObject.has("session") ? new r(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8)) : new r(new JSONObject().optInt("max_custom_exception_events", 8));
        JSONObject jSONObject2 = jSONObject.getJSONObject("features");
        return new D6.c(jSONObject.has("expires_at") ? jSONObject.optLong("expires_at") : (((long) iOptInt) * 1000) + System.currentTimeMillis(), rVar, new D2.j(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false)), dOptDouble, dOptDouble2, iOptInt2);
    }

    @Override // F2.a
    public File h(B2.e eVar) {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v18 */
    @Override // h7.d
    public C3783b i(String str, int i7, EnumMap enumMap) {
        int i9;
        int i10;
        int i11;
        int i12;
        byte[] bArr;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        C3783b c3783b;
        int i19;
        int i20;
        ?? r14;
        n7.h hVar = n7.h.f35030a;
        int i21 = 0;
        int i22 = 5;
        int i23 = 2;
        int i24 = 1;
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (i7 != 6) {
            throw new IllegalArgumentException("Can only encode DATA_MATRIX, but got ".concat(com.mbridge.msdk.video.bt.component.e.D(i7)));
        }
        n7.h hVar2 = (n7.h) enumMap.get(EnumC3629a.f32799c);
        if (hVar2 == null) {
            hVar2 = hVar;
        }
        if (enumMap.get(EnumC3629a.f32800d) != null) {
            throw new ClassCastException();
        }
        if (enumMap.get(EnumC3629a.f32801e) != null) {
            throw new ClassCastException();
        }
        n7.e[] eVarArr = {new C4039a(), new C4041c(), new n7.i(i21), new n7.i(i24), new C4019d(), new C4040b()};
        I i25 = new I();
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb2 = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i26 = 0; i26 < length; i26++) {
            char c5 = (char) (bytes[i26] & 255);
            if (c5 == '?' && str.charAt(i26) != '?') {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
            sb2.append(c5);
        }
        i25.f347a = sb2.toString();
        i25.f351e = hVar;
        i25.f352f = new StringBuilder(str.length());
        i25.f349c = -1;
        i25.f351e = hVar2;
        if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
            i25.e((char) 236);
            i25.f350d = 2;
            i25.f348b += 7;
        } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
            i25.e((char) 237);
            i25.f350d = 2;
            i25.f348b += 7;
        }
        int i27 = 0;
        while (i25.b()) {
            eVarArr[i27].b(i25);
            int i28 = i25.f349c;
            if (i28 >= 0) {
                i25.f349c = -1;
                i27 = i28;
            }
        }
        StringBuilder sb3 = (StringBuilder) i25.f352f;
        int length2 = sb3.length();
        i25.d(sb3.length());
        int i29 = ((n7.g) i25.f353g).f35023b;
        if (length2 < i29 && i27 != 0 && i27 != 5 && i27 != 4) {
            i25.e((char) 254);
        }
        if (sb3.length() < i29) {
            sb3.append((char) 129);
        }
        while (sb3.length() < i29) {
            int length3 = ((sb3.length() + 1) * 149) % 253;
            int i30 = length3 + 130;
            if (i30 > 254) {
                i30 = length3 - 124;
            }
            sb3.append((char) i30);
        }
        String string = sb3.toString();
        n7.g gVarE = n7.g.e(string.length(), hVar2);
        int[] iArr = n7.f.f35017a;
        int length4 = string.length();
        int i31 = gVarE.f35023b;
        if (length4 != i31) {
            throw new IllegalArgumentException("The number of codewords does not match the selected symbol");
        }
        int i32 = gVarE.f35024c;
        StringBuilder sb4 = new StringBuilder(i31 + i32);
        sb4.append(string);
        int iC = gVarE.c();
        if (iC == 1) {
            sb4.append(n7.f.a(i32, string));
        } else {
            sb4.setLength(sb4.capacity());
            int[] iArr2 = new int[iC];
            int[] iArr3 = new int[iC];
            int[] iArr4 = new int[iC];
            int i33 = 0;
            while (i33 < iC) {
                int i34 = i33 + 1;
                iArr2[i33] = gVarE.a(i34);
                iArr3[i33] = gVarE.f35029h;
                iArr4[i33] = 0;
                if (i33 > 0) {
                    iArr4[i33] = iArr4[i33 - 1] + iArr2[i33];
                }
                i33 = i34;
            }
            for (int i35 = 0; i35 < iC; i35++) {
                StringBuilder sb5 = new StringBuilder(iArr2[i35]);
                for (int i36 = i35; i36 < i31; i36 += iC) {
                    sb5.append(string.charAt(i36));
                }
                String strA = n7.f.a(iArr3[i35], sb5.toString());
                int i37 = i35;
                int i38 = 0;
                while (i37 < iArr3[i35] * iC) {
                    sb4.setCharAt(i31 + i37, strA.charAt(i38));
                    i37 += iC;
                    i38++;
                }
            }
        }
        String string2 = sb4.toString();
        int iB = gVarE.b();
        int i39 = gVarE.f35025d;
        int i40 = iB * i39;
        int iD = gVarE.d();
        int i41 = gVarE.f35026e;
        int i42 = iD * i41;
        A0.x xVar = new A0.x();
        xVar.f76c = string2;
        xVar.f75b = i40;
        xVar.f74a = i42;
        byte[] bArr2 = new byte[i40 * i42];
        xVar.f77d = bArr2;
        Arrays.fill(bArr2, (byte) -1);
        int i43 = 4;
        int i44 = 0;
        int i45 = 0;
        while (true) {
            i9 = xVar.f75b;
            i10 = xVar.f74a;
            if (i43 == i10 && i45 == 0) {
                int i46 = i10 - 1;
                xVar.m(i46, 0, i44, i24);
                xVar.m(i46, i24, i44, i23);
                xVar.m(i46, i23, i44, 3);
                xVar.m(0, i9 - 2, i44, 4);
                int i47 = i9 - 1;
                xVar.m(0, i47, i44, i22);
                xVar.m(i24, i47, i44, 6);
                xVar.m(i23, i47, i44, 7);
                xVar.m(3, i47, i44, 8);
                i44++;
            }
            i11 = i10 - 2;
            if (i43 == i11 && i45 == 0 && i9 % 4 != 0) {
                xVar.m(i10 - 3, 0, i44, i24);
                xVar.m(i11, 0, i44, i23);
                xVar.m(i10 - 1, 0, i44, 3);
                xVar.m(0, i9 - 4, i44, 4);
                xVar.m(0, i9 - 3, i44, 5);
                xVar.m(0, i9 - 2, i44, 6);
                i12 = 1;
                int i48 = i9 - 1;
                xVar.m(0, i48, i44, 7);
                xVar.m(1, i48, i44, 8);
                i44++;
            } else {
                i12 = i24;
            }
            if (i43 == i11 && i45 == 0 && i9 % 8 == 4) {
                xVar.m(i10 - 3, 0, i44, i12);
                xVar.m(i11, 0, i44, i23);
                xVar.m(i10 - 1, 0, i44, 3);
                xVar.m(0, i9 - 2, i44, 4);
                int i49 = i9 - 1;
                xVar.m(0, i49, i44, 5);
                xVar.m(i12, i49, i44, 6);
                xVar.m(i23, i49, i44, 7);
                xVar.m(3, i49, i44, 8);
                i44++;
            }
            if (i43 == i10 + 4 && i45 == i23 && i9 % 8 == 0) {
                int i50 = i10 - 1;
                xVar.m(i50, 0, i44, 1);
                int i51 = i9 - 1;
                xVar.m(i50, i51, i44, i23);
                int i52 = i9 - 3;
                xVar.m(0, i52, i44, 3);
                int i53 = i9 - 2;
                xVar.m(0, i53, i44, 4);
                xVar.m(0, i51, i44, 5);
                xVar.m(1, i52, i44, 6);
                xVar.m(1, i53, i44, 7);
                xVar.m(1, i51, i44, 8);
                i44++;
                while (true) {
                    bArr = (byte[]) xVar.f77d;
                    if (i43 < i10) {
                        xVar.q(i43, i45, i44);
                        i44++;
                    }
                    i13 = i43 - 2;
                    i14 = i45 + 2;
                    if (i13 < 0) {
                        break;
                    }
                    break;
                    break;
                    i45 = i14;
                    i43 = i13;
                }
                i15 = i43 - 1;
                i16 = i45 + 5;
                while (true) {
                    if (i15 >= 0) {
                        xVar.q(i15, i16, i44);
                        i44++;
                    }
                    i17 = i15 + 2;
                    i18 = i16 - 2;
                    if (i17 >= i10) {
                        break;
                    }
                    break;
                    break;
                    i16 = i18;
                    i15 = i17;
                }
                i43 = i15 + 5;
                i45 = i16 - 1;
                if (i43 < i10) {
                }
                i23 = 2;
                i22 = 5;
                i24 = 1;
            } else {
                while (true) {
                    bArr = (byte[]) xVar.f77d;
                    if (i43 < i10 && i45 >= 0 && bArr[(i43 * i9) + i45] < 0) {
                        xVar.q(i43, i45, i44);
                        i44++;
                    }
                    i13 = i43 - 2;
                    i14 = i45 + 2;
                    if (i13 < 0 || i14 >= i9) {
                        break;
                    }
                    i45 = i14;
                    i43 = i13;
                }
                i15 = i43 - 1;
                i16 = i45 + 5;
                while (true) {
                    if (i15 >= 0 && i16 < i9 && bArr[(i15 * i9) + i16] < 0) {
                        xVar.q(i15, i16, i44);
                        i44++;
                    }
                    i17 = i15 + 2;
                    i18 = i16 - 2;
                    if (i17 >= i10 || i18 < 0) {
                        break;
                    }
                    i16 = i18;
                    i15 = i17;
                }
                i43 = i15 + 5;
                i45 = i16 - 1;
                if (i43 < i10 && i45 >= i9) {
                    break;
                }
                i23 = 2;
                i22 = 5;
                i24 = 1;
            }
        }
        int i54 = i9 - 1;
        int i55 = i10 - 1;
        if (bArr[(i55 * i9) + i54] < 0) {
            int i56 = (i55 * i9) + i54;
            byte b8 = (byte) 1;
            bArr[i56] = b8;
            bArr[(i11 * i9) + (i9 - 2)] = b8;
        }
        int iB2 = gVarE.b() * i39;
        int iD2 = gVarE.d() * i41;
        C0618a c0618a = new C0618a((gVarE.b() * i39) + (gVarE.b() << 1), (gVarE.d() * i41) + (gVarE.d() << 1), 5);
        int i57 = 0;
        int i58 = 0;
        while (i58 < iD2) {
            int i59 = i58 % i41;
            if (i59 == 0) {
                int i60 = 0;
                int i61 = 0;
                while (true) {
                    r14 = 1;
                    if (i60 >= (gVarE.b() * i39) + (gVarE.b() << 1)) {
                        break;
                    }
                    c0618a.d(i61, i57, i60 % 2 == 0);
                    i61++;
                    i60++;
                }
                i57++;
            } else {
                r14 = 1;
            }
            int i62 = 0;
            int i63 = 0;
            while (i62 < iB2) {
                int i64 = i62 % i39;
                if (i64 == 0) {
                    c0618a.d(i63, i57, r14);
                    i63 += r14;
                }
                c0618a.d(i63, i57, bArr[(i58 * i9) + i62] == r14 ? r14 : 0);
                int i65 = i63 + 1;
                int i66 = iB2;
                if (i64 == i39 - 1) {
                    c0618a.d(i65, i57, i58 % 2 == 0 ? r14 : 0);
                    i63 += 2;
                } else {
                    i63 = i65;
                }
                i62 += r14;
                iB2 = i66;
            }
            int i67 = iB2;
            int i68 = i57 + 1;
            if (i59 == i41 - 1) {
                int i69 = 0;
                for (int i70 = 0; i70 < (gVarE.b() * i39) + (gVarE.b() << r14); i70 += r14) {
                    c0618a.d(i69, i68, r14);
                    i69 += r14;
                }
                i57 += 2;
            } else {
                i57 = i68;
            }
            i58 += r14;
            iB2 = i67;
        }
        int i71 = c0618a.f6805b;
        int iMax = Math.max(200, i71);
        int i72 = c0618a.f6806c;
        int iMax2 = Math.max(200, i72);
        int iMin = Math.min(iMax / i71, iMax2 / i72);
        int i73 = (iMax - (i71 * iMin)) / 2;
        int i74 = (iMax2 - (i72 * iMin)) / 2;
        if (200 < i72 || 200 < i71) {
            c3783b = new C3783b(i71, i72);
            i19 = 0;
            i20 = 0;
        } else {
            c3783b = new C3783b(200, 200);
            i19 = i73;
            i20 = i74;
        }
        int[] iArr5 = c3783b.f33955d;
        int length5 = iArr5.length;
        for (int i75 = 0; i75 < length5; i75++) {
            iArr5[i75] = 0;
        }
        int i76 = i20;
        int i77 = 0;
        while (i77 < i72) {
            int i78 = i19;
            int i79 = 0;
            while (i79 < i71) {
                if (c0618a.b(i79, i77) == 1) {
                    c3783b.c(i78, i76, iMin, iMin);
                }
                i79++;
                i78 += iMin;
            }
            i77++;
            i76 += iMin;
        }
        return c3783b;
    }

    @Override // h0.InterfaceC3563b
    public C3575n j(AbstractC3574m abstractC3574m, int i7, ReferenceQueue referenceQueue) {
        return new C3573l(abstractC3574m, i7, referenceQueue).f32513a;
    }

    @Override // J0.k
    public l k(A5.e eVar) {
        MediaCodec mediaCodecZ = null;
        try {
            mediaCodecZ = z(eVar);
            A0.b.b("configureCodec");
            mediaCodecZ.configure((MediaFormat) eVar.f191c, (Surface) eVar.f193e, (MediaCrypto) eVar.f194f, 0);
            A0.b.k();
            A0.b.b("startCodec");
            mediaCodecZ.start();
            A0.b.k();
            return new com.facebook.applinks.a(mediaCodecZ);
        } catch (IOException | RuntimeException e2) {
            if (mediaCodecZ != null) {
                mediaCodecZ.release();
            }
            throw e2;
        }
    }

    @Override // E6.a
    public StackTraceElement[] l(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[1024];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, 512);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - 512, stackTraceElementArr2, 512, 512);
        return stackTraceElementArr2;
    }

    @Override // K2.E
    public void m(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        mediaMetadataRetriever.setDataSource(((ParcelFileDescriptor) obj).getFileDescriptor());
    }

    @Override // N3.a
    public void o(AdInfoModel adInfoModel, boolean z3) {
        switch (this.f7084a) {
            case 2:
                com.bumptech.glide.d.i0(adInfoModel);
                break;
            default:
                com.bumptech.glide.d.i0(adInfoModel);
                break;
        }
    }

    @Override // N3.a
    public void q(AdInfoModel adInfoModel, String error) {
        switch (this.f7084a) {
            case 2:
                com.bumptech.glide.d.k0(adInfoModel, error);
                break;
            default:
                Intrinsics.checkNotNullParameter(error, "error");
                String msg = "AdOpenTool showAdNow onAdError: 启动页开屏广告展示失败 " + adInfoModel + " - " + error;
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
                LiveEventBus.get("app_open").post(-1);
                com.facebook.appevents.n.q();
                break;
        }
    }

    @Override // N3.a
    public void r(AdInfoModel adInfoModel) {
        switch (this.f7084a) {
            case 2:
                com.bumptech.glide.d.j0(adInfoModel);
                break;
            default:
                com.bumptech.glide.d.j0(adInfoModel);
                break;
        }
    }

    @Override // N3.a
    public void t(AdInfoModel model) {
        switch (this.f7084a) {
            case 2:
                com.bumptech.glide.d.h0(model);
                break;
            default:
                Intrinsics.checkNotNullParameter(model, "ad");
                String msg = "AdOpenTool showAdNow onAdClose: " + model;
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter("http://test.test.test/log", ITTVideoEngineEventSource.KEY_TAG);
                LiveEventBus.get("app_open").post(3);
                model.setWancheng(true);
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(" ", "errMsg");
                AbstractC4133C.w(com.example.shortsky.b.b(), null, null, new O3.a(model, 8, " ", null), 3);
                com.facebook.appevents.n.q();
                break;
        }
    }

    @Override // N3.a
    public void v(AdInfoModel ad) {
        switch (this.f7084a) {
            case 2:
                Intrinsics.checkNotNullParameter(ad, "ad");
                Toaster.show((CharSequence) "加载成功");
                break;
            default:
                com.bumptech.glide.d.m0(ad);
                break;
        }
    }

    @Override // N3.a
    public void w(AdInfoModel ad) {
        switch (this.f7084a) {
            case 2:
                com.bumptech.glide.d.g0(ad);
                break;
            default:
                Intrinsics.checkNotNullParameter(ad, "ad");
                ad.setClick(true);
                break;
        }
    }

    public c(o storageManager) {
        this.f7084a = 14;
        w samWithReceiverResolvers = w.f4882a;
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(samWithReceiverResolvers, "samWithReceiverResolvers");
        ((Ya.l) storageManager).getClass();
        new ConcurrentHashMap(3, 1.0f, 2);
    }
}
