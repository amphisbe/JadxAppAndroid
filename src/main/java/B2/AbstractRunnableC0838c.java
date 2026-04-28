package b2;

import androidx.work.impl.WorkDatabase;
import androidx.work.w;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: renamed from: b2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractRunnableC0838c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final qc.c f10492a = new qc.c((byte) 0, 21);

    public static void a(S1.l lVar, String str) {
        WorkDatabase workDatabase = lVar.f7215c;
        D6.e eVarU = workDatabase.u();
        qc.c cVarP = workDatabase.p();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            int i7 = eVarU.i(str2);
            if (i7 != 3 && i7 != 4) {
                eVarU.q(6, str2);
            }
            linkedList.addAll(cVarP.o(str2));
        }
        S1.b bVar = lVar.f7218f;
        synchronized (bVar.k) {
            try {
                androidx.work.r.c().a(S1.b.f7181l, "Processor cancelling " + str, new Throwable[0]);
                bVar.f7190i.add(str);
                S1.m mVar = (S1.m) bVar.f7187f.remove(str);
                boolean z3 = mVar != null;
                if (mVar == null) {
                    mVar = (S1.m) bVar.f7188g.remove(str);
                }
                S1.b.b(str, mVar);
                if (z3) {
                    bVar.h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = lVar.f7217e.iterator();
        while (it.hasNext()) {
            ((S1.c) it.next()).a(str);
        }
    }

    public abstract void b();

    @Override // java.lang.Runnable
    public final void run() {
        qc.c cVar = this.f10492a;
        try {
            b();
            cVar.x(w.f10434f8);
        } catch (Throwable th) {
            cVar.x(new androidx.work.t(th));
        }
    }
}
