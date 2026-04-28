package P6;

import android.net.TrafficStats;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import n3.C4015c;
import org.json.JSONException;
import org.json.JSONObject;
import p6.m;
import r6.C4350b;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Object f6359m = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k6.g f6360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final R6.c f6361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C4015c f6362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f6363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f6364e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f6365f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f6366g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ExecutorService f6367h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q6.j f6368i;
    public String j;
    public final HashSet k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f6369l;

    static {
        new AtomicInteger(1);
    }

    public d(k6.g gVar, O6.b bVar, ExecutorService executorService, q6.j jVar) {
        gVar.a();
        R6.c cVar = new R6.c(gVar.f33934a, bVar);
        C4015c c4015c = new C4015c(gVar, 21);
        if (C4350b.f36974b == null) {
            C4350b.f36974b = new C4350b();
        }
        C4350b c4350b = C4350b.f36974b;
        if (k.f6377d == null) {
            k.f6377d = new k(c4350b);
        }
        k kVar = k.f6377d;
        m mVar = new m(new b(gVar, 0));
        i iVar = new i();
        this.f6366g = new Object();
        this.k = new HashSet();
        this.f6369l = new ArrayList();
        this.f6360a = gVar;
        this.f6361b = cVar;
        this.f6362c = c4015c;
        this.f6363d = kVar;
        this.f6364e = mVar;
        this.f6365f = iVar;
        this.f6367h = executorService;
        this.f6368i = jVar;
    }

    public static d d() {
        k6.g gVarC = k6.g.c();
        Preconditions.checkArgument(true, "Null is not a valid value of FirebaseApp.");
        return (d) gVarC.b(e.class);
    }

    /* JADX WARN: Finally extract failed */
    public final void a() {
        Q6.a aVarO0;
        synchronized (f6359m) {
            try {
                k6.g gVar = this.f6360a;
                gVar.a();
                qc.c cVarA = qc.c.a(gVar.f33934a);
                try {
                    aVarO0 = this.f6362c.O0();
                    int i7 = aVarO0.f6710b;
                    boolean z3 = true;
                    if (i7 != 2 && i7 != 1) {
                        z3 = false;
                    }
                    if (z3) {
                        String strG = g(aVarO0);
                        C4015c c4015c = this.f6362c;
                        Ca.b bVarA = aVarO0.a();
                        bVarA.f1039b = strG;
                        bVarA.f1040c = 3;
                        aVarO0 = bVarA.j();
                        c4015c.L0(aVarO0);
                    }
                    if (cVarA != null) {
                        cVarA.u();
                    }
                } catch (Throwable th) {
                    if (cVarA != null) {
                        cVarA.u();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        j(aVarO0);
        this.f6368i.execute(new c(this, 2));
    }

    public final Q6.a b(Q6.a aVar) throws f {
        int responseCode;
        R6.b bVarF;
        k6.g gVar = this.f6360a;
        gVar.a();
        String str = gVar.f33936c.f33943a;
        String str2 = aVar.f6709a;
        k6.g gVar2 = this.f6360a;
        gVar2.a();
        String str3 = gVar2.f33936c.f33949g;
        String str4 = aVar.f6712d;
        R6.c cVar = this.f6361b;
        R6.d dVar = cVar.f7061c;
        if (!dVar.a()) {
            throw new f("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL urlA = R6.c.a("projects/" + str3 + "/installations/" + str2 + "/authTokens:generate");
        for (int i7 = 0; i7 <= 1; i7++) {
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection httpURLConnectionC = cVar.c(urlA, str);
            try {
                try {
                    httpURLConnectionC.setRequestMethod("POST");
                    httpURLConnectionC.addRequestProperty("Authorization", "FIS_v2 " + str4);
                    httpURLConnectionC.setDoOutput(true);
                    R6.c.h(httpURLConnectionC);
                    responseCode = httpURLConnectionC.getResponseCode();
                    dVar.b(responseCode);
                } catch (IOException | AssertionError unused) {
                }
                if (responseCode >= 200 && responseCode < 300) {
                    bVarF = R6.c.f(httpURLConnectionC);
                } else {
                    R6.c.b(httpURLConnectionC, null, str, str3);
                    if (responseCode == 401 || responseCode == 404) {
                        B8.d dVarA = R6.b.a();
                        dVarA.f576b = 3;
                        bVarF = dVarA.b();
                    } else {
                        if (responseCode == 429) {
                            throw new f("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                        }
                        if (responseCode < 500 || responseCode >= 600) {
                            Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                            B8.d dVarA2 = R6.b.a();
                            dVarA2.f576b = 2;
                            bVarF = dVarA2.b();
                        }
                        httpURLConnectionC.disconnect();
                        TrafficStats.clearThreadStatsTag();
                    }
                }
                httpURLConnectionC.disconnect();
                TrafficStats.clearThreadStatsTag();
                int iD = AbstractC4428f.d(bVarF.f7056c);
                if (iD == 0) {
                    k kVar = this.f6363d;
                    kVar.getClass();
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    kVar.f6378a.getClass();
                    long seconds = timeUnit.toSeconds(System.currentTimeMillis());
                    Ca.b bVarA = aVar.a();
                    bVarA.f1041d = bVarF.f7054a;
                    bVarA.f1043f = Long.valueOf(bVarF.f7055b);
                    bVarA.f1044g = Long.valueOf(seconds);
                    return bVarA.j();
                }
                if (iD == 1) {
                    Ca.b bVarA2 = aVar.a();
                    bVarA2.f1045h = "BAD CONFIG";
                    bVarA2.f1040c = 5;
                    return bVarA2.j();
                }
                if (iD != 2) {
                    throw new f("Firebase Installations Service is unavailable. Please try again later.");
                }
                synchronized (this) {
                    this.j = null;
                }
                Ca.b bVarA3 = aVar.a();
                bVarA3.f1040c = 2;
                return bVarA3.j();
            } catch (Throwable th) {
                httpURLConnectionC.disconnect();
                TrafficStats.clearThreadStatsTag();
                throw th;
            }
        }
        throw new f("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final Task c() {
        String str;
        f();
        synchronized (this) {
            str = this.j;
        }
        if (str != null) {
            return Tasks.forResult(str);
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        h hVar = new h(taskCompletionSource);
        synchronized (this.f6366g) {
            this.f6369l.add(hVar);
        }
        Task task = taskCompletionSource.getTask();
        this.f6367h.execute(new c(this, 0));
        return task;
    }

    public final Task e() {
        f();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        g gVar = new g(this.f6363d, taskCompletionSource);
        synchronized (this.f6366g) {
            this.f6369l.add(gVar);
        }
        Task task = taskCompletionSource.getTask();
        this.f6367h.execute(new c(this, 1));
        return task;
    }

    public final void f() {
        k6.g gVar = this.f6360a;
        gVar.a();
        Preconditions.checkNotEmpty(gVar.f33936c.f33944b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        gVar.a();
        Preconditions.checkNotEmpty(gVar.f33936c.f33949g, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        gVar.a();
        Preconditions.checkNotEmpty(gVar.f33936c.f33943a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        gVar.a();
        String str = gVar.f33936c.f33944b;
        Pattern pattern = k.f6376c;
        Preconditions.checkArgument(str.contains(":"), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        gVar.a();
        Preconditions.checkArgument(k.f6376c.matcher(gVar.f33936c.f33943a).matches(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String g(Q6.a r6) {
        /*
            r5 = this;
            k6.g r0 = r5.f6360a
            r0.a()
            java.lang.String r0 = r0.f33935b
            java.lang.String r1 = "CHIME_ANDROID_SDK"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L1e
            k6.g r0 = r5.f6360a
            r0.a()
            java.lang.String r1 = "[DEFAULT]"
            java.lang.String r0 = r0.f33935b
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L5b
        L1e:
            r0 = 1
            int r6 = r6.f6710b
            if (r6 != r0) goto L5b
            p6.m r6 = r5.f6364e
            java.lang.Object r6 = r6.get()
            Q6.b r6 = (Q6.b) r6
            android.content.SharedPreferences r0 = r6.f6717a
            monitor-enter(r0)
            android.content.SharedPreferences r1 = r6.f6717a     // Catch: java.lang.Throwable -> L3f
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L3f
            android.content.SharedPreferences r2 = r6.f6717a     // Catch: java.lang.Throwable -> L56
            java.lang.String r3 = "|S|id"
            r4 = 0
            java.lang.String r2 = r2.getString(r3, r4)     // Catch: java.lang.Throwable -> L56
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L56
            if (r2 == 0) goto L41
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3f
            goto L46
        L3f:
            r6 = move-exception
            goto L59
        L41:
            java.lang.String r2 = r6.a()     // Catch: java.lang.Throwable -> L3f
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3f
        L46:
            boolean r6 = android.text.TextUtils.isEmpty(r2)
            if (r6 == 0) goto L55
            P6.i r6 = r5.f6365f
            r6.getClass()
            java.lang.String r2 = P6.i.a()
        L55:
            return r2
        L56:
            r6 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L56
            throw r6     // Catch: java.lang.Throwable -> L3f
        L59:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3f
            throw r6
        L5b:
            P6.i r6 = r5.f6365f
            r6.getClass()
            java.lang.String r6 = P6.i.a()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: P6.d.g(Q6.a):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [R6.c] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [R6.a] */
    public final Q6.a h(Q6.a aVar) throws f {
        int responseCode;
        String str = aVar.f6709a;
        String string = null;
        if (str != null && str.length() == 11) {
            Q6.b bVar = (Q6.b) this.f6364e.get();
            synchronized (bVar.f6717a) {
                try {
                    String[] strArr = Q6.b.f6716c;
                    int i7 = 0;
                    while (true) {
                        if (i7 < 4) {
                            String str2 = strArr[i7];
                            String string2 = bVar.f6717a.getString("|T|" + bVar.f6718b + "|" + str2, null);
                            if (string2 == null || string2.isEmpty()) {
                                i7++;
                            } else if (string2.startsWith("{")) {
                                try {
                                    string = new JSONObject(string2).getString(BidResponsed.KEY_TOKEN);
                                } catch (JSONException unused) {
                                }
                            } else {
                                string = string2;
                            }
                        }
                    }
                } finally {
                }
            }
        }
        R6.c cVar = this.f6361b;
        k6.g gVar = this.f6360a;
        gVar.a();
        String str3 = gVar.f33936c.f33943a;
        String str4 = aVar.f6709a;
        k6.g gVar2 = this.f6360a;
        gVar2.a();
        String str5 = gVar2.f33936c.f33949g;
        k6.g gVar3 = this.f6360a;
        gVar3.a();
        String str6 = gVar3.f33936c.f33944b;
        R6.d dVar = cVar.f7061c;
        if (!dVar.a()) {
            throw new f("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL urlA = R6.c.a("projects/" + str5 + "/installations");
        int i9 = 0;
        R6.a aVar2 = cVar;
        while (i9 <= 1) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection httpURLConnectionC = aVar2.c(urlA, str3);
            try {
                try {
                    httpURLConnectionC.setRequestMethod("POST");
                    httpURLConnectionC.setDoOutput(true);
                    if (string != null) {
                        httpURLConnectionC.addRequestProperty("x-goog-fis-android-iid-migration-auth", string);
                    }
                    R6.c.g(httpURLConnectionC, str4, str6);
                    responseCode = httpURLConnectionC.getResponseCode();
                    dVar.b(responseCode);
                } finally {
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            } catch (IOException | AssertionError unused2) {
            }
            if (responseCode >= 200 && responseCode < 300) {
                R6.a aVarE = R6.c.e(httpURLConnectionC);
                httpURLConnectionC.disconnect();
                TrafficStats.clearThreadStatsTag();
                aVar2 = aVarE;
            } else {
                try {
                    R6.c.b(httpURLConnectionC, str6, str3, str5);
                } catch (IOException | AssertionError unused3) {
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
                if (responseCode == 429) {
                    throw new f("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                }
                if (responseCode < 500 || responseCode >= 600) {
                    Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                    R6.a aVar3 = new R6.a(null, null, null, null, 2);
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    aVar2 = aVar3;
                } else {
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    i9++;
                    aVar2 = aVar2;
                }
                httpURLConnectionC.disconnect();
                TrafficStats.clearThreadStatsTag();
                i9++;
                aVar2 = aVar2;
            }
            int iD = AbstractC4428f.d(aVar2.f7053e);
            if (iD != 0) {
                if (iD != 1) {
                    throw new f("Firebase Installations Service is unavailable. Please try again later.");
                }
                Ca.b bVarA = aVar.a();
                bVarA.f1045h = "BAD CONFIG";
                bVarA.f1040c = 5;
                return bVarA.j();
            }
            String str7 = aVar2.f7050b;
            String str8 = aVar2.f7051c;
            k kVar = this.f6363d;
            kVar.getClass();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            kVar.f6378a.getClass();
            long seconds = timeUnit.toSeconds(System.currentTimeMillis());
            R6.b bVar2 = aVar2.f7052d;
            String str9 = bVar2.f7054a;
            long j = bVar2.f7055b;
            Ca.b bVarA2 = aVar.a();
            bVarA2.f1039b = str7;
            bVarA2.f1040c = 4;
            bVarA2.f1041d = str9;
            bVarA2.f1042e = str8;
            bVarA2.f1043f = Long.valueOf(j);
            bVarA2.f1044g = Long.valueOf(seconds);
            return bVarA2.j();
        }
        throw new f("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void i(Exception exc) {
        synchronized (this.f6366g) {
            try {
                Iterator it = this.f6369l.iterator();
                while (it.hasNext()) {
                    if (((j) it.next()).a(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(Q6.a aVar) {
        synchronized (this.f6366g) {
            try {
                Iterator it = this.f6369l.iterator();
                while (it.hasNext()) {
                    if (((j) it.next()).b(aVar)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
