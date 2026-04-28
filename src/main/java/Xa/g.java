package Xa;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import ka.C3823r;
import ka.InterfaceC3809d;
import kotlin.jvm.internal.Intrinsics;
import na.AbstractC4081s;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends C8.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f8505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractCollection f8506c;

    public /* synthetic */ g(AbstractCollection abstractCollection, int i7) {
        this.f8505b = i7;
        this.f8506c = abstractCollection;
    }

    public static /* synthetic */ void C(int i7) {
        Object[] objArr = new Object[3];
        if (i7 == 1) {
            objArr[0] = "fromSuper";
        } else if (i7 != 2) {
            objArr[0] = "fakeOverride";
        } else {
            objArr[0] = "fromCurrent";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope$4";
        if (i7 == 1 || i7 == 2) {
            objArr[2] = "conflict";
        } else {
            objArr[2] = "addFakeOverride";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // C8.a
    public final void a(InterfaceC3809d fakeOverride) {
        switch (this.f8505b) {
            case 0:
                Intrinsics.checkNotNullParameter(fakeOverride, "fakeOverride");
                La.n.r(fakeOverride, null);
                ((ArrayList) this.f8506c).add(fakeOverride);
                return;
            default:
                if (fakeOverride == null) {
                    C(0);
                    throw null;
                }
                La.n.r(fakeOverride, null);
                ((LinkedHashSet) this.f8506c).add(fakeOverride);
                return;
        }
    }

    @Override // C8.a
    public final void f(InterfaceC3809d fromSuper, InterfaceC3809d fromCurrent) {
        switch (this.f8505b) {
            case 0:
                Intrinsics.checkNotNullParameter(fromSuper, "fromSuper");
                Intrinsics.checkNotNullParameter(fromCurrent, "fromCurrent");
                if (fromCurrent instanceof AbstractC4081s) {
                    ((AbstractC4081s) fromCurrent).M0(C3823r.f34030a, fromSuper);
                    return;
                }
                return;
            default:
                if (fromCurrent != null) {
                    return;
                }
                C(2);
                throw null;
        }
    }
}
