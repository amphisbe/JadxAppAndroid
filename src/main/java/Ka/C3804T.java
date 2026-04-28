package ka;

import Za.AbstractC0685y;

/* JADX INFO: renamed from: ka.T, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3804T implements Ta.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C3804T f33985b = new C3804T(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C3804T f33986c = new C3804T(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33987a;

    public /* synthetic */ C3804T(int i7) {
        this.f33987a = i7;
    }

    public static EnumC3786A a(boolean z3, boolean z7, boolean z10) {
        return z3 ? EnumC3786A.f33963c : z7 ? EnumC3786A.f33965e : z10 ? EnumC3786A.f33964d : EnumC3786A.f33962b;
    }

    @Override // Ta.d
    public AbstractC0685y getType() {
        switch (this.f33987a) {
            case 2:
                throw new IllegalStateException("This method should not be called");
            case 3:
                throw new IllegalStateException("This method should not be called");
            default:
                throw new IllegalStateException("This method should not be called");
        }
    }
}
