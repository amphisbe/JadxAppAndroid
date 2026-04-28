package xa;

import a5.AbstractC0702b;
import java.util.ArrayList;
import ka.W;
import kotlin.jvm.internal.Intrinsics;
import qa.C4280B;
import wa.C4568a;
import wa.InterfaceC4572e;

/* JADX INFO: renamed from: xa.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4617g implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4619i f38809b;

    public /* synthetic */ C4617g(C4619i c4619i, int i7) {
        this.f38808a = i7;
        this.f38809b = c4619i;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f38808a) {
            case 0:
                C4619i this$0 = this.f38809b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Ia.b classId = Pa.e.f(this$0);
                if (classId == null) {
                    return null;
                }
                ((C4568a) this$0.f38810g.f190b).f38620w.getClass();
                Intrinsics.checkNotNullParameter(classId, "classId");
                return null;
            case 1:
                C4619i this$02 = this.f38809b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                ArrayList<C4280B> typeParameters = this$02.f38811h.getTypeParameters();
                ArrayList arrayList = new ArrayList(K9.q.k0(typeParameters, 10));
                for (C4280B c4280b : typeParameters) {
                    W wC = ((InterfaceC4572e) this$02.j.f191c).c(c4280b);
                    if (wC == null) {
                        throw new AssertionError("Parameter " + c4280b + " surely belongs to class " + this$02.f38811h + ", so it must be resolved");
                    }
                    arrayList.add(wC);
                }
                return arrayList;
            default:
                C4619i this$03 = this.f38809b;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                return AbstractC0702b.j(this$03);
        }
    }
}
