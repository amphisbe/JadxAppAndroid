package Va;

import Ja.AbstractC0504k;
import java.util.List;
import ka.InterfaceC3817l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class q implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f8032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC0504k f8033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final EnumC0629a f8034d;

    public /* synthetic */ q(t tVar, AbstractC0504k abstractC0504k, EnumC0629a enumC0629a, int i7) {
        this.f8031a = i7;
        this.f8032b = tVar;
        this.f8033c = abstractC0504k;
        this.f8034d = enumC0629a;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f8031a) {
            case 0:
                t this$0 = this.f8032b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                AbstractC0504k proto = this.f8033c;
                Intrinsics.checkNotNullParameter(proto, "$proto");
                EnumC0629a kind = this.f8034d;
                Intrinsics.checkNotNullParameter(kind, "$kind");
                C1.E eA = this$0.a((InterfaceC3817l) this$0.f8044a.f1490c);
                List listC1 = eA != null ? K9.t.c1(((j) this$0.f8044a.f1488a).f7999e.L(eA, proto, kind)) : null;
                if (listC1 == null) {
                }
                break;
            default:
                t this$02 = this.f8032b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                AbstractC0504k proto2 = this.f8033c;
                Intrinsics.checkNotNullParameter(proto2, "$proto");
                EnumC0629a kind2 = this.f8034d;
                Intrinsics.checkNotNullParameter(kind2, "$kind");
                C1.E eA2 = this$02.a((InterfaceC3817l) this$02.f8044a.f1490c);
                List listV = eA2 != null ? ((j) this$02.f8044a.f1488a).f7999e.V(eA2, proto2, kind2) : null;
                if (listV == null) {
                }
                break;
        }
        return K9.w.f4882a;
    }
}
