package T3;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.N;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f7527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Fragment f7528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t8.f f7529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ P9.j f7530e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public i(Fragment fragment, t8.f fVar, W9.q qVar, N9.d dVar) {
        super(2, dVar);
        this.f7528c = fragment;
        this.f7529d = fVar;
        this.f7530e = (P9.j) qVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [P9.j, W9.q] */
    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        i iVar = new i(this.f7528c, this.f7529d, this.f7530e, dVar);
        iVar.f7527b = obj;
        return iVar;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((i) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [P9.j, W9.q] */
    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        t8.f fVar;
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f7526a;
        if (i7 == 0) {
            I4.d.u(obj);
            InterfaceC4131A interfaceC4131A = (InterfaceC4131A) this.f7527b;
            N context = this.f7528c.getActivity();
            if (context != null) {
                t8.f gVar = this.f7529d;
                if (gVar == null) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    gVar = new S3.g(context);
                }
                gVar.q();
                this.f7527b = gVar;
                this.f7526a = 1;
                if (this.f7530e.invoke(interfaceC4131A, gVar, this) == aVar) {
                    return aVar;
                }
                fVar = gVar;
            }
            return J9.A.f4453a;
        }
        if (i7 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fVar = (t8.f) this.f7527b;
        I4.d.u(obj);
        fVar.c();
        return J9.A.f4453a;
    }
}
