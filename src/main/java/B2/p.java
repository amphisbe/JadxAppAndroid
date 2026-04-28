package b2;

import a2.C0697b;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import d4.C3303a;
import java.util.UUID;
import m.C3881f;
import m.C3890o;
import m.MenuC3888m;
import m.ViewOnKeyListenerC3882g;

/* JADX INFO: loaded from: classes.dex */
public final class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f10535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f10536e;

    public /* synthetic */ p(int i7, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f10532a = i7;
        this.f10536e = obj;
        this.f10533b = obj2;
        this.f10534c = obj3;
        this.f10535d = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10532a) {
            case 0:
                c2.k kVar = (c2.k) this.f10535d;
                UUID uuid = (UUID) this.f10533b;
                String string = uuid.toString();
                androidx.work.r rVarC = androidx.work.r.c();
                String str = q.f10537c;
                StringBuilder sb2 = new StringBuilder("Updating progress for ");
                sb2.append(uuid);
                sb2.append(" (");
                androidx.work.i iVar = (androidx.work.i) this.f10534c;
                sb2.append(iVar);
                sb2.append(")");
                rVarC.a(str, sb2.toString(), new Throwable[0]);
                q qVar = (q) this.f10536e;
                WorkDatabase workDatabase = qVar.f10538a;
                WorkDatabase workDatabase2 = qVar.f10538a;
                workDatabase.c();
                try {
                    a2.j jVarL = workDatabase2.u().l(string);
                    if (jVarL == null) {
                        throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                    }
                    if (jVarL.f9085b == 2) {
                        a2.h hVar = new a2.h(string, iVar);
                        Y1.h hVarT = workDatabase2.t();
                        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) hVarT.f8618b;
                        workDatabase_Impl.b();
                        workDatabase_Impl.c();
                        try {
                            ((C0697b) hVarT.f8619c).f(hVar);
                            workDatabase_Impl.n();
                            workDatabase_Impl.j();
                        } catch (Throwable th) {
                            workDatabase_Impl.j();
                            throw th;
                        }
                    } else {
                        androidx.work.r.c().f(str, "Ignoring setProgressAsync(...). WorkSpec (" + string + ") is not in a RUNNING state.", new Throwable[0]);
                    }
                    kVar.i(null);
                    workDatabase2.n();
                } finally {
                    try {
                    } finally {
                    }
                    break;
                }
                return;
            default:
                C3881f c3881f = (C3881f) this.f10533b;
                if (c3881f != null) {
                    C3303a c3303a = (C3303a) this.f10536e;
                    ((ViewOnKeyListenerC3882g) c3303a.f31009b).f34351z = true;
                    c3881f.f34327b.c(false);
                    ((ViewOnKeyListenerC3882g) c3303a.f31009b).f34351z = false;
                }
                C3890o c3890o = (C3890o) this.f10534c;
                if (c3890o.isEnabled() && c3890o.hasSubMenu()) {
                    ((MenuC3888m) this.f10535d).q(c3890o, null, 4);
                    return;
                }
                return;
        }
    }
}
