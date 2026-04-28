package Eb;

import androidx.exifinterface.media.ExifInterface;
import kotlin.jvm.internal.Intrinsics;
import nb.C4088a;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: Eb.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0449v implements Ab.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0449v f2548a = new C0449v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d0 f2549b = new d0("kotlin.time.Duration", Cb.e.k);

    @Override // Ab.c
    public final Object deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        nb.g gVar = C4088a.f35201b;
        String value = decoder.y();
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            return new C4088a(M4.l.a(value));
        } catch (IllegalArgumentException e2) {
            throw new IllegalArgumentException(AbstractC4549a.g("Invalid ISO duration string format: '", value, "'."), e2);
        }
    }

    @Override // Ab.c
    public final Cb.g getDescriptor() {
        return f2549b;
    }

    @Override // Ab.c
    public final void serialize(Db.d encoder, Object obj) {
        long j = ((C4088a) obj).f35204a;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        nb.g gVar = C4088a.f35201b;
        StringBuilder sb2 = new StringBuilder();
        if (j < 0) {
            sb2.append('-');
        }
        sb2.append("PT");
        long j9 = j < 0 ? C4088a.j(j) : j;
        long jI = C4088a.i(j9, nb.c.f35210f);
        boolean z3 = false;
        int i7 = C4088a.f(j9) ? 0 : (int) (C4088a.i(j9, nb.c.f35209e) % ((long) 60));
        int i9 = C4088a.f(j9) ? 0 : (int) (C4088a.i(j9, nb.c.f35208d) % ((long) 60));
        int iE = C4088a.e(j9);
        if (C4088a.f(j)) {
            jI = 9999999999999L;
        }
        boolean z7 = jI != 0;
        boolean z10 = (i9 == 0 && iE == 0) ? false : true;
        if (i7 != 0 || (z10 && z7)) {
            z3 = true;
        }
        if (z7) {
            sb2.append(jI);
            sb2.append('H');
        }
        if (z3) {
            sb2.append(i7);
            sb2.append('M');
        }
        if (z10 || (!z7 && !z3)) {
            C4088a.b(sb2, i9, iE, 9, ExifInterface.LATITUDE_SOUTH, true);
        }
        encoder.F(sb2.toString());
    }
}
