package Eb;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes4.dex */
public final class T implements Ab.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ab.c f2462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ab.c f2463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Cb.h f2465d;

    public T(Ab.c cVar, Ab.c cVar2, byte b8) {
        this.f2462a = cVar;
        this.f2463b = cVar2;
    }

    @Override // Ab.c
    public final Object deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Db.a aVarB = decoder.b(getDescriptor());
        Object obj = X.f2472c;
        Object objM = obj;
        Object objM2 = objM;
        while (true) {
            int iJ = aVarB.j(getDescriptor());
            if (iJ == -1) {
                aVarB.c(getDescriptor());
                if (objM == obj) {
                    throw new Ab.i("Element 'key' is missing");
                }
                if (objM2 == obj) {
                    throw new Ab.i("Element 'value' is missing");
                }
                switch (this.f2464c) {
                    case 0:
                        return new Q(objM, objM2);
                    default:
                        return new J9.j(objM, objM2);
                }
            }
            if (iJ == 0) {
                objM = aVarB.m(getDescriptor(), 0, this.f2462a, null);
            } else {
                if (iJ != 1) {
                    throw new Ab.i(AbstractC3879d.k(iJ, "Invalid index: "));
                }
                objM2 = aVarB.m(getDescriptor(), 1, this.f2463b, null);
            }
        }
    }

    @Override // Ab.c
    public final Cb.g getDescriptor() {
        switch (this.f2464c) {
        }
        return this.f2465d;
    }

    @Override // Ab.c
    public final void serialize(Db.d encoder, Object obj) {
        Object key;
        Object value;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Db.b bVarB = encoder.b(getDescriptor());
        Cb.g descriptor = getDescriptor();
        switch (this.f2464c) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                Intrinsics.checkNotNullParameter(entry, "<this>");
                key = entry.getKey();
                break;
            default:
                J9.j jVar = (J9.j) obj;
                Intrinsics.checkNotNullParameter(jVar, "<this>");
                key = jVar.f4471a;
                break;
        }
        bVarB.m(descriptor, 0, this.f2462a, key);
        Cb.g descriptor2 = getDescriptor();
        switch (this.f2464c) {
            case 0:
                Map.Entry entry2 = (Map.Entry) obj;
                Intrinsics.checkNotNullParameter(entry2, "<this>");
                value = entry2.getValue();
                break;
            default:
                J9.j jVar2 = (J9.j) obj;
                Intrinsics.checkNotNullParameter(jVar2, "<this>");
                value = jVar2.f4472b;
                break;
        }
        bVarB.m(descriptor2, 1, this.f2463b, value);
        bVarB.c(getDescriptor());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public T(Ab.c keySerializer, Ab.c valueSerializer, int i7) {
        this(keySerializer, valueSerializer, (byte) 0);
        this.f2464c = i7;
        switch (i7) {
            case 1:
                Intrinsics.checkNotNullParameter(keySerializer, "keySerializer");
                Intrinsics.checkNotNullParameter(valueSerializer, "valueSerializer");
                this(keySerializer, valueSerializer, (byte) 0);
                this.f2465d = T8.a.e("kotlin.Pair", new Cb.g[0], new S(keySerializer, valueSerializer, 1));
                break;
            default:
                Intrinsics.checkNotNullParameter(keySerializer, "keySerializer");
                Intrinsics.checkNotNullParameter(valueSerializer, "valueSerializer");
                this.f2465d = T8.a.f("kotlin.collections.Map.Entry", Cb.m.f1097e, new Cb.g[0], new S(keySerializer, valueSerializer, 0));
                break;
        }
    }
}
