package Da;

import Ja.InterfaceC0508o;

/* JADX INFO: renamed from: Da.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC0394q implements InterfaceC0508o {
    AT_MOST_ONCE(0),
    EXACTLY_ONCE(1),
    AT_LEAST_ONCE(2);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1951a;

    EnumC0394q(int i7) {
        this.f1951a = i7;
    }

    @Override // Ja.InterfaceC0508o
    public final int getNumber() {
        return this.f1951a;
    }
}
