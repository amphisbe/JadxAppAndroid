package Ka;

import Za.AbstractC0685y;
import Za.U;
import Za.f0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f4915b;

    public /* synthetic */ h(i iVar, int i7) {
        this.f4914a = i7;
        this.f4915b = iVar;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        switch (this.f4914a) {
            case 0:
                U it = (U) obj;
                i this$0 = this.f4915b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.c()) {
                    return "*";
                }
                AbstractC0685y abstractC0685yB = it.b();
                Intrinsics.checkNotNullExpressionValue(abstractC0685yB, "getType(...)");
                String strY = this$0.Y(abstractC0685yB);
                if (it.a() == f0.f8984c) {
                    return strY;
                }
                return it.a() + ' ' + strY;
            default:
                AbstractC0685y abstractC0685y = (AbstractC0685y) obj;
                i this$02 = this.f4915b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Intrinsics.checkNotNull(abstractC0685y);
                return this$02.Y(abstractC0685y);
        }
    }
}
