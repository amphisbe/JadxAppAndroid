package b2;

import androidx.work.impl.WorkDatabase;
import java.util.UUID;

/* JADX INFO: renamed from: b2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0836a extends AbstractRunnableC0838c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ S1.l f10488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ UUID f10489c;

    public C0836a(S1.l lVar, UUID uuid) {
        this.f10488b = lVar;
        this.f10489c = uuid;
    }

    @Override // b2.AbstractRunnableC0838c
    public final void b() {
        S1.l lVar = this.f10488b;
        WorkDatabase workDatabase = lVar.f7215c;
        workDatabase.c();
        try {
            AbstractRunnableC0838c.a(lVar, this.f10489c.toString());
            workDatabase.n();
            workDatabase.j();
            S1.d.a(lVar.f7214b, lVar.f7215c, lVar.f7217e);
        } catch (Throwable th) {
            workDatabase.j();
            throw th;
        }
    }
}
