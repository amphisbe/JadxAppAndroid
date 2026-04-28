package U6;

import Ba.d;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import o6.InterfaceC4124a;
import o6.InterfaceC4125b;
import o6.c;
import ob.AbstractC4133C;
import p6.InterfaceC4215d;
import p6.q;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements InterfaceC4215d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f7839b = new a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f7840c = new a(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f7841d = new a(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f7842e = new a(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7843a;

    public /* synthetic */ a(int i7) {
        this.f7843a = i7;
    }

    @Override // p6.InterfaceC4215d
    public final Object a(d dVar) {
        switch (this.f7843a) {
            case 0:
                Object objG = dVar.g(new q(InterfaceC4124a.class, Executor.class));
                Intrinsics.checkNotNullExpressionValue(objG, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return AbstractC4133C.n((Executor) objG);
            case 1:
                Object objG2 = dVar.g(new q(c.class, Executor.class));
                Intrinsics.checkNotNullExpressionValue(objG2, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return AbstractC4133C.n((Executor) objG2);
            case 2:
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
