package oc;

import Pb.AbstractC0609q;
import Pb.F;
import Pb.InterfaceC0610s;
import Pb.r;
import Rb.f;
import Rb.h;
import U8.b;
import com.mbridge.msdk.foundation.tools.SameMD5;
import dc.C;
import dc.C3340k;
import dc.D;
import dc.J;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import mb.u;
import r6.C4350b;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements InterfaceC0610s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f35666c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f35668e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap f35669f = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f35667d = 2147483647L;

    public a(File file) {
        this.f35666c = file;
    }

    public static String c(r rVar) {
        return rVar.f6631a + "; " + rVar.f6634d + "; " + rVar.f6635e + "; " + rVar.f6636f;
    }

    public static List d(F url, Map map) {
        boolean zB;
        ArrayList arrayList = new ArrayList();
        for (r rVar : map.values()) {
            rVar.getClass();
            Intrinsics.checkNotNullParameter(url, "url");
            String str = rVar.f6634d;
            if (rVar.f6639i) {
                zB = Intrinsics.areEqual(url.f6416d, str);
            } else {
                Pattern pattern = r.j;
                zB = AbstractC0609q.b(url.f6416d, str);
            }
            if (zB) {
                String strB = url.b();
                String str2 = rVar.f6635e;
                if (Intrinsics.areEqual(strB, str2) || (u.g0(strB, str2, false) && (u.H(str2, "/", false) || strB.charAt(str2.length()) == '/'))) {
                    if (!rVar.f6636f || url.j) {
                        if (rVar.f6633c > System.currentTimeMillis()) {
                            arrayList.add(rVar);
                        }
                    }
                }
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static ArrayList e(F f5, J j) throws IOException {
        ArrayList arrayList = new ArrayList();
        try {
            D d9 = b.d(j);
            int i7 = d9.readInt();
            for (int i9 = 0; i9 < i7; i9++) {
                String strP = d9.p(Long.MAX_VALUE);
                Pattern pattern = r.j;
                arrayList.add(AbstractC0609q.c(strP, f5));
            }
            return arrayList;
        } finally {
            j.close();
        }
    }

    public static void f(G1.b bVar, ConcurrentHashMap concurrentHashMap) throws Throwable {
        C c5 = b.c(bVar.g(0));
        c5.writeInt(concurrentHashMap.size());
        Iterator it = concurrentHashMap.values().iterator();
        while (it.hasNext()) {
            c5.A(((r) it.next()).toString());
            c5.writeByte(10);
        }
        c5.close();
    }

    @Override // Pb.InterfaceC0610s
    public final void a(F f5, List list) {
        ConcurrentHashMap concurrentHashMap;
        String str = f5.f6416d;
        ConcurrentHashMap concurrentHashMap2 = this.f35669f;
        if (concurrentHashMap2 != null) {
            concurrentHashMap = (ConcurrentHashMap) concurrentHashMap2.get(str);
            if (concurrentHashMap == null) {
                concurrentHashMap = new ConcurrentHashMap();
                concurrentHashMap2.put(str, concurrentHashMap);
            }
        } else {
            concurrentHashMap = new ConcurrentHashMap();
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            r rVar = (r) it.next();
            concurrentHashMap.put(c(rVar), rVar);
        }
        File file = this.f35666c;
        if (file != null && this.f35668e == null) {
            this.f35668e = android.support.v4.media.session.a.J(file, 1, 1, this.f35667d);
        }
        h hVar = this.f35668e;
        if (hVar != null) {
            G1.b bVarF = null;
            try {
                try {
                    C3340k c3340k = C3340k.f31224d;
                    String key = C4350b.r(str).c(SameMD5.TAG).e();
                    Intrinsics.checkNotNullParameter(key, "key");
                    bVarF = hVar.f(-1L, key);
                    if (bVarF != null) {
                        f(bVarF, concurrentHashMap);
                        bVarF.b();
                    } else if (bVarF == null) {
                        return;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    if (0 == 0) {
                        return;
                    }
                }
                try {
                    bVarF.a();
                } catch (Exception unused) {
                }
            } catch (Throwable th) {
                if (bVarF != null) {
                    try {
                        bVarF.a();
                    } catch (Exception unused2) {
                    }
                }
                throw th;
            }
        }
    }

    @Override // Pb.InterfaceC0610s
    public final List b(F f5) {
        Map map;
        String str = f5.f6416d;
        ConcurrentHashMap concurrentHashMap = this.f35669f;
        if (concurrentHashMap != null && (map = (Map) concurrentHashMap.get(str)) != null) {
            return d(f5, map);
        }
        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
        File file = this.f35666c;
        if (file != null && this.f35668e == null) {
            this.f35668e = android.support.v4.media.session.a.J(file, 1, 1, this.f35667d);
        }
        h hVar = this.f35668e;
        if (hVar != null) {
            try {
                try {
                    C3340k c3340k = C3340k.f31224d;
                    f fVarH = hVar.h(C4350b.r(str).c(SameMD5.TAG).e());
                    if (fVarH == null) {
                        List listEmptyList = Collections.emptyList();
                        android.support.v4.media.session.a.k(fVarH);
                        return listEmptyList;
                    }
                    for (r rVar : e(f5, (J) fVarH.f7099c.get(0))) {
                        concurrentHashMap2.put(c(rVar), rVar);
                    }
                    android.support.v4.media.session.a.k(fVarH);
                } catch (Exception e2) {
                    e2.printStackTrace();
                    android.support.v4.media.session.a.k(null);
                }
            } catch (Throwable th) {
                android.support.v4.media.session.a.k(null);
                throw th;
            }
        }
        if (concurrentHashMap != null && !concurrentHashMap2.isEmpty()) {
            concurrentHashMap.put(str, concurrentHashMap2);
        }
        return d(f5, concurrentHashMap2);
    }
}
