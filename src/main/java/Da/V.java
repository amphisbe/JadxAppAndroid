package Da;

import Ja.InterfaceC0508o;

/* JADX INFO: loaded from: classes4.dex */
public enum V implements InterfaceC0508o {
    IN(0),
    OUT(1),
    INV(2);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1723a;

    V(int i7) {
        this.f1723a = i7;
    }

    @Override // Ja.InterfaceC0508o
    public final int getNumber() {
        return this.f1723a;
    }
}
