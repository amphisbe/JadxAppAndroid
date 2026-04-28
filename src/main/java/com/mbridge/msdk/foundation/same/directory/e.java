package com.mbridge.msdk.foundation.same.directory;

import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.s0;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile e f25534c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f25535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<a> f25536b = new ArrayList<>();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public File f25537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c f25538b;

        public a(c cVar, File file) {
            this.f25538b = cVar;
            this.f25537a = file;
        }
    }

    private e(b bVar) {
        this.f25535a = bVar;
    }

    public static File a(c cVar) {
        try {
            if (b() == null || b().f25536b == null || b().f25536b.isEmpty()) {
                return null;
            }
            for (a aVar : b().f25536b) {
                if (aVar.f25538b.equals(cVar)) {
                    return aVar.f25537a;
                }
            }
            return null;
        } catch (Throwable th) {
            p0.b("MBridgeDirManager", th.getMessage(), th);
            return null;
        }
    }

    public static String b(c cVar) {
        File fileA = a(cVar);
        if (fileA != null) {
            return fileA.getAbsolutePath();
        }
        return null;
    }

    public static synchronized e b() {
        try {
            if (f25534c == null && com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                s0.a(com.mbridge.msdk.foundation.controller.c.m().d());
            }
        } catch (Throwable th) {
            throw th;
        }
        return f25534c;
    }

    public static synchronized void a(b bVar) {
        if (f25534c == null) {
            f25534c = new e(bVar);
        }
    }

    public boolean a() {
        return a(this.f25535a.a());
    }

    private boolean a(com.mbridge.msdk.foundation.same.directory.a aVar) {
        String strB;
        com.mbridge.msdk.foundation.same.directory.a aVarC = aVar.c();
        if (aVarC == null) {
            strB = aVar.b();
        } else {
            File fileA = a(aVarC.d());
            if (fileA == null) {
                return false;
            }
            strB = fileA.getAbsolutePath() + File.separator + aVar.b();
        }
        File file = new File(strB);
        if (!(!file.exists() ? file.mkdirs() : true)) {
            return false;
        }
        this.f25536b.add(new a(aVar.d(), file));
        List<com.mbridge.msdk.foundation.same.directory.a> listA = aVar.a();
        if (listA != null) {
            Iterator<com.mbridge.msdk.foundation.same.directory.a> it = listA.iterator();
            while (it.hasNext()) {
                if (!a(it.next())) {
                    return false;
                }
            }
        }
        return true;
    }
}
