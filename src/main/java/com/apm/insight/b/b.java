package com.apm.insight.b;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.Npth;
import com.apm.insight.entity.Header;
import com.apm.insight.entity.b;
import com.apm.insight.l.m;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.l;
import com.apm.insight.runtime.n;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import com.kuaishou.weapon.p0.bg;
import com.ss.texturerender.TextureRenderKeys;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import m.AbstractC3879d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static volatile boolean f12824z = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f12829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f12830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f12831c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private JSONObject f12835g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private JSONObject f12836h;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private JSONArray f12839m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private JSONObject f12840n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private JSONArray f12843q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private JSONArray f12844r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private JSONObject f12845s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f12846t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile boolean f12848v;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f12832d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private File f12833e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f12834f = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f12837i = "unknown";
    private String j = "unknown";
    private String k = "unknown";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f12838l = "npth_inner_default";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f12841o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f12842p = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Object f12847u = new Object();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f12849w = -1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f12850x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Runnable f12851y = new Runnable() { // from class: com.apm.insight.b.b.1
        @Override // java.lang.Runnable
        public final void run() {
            try {
                b.this.g();
            } catch (Throwable th) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
            }
        }
    };

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f12825A = 0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private List<Pattern> f12826B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private Pattern f12827C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private File f12828D = null;

    public b(Context context) {
        this.f12830b = context;
    }

    private static boolean h() {
        boolean zA = com.apm.insight.l.a.a();
        boolean z3 = !zA;
        if (zA || com.apm.insight.runtime.a.b.d().e() > 2000) {
            return z3;
        }
        return false;
    }

    private File i() {
        if (this.f12828D == null) {
            this.f12828D = new File(this.f12830b.getFilesDir(), "has_anr_signal_" + com.apm.insight.l.a.b().replaceAll(":", "_"));
        }
        return this.f12828D;
    }

    public final void b() {
        if (this.f12831c) {
            this.f12831c = false;
            c cVar = this.f12829a;
            if (cVar != null) {
                cVar.b();
            }
            this.f12829a = null;
        }
    }

    public final void c() {
        c cVar = this.f12829a;
        if (cVar != null) {
            cVar.a();
        }
    }

    public final void d() {
        synchronized (this.f12847u) {
        }
        this.f12851y.run();
    }

    public final void e() {
        if (NativeImpl.h()) {
            try {
                com.apm.insight.l.f.a(i(), String.valueOf(this.f12825A + 1), false);
            } catch (Throwable th) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
            }
        }
        this.f12849w = SystemClock.uptimeMillis();
        this.f12848v = true;
    }

    public final void f() {
        File fileI = i();
        try {
            int iIntValue = Integer.decode(com.apm.insight.l.f.a(fileI.getAbsolutePath(), "\n")).intValue();
            this.f12825A = iIntValue;
            if (iIntValue >= 2) {
                NativeImpl.a(false);
            } else {
                NativeImpl.a(true);
            }
        } catch (IOException unused) {
            NativeImpl.a(true);
        } catch (Throwable unused2) {
            com.apm.insight.l.f.a(fileI);
        }
    }

    public final boolean g() {
        String str;
        String str2;
        JSONArray jSONArrayB;
        JSONArray jSONArrayA;
        JSONObject jSONObject;
        boolean z3;
        JSONObject jSONObjectA;
        boolean z7;
        String str3;
        String str4;
        JSONArray jSONArray;
        final long j;
        JSONObject jSONObjectA2;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        boolean zB = com.apm.insight.runtime.i.a().b();
        long jUptimeMillis = SystemClock.uptimeMillis();
        a(jUptimeMillis);
        String strA = d.a(this.f12830b);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str5 = "normal";
        TextUtils.isEmpty(strA);
        if (TextUtils.isEmpty(strA)) {
            str = "unknown";
            str2 = "unknown";
            jSONArrayB = null;
            jSONArrayA = null;
            jSONObject = null;
            z3 = false;
            jSONObjectA = null;
            z7 = false;
            str3 = "normal";
            str4 = "unknown";
            jSONArray = null;
            j = jCurrentTimeMillis;
            jSONObjectA2 = null;
        } else {
            synchronized (this.f12847u) {
            }
            if (this.f12835g == null || System.currentTimeMillis() - this.f12832d > 20000) {
                if (this.f12848v) {
                    this.f12848v = false;
                    str5 = "trace_after";
                }
                b(jUptimeMillis);
            } else {
                str5 = "trace_last";
            }
            JSONObject jSONObject4 = this.f12835g;
            String str6 = this.f12837i;
            String str7 = this.j;
            String str8 = this.k;
            JSONArray jSONArray2 = this.f12839m;
            JSONArray jSONArray3 = this.f12844r;
            JSONArray jSONArray4 = this.f12843q;
            JSONObject jSONObject5 = this.f12845s;
            JSONObject jSONObject6 = this.f12836h;
            z7 = this.f12846t;
            long j9 = this.f12842p;
            this.f12835g = null;
            this.f12839m = null;
            this.f12843q = null;
            this.f12836h = null;
            this.f12844r = null;
            this.f12837i = "unknown";
            this.j = "unknown";
            this.k = "unknown";
            this.f12841o = 0;
            jSONArrayA = jSONArray4;
            str2 = str8;
            str4 = str6;
            jSONArray = jSONArray2;
            jSONObjectA = jSONObject6;
            jSONObject = jSONObject5;
            jSONArrayB = jSONArray3;
            str = str7;
            str3 = str5;
            j = j9;
            jSONObjectA2 = jSONObject4;
            z3 = true;
        }
        if (TextUtils.isEmpty(strA)) {
            if (this.f12835g == null || System.currentTimeMillis() - this.f12832d <= 20000) {
                if (this.f12835g == null || System.currentTimeMillis() - this.f12832d <= 2000 || !NativeImpl.h()) {
                    return false;
                }
                com.apm.insight.l.f.a(i());
                return false;
            }
            this.f12835g = null;
            this.f12839m = null;
            this.f12843q = null;
            this.f12836h = null;
            this.f12844r = null;
            this.f12837i = "unknown";
            this.j = "unknown";
            this.k = "unknown";
            this.f12841o = 0;
            this.f12833e = null;
            return false;
        }
        if (jSONObjectA2 == null) {
            if (jSONArrayA == null) {
                try {
                    jSONArrayB = f.b().b();
                    jSONArrayA = j.a(jUptimeMillis);
                    jSONObject3 = jSONObjectA2;
                    try {
                        jSONObjectA = f.b().a(jUptimeMillis).a();
                        JSONObject jSONObject7 = new JSONObject();
                        try {
                            com.apm.insight.l.a.a(this.f12830b, jSONObject7);
                            jSONObject = jSONObject7;
                        } catch (Throwable unused) {
                            jSONObject = jSONObject7;
                            jSONObjectA2 = jSONObject3;
                        }
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    jSONObject3 = jSONObjectA2;
                }
            } else {
                jSONObject3 = jSONObjectA2;
            }
            jSONObjectA2 = d.a();
        }
        JSONObject jSONObject8 = jSONObjectA;
        if (jSONObjectA2 != null && jSONObjectA2.length() > 0) {
            try {
                jSONObjectA2.put(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_PID, Process.myPid());
                jSONObjectA2.put("package", this.f12830b.getPackageName());
                jSONObjectA2.put("is_remote_process", 0);
                jSONObjectA2.put("is_new_stack", 10);
                com.apm.insight.entity.a aVar = new com.apm.insight.entity.a(new JSONObject());
                String str9 = str2;
                aVar.a("data", (Object) jSONObjectA2.toString());
                JSONObject jSONObject9 = jSONObjectA2;
                aVar.a("is_anr", (Object) 1);
                aVar.a("anrType", (Object) str3);
                if (com.apm.insight.e.x()) {
                    aVar.a("history_message", (Object) jSONArrayB);
                    aVar.a("current_message", jSONObject8);
                    aVar.a("pending_messages", (Object) jSONArrayA);
                }
                aVar.a("anr_time", Long.valueOf(System.currentTimeMillis()));
                aVar.a("crash_time", Long.valueOf(j));
                com.apm.insight.c.a.b();
                aVar.c(jSONObject);
                aVar.a("anr_info", (Object) strA);
                if (jSONArray != null) {
                    aVar.a("dump_trace", (Object) jSONArray);
                }
                JSONObject jSONObject10 = this.f12840n;
                aVar.a("all_thread_stacks", (jSONObject10 == null || jSONObject10.length() == 0) ? m.b((String) null) : this.f12840n);
                com.apm.insight.runtime.a.f fVarA = com.apm.insight.runtime.a.f.a();
                CrashType crashType = CrashType.ANR;
                com.apm.insight.entity.a aVarA = fVarA.a(crashType, aVar);
                aVarA.a("is_background", Boolean.valueOf(z7));
                aVarA.a("logcat", (Object) com.apm.insight.runtime.h.a(com.apm.insight.e.f()));
                aVarA.a("has_dump", (Object) "true");
                aVarA.a("crash_uuid", (Object) com.apm.insight.e.a(j, crashType, false, false));
                JSONObject jSONObjectOptJSONObject = aVarA.c().optJSONObject("filters");
                com.apm.insight.entity.d.b(aVarA.c());
                if (jSONObjectOptJSONObject == null) {
                    try {
                        jSONObject2 = new JSONObject();
                        try {
                            aVarA.a("filters", jSONObject2);
                        } catch (Throwable unused4) {
                            jSONObjectOptJSONObject = jSONObject2;
                            jSONObject2 = jSONObjectOptJSONObject;
                        }
                    } catch (Throwable unused5) {
                        jSONObject2 = jSONObjectOptJSONObject;
                    }
                } else {
                    jSONObject2 = jSONObjectOptJSONObject;
                }
                jSONObject2.put("anrType", str3);
                jSONObject2.put("max_utm_thread", str4);
                jSONObject2.put("max_stm_thread", str);
                jSONObject2.put("max_utm_stm_thread", str9);
                jSONObject2.put("max_utm_thread_version", this.f12838l);
                long j10 = j - com.apm.insight.e.j();
                jSONObject2.put("crash_length", j10 < 30000 ? "0 - 30s" : j10 < 60000 ? "30s - 1min" : j10 < UnityAdsConstants.Timeout.INIT_TIMEOUT_MS ? "1min - 2min" : j10 < 300000 ? "2min - 5min" : j10 < TTAdConstant.AD_MAX_EVENT_TIME ? "5min - 10min" : j10 < 1800000 ? "10min - 30min" : j10 < bg.f21111s ? "30min - 1h" : "1h - ");
                jSONObject2.put("disable_looper_monitor", String.valueOf(com.apm.insight.runtime.a.c()));
                jSONObject2.put("npth_force_apm_crash", String.valueOf(com.apm.insight.c.a.b()));
                jSONObject2.put(TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, "2008-20250701130429");
                jSONObject2.put("has_logcat", String.valueOf(aVarA.a()));
                jSONObject2.put("memory_leak", String.valueOf(com.apm.insight.entity.a.a(com.apm.insight.e.f())));
                jSONObject2.put("fd_leak", String.valueOf(com.apm.insight.entity.a.b(com.apm.insight.e.f())));
                jSONObject2.put("threads_leak", String.valueOf(com.apm.insight.entity.a.c(com.apm.insight.e.f())));
                jSONObject2.put("is_64_devices", String.valueOf(Header.a()));
                jSONObject2.put("is_64_runtime", String.valueOf(NativeImpl.f()));
                jSONObject2.put("is_x86_devices", String.valueOf(Header.b()));
                jSONObject2.put("has_meminfo_file", String.valueOf(com.apm.insight.l.j.d(com.apm.insight.e.f()).exists()));
                jSONObject2.put("is_root", com.apm.insight.nativecrash.a.k() ? "true" : "false");
                jSONObject2.put("anr_normal_trace", String.valueOf(!this.f12848v));
                jSONObject2.put("anr_no_run", String.valueOf(zB));
                jSONObject2.put("crash_after_crash", Npth.hasCrash() ? "true" : "false");
                jSONObject2.put("from_file", String.valueOf(d.b()));
                jSONObject2.put("has_dump", "true");
                jSONObject2.put("from_kill", "false");
                jSONObject2.put("last_resume_activity", com.apm.insight.runtime.a.b.d().h());
                int i7 = this.f12841o;
                if (i7 > 0) {
                    jSONObject2.put("may_have_stack_overflow", String.valueOf(i7));
                }
                try {
                    a(strA, jSONObject2);
                } catch (Throwable th) {
                    com.apm.insight.c.a();
                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                }
                com.apm.insight.a.a.a();
                CrashType crashType2 = CrashType.LAUNCH;
                com.apm.insight.e.e();
                try {
                    if (com.apm.insight.a.e().length() > 1024) {
                        aVarA.a("has_system_traces", "true");
                    }
                } catch (Throwable unused6) {
                }
                try {
                    JSONArray jSONArrayA2 = com.apm.insight.nativecrash.b.a(com.apm.insight.l.j.e(com.apm.insight.e.f()), com.apm.insight.l.j.f(com.apm.insight.e.f()));
                    jSONObject2.put("leak_threads_count", String.valueOf(jSONArrayA2.length()));
                    if (jSONArrayA2.length() > 0) {
                        com.apm.insight.l.f.a(com.apm.insight.l.j.g(com.apm.insight.e.f()), jSONArrayA2);
                    }
                } catch (Throwable unused7) {
                }
                String strOptString = jSONObject9.optString("mainStackFromTrace");
                JSONArray jSONArrayA3 = com.apm.insight.entity.b.a(strOptString);
                com.apm.insight.entity.b.a(aVarA.c(), jSONArrayA3, new b.a() { // from class: com.apm.insight.b.b.2
                    @Override // com.apm.insight.entity.b.a
                    public final void a(JSONObject jSONObject11) {
                        com.apm.insight.k.d.a().a(jSONObject11, j, b.this.f12834f);
                    }
                });
                b(strOptString, jSONArrayA3);
            } catch (Throwable th2) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th2, "NPTH_CATCH");
            }
        }
        return z3;
    }

    public final void a() {
        if (this.f12831c) {
            return;
        }
        this.f12829a = new c(this);
        this.f12832d = com.apm.insight.e.j();
        this.f12831c = true;
    }

    private JSONObject c(JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArrayB = com.apm.insight.a.b(jSONArray);
        if (jSONArrayB.length() != jSONArray.length()) {
            this.f12841o++;
        }
        try {
            jSONObject.put("thread_number", 1);
            StringBuilder sb2 = new StringBuilder();
            for (int i7 = 0; i7 < jSONArrayB.length(); i7++) {
                sb2.append(jSONArrayB.getString(i7));
                sb2.append('\n');
            }
            jSONObject.put("mainStackFromTrace", sb2.toString());
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    private boolean a(long j) {
        if (this.f12848v) {
            this.f12848v = false;
            b(j);
        }
        return false;
    }

    private void b(long j) {
        if (this.f12850x != this.f12849w) {
            try {
                this.f12842p = System.currentTimeMillis();
                if (com.apm.insight.e.x()) {
                    this.f12844r = f.b().b();
                    this.f12843q = j.a(j);
                    this.f12836h = f.b().a(j).a();
                }
                JSONObject jSONObject = new JSONObject();
                this.f12845s = jSONObject;
                com.apm.insight.l.a.a(this.f12830b, jSONObject);
                this.f12846t = h();
                this.f12834f = !Npth.hasCrash();
            } catch (Throwable unused) {
            }
            try {
                this.f12832d = this.f12842p;
                String strB = com.apm.insight.l.j.b();
                File file = new File(new File(com.apm.insight.l.j.f(this.f12830b), strB), "trace_" + com.apm.insight.l.a.b().replace(':', '_') + ".txt");
                file.getParentFile().mkdirs();
                com.apm.insight.l.f.a(file, com.apm.insight.l.b.a().format(new Date(System.currentTimeMillis())) + "\n", false);
                n.a("anr_trace", strB);
                NativeImpl.i(file.getAbsolutePath());
                try {
                    JSONArray jSONArrayA = com.apm.insight.l.f.a(file.getAbsolutePath());
                    this.f12839m = jSONArrayA;
                    a(jSONArrayA);
                } catch (IOException unused2) {
                } catch (Throwable th) {
                    com.apm.insight.c.a();
                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                }
                if (this.f12835g == null) {
                    this.f12835g = d.a();
                }
            } catch (Throwable th2) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th2, "NPTH_CATCH");
            }
            com.apm.insight.a.d();
        } else {
            try {
                this.f12832d = this.f12842p;
                String strB2 = com.apm.insight.l.j.b();
                File file2 = new File(new File(com.apm.insight.l.j.f(this.f12830b), strB2), "trace" + com.apm.insight.l.a.b().replace(':', '_') + ".txt");
                file2.getParentFile().mkdirs();
                com.apm.insight.l.f.a(file2, com.apm.insight.l.b.a().format(new Date(System.currentTimeMillis())) + "\n", false);
                n.a("anr_trace", strB2);
                NativeImpl.i(file2.getAbsolutePath());
                try {
                    JSONArray jSONArrayA2 = com.apm.insight.l.f.a(file2.getAbsolutePath());
                    this.f12839m = jSONArrayA2;
                    a(jSONArrayA2);
                } catch (IOException unused3) {
                } catch (Throwable th3) {
                    com.apm.insight.c.a();
                    com.apm.insight.runtime.j.a(th3, "NPTH_CATCH");
                }
                if (this.f12835g == null) {
                    this.f12835g = d.a();
                }
            } catch (Throwable th4) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th4, "NPTH_CATCH");
            }
        }
        long j9 = this.f12849w;
        this.f12850x = j9;
        this.f12849w = -1L;
        if (j9 == -1) {
            this.f12850x = (-1) - 1;
        }
    }

    private void a(JSONArray jSONArray) {
        int[] iArrB;
        int[] iArrB2;
        if (jSONArray == null) {
            return;
        }
        this.f12835g = null;
        this.f12840n = null;
        this.f12841o = 0;
        JSONArray jSONArray2 = new JSONArray();
        JSONArray jSONArray3 = new JSONArray();
        JSONArray jSONArray4 = new JSONArray();
        this.f12837i = "unknown";
        this.j = "unknown";
        this.k = "unknown";
        int[] iArr = {0, 0, 0};
        JSONArray jSONArray5 = jSONArray4;
        String string = null;
        boolean z3 = false;
        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
            String strOptString = jSONArray.optString(i7);
            if (TextUtils.isEmpty(strOptString)) {
                if (jSONArray5.length() > 0 && !TextUtils.isEmpty(string)) {
                    if (this.f12835g == null && "main".equals(string)) {
                        this.f12835g = c(jSONArray5);
                    } else {
                        jSONArray2.put(a(string, jSONArray5));
                    }
                    try {
                        if (!"main".equals(string)) {
                            string = string.substring(0, string.indexOf(40)).trim();
                        }
                    } catch (Throwable unused) {
                    }
                    String str = string;
                    if (!a(str)) {
                        try {
                            iArrB2 = b(jSONArray5);
                        } catch (IllegalArgumentException e2) {
                            com.apm.insight.c.a();
                            com.apm.insight.runtime.j.a(e2, "NPTH_CATCH");
                            iArrB2 = null;
                        } catch (Throwable unused2) {
                            iArrB2 = null;
                        }
                        if (iArrB2 != null) {
                            int i9 = iArrB2[0];
                            if (i9 > iArr[0]) {
                                iArr[0] = i9;
                                this.f12837i = str;
                            }
                            int i10 = iArrB2[1];
                            if (i10 > iArr[1]) {
                                iArr[1] = i10;
                                this.j = str;
                            }
                            int i11 = iArrB2[2];
                            if (i11 > iArr[2]) {
                                iArr[2] = i11;
                                this.k = str;
                            }
                        }
                    }
                }
                if (jSONArray5.length() > 0) {
                    jSONArray5 = new JSONArray();
                }
                string = null;
            } else {
                if (!z3) {
                    if (strOptString.startsWith("DALVIK THREADS") || strOptString.startsWith("suspend") || strOptString.startsWith("\"")) {
                        z3 = true;
                    }
                    jSONArray3.put(strOptString);
                } else if (z3) {
                    if (strOptString.contains(" prio=")) {
                        if (jSONArray5.length() > 0 && !TextUtils.isEmpty(string)) {
                            if (this.f12835g == null && "main".equals(string)) {
                                this.f12835g = c(jSONArray5);
                            } else {
                                jSONArray2.put(a(string, jSONArray5));
                            }
                            try {
                                if (!"main".equals(string)) {
                                    string = string.substring(0, string.indexOf(40)).trim();
                                }
                            } catch (Throwable unused3) {
                            }
                            String str2 = string;
                            if (!a(str2)) {
                                try {
                                    iArrB = b(jSONArray5);
                                } catch (IllegalArgumentException e10) {
                                    com.apm.insight.c.a();
                                    com.apm.insight.runtime.j.a(e10, "NPTH_CATCH");
                                    iArrB = null;
                                } catch (Throwable unused4) {
                                    iArrB = null;
                                }
                                if (iArrB != null) {
                                    int i12 = iArrB[0];
                                    if (i12 > iArr[0]) {
                                        iArr[0] = i12;
                                        this.f12837i = str2;
                                    }
                                    int i13 = iArrB[1];
                                    if (i13 > iArr[1]) {
                                        iArr[1] = i13;
                                        this.j = str2;
                                    }
                                    int i14 = iArrB[2];
                                    if (i14 > iArr[2]) {
                                        iArr[2] = i14;
                                        this.k = str2;
                                    }
                                }
                            }
                        }
                        String strSubstring = strOptString.substring(1, strOptString.indexOf(34, 1));
                        if ("main".equals(strSubstring)) {
                            string = strSubstring;
                        } else {
                            StringBuilder sbC = AbstractC4428f.c(strSubstring, "  (");
                            sbC.append(strOptString.substring(strOptString.indexOf(34, 2) + 1));
                            sbC.append(" )");
                            string = sbC.toString();
                        }
                        if (jSONArray5.length() > 0) {
                            jSONArray5 = new JSONArray();
                        }
                        jSONArray5.put(strOptString);
                    } else if (TextUtils.isEmpty(string)) {
                        jSONArray3.put(strOptString);
                    } else {
                        jSONArray5.put(strOptString);
                    }
                }
            }
        }
        if (jSONArray2.length() > 0) {
            this.f12839m = jSONArray3;
            try {
                JSONObject jSONObject = new JSONObject();
                this.f12840n = jSONObject;
                jSONObject.put("thread_all_count", jSONArray2.length());
                this.f12840n.put("thread_stacks", jSONArray2);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    private int[] b(JSONArray jSONArray) throws IllegalArgumentException {
        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
            String strOptString = jSONArray.optString(i7);
            int iIndexOf = (strOptString == null || strOptString.isEmpty()) ? -1 : strOptString.indexOf("utm=");
            if (iIndexOf > 0) {
                if (this.f12827C == null) {
                    this.f12827C = Pattern.compile("[^0-9]+");
                }
                String[] strArrSplit = this.f12827C.split(strOptString.substring(iIndexOf));
                if (strArrSplit == null || strArrSplit.length < 2) {
                    return null;
                }
                int iIntValue = Integer.decode(strArrSplit[1]).intValue();
                int iIntValue2 = Integer.decode(strArrSplit[2]).intValue();
                return new int[]{iIntValue, iIntValue2, iIntValue + iIntValue2};
            }
        }
        return null;
    }

    private static String b(float f5) {
        return a(f5 / 100.0f);
    }

    private static void b(String str, JSONArray jSONArray) {
        for (ICrashCallback iCrashCallback : l.a().e()) {
            try {
                if (iCrashCallback instanceof com.apm.insight.b) {
                    ((com.apm.insight.b) iCrashCallback).a(CrashType.ANR, str, (Thread) null, jSONArray);
                } else {
                    iCrashCallback.onCrash(CrashType.ANR, str, null);
                }
            } catch (Throwable th) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
            }
        }
    }

    private boolean a(String str) {
        if (this.f12826B == null) {
            JSONArray jSONArrayB = com.apm.insight.runtime.a.b();
            if (jSONArrayB != null) {
                this.f12826B = new LinkedList();
                this.f12838l = jSONArrayB.optString(0);
                for (int i7 = 1; i7 < jSONArrayB.length(); i7++) {
                    try {
                        this.f12826B.add(Pattern.compile(jSONArrayB.optString(i7)));
                    } catch (Throwable unused) {
                    }
                }
            }
            if (this.f12826B == null) {
                LinkedList linkedList = new LinkedList();
                this.f12826B = linkedList;
                linkedList.add(Pattern.compile("^main$"));
                this.f12826B.add(Pattern.compile("^default_npth_thread$"));
                this.f12826B.add(Pattern.compile("^RenderThread$"));
                this.f12826B.add(Pattern.compile("^Jit thread pool worker thread.*$"));
            }
        }
        Iterator<Pattern> it = this.f12826B.iterator();
        while (it.hasNext()) {
            if (it.next().matcher(str).matches()) {
                return true;
            }
        }
        return false;
    }

    private JSONObject a(String str, JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArrayB = com.apm.insight.a.b(jSONArray);
        if (jSONArrayB.length() != jSONArray.length()) {
            this.f12841o++;
        }
        try {
            jSONObject.put("thread_name", str);
            jSONObject.put("thread_stack", jSONArrayB);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x01fa, code lost:
    
        if (r3 != 5) goto L137;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0233 A[PHI: r27
  0x0233: PHI (r27v3 char) = (r27v2 char), (r27v17 char) binds: [B:126:0x022e, B:116:0x0201] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0240 A[PHI: r27
  0x0240: PHI (r27v4 char) = (r27v3 char), (r27v18 char) binds: [B:129:0x023b, B:115:0x01fe] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x024a A[PHI: r27
  0x024a: PHI (r27v14 char) = (r27v4 char), (r27v19 char) binds: [B:132:0x0246, B:113:0x01fa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02b0 A[LOOP:2: B:100:0x01e4->B:154:0x02b0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x03cc A[EDGE_INSN: B:240:0x03cc->B:205:0x03cc BREAK  A[LOOP:0: B:3:0x0044->B:207:0x03e2], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x03e2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x02b8 A[EDGE_INSN: B:244:0x02b8->B:155:0x02b8 BREAK  A[LOOP:2: B:100:0x01e4->B:154:0x02b0], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(java.lang.String r29, org.json.JSONObject r30) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 1138
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.b.b.a(java.lang.String, org.json.JSONObject):void");
    }

    private static void a(HashMap<String, Float> map, JSONObject jSONObject, String str) throws JSONException {
        String strConcat = "npth_anr_".concat(String.valueOf(str));
        if (map.isEmpty()) {
            jSONObject.put(strConcat + "_total", "not found");
            return;
        }
        float fFloatValue = 0.0f;
        float fFloatValue2 = 0.0f;
        float fFloatValue3 = 0.0f;
        float fFloatValue4 = 0.0f;
        float fFloatValue5 = 0.0f;
        for (Map.Entry<String, Float> entry : map.entrySet()) {
            String key = entry.getKey();
            if (key.endsWith("user")) {
                fFloatValue += entry.getValue().floatValue();
            } else if (key.endsWith("kernel")) {
                fFloatValue2 += entry.getValue().floatValue();
            } else if (key.endsWith("iowait")) {
                fFloatValue3 += entry.getValue().floatValue();
            } else if (key.endsWith("irq")) {
                fFloatValue4 += entry.getValue().floatValue();
            } else if (key.endsWith("softirq")) {
                fFloatValue5 = entry.getValue().floatValue() + fFloatValue5;
            }
        }
        float f5 = fFloatValue + fFloatValue2 + fFloatValue3 + fFloatValue4 + fFloatValue5;
        jSONObject.put(AbstractC3879d.m(strConcat, "_total"), b(f5));
        jSONObject.put(strConcat + "_kernel_user_ratio", a(fFloatValue2, f5));
        jSONObject.put(strConcat + "_iowait_user_ratio", a(fFloatValue3, f5));
    }

    private static String a(float f5, float f10) {
        if (f10 > 0.0f) {
            return a(f5 / f10);
        }
        return f5 > 0.0f ? "100%" : "0%";
    }

    private static String a(float f5) {
        if (f5 <= 0.0f) {
            return "0%";
        }
        if (f5 <= 0.1f) {
            return "0% - 10%";
        }
        if (f5 <= 0.3f) {
            return "10% - 30%";
        }
        if (f5 <= 0.6f) {
            return "30% - 60%";
        }
        if (f5 <= 0.9f) {
            return "60% - 90%";
        }
        return "90% - 100%";
    }
}
