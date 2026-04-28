package D2;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: D2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0373c extends WeakReference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f1265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f1266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public B f1267c;

    public C0373c(t tVar, u uVar, ReferenceQueue referenceQueue) {
        super(uVar, referenceQueue);
        X2.g.c(tVar, "Argument must not be null");
        this.f1265a = tVar;
        boolean z3 = uVar.f1381a;
        this.f1267c = null;
        this.f1266b = z3;
    }
}
