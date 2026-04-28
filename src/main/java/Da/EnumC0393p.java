package Da;

import Ja.InterfaceC0508o;

/* JADX INFO: renamed from: Da.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC0393p implements InterfaceC0508o {
    RETURNS_CONSTANT(0),
    CALLS(1),
    RETURNS_NOT_NULL(2);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1946a;

    EnumC0393p(int i7) {
        this.f1946a = i7;
    }

    @Override // Ja.InterfaceC0508o
    public final int getNumber() {
        return this.f1946a;
    }
}
