package na;

import java.util.Collection;
import java.util.List;
import ka.InterfaceC3814i;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: na.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4066d implements Za.P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC4067e f35099a;

    public C4066d(AbstractC4067e abstractC4067e) {
        this.f35099a = abstractC4067e;
    }

    @Override // Za.P
    public final ha.i c() {
        return Pa.e.e(this.f35099a);
    }

    @Override // Za.P
    public final InterfaceC3814i d() {
        return this.f35099a;
    }

    @Override // Za.P
    public final Collection e() {
        Collection collectionE = ((Xa.w) this.f35099a).H0().h0().e();
        Intrinsics.checkNotNullExpressionValue(collectionE, "getSupertypes(...)");
        return collectionE;
    }

    @Override // Za.P
    public final boolean f() {
        return true;
    }

    @Override // Za.P
    public final List getParameters() {
        List list = ((Xa.w) this.f35099a).f8574p;
        if (list != null) {
            return list;
        }
        Intrinsics.throwUninitializedPropertyAccessException("typeConstructorParameters");
        return null;
    }

    public final String toString() {
        return "[typealias " + this.f35099a.getName().b() + ']';
    }
}
