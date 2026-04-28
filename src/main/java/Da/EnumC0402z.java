package Da;

import Ja.InterfaceC0508o;

/* JADX INFO: renamed from: Da.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC0402z implements InterfaceC0508o {
    /* JADX INFO: Fake field, exist only in values array */
    DECLARATION(0),
    /* JADX INFO: Fake field, exist only in values array */
    FAKE_OVERRIDE(1),
    /* JADX INFO: Fake field, exist only in values array */
    DELEGATION(2),
    /* JADX INFO: Fake field, exist only in values array */
    SYNTHESIZED(3);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2027a;

    EnumC0402z(int i7) {
        this.f2027a = i7;
    }

    @Override // Ja.InterfaceC0508o
    public final int getNumber() {
        return this.f2027a;
    }
}
