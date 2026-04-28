package com.apm.insight.runtime.a;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.entity.Header;
import com.apm.insight.runtime.a.c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile f f13262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f13263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<CrashType, c> f13264c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f13265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d f13266e;

    /* JADX INFO: renamed from: com.apm.insight.runtime.a.f$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13267a;

        static {
            int[] iArr = new int[CrashType.values().length];
            f13267a = iArr;
            try {
                iArr[CrashType.JAVA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13267a[CrashType.LAUNCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13267a[CrashType.NATIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13267a[CrashType.ANR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13267a[CrashType.DART.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13267a[CrashType.CUSTOM_JAVA.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13267a[CrashType.BLOCK.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13267a[CrashType.ENSURE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private f(Context context) {
        this.f13263b = context;
        try {
            this.f13265d = b.d();
            this.f13266e = new d(this.f13263b);
        } catch (Throwable th) {
            com.apm.insight.c.a();
            com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
        }
    }

    public static f a() {
        if (f13262a == null) {
            Context contextG = com.apm.insight.e.g();
            if (contextG == null) {
                throw new IllegalArgumentException("NpthBus not init");
            }
            f13262a = new f(contextG);
        }
        return f13262a;
    }

    private c a(CrashType crashType) {
        c jVar = this.f13264c.get(crashType);
        if (jVar != null) {
            return jVar;
        }
        switch (AnonymousClass1.f13267a[crashType.ordinal()]) {
            case 1:
                jVar = new j(this.f13263b, this.f13265d, this.f13266e);
                break;
            case 2:
                jVar = new k(this.f13263b, this.f13265d, this.f13266e);
                break;
            case 3:
                jVar = new l(this.f13263b, this.f13265d, this.f13266e);
                break;
            case 4:
                jVar = new a(this.f13263b, this.f13265d, this.f13266e);
                break;
            case 5:
                jVar = new h(this.f13263b, this.f13265d, this.f13266e);
                break;
            case 6:
                jVar = new g(this.f13263b, this.f13265d, this.f13266e);
                break;
            case 7:
                jVar = new e(this.f13263b, this.f13265d, this.f13266e);
                break;
            case 8:
                jVar = new i(this.f13263b, this.f13265d, this.f13266e);
                break;
        }
        if (jVar != null) {
            this.f13264c.put(crashType, jVar);
        }
        return jVar;
    }

    public final com.apm.insight.entity.a a(CrashType crashType, c.a aVar) {
        c cVarA;
        if (crashType == null || (cVarA = a(crashType)) == null) {
            return null;
        }
        return cVarA.a(null, aVar, true);
    }

    public final com.apm.insight.entity.a a(CrashType crashType, com.apm.insight.entity.a aVar) {
        c cVarA;
        return (crashType == null || (cVarA = a(crashType)) == null) ? aVar : cVarA.a(aVar, null, false);
    }

    public final com.apm.insight.entity.a a(List<com.apm.insight.entity.a> list, JSONArray jSONArray) {
        if (list.isEmpty()) {
            return null;
        }
        com.apm.insight.entity.a aVar = new com.apm.insight.entity.a();
        JSONArray jSONArray2 = new JSONArray();
        Iterator<com.apm.insight.entity.a> it = list.iterator();
        while (it.hasNext()) {
            jSONArray2.put(it.next().c());
        }
        aVar.a("data", (Object) jSONArray2);
        aVar.a("all_data", (Object) jSONArray);
        Header headerA = Header.a(this.f13263b);
        Header.a(headerA);
        headerA.c();
        headerA.d();
        headerA.e();
        Header.b(headerA);
        aVar.a(headerA);
        return aVar;
    }
}
