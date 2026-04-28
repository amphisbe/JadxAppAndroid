package b2;

import androidx.work.impl.WorkDatabase;
import java.util.Iterator;

/* JADX INFO: renamed from: b2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0837b extends AbstractRunnableC0838c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S1.l f10491c;

    public /* synthetic */ C0837b(S1.l lVar, int i7) {
        this.f10490b = i7;
        this.f10491c = lVar;
    }

    /* JADX WARN: Finally extract failed */
    @Override // b2.AbstractRunnableC0838c
    public final void b() {
        switch (this.f10490b) {
            case 0:
                S1.l lVar = this.f10491c;
                WorkDatabase workDatabase = lVar.f7215c;
                workDatabase.c();
                try {
                    Iterator it = workDatabase.u().k().iterator();
                    while (it.hasNext()) {
                        AbstractRunnableC0838c.a(lVar, (String) it.next());
                    }
                    workDatabase.n();
                    workDatabase.j();
                    S1.d.a(lVar.f7214b, lVar.f7215c, lVar.f7217e);
                    return;
                } catch (Throwable th) {
                    workDatabase.j();
                    throw th;
                }
            default:
                S1.l lVar2 = this.f10491c;
                WorkDatabase workDatabase2 = lVar2.f7215c;
                workDatabase2.c();
                try {
                    Iterator it2 = workDatabase2.u().j().iterator();
                    while (it2.hasNext()) {
                        AbstractRunnableC0838c.a(lVar2, (String) it2.next());
                    }
                    workDatabase2.n();
                    workDatabase2.j();
                    return;
                } catch (Throwable th2) {
                    workDatabase2.j();
                    throw th2;
                }
        }
    }
}
