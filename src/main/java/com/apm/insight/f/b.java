package com.apm.insight.f;

import android.text.TextUtils;
import com.apm.insight.CrashType;
import com.apm.insight.entity.c;
import com.apm.insight.k.g;
import com.apm.insight.runtime.a.f;
import com.apm.insight.runtime.m;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f12988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private JSONObject f12989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f12990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f12991d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f12992e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f12993f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f12994g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List<String> f12995h;

    public final JSONObject b() {
        return this.f12989b;
    }

    public final String c() {
        return this.f12990c;
    }

    public final String d() {
        return this.f12992e;
    }

    public final String e() {
        return this.f12993f;
    }

    public final String f() {
        return this.f12994g;
    }

    public final List<String> g() {
        return this.f12995h;
    }

    public static void a(final Throwable th, final String str, final String str2) {
        try {
            m.a().a(new Runnable() { // from class: com.apm.insight.f.b.1

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private /* synthetic */ boolean f12998c = true;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                private /* synthetic */ Map f12999d = null;

                @Override // java.lang.Runnable
                public final void run() {
                    b.a(null, th, str, this.f12998c, null, "EnsureNotReachHere", str2);
                }
            });
        } catch (Throwable unused) {
        }
    }

    public final void b(String str) {
        this.f12990c = str;
    }

    public final void c(String str) {
        this.f12992e = str;
    }

    public final void d(String str) {
        this.f12993f = str;
    }

    public final void e(String str) {
        this.f12994g = str;
    }

    public static void a(final Object obj, final Throwable th, final String str, final String str2, final String str3) {
        try {
            m.a().a(new Runnable() { // from class: com.apm.insight.f.b.2

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                private /* synthetic */ boolean f13004d = true;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                private /* synthetic */ Map f13005e = null;

                @Override // java.lang.Runnable
                public final void run() {
                    b.a(obj, th, str, this.f13004d, null, str2, str3);
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(Object obj, Throwable th, String str, boolean z3, Map<String, String> map, String str2, String str3) {
        if (th == null) {
            return;
        }
        try {
            StackTraceElement[] stackTrace = th.getStackTrace();
            StackTraceElement stackTraceElement = stackTrace[0];
            if (stackTraceElement == null) {
                return;
            }
            String strA = com.apm.insight.l.m.a(th);
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            c cVarA = c.a(stackTraceElement, strA, str, Thread.currentThread().getName(), z3, str2, str3);
            if (obj != null) {
                cVarA.a("exception_line_num", (Object) com.apm.insight.entity.b.a(obj, th, stackTrace));
            }
            a(null, cVarA);
            f.a().a(CrashType.ENSURE, cVarA);
            g.a(obj, cVarA);
            com.apm.insight.a.b((Object) "[reportException] ".concat(String.valueOf(str)));
        } catch (Throwable th2) {
            com.apm.insight.a.b(th2);
        }
    }

    public static void a(final StackTraceElement[] stackTraceElementArr, final String str, final String str2) {
        try {
            m.a().a(new Runnable() { // from class: com.apm.insight.f.b.3

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private /* synthetic */ int f13009b = 5;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                private /* synthetic */ Map f13012e = null;

                @Override // java.lang.Runnable
                public final void run() {
                    b.a(stackTraceElementArr, this.f13009b, str, str2, "core_exception_monitor", (Map) null);
                }
            });
        } catch (Throwable unused) {
        }
    }

    private static void a(Map<String, String> map, c cVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (map != null) {
                for (String str : map.keySet()) {
                    jSONObject.put(str, map.get(str));
                }
                cVar.a("custom", jSONObject);
            }
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void a(StackTraceElement[] stackTraceElementArr, int i7, String str, String str2, String str3, Map map) {
        StackTraceElement stackTraceElement;
        String string;
        if (stackTraceElementArr != null) {
            try {
                if (stackTraceElementArr.length > i7 + 1 && (stackTraceElement = stackTraceElementArr[i7]) != null) {
                    if (stackTraceElementArr.length <= 0) {
                        string = null;
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        while (i7 < stackTraceElementArr.length) {
                            com.apm.insight.l.m.a(stackTraceElementArr[i7], sb2);
                            i7++;
                        }
                        string = sb2.toString();
                    }
                    if (TextUtils.isEmpty(string)) {
                        return;
                    }
                    c cVarA = c.a(stackTraceElement, string, str, Thread.currentThread().getName(), true, str2, str3);
                    a(null, cVarA);
                    f.a().a(CrashType.ENSURE, cVarA);
                    g.a(cVarA);
                    com.apm.insight.a.b((Object) "[report] ".concat(String.valueOf(str)));
                }
            } catch (Throwable th) {
                com.apm.insight.a.b(th);
            }
        }
    }

    public final String a() {
        return this.f12988a;
    }

    public final void a(String str) {
        this.f12988a = str;
    }

    public final void a(JSONObject jSONObject) {
        this.f12989b = jSONObject;
    }

    public final void a(boolean z3) {
        this.f12991d = z3;
    }

    public final void a(List<String> list) {
        this.f12995h = list;
    }
}
