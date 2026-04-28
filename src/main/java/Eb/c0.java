package Eb;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c0 extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0 f2488b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(Ab.c primitiveSerializer) {
        super(primitiveSerializer);
        Intrinsics.checkNotNullParameter(primitiveSerializer, "primitiveSerializer");
        this.f2488b = new b0(primitiveSerializer.getDescriptor());
    }

    @Override // Eb.AbstractC0428a
    public final Object a() {
        return (AbstractC0429a0) g(j());
    }

    @Override // Eb.AbstractC0428a
    public final int b(Object obj) {
        AbstractC0429a0 abstractC0429a0 = (AbstractC0429a0) obj;
        Intrinsics.checkNotNullParameter(abstractC0429a0, "<this>");
        return abstractC0429a0.d();
    }

    @Override // Eb.AbstractC0428a
    public final Iterator c(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // Eb.AbstractC0428a, Ab.c
    public final Object deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return e(decoder);
    }

    @Override // Ab.c
    public final Cb.g getDescriptor() {
        return this.f2488b;
    }

    @Override // Eb.AbstractC0428a
    public final Object h(Object obj) {
        AbstractC0429a0 abstractC0429a0 = (AbstractC0429a0) obj;
        Intrinsics.checkNotNullParameter(abstractC0429a0, "<this>");
        return abstractC0429a0.a();
    }

    @Override // Eb.r
    public final void i(int i7, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((AbstractC0429a0) obj, "<this>");
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    public abstract Object j();

    public abstract void k(Db.b bVar, Object obj, int i7);

    @Override // Eb.r, Ab.c
    public final void serialize(Db.d encoder, Object obj) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        int iD = d(obj);
        b0 b0Var = this.f2488b;
        Db.b bVarC = encoder.C(b0Var, iD);
        k(bVarC, obj, iD);
        bVarC.c(b0Var);
    }
}
