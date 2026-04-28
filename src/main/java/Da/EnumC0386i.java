package Da;

import Ja.InterfaceC0508o;

/* JADX INFO: renamed from: Da.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC0386i implements InterfaceC0508o {
    CLASS(0),
    INTERFACE(1),
    ENUM_CLASS(2),
    /* JADX INFO: Fake field, exist only in values array */
    ENUM_ENTRY(3),
    ANNOTATION_CLASS(4),
    /* JADX INFO: Fake field, exist only in values array */
    OBJECT(5),
    COMPANION_OBJECT(6);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1882a;

    EnumC0386i(int i7) {
        this.f1882a = i7;
    }

    @Override // Ja.InterfaceC0508o
    public final int getNumber() {
        return this.f1882a;
    }
}
