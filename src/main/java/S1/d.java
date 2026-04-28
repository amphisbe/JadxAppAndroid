package S1;

import androidx.work.impl.WorkDatabase;
import androidx.work.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f7191a = r.e("Schedulers");

    public static void a(androidx.work.b bVar, WorkDatabase workDatabase, List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        D6.e eVarU = workDatabase.u();
        workDatabase.c();
        try {
            ArrayList arrayListE = eVarU.e(bVar.f10364h);
            ArrayList arrayListC = eVarU.c();
            if (arrayListE.size() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator it = arrayListE.iterator();
                while (it.hasNext()) {
                    eVarU.n(jCurrentTimeMillis, ((a2.j) it.next()).f9084a);
                }
            }
            workDatabase.n();
            workDatabase.j();
            if (arrayListE.size() > 0) {
                a2.j[] jVarArr = (a2.j[]) arrayListE.toArray(new a2.j[arrayListE.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    c cVar = (c) it2.next();
                    if (cVar.d()) {
                        cVar.c(jVarArr);
                    }
                }
            }
            if (arrayListC.size() > 0) {
                a2.j[] jVarArr2 = (a2.j[]) arrayListC.toArray(new a2.j[arrayListC.size()]);
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    c cVar2 = (c) it3.next();
                    if (!cVar2.d()) {
                        cVar2.c(jVarArr2);
                    }
                }
            }
        } catch (Throwable th) {
            workDatabase.j();
            throw th;
        }
    }
}
