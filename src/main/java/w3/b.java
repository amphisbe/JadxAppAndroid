package W3;

import J9.A;
import W9.l;
import Za.AbstractC0685y;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f8089b;

    public /* synthetic */ b(int i7, l lVar) {
        this.f8088a = i7;
        this.f8089b = lVar;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        switch (this.f8088a) {
            case 0:
                Throwable it = (Throwable) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                if (!((Boolean) d.f8091a.invoke(it)).booleanValue()) {
                    this.f8089b.invoke(it);
                }
                return A.f4453a;
            case 1:
                Throwable it2 = (Throwable) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                if (!((Boolean) d.f8091a.invoke(it2)).booleanValue()) {
                    this.f8089b.invoke(it2);
                }
                return A.f4453a;
            default:
                AbstractC0685y abstractC0685y = (AbstractC0685y) obj;
                l getProperTypeRelatedToStringify = this.f8089b;
                Intrinsics.checkNotNullParameter(getProperTypeRelatedToStringify, "$getProperTypeRelatedToStringify");
                Intrinsics.checkNotNull(abstractC0685y);
                return getProperTypeRelatedToStringify.invoke(abstractC0685y).toString();
        }
    }
}
