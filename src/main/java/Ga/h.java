package Ga;

import Ja.InterfaceC0508o;

/* JADX INFO: loaded from: classes4.dex */
public enum h implements InterfaceC0508o {
    NONE(0),
    INTERNAL_TO_CLASS_ID(1),
    DESC_TO_CLASS_ID(2);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3369a;

    h(int i7) {
        this.f3369a = i7;
    }

    @Override // Ja.InterfaceC0508o
    public final int getNumber() {
        return this.f3369a;
    }
}
