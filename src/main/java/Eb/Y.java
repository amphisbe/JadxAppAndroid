package Eb;

import java.util.ArrayList;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class Y extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Z f2474f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Y(Z z3, int i7) {
        super(0);
        this.f2473e = i7;
        this.f2474f = z3;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [J9.g, java.lang.Object] */
    @Override // W9.a
    public final Object invoke() {
        Ab.c[] cVarArrChildSerializers;
        ArrayList arrayList;
        Ab.c[] cVarArrTypeParametersSerializers;
        switch (this.f2473e) {
            case 0:
                Z z3 = this.f2474f;
                return Integer.valueOf(X.e(z3, (Cb.g[]) z3.j.getValue()));
            case 1:
                E e2 = this.f2474f.f2476b;
                return (e2 == null || (cVarArrChildSerializers = e2.childSerializers()) == null) ? X.f2471b : cVarArrChildSerializers;
            default:
                E e10 = this.f2474f.f2476b;
                if (e10 == null || (cVarArrTypeParametersSerializers = e10.typeParametersSerializers()) == null) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(cVarArrTypeParametersSerializers.length);
                    for (Ab.c cVar : cVarArrTypeParametersSerializers) {
                        arrayList.add(cVar.getDescriptor());
                    }
                }
                return X.c(arrayList);
        }
    }
}
