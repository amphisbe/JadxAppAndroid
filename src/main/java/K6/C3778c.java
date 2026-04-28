package k6;

import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import o6.InterfaceC4124a;
import o6.InterfaceC4125b;
import ob.AbstractC4133C;
import p6.InterfaceC4215d;
import p6.q;

/* JADX INFO: renamed from: k6.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3778c implements InterfaceC4215d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C3778c f33923b = new C3778c(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C3778c f33924c = new C3778c(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C3778c f33925d = new C3778c(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C3778c f33926e = new C3778c(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C3778c f33927f = new C3778c(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33928a;

    public /* synthetic */ C3778c(int i7) {
        this.f33928a = i7;
    }

    @Override // p6.InterfaceC4215d
    public Object a(Ba.d dVar) {
        switch (this.f33928a) {
            case 1:
                Object objG = dVar.g(new q(InterfaceC4124a.class, Executor.class));
                Intrinsics.checkNotNullExpressionValue(objG, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return AbstractC4133C.n((Executor) objG);
            case 2:
                Object objG2 = dVar.g(new q(o6.c.class, Executor.class));
                Intrinsics.checkNotNullExpressionValue(objG2, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return AbstractC4133C.n((Executor) objG2);
            case 3:
                Object objG3 = dVar.g(new q(InterfaceC4125b.class, Executor.class));
                Intrinsics.checkNotNullExpressionValue(objG3, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return AbstractC4133C.n((Executor) objG3);
            default:
                Object objG4 = dVar.g(new q(o6.d.class, Executor.class));
                Intrinsics.checkNotNullExpressionValue(objG4, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return AbstractC4133C.n((Executor) objG4);
        }
    }
}
