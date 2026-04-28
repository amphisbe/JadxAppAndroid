package com.bytedance.bdtracker;

import android.text.TextUtils;
import com.bytedance.applog.IAppLogInstance;
import com.bytedance.applog.log.EventBus;
import com.bytedance.applog.log.LogUtils;
import com.bytedance.bdtracker.l0;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import java.util.Calendar;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class j0 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final AtomicLong f17636o = new AtomicLong(1000);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static b f17637p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f17638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e0 f17639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d4 f17640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d4 f17641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f17642e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile long f17643f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17644g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f17646i;
    public long j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f17647l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile String f17648m;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f17645h = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile boolean f17649n = false;

    public class a implements EventBus.DataFetcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f17650a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f17651b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f17652c;

        public a(d dVar, boolean z3, long j) {
            this.f17650a = dVar;
            this.f17651b = z3;
            this.f17652c = j;
        }

        @Override // com.bytedance.applog.log.EventBus.DataFetcher
        public Object fetch() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("appId", this.f17650a.f17470m);
                jSONObject.put(JsonStorageKeyNames.SESSION_ID_KEY, j0.this.f17642e);
                boolean z3 = true;
                jSONObject.put("isBackground", !this.f17651b);
                if (this.f17652c == -1) {
                    z3 = false;
                }
                jSONObject.put("newLaunch", z3);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    public static class b extends g4 {
        public /* synthetic */ b(a aVar) {
        }
    }

    public j0(e0 e0Var) {
        this.f17639b = e0Var;
    }

    public String a() {
        return this.f17642e;
    }

    public String b() {
        return this.f17648m;
    }

    public boolean c() {
        return this.f17646i && this.j == 0;
    }

    public static boolean a(t3 t3Var) {
        if (t3Var instanceof d4) {
            return ((d4) t3Var).k();
        }
        return false;
    }

    public void a(IAppLogInstance iAppLogInstance, t3 t3Var) {
        JSONObject jSONObject;
        if (t3Var != null) {
            s1 s1Var = this.f17639b.f17529i;
            t3Var.f17972m = iAppLogInstance.getAppId();
            t3Var.f17967f = this.f17638a;
            t3Var.f17968g = s1Var.k();
            t3Var.f17969h = s1Var.l();
            t3Var.f17970i = s1Var.i();
            t3Var.f17966e = this.f17642e;
            t3Var.f17965d = f17636o.incrementAndGet();
            String strA = t3Var.j;
            String strA2 = s1Var.a();
            if (TextUtils.isEmpty(strA)) {
                strA = strA2;
            } else if (!TextUtils.isEmpty(strA2)) {
                Set<String> setC = s1Var.c(strA2);
                setC.addAll(s1Var.c(strA));
                strA = s1Var.a(setC);
            }
            t3Var.j = strA;
            t3Var.k = s4.b(this.f17639b.b(), true).f17954a;
            if (!(t3Var instanceof a4) || this.f17645h <= 0 || !l0.b.a(((a4) t3Var).f17400u, "$crash") || (jSONObject = t3Var.f17974o) == null) {
                return;
            }
            try {
                jSONObject.put("$session_duration", System.currentTimeMillis() - this.f17645h);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized android.os.Bundle a(long r5, long r7) {
        /*
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f17643f     // Catch: java.lang.Throwable -> L4e
            com.bytedance.bdtracker.e0 r2 = r4.f17639b     // Catch: java.lang.Throwable -> L4e
            com.bytedance.bdtracker.q1 r2 = r2.f17525e     // Catch: java.lang.Throwable -> L4e
            com.bytedance.applog.InitConfig r2 = r2.f17881c     // Catch: java.lang.Throwable -> L4e
            boolean r2 = r2.isPlayEnable()     // Catch: java.lang.Throwable -> L4e
            if (r2 == 0) goto L50
            boolean r2 = r4.c()     // Catch: java.lang.Throwable -> L4e
            if (r2 == 0) goto L50
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 <= 0) goto L50
            long r0 = r5 - r0
            int r7 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r7 <= 0) goto L50
            android.os.Bundle r7 = new android.os.Bundle     // Catch: java.lang.Throwable -> L4e
            r7.<init>()     // Catch: java.lang.Throwable -> L4e
            int r8 = r4.k     // Catch: java.lang.Throwable -> L4e
            java.lang.String r2 = "session_no"
            r7.putInt(r2, r8)     // Catch: java.lang.Throwable -> L4e
            int r8 = r4.f17644g     // Catch: java.lang.Throwable -> L4e
            int r8 = r8 + 1
            r4.f17644g = r8     // Catch: java.lang.Throwable -> L4e
            java.lang.String r2 = "send_times"
            r7.putInt(r2, r8)     // Catch: java.lang.Throwable -> L4e
            r2 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 / r2
            java.lang.String r8 = "current_duration"
            r7.putLong(r8, r0)     // Catch: java.lang.Throwable -> L4e
            long r0 = r4.f17645h     // Catch: java.lang.Throwable -> L4e
            java.lang.String r8 = com.bytedance.bdtracker.t3.b(r0)     // Catch: java.lang.Throwable -> L4e
            java.lang.String r0 = "session_start_time"
            r7.putString(r0, r8)     // Catch: java.lang.Throwable -> L4e
            r4.f17643f = r5     // Catch: java.lang.Throwable -> L4e
            goto L51
        L4e:
            r5 = move-exception
            goto L53
        L50:
            r7 = 0
        L51:
            monitor-exit(r4)
            return r7
        L53:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4e
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdtracker.j0.a(long, long):android.os.Bundle");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
    
        if (r16.f17645h > (r18.f17964c + 7200000)) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(com.bytedance.bdtracker.d r17, com.bytedance.bdtracker.t3 r18, java.util.List<com.bytedance.bdtracker.t3> r19) {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdtracker.j0.a(com.bytedance.bdtracker.d, com.bytedance.bdtracker.t3, java.util.List):boolean");
    }

    public synchronized b4 a(d dVar, t3 t3Var, List<t3> list, boolean z3) {
        b4 b4Var;
        try {
            long j = t3Var instanceof b ? -1L : t3Var.f17964c;
            this.f17642e = UUID.randomUUID().toString();
            LogUtils.sendJsonFetcher("session_start", new a(dVar, z3, j));
            if (z3 && !this.f17639b.f17540v && TextUtils.isEmpty(this.f17648m)) {
                this.f17648m = this.f17642e;
            }
            AtomicLong atomicLong = f17636o;
            atomicLong.set(1000L);
            this.f17645h = j;
            this.f17646i = z3;
            this.j = 0L;
            this.f17643f = 0L;
            if (z3) {
                Calendar calendar = Calendar.getInstance();
                StringBuilder sbA = com.bytedance.bdtracker.a.a("");
                sbA.append(calendar.get(1));
                sbA.append(calendar.get(2));
                sbA.append(calendar.get(5));
                String string = sbA.toString();
                q1 q1Var = this.f17639b.f17525e;
                if (TextUtils.isEmpty(this.f17647l)) {
                    this.f17647l = q1Var.f17883e.getString("session_last_day", "");
                    this.k = q1Var.f17883e.getInt("session_order", 0);
                }
                if (string.equals(this.f17647l)) {
                    this.k++;
                } else {
                    this.f17647l = string;
                    this.k = 1;
                }
                q1Var.f17883e.edit().putString("session_last_day", string).putInt("session_order", this.k).apply();
                this.f17644g = 0;
                this.f17643f = t3Var.f17964c;
            }
            if (j != -1) {
                b4Var = new b4();
                b4Var.f17972m = t3Var.f17972m;
                b4Var.f17966e = this.f17642e;
                b4Var.f17413u = !this.f17646i;
                b4Var.f17965d = atomicLong.incrementAndGet();
                b4Var.a(this.f17645h);
                b4Var.f17412t = this.f17639b.f17529i.n();
                b4Var.f17411s = this.f17639b.f17529i.m();
                b4Var.f17967f = this.f17638a;
                b4Var.f17968g = this.f17639b.f17529i.k();
                b4Var.f17969h = this.f17639b.f17529i.l();
                b4Var.f17970i = dVar.getSsid();
                b4Var.j = dVar.getAbSdkVersion();
                int i7 = z3 ? this.f17639b.f17525e.f17884f.getInt("is_first_time_launch", 1) : 0;
                b4Var.f17415w = i7;
                if (z3 && i7 == 1) {
                    this.f17639b.f17525e.f17884f.edit().putInt("is_first_time_launch", 0).apply();
                }
                d4 d4VarA = w.a();
                if (d4VarA != null) {
                    b4Var.f17417y = d4VarA.f17502u;
                    b4Var.f17416x = d4VarA.f17503v;
                }
                if (this.f17646i && this.f17649n) {
                    b4Var.f17418z = this.f17649n;
                    this.f17649n = false;
                }
                list.add(b4Var);
            } else {
                b4Var = null;
            }
            d dVar2 = this.f17639b.f17524d;
            if (dVar2.f17469l <= 0) {
                dVar2.f17469l = 6;
            }
            dVar.f17455D.debug("Start new session:{} with background:{}", this.f17642e, Boolean.valueOf(!this.f17646i));
        } catch (Throwable th) {
            throw th;
        }
        return b4Var;
    }
}
