package androidx.fragment.app;

/* JADX INFO: renamed from: androidx.fragment.app.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0754c0 implements InterfaceC0776n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Fragment f10007a;

    public C0754c0(Fragment fragment) {
        this.f10007a = fragment;
    }

    @Override // androidx.fragment.app.InterfaceC0776n0
    public final void a(Fragment fragment) {
        this.f10007a.onAttachFragment(fragment);
    }
}
