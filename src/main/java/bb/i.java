package bb;

import Sa.o;
import Za.AbstractC0685y;
import Za.B;
import Za.K;
import Za.P;
import Za.e0;
import ab.C0716f;
import com.applovin.impl.N;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends B {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P f11868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f11869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f11870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f11871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f11872f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String[] f11873g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f11874h;

    public i(P constructor, g memberScope, k kind, List arguments, boolean z3, String... formatParams) {
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(memberScope, "memberScope");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        this.f11868b = constructor;
        this.f11869c = memberScope;
        this.f11870d = kind;
        this.f11871e = arguments;
        this.f11872f = z3;
        this.f11873g = formatParams;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = kind.f11906a;
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        this.f11874h = N.m(str, "format(...)", objArrCopyOf.length, objArrCopyOf);
    }

    @Override // Za.AbstractC0685y
    public final List b0() {
        return this.f11871e;
    }

    @Override // Za.AbstractC0685y
    public final K c0() {
        K.f8938b.getClass();
        return K.f8939c;
    }

    @Override // Za.AbstractC0685y
    public final P h0() {
        return this.f11868b;
    }

    @Override // Za.AbstractC0685y
    public final boolean m0() {
        return this.f11872f;
    }

    @Override // Za.AbstractC0685y
    /* JADX INFO: renamed from: q0 */
    public final AbstractC0685y v0(C0716f kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // Za.AbstractC0685y
    public final o v() {
        return this.f11869c;
    }

    @Override // Za.e0
    public final e0 v0(C0716f kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // Za.B, Za.e0
    public final e0 w0(K newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return this;
    }

    @Override // Za.B
    /* JADX INFO: renamed from: x0 */
    public final B u0(boolean z3) {
        String[] strArr = this.f11873g;
        return new i(this.f11868b, this.f11869c, this.f11870d, this.f11871e, z3, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // Za.B
    /* JADX INFO: renamed from: y0 */
    public final B w0(K newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return this;
    }
}
