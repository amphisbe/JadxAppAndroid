package Ab;

import Eb.X;
import ba.InterfaceC0999d;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0999d f331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f332b;

    public g(InterfaceC0999d baseClass) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        this.f331a = baseClass;
        this.f332b = C8.a.k(J9.h.f4468b, new f(this, 0));
    }

    public final void a(Db.a decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        decoder.a().getClass();
        InterfaceC0999d baseClass = this.f331a;
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        TypeIntrinsics.isFunctionOfArity(null, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [T, java.lang.String] */
    @Override // Ab.c
    public final Object deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Db.a decoder2 = decoder.b(getDescriptor());
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        while (true) {
            int iJ = decoder2.j(getDescriptor());
            if (iJ == -1) {
                throw new IllegalArgumentException(("Polymorphic value has not been read for class " + ((String) objectRef.element)).toString());
            }
            if (iJ != 0) {
                if (iJ != 1) {
                    StringBuilder sb2 = new StringBuilder("Invalid index in polymorphic deserialization of ");
                    String str = (String) objectRef.element;
                    if (str == null) {
                        str = "unknown class";
                    }
                    sb2.append(str);
                    sb2.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                    sb2.append(iJ);
                    throw new i(sb2.toString());
                }
                T t10 = objectRef.element;
                if (t10 == 0) {
                    throw new IllegalArgumentException("Cannot read polymorphic value before its type token");
                }
                objectRef.element = t10;
                Intrinsics.checkNotNullParameter(this, "<this>");
                Intrinsics.checkNotNullParameter(decoder2, "decoder");
                a(decoder2);
                X.i((String) t10, this.f331a);
                throw null;
            }
            objectRef.element = decoder2.x(getDescriptor(), iJ);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    @Override // Ab.c
    public final Cb.g getDescriptor() {
        return (Cb.g) this.f332b.getValue();
    }

    @Override // Ab.c
    public final void serialize(Db.d encoder, Object value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        J4.i.f(this, encoder, value);
        throw null;
    }

    public final String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + this.f331a + ')';
    }
}
