package u4;

import E4.b0;
import J9.A;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f37803b;

    public /* synthetic */ g(j jVar, int i7) {
        this.f37802a = i7;
        this.f37803b = jVar;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        A a3 = A.f4453a;
        j this$0 = this.f37803b;
        View it = (View) obj;
        switch (this.f37802a) {
            case 0:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                this$0.c();
                break;
            default:
                b0 b0Var = b0.f2232a;
                b0.p(new C4.i(this$0, 17));
                break;
        }
        return a3;
    }
}
