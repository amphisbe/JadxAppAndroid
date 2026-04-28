package Da;

import Ja.InterfaceC0508o;

/* JADX INFO: loaded from: classes4.dex */
public enum b0 implements InterfaceC0508o {
    WARNING(0),
    ERROR(1),
    HIDDEN(2);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1781a;

    b0(int i7) {
        this.f1781a = i7;
    }

    @Override // Ja.InterfaceC0508o
    public final int getNumber() {
        return this.f1781a;
    }
}
