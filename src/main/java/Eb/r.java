package Eb;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class r extends AbstractC0428a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ab.c f2535a;

    public r(Ab.c cVar) {
        this.f2535a = cVar;
    }

    @Override // Eb.AbstractC0428a
    public void f(Db.a decoder, int i7, Object obj, boolean z3) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        i(i7, obj, decoder.m(getDescriptor(), i7, this.f2535a, null));
    }

    public abstract void i(int i7, Object obj, Object obj2);

    @Override // Ab.c
    public void serialize(Db.d encoder, Object obj) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        int iD = d(obj);
        Cb.g descriptor = getDescriptor();
        Db.b bVarC = encoder.C(descriptor, iD);
        Iterator itC = c(obj);
        for (int i7 = 0; i7 < iD; i7++) {
            bVarC.m(getDescriptor(), i7, this.f2535a, itC.next());
        }
        bVarC.c(descriptor);
    }
}
