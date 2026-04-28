package Fa;

import Ja.InterfaceC0508o;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC0508o[] f3034c;

    /* JADX WARN: Illegal instructions before constructor call */
    public c(int i7, InterfaceC0508o[] interfaceC0508oArr) {
        if (interfaceC0508oArr == null) {
            throw new IllegalArgumentException("Argument for @NotNull parameter 'enumEntries' of kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField.bitWidth must not be null");
        }
        int i9 = 1;
        int length = interfaceC0508oArr.length - 1;
        if (length != 0) {
            for (int i10 = 31; i10 >= 0; i10--) {
                if (((1 << i10) & length) != 0) {
                    i9 = 1 + i10;
                }
            }
            throw new IllegalStateException("Empty enum: " + interfaceC0508oArr.getClass());
        }
        super(i7, i9);
        this.f3034c = interfaceC0508oArr;
    }

    public final Object c(int i7) {
        int i9 = (1 << this.f3036b) - 1;
        int i10 = this.f3035a;
        int i11 = (i7 & (i9 << i10)) >> i10;
        for (InterfaceC0508o interfaceC0508o : this.f3034c) {
            if (interfaceC0508o.getNumber() == i11) {
                return interfaceC0508o;
            }
        }
        return null;
    }
}
