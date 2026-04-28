package com.apm.insight.k;

import android.content.Context;
import android.text.TextUtils;
import com.apm.insight.CrashType;
import com.apm.insight.Npth;
import com.apm.insight.entity.Header;
import com.apm.insight.entity.b;
import com.apm.insight.k.c;
import com.apm.insight.l.n;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.m;
import com.apm.insight.runtime.o;
import com.google.android.gms.ads.RequestConfiguration;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.texturerender.effect.ICEffect.ICEffectKeys;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile b f13065b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f13066a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private C0014b f13070f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private HashMap<String, C0014b> f13071g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<File> f13067c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<File> f13068d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f13069e = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile boolean f13072h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Runnable f13073i = new Runnable() { // from class: com.apm.insight.k.b.1
        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            b.this.f();
        }
    };
    private Runnable j = new Runnable() { // from class: com.apm.insight.k.b.2
        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            b.this.d();
        }
    };

    /* JADX INFO: renamed from: com.apm.insight.k.b$b, reason: collision with other inner class name */
    public static class C0014b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f13088a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        a f13091d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        a f13092e;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        List<a> f13089b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        List<a> f13090c = new ArrayList();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f13093f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f13094g = 0;

        public C0014b(String str) {
            this.f13088a = str;
        }
    }

    private b(Context context) {
        this.f13066a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() throws Throwable {
        if (this.f13072h || this.f13071g == null) {
            return;
        }
        if (!com.apm.insight.l.k.b(this.f13066a)) {
            e();
        }
        if (this.f13069e == -1) {
            if (com.apm.insight.runtime.a.a() && com.apm.insight.runtime.a.f()) {
                this.f13069e = 1;
            } else {
                this.f13069e = 0;
            }
        }
        boolean z3 = this.f13069e == 1;
        com.apm.insight.runtime.f fVar = new com.apm.insight.runtime.f(this.f13066a);
        Iterator<C0014b> it = this.f13071g.values().iterator();
        while (it.hasNext()) {
            b(it.next(), z3, fVar);
        }
        Iterator<C0014b> it2 = this.f13071g.values().iterator();
        while (it2.hasNext()) {
            a(it2.next(), z3, fVar);
        }
        Iterator<C0014b> it3 = this.f13071g.values().iterator();
        while (it3.hasNext()) {
            com.apm.insight.l.f.a(com.apm.insight.l.j.a(this.f13066a, it3.next().f13088a));
        }
        fVar.a();
        com.apm.insight.runtime.b.a();
        e();
    }

    private void e() {
        this.f13072h = true;
        this.f13071g = null;
        NativeImpl.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() throws Throwable {
        if (this.f13072h) {
            return;
        }
        if (!com.apm.insight.l.k.b(this.f13066a) || (System.currentTimeMillis() - com.apm.insight.e.j() <= 5000 && com.apm.insight.e.i().isApmExists() && !Npth.hasCrash())) {
            m.a().a(this.f13073i, 5000L);
        } else {
            d();
        }
    }

    private void g() {
        File[] fileArrListFiles = com.apm.insight.l.j.i(this.f13066a).listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (int i7 = 0; i7 < fileArrListFiles.length && i7 < 5; i7++) {
            File file = fileArrListFiles[i7];
            if (file.getName().endsWith(".atmp")) {
                com.apm.insight.a.a.a();
                file.getAbsolutePath();
            } else {
                try {
                    com.apm.insight.f.b bVarC = com.apm.insight.l.f.c(file.getAbsolutePath());
                    if (bVarC != null) {
                        if (bVarC.b() != null) {
                            bVarC.b().put("upload_scene", "launch_scan");
                        }
                        if (e.a(e.d(), bVarC.e(), bVarC.d(), bVarC.f(), bVarC.g())) {
                            com.apm.insight.l.f.a(file);
                            String strC = bVarC.c();
                            if (!TextUtils.isEmpty(strC)) {
                                com.apm.insight.l.f.a(new File(strC));
                            }
                        }
                    } else {
                        com.apm.insight.l.f.a(file);
                    }
                } catch (Throwable th) {
                    com.apm.insight.c.a();
                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                }
            }
        }
    }

    public static b a() {
        if (f13065b == null) {
            synchronized (b.class) {
                try {
                    if (f13065b == null) {
                        f13065b = new b(com.apm.insight.e.g());
                    }
                } finally {
                }
            }
        }
        return f13065b;
    }

    public final void b() {
        try {
            if (!this.f13072h && com.apm.insight.l.a.b(com.apm.insight.e.g())) {
                m.a().a(this.j);
            }
        } catch (Throwable unused) {
        }
    }

    public final boolean c() {
        return this.f13072h;
    }

    private void b(HashMap<String, C0014b> map) {
        File[] fileArrListFiles = com.apm.insight.l.j.d(this.f13066a).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return;
        }
        for (int i7 = 0; i7 < fileArrListFiles.length && i7 < 5; i7++) {
            File file = fileArrListFiles[i7];
            try {
                if (!file.isDirectory()) {
                    com.apm.insight.l.f.a(file);
                } else if (file.getName().endsWith(RequestConfiguration.MAX_AD_CONTENT_RATING_G)) {
                    String name = file.getName();
                    C0014b c0014b = map.get(name);
                    if (c0014b == null) {
                        c0014b = new C0014b(name);
                        map.put(name, c0014b);
                    }
                    c0014b.f13090c.add(new a(file, CrashType.NATIVE));
                } else {
                    com.apm.insight.l.f.a(file);
                }
            } catch (Throwable th) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                com.apm.insight.l.f.a(file);
            }
        }
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        File f13083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f13084b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f13085c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        CrashType f13086d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        String f13087e;

        public a(File file, CrashType crashType) {
            this.f13084b = -1L;
            this.f13085c = -1L;
            this.f13083a = file;
            this.f13086d = crashType;
            this.f13087e = file.getName();
        }

        public a(File file, long j, CrashType crashType) {
            this.f13085c = -1L;
            this.f13083a = file;
            this.f13084b = j;
            this.f13086d = crashType;
            this.f13087e = file.getName();
        }
    }

    public final void a(boolean z3) throws Throwable {
        if (!Npth.isStopUpload() && z3) {
            if (this.f13070f == null) {
                this.f13070f = new C0014b("old_uuid");
                HashMap<String, C0014b> map = new HashMap<>();
                this.f13071g = map;
                a(map);
                a(this.f13071g, this.f13070f);
                com.apm.insight.l.f.a(com.apm.insight.l.j.b(this.f13066a));
                b(this.f13071g);
                b(this.f13070f, true, null);
                a(this.f13070f, true, null);
                this.f13070f = null;
                if (this.f13071g.isEmpty()) {
                    e();
                } else {
                    f();
                }
            }
            g();
            com.apm.insight.a.c();
        }
    }

    private void b(final C0014b c0014b, boolean z3, com.apm.insight.runtime.f fVar) {
        Iterator<a> it;
        boolean z7;
        JSONObject jSONObjectA;
        if (c0014b.f13090c.size() <= 1 && c0014b.f13090c.isEmpty()) {
            c0014b.f13092e = c0014b.f13091d;
            return;
        }
        boolean zB = com.apm.insight.l.k.b(this.f13066a);
        c0014b.f13092e = c0014b.f13091d;
        com.apm.insight.nativecrash.a aVar = new com.apm.insight.nativecrash.a(this.f13066a);
        Iterator<a> it2 = c0014b.f13090c.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            final File file = next.f13083a;
            try {
                aVar.a(file);
                jSONObjectA = a(aVar);
            } catch (Throwable th) {
                th = th;
                it = it2;
            }
            if (jSONObjectA != null && jSONObjectA.length() != 0) {
                if (jSONObjectA.length() != 0) {
                    if (!z3) {
                        long jOptLong = jSONObjectA.optLong("crash_time");
                        try {
                            a aVar2 = c0014b.f13092e;
                            if (aVar2 == null) {
                                c0014b.f13092e = next;
                                c0014b.f13093f = true;
                                if (fVar == null || fVar.a(DataLoaderHelper.PRELOAD_DEFAULT_SCENE)) {
                                    it = it2;
                                    z7 = zB;
                                } else {
                                    aVar.i();
                                }
                            } else {
                                it = it2;
                                try {
                                    if (c0014b.f13093f) {
                                        z7 = zB;
                                    } else {
                                        z7 = zB;
                                        try {
                                            if (jOptLong < aVar2.f13084b) {
                                                c0014b.f13092e = next;
                                                if (fVar != null && !fVar.a(DataLoaderHelper.PRELOAD_DEFAULT_SCENE)) {
                                                    aVar.i();
                                                    zB = z7;
                                                    it2 = it;
                                                } else {
                                                    a(file);
                                                    c0014b.f13093f = true;
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            com.apm.insight.c.a();
                                            com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                                            com.apm.insight.l.f.a(file);
                                            zB = z7;
                                            it2 = it;
                                        }
                                    }
                                    com.apm.insight.entity.a.a(jSONObjectA, "filters", TTVideoEngineInterface.PLAY_API_KEY_APPID, String.valueOf(jSONObjectA.optJSONObject("header").opt(TTVideoEngineInterface.PLAY_API_KEY_APPID)));
                                    jSONObjectA.optJSONObject("header").put(TTVideoEngineInterface.PLAY_API_KEY_APPID, 2010);
                                } catch (Throwable th3) {
                                    th = th3;
                                    z7 = zB;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            it = it2;
                            z7 = zB;
                            com.apm.insight.c.a();
                            com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                            com.apm.insight.l.f.a(file);
                            zB = z7;
                            it2 = it;
                        }
                    } else {
                        it = it2;
                        z7 = zB;
                        if (fVar != null && !fVar.a(DataLoaderHelper.PRELOAD_DEFAULT_SCENE)) {
                            aVar.i();
                        }
                    }
                    com.apm.insight.entity.a.a(jSONObjectA, "filters", "start_uuid", c0014b.f13088a);
                    com.apm.insight.entity.a.a(jSONObjectA, "filters", "crash_thread_name", jSONObjectA.optString("crash_thread_name", "unknown"));
                    if (z7) {
                        try {
                            c.a aVar3 = new c.a(jSONObjectA, CrashType.NATIVE);
                            com.apm.insight.entity.b.a(jSONObjectA, com.apm.insight.entity.b.a(aVar3.c(), aVar3.a(), o.a().b(aVar3.b() == -1 ? System.currentTimeMillis() : aVar3.b())), new b.a() { // from class: com.apm.insight.k.b.4
                                @Override // com.apm.insight.entity.b.a
                                public final void a(JSONObject jSONObject) {
                                    d.a();
                                    d.a(jSONObject, file, com.apm.insight.l.j.a(b.this.f13066a, c0014b.f13088a));
                                }
                            });
                            if (!aVar.i()) {
                                aVar.f();
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            com.apm.insight.c.a();
                            com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                            com.apm.insight.l.f.a(file);
                        }
                    }
                    c.a(CrashType.NATIVE, jSONObjectA);
                } else {
                    it = it2;
                    z7 = zB;
                }
                zB = z7;
                it2 = it;
            } else {
                it = it2;
                z7 = zB;
                aVar.i();
                zB = z7;
                it2 = it;
            }
        }
    }

    private void a(HashMap<String, C0014b> map) {
        File[] fileArrListFiles = com.apm.insight.l.j.f(this.f13066a).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return;
        }
        for (int i7 = 0; i7 < fileArrListFiles.length && i7 < 5; i7++) {
            File file = fileArrListFiles[i7];
            try {
                if (!file.isDirectory()) {
                    com.apm.insight.l.f.a(file);
                } else if (file.getName().endsWith(RequestConfiguration.MAX_AD_CONTENT_RATING_G)) {
                    String name = file.getName();
                    C0014b c0014b = map.get(name);
                    if (c0014b == null) {
                        c0014b = new C0014b(name);
                        map.put(name, c0014b);
                    }
                    JSONArray jSONArrayA = com.apm.insight.nativecrash.b.a(com.apm.insight.l.j.l(file), com.apm.insight.l.j.m(file));
                    int length = jSONArrayA.length();
                    c0014b.f13094g = length;
                    if (length > 0) {
                        try {
                            com.apm.insight.l.f.a(com.apm.insight.l.j.n(file), jSONArrayA);
                        } catch (Throwable unused) {
                        }
                    }
                } else {
                    com.apm.insight.l.f.a(file);
                }
            } catch (Throwable th) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                com.apm.insight.l.f.a(file);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d5 A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:9:0x0023, B:11:0x0031, B:14:0x0039, B:17:0x0041, B:20:0x0051, B:22:0x0057, B:23:0x005c, B:25:0x0068, B:27:0x0073, B:31:0x008d, B:57:0x00d7, B:59:0x00df, B:60:0x00e7, B:62:0x00f2, B:70:0x010a, B:65:0x00fc, B:67:0x0100, B:69:0x0108, B:54:0x00cf, B:55:0x00d2, B:56:0x00d5, B:38:0x00a6, B:41:0x00b0, B:44:0x00ba, B:71:0x0110, B:72:0x012d, B:29:0x007f), top: B:79:0x0023, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00df A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:9:0x0023, B:11:0x0031, B:14:0x0039, B:17:0x0041, B:20:0x0051, B:22:0x0057, B:23:0x005c, B:25:0x0068, B:27:0x0073, B:31:0x008d, B:57:0x00d7, B:59:0x00df, B:60:0x00e7, B:62:0x00f2, B:70:0x010a, B:65:0x00fc, B:67:0x0100, B:69:0x0108, B:54:0x00cf, B:55:0x00d2, B:56:0x00d5, B:38:0x00a6, B:41:0x00b0, B:44:0x00ba, B:71:0x0110, B:72:0x012d, B:29:0x007f), top: B:79:0x0023, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f2 A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:9:0x0023, B:11:0x0031, B:14:0x0039, B:17:0x0041, B:20:0x0051, B:22:0x0057, B:23:0x005c, B:25:0x0068, B:27:0x0073, B:31:0x008d, B:57:0x00d7, B:59:0x00df, B:60:0x00e7, B:62:0x00f2, B:70:0x010a, B:65:0x00fc, B:67:0x0100, B:69:0x0108, B:54:0x00cf, B:55:0x00d2, B:56:0x00d5, B:38:0x00a6, B:41:0x00b0, B:44:0x00ba, B:71:0x0110, B:72:0x012d, B:29:0x007f), top: B:79:0x0023, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00fa A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(java.util.HashMap<java.lang.String, com.apm.insight.k.b.C0014b> r17, com.apm.insight.k.b.C0014b r18) {
        /*
            Method dump skipped, instruction units count: 317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.k.b.a(java.util.HashMap, com.apm.insight.k.b$b):void");
    }

    private static JSONObject a(com.apm.insight.nativecrash.a aVar) {
        JSONObject jSONObjectB = aVar.b();
        if (jSONObjectB != null && jSONObjectB.length() != 0) {
            return jSONObjectB;
        }
        if (com.apm.insight.e.d()) {
            aVar.j();
        }
        if (!aVar.a()) {
            aVar.i();
            return null;
        }
        if (!aVar.d()) {
            aVar.i();
            return null;
        }
        if (aVar.e()) {
            aVar.i();
            return null;
        }
        aVar.c();
        return aVar.h();
    }

    private void a(final C0014b c0014b, boolean z3, com.apm.insight.runtime.f fVar) {
        Iterator<a> it;
        File file;
        CrashType crashType;
        final File file2;
        CrashType crashType2;
        if (c0014b.f13089b.isEmpty()) {
            return;
        }
        if (c0014b.f13092e == null) {
            c0014b.f13092e = c0014b.f13091d;
        }
        for (Iterator<a> it2 = c0014b.f13089b.iterator(); it2.hasNext(); it2 = it) {
            a next = it2.next();
            try {
                file = next.f13083a;
                crashType = next.f13086d;
                it = it2;
            } catch (Throwable th) {
                th = th;
                it = it2;
            }
            try {
                final com.apm.insight.f.b bVarA = a(file, crashType, c0014b.f13088a, next.f13084b, next.f13085c);
                if (bVarA == null) {
                    com.apm.insight.l.f.a(file);
                } else {
                    JSONObject jSONObjectB = bVarA.b();
                    if (jSONObjectB == null) {
                        com.apm.insight.l.f.a(file);
                    } else {
                        JSONObject jSONObjectOptJSONObject = jSONObjectB.optJSONObject("header");
                        if (jSONObjectOptJSONObject == null) {
                            com.apm.insight.l.f.a(file);
                        } else {
                            if (crashType == null) {
                                file2 = file;
                                if (new File(file2, file.getName()).exists() || file2.getName().split("_").length < 5) {
                                    if (e.b(bVarA.a(), jSONObjectB.toString()).a()) {
                                        com.apm.insight.l.f.a(file2);
                                    }
                                }
                            } else {
                                file2 = file;
                            }
                            File fileA = com.apm.insight.entity.b.a(file2);
                            if (!fileA.exists()) {
                                com.apm.insight.l.f.a(file2);
                            } else {
                                try {
                                    JSONArray jSONArray = new JSONArray(com.apm.insight.l.f.a(fileA, "\n"));
                                    JSONObject jSONObjectOptJSONObject2 = crashType == CrashType.LAUNCH ? ((JSONArray) jSONObjectB.opt("data")).optJSONObject(0) : jSONObjectB;
                                    if ((!z3 && c0014b.f13092e != next) || next.f13087e.contains("ignore")) {
                                        try {
                                            com.apm.insight.entity.a.a(jSONObjectOptJSONObject2, "filters", TTVideoEngineInterface.PLAY_API_KEY_APPID, String.valueOf(jSONObjectOptJSONObject.opt(TTVideoEngineInterface.PLAY_API_KEY_APPID)));
                                            crashType2 = crashType;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            crashType2 = crashType;
                                        }
                                        try {
                                            com.apm.insight.entity.a.a(jSONObjectOptJSONObject2, "filters", "has_ignore", String.valueOf(next.f13087e.contains("ignore")));
                                            jSONObjectOptJSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_APPID, 2010);
                                        } catch (Throwable th3) {
                                            th = th3;
                                            com.apm.insight.c.a();
                                            com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                                        }
                                    } else {
                                        crashType2 = crashType;
                                        if (fVar != null && !fVar.a(jSONObjectOptJSONObject2.optString("crash_md5", DataLoaderHelper.PRELOAD_DEFAULT_SCENE))) {
                                            com.apm.insight.l.f.a(next.f13083a);
                                        }
                                    }
                                    com.apm.insight.entity.a.a(jSONObjectOptJSONObject2, "filters", "start_uuid", c0014b.f13088a);
                                    com.apm.insight.entity.a.a(jSONObjectOptJSONObject2, "filters", "leak_threads_count", String.valueOf(c0014b.f13094g));
                                    com.apm.insight.entity.a.a(jSONObjectOptJSONObject2, "filters", "crash_thread_name", jSONObjectOptJSONObject2.optString("crash_thread_name", "unknown"));
                                    try {
                                        com.apm.insight.entity.b.a(jSONObjectB, jSONArray, new b.a() { // from class: com.apm.insight.k.b.3
                                            @Override // com.apm.insight.entity.b.a
                                            public final void a(JSONObject jSONObject) {
                                                e.a(bVarA.a(), jSONObject.toString(), new File(file2, "logZip"), com.apm.insight.l.j.a(b.this.f13066a, c0014b.f13088a));
                                            }
                                        });
                                        if (!com.apm.insight.l.f.a(file2)) {
                                            com.apm.insight.e.a.a().a(com.apm.insight.d.a.b(file2.getAbsolutePath()));
                                        }
                                        c.a(crashType2, jSONObjectB);
                                    } catch (Throwable th4) {
                                        th = th4;
                                        com.apm.insight.c.a();
                                        com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                                        com.apm.insight.l.f.a(next.f13083a);
                                    }
                                } catch (Throwable unused) {
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                com.apm.insight.l.f.a(next.f13083a);
            }
        }
    }

    private static boolean a(File file) {
        String[] list = file.list();
        if (list == null) {
            return false;
        }
        for (String str : list) {
            if (!TextUtils.isEmpty(str) && str.endsWith("")) {
                return true;
            }
        }
        return false;
    }

    private com.apm.insight.f.b a(File file, CrashType crashType, String str, long j, long j9) {
        com.apm.insight.f.b bVar;
        JSONObject jSONObjectB;
        try {
            try {
                if (file.isFile()) {
                    com.apm.insight.l.f.a(file);
                    return null;
                }
                boolean z3 = crashType == CrashType.LAUNCH;
                if (crashType == null) {
                    try {
                        return com.apm.insight.l.f.b(new File(file, file.getName()).getAbsolutePath());
                    } catch (Throwable th) {
                        th = th;
                        bVar = null;
                        com.apm.insight.l.f.a(file);
                        com.apm.insight.c.a();
                        com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                        return bVar;
                    }
                }
                com.apm.insight.f.b bVarA = com.apm.insight.l.f.a(file, crashType);
                try {
                    jSONObjectB = bVarA.b();
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    if (bVarA.b() != null) {
                        if (crashType == CrashType.ANR) {
                            return bVarA;
                        }
                        jSONObjectB.put("crash_time", j);
                        jSONObjectB.put("app_start_time", j9);
                        JSONObject jSONObjectOptJSONObject = jSONObjectB.optJSONObject("header");
                        if (jSONObjectOptJSONObject == null) {
                            jSONObjectOptJSONObject = Header.a(j).f();
                        } else if (z3) {
                            jSONObjectB.remove("header");
                        }
                        String strOptString = jSONObjectOptJSONObject.optString("sdk_version_name", null);
                        if (strOptString == null) {
                            strOptString = "2008-20250701130429";
                        }
                        com.apm.insight.entity.a.a(jSONObjectB, "filters", TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, strOptString);
                        JSONArray jSONArrayOptJSONArray = jSONObjectB.optJSONArray("logcat");
                        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                            jSONObjectB.put("logcat", com.apm.insight.runtime.h.a(str));
                        }
                        com.apm.insight.entity.a.a(jSONObjectB, "filters", "has_dump", "true");
                        com.apm.insight.entity.a.a(jSONObjectB, "filters", "has_logcat", String.valueOf(!com.apm.insight.a.a(jSONObjectB, "logcat")));
                        com.apm.insight.entity.a.a(jSONObjectB, "filters", "memory_leak", String.valueOf(com.apm.insight.entity.a.a(str)));
                        com.apm.insight.entity.a.a(jSONObjectB, "filters", "fd_leak", String.valueOf(com.apm.insight.entity.a.b(str)));
                        com.apm.insight.entity.a.a(jSONObjectB, "filters", "threads_leak", String.valueOf(com.apm.insight.entity.a.c(str)));
                        com.apm.insight.entity.a.a(jSONObjectB, "filters", "is_64_devices", String.valueOf(Header.a()));
                        com.apm.insight.entity.a.a(jSONObjectB, "filters", "is_64_runtime", String.valueOf(NativeImpl.f()));
                        com.apm.insight.entity.a.a(jSONObjectB, "filters", "is_x86_devices", String.valueOf(Header.b()));
                        com.apm.insight.entity.a.a(jSONObjectB, "filters", "has_meminfo_file", String.valueOf(com.apm.insight.l.j.d(str).exists()));
                        com.apm.insight.entity.a.a(jSONObjectB, "filters", "is_root", String.valueOf(com.apm.insight.nativecrash.a.k()));
                        jSONObjectB.put("launch_did", com.apm.insight.i.a.a(this.f13066a));
                        jSONObjectB.put("crash_uuid", file.getName());
                        try {
                            long j10 = Long.parseLong(com.apm.insight.runtime.b.a(j, str));
                            com.apm.insight.entity.a.a(jSONObjectB, "filters", "lastAliveTime", Math.abs(j10 - j) < 60000 ? "< 60s" : "> 60s");
                            jSONObjectB.put("lastAliveTime", String.valueOf(j10));
                        } catch (Throwable unused) {
                            jSONObjectB.put("lastAliveTime", "unknown");
                            com.apm.insight.entity.a.a(jSONObjectB, "filters", "lastAliveTime", "unknown");
                        }
                        jSONObjectB.put("has_dump", "true");
                        if (jSONObjectB.opt("storage") == null) {
                            com.apm.insight.e.g();
                            com.apm.insight.entity.a.a(jSONObjectB, n.a());
                        }
                        if (Header.b(jSONObjectOptJSONObject)) {
                            com.apm.insight.entity.a.a(jSONObjectB, "filters", "unauthentic_version", "unauthentic_version");
                        }
                        com.apm.insight.entity.d.b(jSONObjectB);
                        bVarA.b().put("upload_scene", "launch_scan");
                        if (z3) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObjectB.put(ICEffectKeys.KEY_IS_IC_EFFECT_EVENT_TYPE, "start_crash");
                            jSONObjectB.put("stack", jSONObjectB.remove("data"));
                            jSONObject.put("data", new JSONArray().put(jSONObjectB));
                            jSONObject.put("header", jSONObjectOptJSONObject);
                            bVarA.a(jSONObject);
                        } else {
                            jSONObjectB.put("isJava", 1);
                        }
                    } else {
                        com.apm.insight.l.f.a(file);
                    }
                    return bVarA;
                } catch (Throwable th3) {
                    th = th3;
                    bVar = bVarA;
                    com.apm.insight.l.f.a(file);
                    com.apm.insight.c.a();
                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                    return bVar;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            bVar = null;
        }
        com.apm.insight.l.f.a(file);
        com.apm.insight.c.a();
        com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
        return bVar;
    }
}
