package com.apm.insight.b;

import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.apm.insight.runtime.p;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static int f12873r = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f12874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f12875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f12876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12878e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f f12879f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f12880g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f12881h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f12882i;
    private long j;
    private String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f12883l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private com.apm.insight.b.e f12884m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private volatile boolean f12885n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f12886o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final p f12887p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private volatile boolean f12888q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Runnable f12889s;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f12898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f12899b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f12900c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f12901d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f12902e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        StackTraceElement[] f12903f;

        private a() {
        }

        public /* synthetic */ a(byte b8) {
            this();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        a f12904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f12905b;

        public final void a(a aVar) {
            throw null;
        }
    }

    public interface c {
    }

    public static class d {
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f12906a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f12907b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f12908c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f12909d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f12910e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f12911f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f12912g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        String f12913h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public String f12914i;
        private String j;
        private d k;

        public final JSONObject a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("msg", g.a(this.f12913h));
                jSONObject.put("cpuDuration", this.f12912g);
                jSONObject.put("duration", this.f12911f);
                jSONObject.put("type", this.f12909d);
                jSONObject.put(MetricsSQLiteCacheKt.METRICS_COUNT, this.f12910e);
                jSONObject.put("messageCount", this.f12910e);
                jSONObject.put("lastDuration", this.f12907b - this.f12908c);
                jSONObject.put("start", this.f12906a);
                jSONObject.put("end", this.f12907b);
                jSONObject.put("block_uuid", (Object) null);
                jSONObject.put("sblock_uuid", (Object) null);
                jSONObject.put("belong_frame", false);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            return jSONObject;
        }

        public final void b() {
            this.f12909d = -1;
            this.f12910e = -1;
            this.f12911f = -1L;
            this.f12913h = null;
            this.j = null;
            this.k = null;
            this.f12914i = null;
        }
    }

    public g() {
        this((byte) 0);
    }

    public static /* synthetic */ b c() {
        return null;
    }

    public static /* synthetic */ p e() {
        return null;
    }

    private g(byte b8) {
        this.f12875b = 0;
        this.f12876c = 0;
        this.f12877d = 100;
        this.f12878e = 200;
        this.f12880g = -1L;
        this.f12881h = -1L;
        this.f12882i = -1;
        this.j = -1L;
        this.f12885n = false;
        this.f12886o = false;
        this.f12888q = false;
        this.f12889s = new Runnable() { // from class: com.apm.insight.b.g.2

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f12892b;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private long f12891a = 0;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f12893c = -1;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f12894d = 0;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f12895e = 0;

            @Override // java.lang.Runnable
            public final void run() {
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (g.c().f12904a != null) {
                    throw null;
                }
                a aVar = new a((byte) 0);
                if (this.f12893c == g.this.f12876c) {
                    this.f12894d++;
                } else {
                    this.f12894d = 0;
                    this.f12895e = 0;
                    this.f12892b = jUptimeMillis;
                }
                this.f12893c = g.this.f12876c;
                int i7 = this.f12894d;
                if (i7 > 0 && i7 - this.f12895e >= g.f12873r && this.f12891a != 0 && jUptimeMillis - this.f12892b > 700 && g.this.f12888q) {
                    aVar.f12903f = Looper.getMainLooper().getThread().getStackTrace();
                    this.f12895e = this.f12894d;
                }
                aVar.f12901d = g.this.f12888q;
                aVar.f12900c = (jUptimeMillis - this.f12891a) - 300;
                aVar.f12898a = jUptimeMillis;
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                this.f12891a = jUptimeMillis2;
                aVar.f12899b = jUptimeMillis2 - jUptimeMillis;
                aVar.f12902e = g.this.f12876c;
                g.e().a(g.this.f12889s, 300L);
                g.c().a(aVar);
            }
        };
        this.f12874a = new c() { // from class: com.apm.insight.b.g.1
        };
        this.f12887p = null;
    }

    public static /* synthetic */ int d(g gVar) {
        int i7 = gVar.f12875b;
        gVar.f12875b = i7 + 1;
        return i7;
    }

    public final JSONArray b() {
        JSONArray jSONArray = new JSONArray();
        try {
            int i7 = 0;
            for (e eVar : this.f12879f.a()) {
                if (eVar != null) {
                    i7++;
                    jSONArray.put(eVar.a().put("id", i7));
                }
            }
        } catch (Throwable unused) {
        }
        return jSONArray;
    }

    public final void a() {
        if (this.f12885n) {
            return;
        }
        this.f12885n = true;
        this.f12877d = 100;
        this.f12878e = 300;
        this.f12879f = new f(100);
        this.f12884m = new com.apm.insight.b.e() { // from class: com.apm.insight.b.g.3
            @Override // com.apm.insight.b.e
            public final boolean a() {
                return true;
            }

            @Override // com.apm.insight.b.e
            public final void b(String str) {
                super.b(str);
                g.d(g.this);
                g.a(g.this, false, com.apm.insight.b.e.f12867a);
                g gVar = g.this;
                gVar.k = gVar.f12883l;
                g.this.f12883l = "no message running";
                g.this.f12888q = false;
            }

            @Override // com.apm.insight.b.e
            public final void a(String str) {
                g.this.f12888q = true;
                g.this.f12883l = str;
                super.a(str);
                g.a(g.this, true, com.apm.insight.b.e.f12867a);
            }
        };
        h.a();
        h.a(this.f12884m);
        j.a(j.a());
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f12915a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f12916b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private e f12917c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private List<e> f12918d = new ArrayList();

        public f(int i7) {
            this.f12915a = i7;
        }

        public final e a(int i7) {
            e eVar = this.f12917c;
            if (eVar != null) {
                eVar.f12909d = i7;
                this.f12917c = null;
                return eVar;
            }
            e eVar2 = new e();
            eVar2.f12909d = i7;
            return eVar2;
        }

        public final void a(e eVar) {
            int size = this.f12918d.size();
            int i7 = this.f12915a;
            if (size < i7) {
                this.f12918d.add(eVar);
                this.f12916b = this.f12918d.size();
                return;
            }
            int i9 = this.f12916b % i7;
            this.f12916b = i9;
            e eVar2 = this.f12918d.set(i9, eVar);
            eVar2.b();
            this.f12917c = eVar2;
            this.f12916b++;
        }

        public final List<e> a() {
            ArrayList arrayList = new ArrayList();
            int i7 = 0;
            if (this.f12918d.size() == this.f12915a) {
                for (int i9 = this.f12916b; i9 < this.f12918d.size(); i9++) {
                    arrayList.add(this.f12918d.get(i9));
                }
                while (i7 < this.f12916b - 1) {
                    arrayList.add(this.f12918d.get(i7));
                    i7++;
                }
            } else {
                while (i7 < this.f12918d.size()) {
                    arrayList.add(this.f12918d.get(i7));
                    i7++;
                }
            }
            return arrayList;
        }
    }

    private void a(int i7, long j, String str) {
        a(i7, j, str, true);
    }

    private void a(int i7, long j, String str, boolean z3) {
        this.f12886o = true;
        e eVarA = this.f12879f.a(i7);
        eVarA.f12911f = j - this.f12880g;
        if (z3) {
            long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            eVarA.f12912g = jCurrentThreadTimeMillis - this.j;
            this.j = jCurrentThreadTimeMillis;
        } else {
            eVarA.f12912g = -1L;
        }
        eVarA.f12910e = this.f12875b;
        eVarA.f12913h = str;
        eVarA.f12914i = this.k;
        eVarA.f12906a = this.f12880g;
        eVarA.f12907b = j;
        eVarA.f12908c = this.f12881h;
        this.f12879f.a(eVarA);
        this.f12875b = 0;
        this.f12880g = j;
    }

    public final e a(long j) {
        e eVar = new e();
        eVar.f12913h = this.f12883l;
        eVar.f12914i = this.k;
        eVar.f12911f = j - this.f12881h;
        eVar.f12912g = 0 - this.j;
        eVar.f12910e = this.f12875b;
        return eVar;
    }

    public static String a(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return "unknown message";
        }
        try {
            String[] strArrSplit = str.split(":");
            String str3 = strArrSplit.length == 2 ? strArrSplit[1] : "";
            if (str.contains("{") && str.contains("}")) {
                str2 = str.split("\\{")[0];
                try {
                    str = str2 + str.split("\\}")[1];
                } catch (Throwable unused) {
                    return str2;
                }
            } else {
                str2 = str;
            }
            if (str.contains("@")) {
                String[] strArrSplit2 = str.split("@");
                if (strArrSplit2.length > 1) {
                    str = strArrSplit2[0];
                }
            }
            if (str.contains("(") && str.contains(")") && !str.endsWith(" null")) {
                String[] strArrSplit3 = str.split("\\(");
                if (strArrSplit3.length > 1) {
                    str = strArrSplit3[1];
                }
                str = str.replace(")", "");
            }
            if (str.startsWith(" ")) {
                str = str.replace(" ", "");
            }
            return str + str3;
        } catch (Throwable unused2) {
            return str;
        }
    }

    public static /* synthetic */ void a(g gVar, boolean z3, long j) {
        int i7 = gVar.f12876c + 1;
        gVar.f12876c = i7;
        gVar.f12876c = i7 & ExifInterface.COLOR_SPACE_UNCALIBRATED;
        gVar.f12886o = false;
        if (gVar.f12880g < 0) {
            gVar.f12880g = j;
        }
        if (gVar.f12881h < 0) {
            gVar.f12881h = j;
        }
        if (gVar.f12882i < 0) {
            gVar.f12882i = Process.myTid();
            gVar.j = SystemClock.currentThreadTimeMillis();
        }
        long j9 = j - gVar.f12880g;
        int i9 = gVar.f12878e;
        if (j9 > i9) {
            long j10 = gVar.f12881h;
            if (j - j10 <= i9) {
                gVar.a(9, j, gVar.f12883l);
            } else if (z3) {
                if (gVar.f12875b == 0) {
                    gVar.a(1, j, "no message running");
                } else {
                    gVar.a(9, j10, gVar.k);
                    gVar.a(1, j, "no message running", false);
                }
            } else if (gVar.f12875b == 0) {
                gVar.a(8, j, gVar.f12883l, true);
            } else {
                gVar.a(9, j10, gVar.k, false);
                gVar.a(8, j, gVar.f12883l, true);
            }
        }
        gVar.f12881h = j;
    }
}
