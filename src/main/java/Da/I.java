package Da;

import Ja.InterfaceC0508o;

/* JADX INFO: loaded from: classes4.dex */
public enum I implements InterfaceC0508o {
    CLASS(0),
    PACKAGE(1),
    LOCAL(2);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1620a;

    I(int i7) {
        this.f1620a = i7;
    }

    @Override // Ja.InterfaceC0508o
    public final int getNumber() {
        return this.f1620a;
    }
}
