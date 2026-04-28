package ta;

import com.applovin.impl.N;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: renamed from: ta.D, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4450D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ia.f f37521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f37523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f37524e;

    public C4450D(String internalName, Ia.f name, String parameters, String returnType) {
        Intrinsics.checkNotNullParameter(internalName, "classInternalName");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        this.f37520a = internalName;
        this.f37521b = name;
        this.f37522c = parameters;
        this.f37523d = returnType;
        String jvmDescriptor = name + '(' + parameters + ')' + returnType;
        Intrinsics.checkNotNullParameter(internalName, "internalName");
        Intrinsics.checkNotNullParameter(jvmDescriptor, "jvmDescriptor");
        this.f37524e = internalName + '.' + jvmDescriptor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4450D)) {
            return false;
        }
        C4450D c4450d = (C4450D) obj;
        return Intrinsics.areEqual(this.f37520a, c4450d.f37520a) && Intrinsics.areEqual(this.f37521b, c4450d.f37521b) && Intrinsics.areEqual(this.f37522c, c4450d.f37522c) && Intrinsics.areEqual(this.f37523d, c4450d.f37523d);
    }

    public final int hashCode() {
        return this.f37523d.hashCode() + AbstractC3879d.f((this.f37521b.hashCode() + (this.f37520a.hashCode() * 31)) * 31, 31, this.f37522c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NameAndSignature(classInternalName=");
        sb2.append(this.f37520a);
        sb2.append(", name=");
        sb2.append(this.f37521b);
        sb2.append(", parameters=");
        sb2.append(this.f37522c);
        sb2.append(", returnType=");
        return N.n(sb2, this.f37523d, ')');
    }
}
