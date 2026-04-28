package Ab;

import Eb.X;
import ba.InterfaceC0999d;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0999d f325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Cb.b f327c;

    public b(InterfaceC0999d context, c[] typeArgumentsSerializers) {
        Intrinsics.checkNotNullParameter(context, "serializableClass");
        Intrinsics.checkNotNullParameter(typeArgumentsSerializers, "typeArgumentsSerializers");
        this.f325a = context;
        this.f326b = Yb.d.I(typeArgumentsSerializers);
        Cb.h hVarF = T8.a.f("kotlinx.serialization.ContextualSerializer", Cb.l.f1093c, new Cb.g[0], new a(this, 0));
        Intrinsics.checkNotNullParameter(hVarF, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f327c = new Cb.b(hVarF, context);
    }

    @Override // Ab.c
    public final Object deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Z5.e eVarA = decoder.a();
        List list = this.f326b;
        InterfaceC0999d interfaceC0999d = this.f325a;
        eVarA.u(interfaceC0999d, list);
        X.g(interfaceC0999d);
        throw null;
    }

    @Override // Ab.c
    public final Cb.g getDescriptor() {
        return this.f327c;
    }

    @Override // Ab.c
    public final void serialize(Db.d encoder, Object value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        Z5.e eVarA = encoder.a();
        List list = this.f326b;
        InterfaceC0999d interfaceC0999d = this.f325a;
        eVarA.u(interfaceC0999d, list);
        X.g(interfaceC0999d);
        throw null;
    }
}
