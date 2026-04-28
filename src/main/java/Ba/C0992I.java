package ba;

import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ba.I, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0992I implements TypeVariable, Type {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0985B f11842a;

    public C0992I(InterfaceC0985B typeParameter) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        this.f11842a = typeParameter;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof TypeVariable) || !Intrinsics.areEqual(this.f11842a.getName(), ((TypeVariable) obj).getName())) {
            return false;
        }
        getGenericDeclaration();
        throw null;
    }

    @Override // java.lang.reflect.TypeVariable
    public final Type[] getBounds() {
        List upperBounds = this.f11842a.getUpperBounds();
        ArrayList arrayList = new ArrayList(K9.q.k0(upperBounds, 10));
        Iterator it = upperBounds.iterator();
        while (it.hasNext()) {
            arrayList.add(S3.b.m((InterfaceC0984A) it.next(), true));
        }
        return (Type[]) arrayList.toArray(new Type[0]);
    }

    @Override // java.lang.reflect.TypeVariable
    public final GenericDeclaration getGenericDeclaration() {
        throw new J9.i(Z1.a.l("An operation is not implemented: ", "getGenericDeclaration() is not yet supported for type variables created from KType: " + this.f11842a));
    }

    @Override // java.lang.reflect.TypeVariable
    public final String getName() {
        return this.f11842a.getName();
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        return this.f11842a.getName();
    }

    public final int hashCode() {
        this.f11842a.getName().hashCode();
        getGenericDeclaration();
        throw null;
    }

    public final String toString() {
        return this.f11842a.getName();
    }
}
