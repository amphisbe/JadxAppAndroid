package Da;

import Ja.InterfaceC0508o;

/* JADX INFO: loaded from: classes4.dex */
public enum N implements InterfaceC0508o {
    IN(0),
    OUT(1),
    INV(2),
    STAR(3);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1651a;

    N(int i7) {
        this.f1651a = i7;
    }

    @Override // Ja.InterfaceC0508o
    public final int getNumber() {
        return this.f1651a;
    }
}
