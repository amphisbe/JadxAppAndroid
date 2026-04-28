package xa;

import Za.AbstractC0685y;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: xa.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4635y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0685y f38870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f38871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f38872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f38873d;

    public C4635y(AbstractC0685y returnType, List valueParameters, ArrayList typeParameters, List errors) {
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        Intrinsics.checkNotNullParameter(valueParameters, "valueParameters");
        Intrinsics.checkNotNullParameter(typeParameters, "typeParameters");
        Intrinsics.checkNotNullParameter(errors, "errors");
        this.f38870a = returnType;
        this.f38871b = valueParameters;
        this.f38872c = typeParameters;
        this.f38873d = errors;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4635y)) {
            return false;
        }
        C4635y c4635y = (C4635y) obj;
        return Intrinsics.areEqual(this.f38870a, c4635y.f38870a) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.f38871b, c4635y.f38871b) && Intrinsics.areEqual(this.f38872c, c4635y.f38872c) && Intrinsics.areEqual(this.f38873d, c4635y.f38873d);
    }

    public final int hashCode() {
        return this.f38873d.hashCode() + com.mbridge.msdk.video.bt.component.e.b((this.f38872c.hashCode() + AbstractC4549a.d(this.f38871b, this.f38870a.hashCode() * 961, 31)) * 31, 31, false);
    }

    public final String toString() {
        return "MethodSignatureData(returnType=" + this.f38870a + ", receiverType=null, valueParameters=" + this.f38871b + ", typeParameters=" + this.f38872c + ", hasStableParameterNames=false, errors=" + this.f38873d + ')';
    }
}
