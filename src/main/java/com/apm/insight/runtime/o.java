package com.apm.insight.runtime;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static o f13318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private File f13319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private File f13320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private File f13321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f13322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f13323f = null;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f13326a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f13327b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private File f13328c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private JSONObject f13329d;

        public /* synthetic */ a(File file, byte b8) {
            this(file);
        }

        public static /* synthetic */ void d(a aVar) {
            aVar.f13328c.delete();
        }

        private a(File file) {
            this.f13329d = null;
            this.f13328c = file;
            String[] strArrSplit = file.getName().split("-|\\.");
            if (strArrSplit.length >= 2) {
                this.f13326a = Long.parseLong(strArrSplit[0]);
                this.f13327b = Long.parseLong(strArrSplit[1]);
                return;
            }
            String name = file.getName();
            if (TextUtils.isEmpty(name) || name.length() < 13) {
                return;
            }
            String strSubstring = name.substring(0, 13);
            if (TextUtils.isDigitsOnly(strSubstring)) {
                long j = Long.parseLong(strSubstring);
                this.f13326a = j;
                this.f13327b = j;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public JSONObject a() {
            if (this.f13329d == null) {
                try {
                    this.f13329d = new JSONObject(com.apm.insight.l.f.a(this.f13328c.getAbsolutePath(), "\n"));
                } catch (Throwable unused) {
                }
                if (this.f13329d == null) {
                    this.f13329d = new JSONObject();
                }
            }
            return this.f13329d;
        }

        public static /* synthetic */ boolean a(a aVar, long j) {
            long j9 = aVar.f13326a;
            if (j9 > j && j9 - j > 604800000) {
                return true;
            }
            long j10 = aVar.f13327b;
            if (j10 >= j || j - j10 <= 604800000) {
                return aVar.f13328c.lastModified() < j && j - aVar.f13328c.lastModified() > 604800000;
            }
            return true;
        }
    }

    private o(Context context) {
        File fileC = com.apm.insight.l.j.c(context);
        if (!fileC.exists() || (!fileC.isDirectory() && fileC.delete())) {
            fileC.mkdirs();
            com.apm.insight.runtime.a.b.a();
        }
        this.f13319b = fileC;
        this.f13320c = new File(fileC, KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_DID);
        this.f13321d = new File(fileC, "device_uuid");
        this.f13322e = context;
    }

    public static o a() {
        if (f13318a == null) {
            f13318a = new o(com.apm.insight.e.g());
        }
        return f13318a;
    }

    public final String b() {
        try {
            return com.apm.insight.l.f.a(this.f13320c.getAbsolutePath(), "\n");
        } catch (Throwable unused) {
            return "0";
        }
    }

    public final String c() {
        try {
            return com.apm.insight.l.f.a(this.f13321d.getAbsolutePath(), "\n");
        } catch (Throwable unused) {
            return null;
        }
    }

    private ArrayList<a> c(final String str) {
        File[] fileArrListFiles = this.f13319b.listFiles(new FilenameFilter() { // from class: com.apm.insight.runtime.o.1
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return str2.endsWith(str) && Pattern.compile("^\\d{1,13}-\\d{1,13}.*").matcher(str2).matches();
            }
        });
        ArrayList<a> arrayList = new ArrayList<>();
        if (fileArrListFiles == null) {
            return arrayList;
        }
        com.apm.insight.a.a((Object) ("foundRuntimeContextFiles " + fileArrListFiles.length));
        byte b8 = 0;
        a aVar = null;
        for (File file : fileArrListFiles) {
            try {
                a aVar2 = new a(file, b8);
                arrayList.add(aVar2);
                if (this.f13323f == null && ".ctx".equals(str) && (aVar == null || aVar2.f13327b >= aVar.f13327b)) {
                    aVar = aVar2;
                }
            } catch (Throwable th) {
                com.apm.insight.c.a();
                j.a(th, "NPTH_CATCH");
            }
        }
        if (this.f13323f == null && aVar != null) {
            this.f13323f = aVar;
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.util.Map<java.lang.String, java.lang.Object> r11, org.json.JSONArray r12) {
        /*
            r10 = this;
            android.content.Context r0 = r10.f13322e
            com.apm.insight.entity.Header r0 = com.apm.insight.entity.Header.a(r0)
            org.json.JSONObject r6 = r0.a(r11)
            boolean r11 = com.apm.insight.entity.Header.c(r6)
            if (r11 == 0) goto L11
            return
        L11:
            long r8 = java.lang.System.currentTimeMillis()
            com.apm.insight.runtime.o$a r11 = r10.f13323f
            if (r11 != 0) goto L1e
            java.lang.String r11 = ".ctx"
            r10.c(r11)
        L1e:
            com.apm.insight.runtime.o$a r11 = r10.f13323f
            if (r11 != 0) goto L2a
            r1 = r10
            r2 = r8
            r4 = r8
            r7 = r12
            r1.a(r2, r4, r6, r7)
            return
        L2a:
            org.json.JSONObject r0 = com.apm.insight.runtime.o.a.a(r11)
            boolean r1 = com.apm.insight.entity.Header.c(r0)
            r2 = 1
            r3 = 2
            if (r1 != 0) goto L5e
            boolean r1 = com.apm.insight.entity.Header.c(r6)
            if (r1 == 0) goto L3e
            r0 = 0
            goto L5f
        L3e:
            java.lang.String r1 = "update_version_code"
            java.lang.Object r4 = r6.opt(r1)
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.Object r1 = r0.opt(r1)
            java.lang.String r1 = java.lang.String.valueOf(r1)
            boolean r1 = r4.equals(r1)
            if (r1 == 0) goto L5e
            boolean r0 = com.apm.insight.entity.Header.d(r0)
            if (r0 == 0) goto L5e
            r0 = r2
            goto L5f
        L5e:
            r0 = r3
        L5f:
            if (r0 == r2) goto L6c
            if (r0 == r3) goto L64
            goto L7d
        L64:
            r1 = r10
            r2 = r8
            r4 = r8
            r7 = r12
            r1.a(r2, r4, r6, r7)
            goto L7d
        L6c:
            long r2 = com.apm.insight.runtime.o.a.b(r11)
            r1 = r10
            r4 = r8
            r7 = r12
            r1.a(r2, r4, r6, r7)
            java.io.File r11 = com.apm.insight.runtime.o.a.c(r11)
            com.apm.insight.l.f.a(r11)
        L7d:
            java.lang.String r11 = ""
            java.util.ArrayList r11 = r10.c(r11)     // Catch: java.lang.Throwable -> La5
            int r12 = r11.size()     // Catch: java.lang.Throwable -> La5
            r0 = 6
            if (r12 > r0) goto L8b
            return
        L8b:
            java.util.Iterator r11 = r11.iterator()     // Catch: java.lang.Throwable -> La5
        L8f:
            boolean r12 = r11.hasNext()     // Catch: java.lang.Throwable -> La5
            if (r12 == 0) goto La7
            java.lang.Object r12 = r11.next()     // Catch: java.lang.Throwable -> La5
            com.apm.insight.runtime.o$a r12 = (com.apm.insight.runtime.o.a) r12     // Catch: java.lang.Throwable -> La5
            boolean r0 = com.apm.insight.runtime.o.a.a(r12, r8)     // Catch: java.lang.Throwable -> La5
            if (r0 == 0) goto L8f
            com.apm.insight.runtime.o.a.d(r12)     // Catch: java.lang.Throwable -> La5
            goto L8f
        La5:
            r11 = move-exception
            goto La8
        La7:
            return
        La8:
            com.apm.insight.c.a()
            java.lang.String r12 = "NPTH_CATCH"
            com.apm.insight.runtime.j.a(r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.runtime.o.a(java.util.Map, org.json.JSONArray):void");
    }

    public final void b(String str) {
        try {
            com.apm.insight.l.f.a(this.f13321d, str, false);
        } catch (Throwable unused) {
        }
    }

    public final JSONArray b(long j) {
        File file;
        String strA;
        Iterator<a> it = c(".allData").iterator();
        while (true) {
            if (!it.hasNext()) {
                file = null;
                break;
            }
            a next = it.next();
            if (j >= next.f13326a && j <= next.f13327b) {
                file = next.f13328c;
                break;
            }
        }
        if (file == null) {
            a aVar = null;
            for (a aVar2 : c(".allData")) {
                if (aVar == null || Math.abs(aVar.f13327b - j) > Math.abs(aVar2.f13327b - j)) {
                    aVar = aVar2;
                }
            }
            file = aVar == null ? null : aVar.f13328c;
        }
        if (file == null) {
            return null;
        }
        try {
            strA = com.apm.insight.l.f.a(file.getAbsolutePath(), "\n");
        } catch (Throwable th) {
            th = th;
            strA = null;
        }
        try {
            return new JSONArray(strA);
        } catch (Throwable th2) {
            th = th2;
            com.apm.insight.c.a();
            j.a(new IOException("content :".concat(String.valueOf(strA)), th), "NPTH_CATCH");
            return null;
        }
    }

    private void a(long j, long j9, JSONObject jSONObject, JSONArray jSONArray) {
        File file = new File(this.f13319b, j + "-" + j9 + ".ctx");
        File file2 = new File(this.f13319b, j + "-" + j9 + ".allData");
        try {
            com.apm.insight.l.f.a(file, jSONObject);
            com.apm.insight.l.f.a(file2, jSONArray);
            this.f13323f = new a(file, (byte) 0);
        } catch (IOException e2) {
            com.apm.insight.c.a();
            j.a(e2, "NPTH_CATCH");
        }
    }

    public final void a(String str) {
        try {
            com.apm.insight.l.f.a(this.f13320c, str, false);
        } catch (Throwable unused) {
        }
    }

    public final JSONObject a(long j) {
        JSONObject jSONObject;
        File file;
        boolean z3;
        String strA;
        Iterator<a> it = c(".ctx").iterator();
        while (true) {
            jSONObject = null;
            if (!it.hasNext()) {
                file = null;
                break;
            }
            a next = it.next();
            if (j >= next.f13326a && j <= next.f13327b) {
                file = next.f13328c;
                break;
            }
        }
        if (file == null) {
            a aVar = null;
            for (a aVar2 : c(".ctx")) {
                if (aVar == null || Math.abs(aVar.f13327b - j) > Math.abs(aVar2.f13327b - j)) {
                    aVar = aVar2;
                }
            }
            file = aVar == null ? null : aVar.f13328c;
            z3 = true;
        } else {
            z3 = false;
        }
        if (file != null) {
            try {
                strA = com.apm.insight.l.f.a(file.getAbsolutePath(), "\n");
            } catch (Throwable th) {
                th = th;
                strA = null;
            }
            try {
                jSONObject = new JSONObject(strA);
            } catch (Throwable th2) {
                th = th2;
                com.apm.insight.c.a();
                j.a(new IOException("content :".concat(String.valueOf(strA)), th), "NPTH_CATCH");
            }
        }
        if (jSONObject != null && z3) {
            try {
                jSONObject.put("unauthentic_version", 1);
            } catch (JSONException e2) {
                com.apm.insight.c.a();
                j.a(e2, "NPTH_CATCH");
            }
        }
        return jSONObject;
    }
}
