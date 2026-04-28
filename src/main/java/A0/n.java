package A0;

import D2.F;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.concurrent.CopyOnWriteArraySet;
import y0.C4651m;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f44a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f45b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f46c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArraySet f47d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayDeque f48e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayDeque f49f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f50g;

    public n(Looper looper, c cVar, l lVar) {
        this(new CopyOnWriteArraySet(), looper, cVar, lVar);
    }

    public final void a() {
        ArrayDeque arrayDeque = this.f49f;
        if (arrayDeque.isEmpty()) {
            return;
        }
        w wVar = this.f45b;
        if (!wVar.f73a.hasMessages(0)) {
            wVar.getClass();
            v vVarB = w.b();
            vVarB.f71a = wVar.f73a.obtainMessage(0);
            wVar.getClass();
            Message message = vVarB.f71a;
            message.getClass();
            wVar.f73a.sendMessageAtFrontOfQueue(message);
            vVarB.a();
        }
        ArrayDeque arrayDeque2 = this.f48e;
        boolean zIsEmpty = arrayDeque2.isEmpty();
        arrayDeque2.addAll(arrayDeque);
        arrayDeque.clear();
        if (zIsEmpty) {
            while (!arrayDeque2.isEmpty()) {
                ((Runnable) arrayDeque2.peekFirst()).run();
                arrayDeque2.removeFirst();
            }
        }
    }

    public final void b(int i7, k kVar) {
        this.f49f.add(new j(new CopyOnWriteArraySet(this.f47d), i7, 0, kVar));
    }

    public n(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, c cVar, l lVar) {
        this.f44a = cVar;
        this.f47d = copyOnWriteArraySet;
        this.f46c = lVar;
        this.f48e = new ArrayDeque();
        this.f49f = new ArrayDeque();
        this.f45b = ((B8.c) cVar).h(looper, new Handler.Callback() { // from class: A0.i
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                n nVar = this.f35a;
                for (m mVar : nVar.f47d) {
                    if (!mVar.f43d && mVar.f42c) {
                        C4651m c4651mD = mVar.f41b.d();
                        mVar.f41b = new F(9);
                        mVar.f42c = false;
                        nVar.f46c.c(mVar.f40a, c4651mD);
                    }
                    if (nVar.f45b.f73a.hasMessages(0)) {
                        return true;
                    }
                }
                return true;
            }
        });
    }
}
