package n4;

import J9.A;
import W9.l;
import com.example.shortsky.modules.hd.HdActivity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4016a implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HdActivity f34898b;

    public /* synthetic */ C4016a(HdActivity hdActivity, int i7) {
        this.f34897a = i7;
        this.f34898b = hdActivity;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        A a3 = A.f4453a;
        HdActivity this$0 = this.f34898b;
        t8.f it = (t8.f) obj;
        switch (this.f34897a) {
            case 0:
                C4019d c4019d = HdActivity.f19303w;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                this$0.k = false;
                this$0.w();
                break;
            case 1:
                C4019d c4019d2 = HdActivity.f19303w;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                this$0.finish();
                break;
            default:
                C4019d c4019d3 = HdActivity.f19303w;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                this$0.k = false;
                this$0.w();
                break;
        }
        return a3;
    }
}
