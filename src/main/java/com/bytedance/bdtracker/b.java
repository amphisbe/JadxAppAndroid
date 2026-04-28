package com.bytedance.bdtracker;

import android.text.TextUtils;
import com.bytedance.applog.AppLog;
import com.bytedance.applog.IAppLogInstance;
import java.util.Iterator;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static e f17403a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static e f17404b = new C0066b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static e f17405c = new c();

    public static class a implements e {
        @Override // com.bytedance.bdtracker.b.e
        public boolean a(com.bytedance.bdtracker.d dVar) {
            return dVar.isH5CollectEnable();
        }
    }

    /* JADX INFO: renamed from: com.bytedance.bdtracker.b$b, reason: collision with other inner class name */
    public static class C0066b implements e {
        @Override // com.bytedance.bdtracker.b.e
        public boolean a(com.bytedance.bdtracker.d dVar) {
            return dVar.getInitConfig() != null && dVar.getInitConfig().isHandleLifeCycle();
        }
    }

    public static class c implements e {
        @Override // com.bytedance.bdtracker.b.e
        public boolean a(com.bytedance.bdtracker.d dVar) {
            return !(dVar.getInitConfig() != null && dVar.getInitConfig().isPageMetaAnnotationEnable());
        }
    }

    public interface d {
        void a(com.bytedance.bdtracker.d dVar);
    }

    public interface e {
        boolean a(com.bytedance.bdtracker.d dVar);
    }

    public interface f {
        t3 a();
    }

    public static com.bytedance.bdtracker.d a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (com.bytedance.bdtracker.d dVar : com.bytedance.bdtracker.d.f17450J) {
            if (str.equals(dVar.f17470m)) {
                return dVar;
            }
        }
        return null;
    }

    public static boolean b(String str) {
        if (!TextUtils.isEmpty(str)) {
            Iterator<com.bytedance.bdtracker.d> it = com.bytedance.bdtracker.d.f17450J.iterator();
            while (it.hasNext()) {
                if (str.equals(it.next().f17470m)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String a(IAppLogInstance iAppLogInstance, String str) {
        if (AppLog.getInstance() == iAppLogInstance) {
            return str;
        }
        StringBuilder sbC = AbstractC4428f.c(str, "_");
        sbC.append(iAppLogInstance.getAppId());
        return sbC.toString();
    }

    public static void a(d dVar) {
        Iterator<com.bytedance.bdtracker.d> it = com.bytedance.bdtracker.d.f17450J.iterator();
        while (it.hasNext()) {
            dVar.a(it.next());
        }
    }

    public static boolean a(e eVar) {
        Iterator<com.bytedance.bdtracker.d> it = com.bytedance.bdtracker.d.f17450J.iterator();
        while (it.hasNext()) {
            if (eVar.a(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static void a(String[] strArr) {
        Iterator<com.bytedance.bdtracker.d> it = com.bytedance.bdtracker.d.f17450J.iterator();
        while (it.hasNext()) {
            it.next().receive((String[]) strArr.clone());
        }
    }

    public static void a(f fVar, e eVar) {
        t3 t3VarA = null;
        for (com.bytedance.bdtracker.d dVar : com.bytedance.bdtracker.d.f17450J) {
            if (eVar.a(dVar)) {
                if (t3VarA == null) {
                    t3VarA = fVar.a();
                }
                dVar.receive(t3VarA.m21clone());
            }
        }
    }

    public static void a(t3 t3Var, e eVar) {
        for (com.bytedance.bdtracker.d dVar : com.bytedance.bdtracker.d.f17450J) {
            if (eVar.a(dVar)) {
                dVar.receive(t3Var.m21clone());
            }
        }
    }
}
