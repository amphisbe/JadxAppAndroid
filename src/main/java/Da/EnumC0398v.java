package Da;

import Ja.InterfaceC0508o;

/* JADX INFO: renamed from: Da.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC0398v implements InterfaceC0508o {
    TRUE(0),
    FALSE(1),
    NULL(2);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1982a;

    EnumC0398v(int i7) {
        this.f1982a = i7;
    }

    @Override // Ja.InterfaceC0508o
    public final int getNumber() {
        return this.f1982a;
    }
}
