package Da;

import Ja.InterfaceC0508o;

/* JADX INFO: loaded from: classes4.dex */
public enum A implements InterfaceC0508o {
    /* JADX INFO: Fake field, exist only in values array */
    FINAL(0),
    /* JADX INFO: Fake field, exist only in values array */
    OPEN(1),
    /* JADX INFO: Fake field, exist only in values array */
    ABSTRACT(2),
    /* JADX INFO: Fake field, exist only in values array */
    SEALED(3);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1551a;

    A(int i7) {
        this.f1551a = i7;
    }

    @Override // Ja.InterfaceC0508o
    public final int getNumber() {
        return this.f1551a;
    }
}
