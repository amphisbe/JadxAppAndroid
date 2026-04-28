package Va;

import Da.Q;
import Za.AbstractC0685y;
import java.util.ArrayList;
import ka.EnumC3786A;
import ka.InterfaceC3809d;
import ka.InterfaceC3811f;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements l, n, m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f8013c = new k(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f8014d = new k(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f8015e = new k(2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k f8016f = new k(3);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final k f8017g = new k(4);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final k f8018h = new k(5);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f8019b;

    public /* synthetic */ k(int i7) {
        this.f8019b = i7;
    }

    public static /* synthetic */ void e(int i7) {
        Object[] objArr = new Object[3];
        if (i7 != 1) {
            objArr[0] = "descriptor";
        } else {
            objArr[0] = "unresolvedSuperClasses";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter$1";
        if (i7 != 2) {
            objArr[2] = "reportIncompleteHierarchy";
        } else {
            objArr[2] = "reportCannotInferVisibility";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static EnumC3786A f(Da.A a3) {
        int i7 = a3 == null ? -1 : w.f8052a[a3.ordinal()];
        return i7 != 1 ? i7 != 2 ? i7 != 3 ? i7 != 4 ? EnumC3786A.f33962b : EnumC3786A.f33963c : EnumC3786A.f33965e : EnumC3786A.f33964d : EnumC3786A.f33962b;
    }

    @Override // Va.n
    public AbstractC0685y a(Q proto, String flexibleId, Za.B lowerBound, Za.B upperBound) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(flexibleId, "flexibleId");
        Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
        Intrinsics.checkNotNullParameter(upperBound, "upperBound");
        throw new IllegalArgumentException("This method should not be used.");
    }

    @Override // Va.m
    public void b(InterfaceC3811f interfaceC3811f, ArrayList arrayList) {
        if (interfaceC3811f != null) {
            return;
        }
        e(0);
        throw null;
    }

    @Override // Va.m
    public void c(InterfaceC3809d interfaceC3809d) {
        if (interfaceC3809d != null) {
            return;
        }
        e(2);
        throw null;
    }

    @Override // Va.l
    public Boolean d() {
        switch (this.f8019b) {
            case 1:
                return null;
            default:
                return Boolean.TRUE;
        }
    }
}
