package Eb;

import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes4.dex */
public final class n0 implements Ab.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ab.c f2523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ab.c f2524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ab.c f2525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Cb.h f2526d;

    public n0(Ab.c aSerializer, Ab.c bSerializer, Ab.c cSerializer) {
        Intrinsics.checkNotNullParameter(aSerializer, "aSerializer");
        Intrinsics.checkNotNullParameter(bSerializer, "bSerializer");
        Intrinsics.checkNotNullParameter(cSerializer, "cSerializer");
        this.f2523a = aSerializer;
        this.f2524b = bSerializer;
        this.f2525c = cSerializer;
        this.f2526d = T8.a.e("kotlin.Triple", new Cb.g[0], new Ab.a(this, 6));
    }

    @Override // Ab.c
    public final Object deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Cb.h hVar = this.f2526d;
        Db.a aVarB = decoder.b(hVar);
        Object obj = X.f2472c;
        Object objM = obj;
        Object objM2 = objM;
        Object objM3 = objM2;
        while (true) {
            int iJ = aVarB.j(hVar);
            if (iJ == -1) {
                aVarB.c(hVar);
                if (objM == obj) {
                    throw new Ab.i("Element 'first' is missing");
                }
                if (objM2 == obj) {
                    throw new Ab.i("Element 'second' is missing");
                }
                if (objM3 != obj) {
                    return new J9.o(objM, objM2, objM3);
                }
                throw new Ab.i("Element 'third' is missing");
            }
            if (iJ == 0) {
                objM = aVarB.m(hVar, 0, this.f2523a, null);
            } else if (iJ == 1) {
                objM2 = aVarB.m(hVar, 1, this.f2524b, null);
            } else {
                if (iJ != 2) {
                    throw new Ab.i(AbstractC3879d.k(iJ, "Unexpected index "));
                }
                objM3 = aVarB.m(hVar, 2, this.f2525c, null);
            }
        }
    }

    @Override // Ab.c
    public final Cb.g getDescriptor() {
        return this.f2526d;
    }

    @Override // Ab.c
    public final void serialize(Db.d encoder, Object obj) {
        J9.o value = (J9.o) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        Cb.h hVar = this.f2526d;
        Db.b bVarB = encoder.b(hVar);
        bVarB.m(hVar, 0, this.f2523a, value.f4481a);
        bVarB.m(hVar, 1, this.f2524b, value.f4482b);
        bVarB.m(hVar, 2, this.f2525c, value.f4483c);
        bVarB.c(hVar);
    }
}
