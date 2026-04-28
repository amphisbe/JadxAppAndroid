package Gb;

import D2.F;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends F {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3422d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(A0.o writer, boolean z3) {
        super(writer);
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.f3422d = z3;
    }

    @Override // D2.F
    public final void j(byte b8) {
        if (this.f3422d) {
            p(String.valueOf(b8 & 255));
        } else {
            n(String.valueOf(b8 & 255));
        }
    }

    @Override // D2.F
    public final void l(int i7) {
        boolean z3 = this.f3422d;
        String unsignedString = Integer.toUnsignedString(i7);
        if (z3) {
            p(unsignedString);
        } else {
            n(unsignedString);
        }
    }

    @Override // D2.F
    public final void m(long j) {
        boolean z3 = this.f3422d;
        String unsignedString = Long.toUnsignedString(j);
        if (z3) {
            p(unsignedString);
        } else {
            n(unsignedString);
        }
    }

    @Override // D2.F
    public final void o(short s3) {
        if (this.f3422d) {
            p(String.valueOf(s3 & 65535));
        } else {
            n(String.valueOf(s3 & 65535));
        }
    }
}
