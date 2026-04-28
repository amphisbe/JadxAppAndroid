package Da;

import Ja.InterfaceC0508o;

/* JADX INFO: loaded from: classes4.dex */
public enum c0 implements InterfaceC0508o {
    LANGUAGE_VERSION(0),
    COMPILER_VERSION(1),
    API_VERSION(2);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1799a;

    c0(int i7) {
        this.f1799a = i7;
    }

    @Override // Ja.InterfaceC0508o
    public final int getNumber() {
        return this.f1799a;
    }
}
