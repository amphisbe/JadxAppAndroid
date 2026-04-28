package Fb;

import Eb.G;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes4.dex */
public abstract class B implements Ab.c {
    private final Ab.c tSerializer;

    public B(G tSerializer) {
        Intrinsics.checkNotNullParameter(tSerializer, "tSerializer");
        this.tSerializer = tSerializer;
    }

    @Override // Ab.c
    public final Object deserialize(Db.c decoder) {
        Db.c nVar;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        i iVarG = Yb.l.G(decoder);
        j jVarH = iVarG.h();
        AbstractC0478b abstractC0478bD = iVarG.d();
        Ab.c deserializer = this.tSerializer;
        j element = transformDeserialize(jVarH);
        abstractC0478bD.getClass();
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(abstractC0478bD, "<this>");
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        if (element instanceof w) {
            nVar = new Gb.p(abstractC0478bD, (w) element);
        } else if (element instanceof c) {
            nVar = new Gb.q(abstractC0478bD, (c) element);
        } else {
            if (!(element instanceof q ? true : Intrinsics.areEqual(element, u.f3127a))) {
                throw new A0.f();
            }
            nVar = new Gb.n(abstractC0478bD, (z) element);
        }
        return nVar.g(deserializer);
    }

    @Override // Ab.c
    public Cb.g getDescriptor() {
        return this.tSerializer.getDescriptor();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Ab.c
    public final void serialize(Db.d encoder, Object value) {
        j jVar;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        o oVarH = Yb.l.H(encoder);
        AbstractC0478b abstractC0478bD = oVarH.d();
        Ab.c serializer = this.tSerializer;
        Intrinsics.checkNotNullParameter(abstractC0478bD, "<this>");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        new Gb.o(abstractC0478bD, new Ab.a(objectRef, 8), 1).v(serializer, value);
        T t10 = objectRef.element;
        if (t10 == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("result");
            jVar = null;
        } else {
            jVar = (j) t10;
        }
        oVarH.E(transformSerialize(jVar));
    }

    public abstract j transformDeserialize(j jVar);

    public j transformSerialize(j element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return element;
    }
}
