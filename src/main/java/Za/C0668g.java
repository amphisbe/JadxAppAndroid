package Za;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Za.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0668g implements W9.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0668g f8990b = new C0668g(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0668g f8991c = new C0668g(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8992a;

    public /* synthetic */ C0668g(int i7) {
        this.f8992a = i7;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        switch (this.f8992a) {
            case 0:
                ((Boolean) obj).getClass();
                return new C0670i(Yb.l.X(bb.l.f11911d));
            case 1:
                AbstractC0685y it = (AbstractC0685y) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                return it.toString();
            default:
                if (((Ia.c) obj) != null) {
                    return Boolean.valueOf(!r2.equals(ha.o.f32913y));
                }
                throw new IllegalArgumentException("Argument for @NotNull parameter 'name' of kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1.invoke must not be null");
        }
    }
}
