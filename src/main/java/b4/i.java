package B4;

import J9.A;
import W9.p;
import android.widget.ProgressBar;
import b4.AbstractC0871b3;
import com.example.shortsky.modules.test.TestActivity;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends P9.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TestActivity f500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ P9.j f501d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public i(TestActivity testActivity, p pVar, N9.d dVar) {
        super(2, dVar);
        this.f500c = testActivity;
        this.f501d = (P9.j) pVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [P9.j, W9.p] */
    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        i iVar = new i(this.f500c, this.f501d, dVar);
        iVar.f499b = obj;
        return iVar;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((i) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [P9.j, W9.p] */
    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f498a;
        if (i7 == 0) {
            I4.d.u(obj);
            InterfaceC4131A interfaceC4131A = (InterfaceC4131A) this.f499b;
            int i9 = TestActivity.f19376e;
            ProgressBar progressBar = ((AbstractC0871b3) this.f500c.j()).f11156z;
            Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
            progressBar.setVisibility(0);
            this.f498a = 1;
            if (this.f501d.invoke(interfaceC4131A, this) == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        return A.f4453a;
    }
}
