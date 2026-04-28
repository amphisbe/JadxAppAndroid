package Va;

import Da.C0387j;
import ka.InterfaceC3803S;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Va.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0633e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fa.f f7985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0387j f7986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Fa.a f7987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC3803S f7988d;

    public C0633e(Fa.f nameResolver, C0387j classProto, Fa.a metadataVersion, InterfaceC3803S sourceElement) {
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(classProto, "classProto");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        Intrinsics.checkNotNullParameter(sourceElement, "sourceElement");
        this.f7985a = nameResolver;
        this.f7986b = classProto;
        this.f7987c = metadataVersion;
        this.f7988d = sourceElement;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0633e)) {
            return false;
        }
        C0633e c0633e = (C0633e) obj;
        return Intrinsics.areEqual(this.f7985a, c0633e.f7985a) && Intrinsics.areEqual(this.f7986b, c0633e.f7986b) && Intrinsics.areEqual(this.f7987c, c0633e.f7987c) && Intrinsics.areEqual(this.f7988d, c0633e.f7988d);
    }

    public final int hashCode() {
        return this.f7988d.hashCode() + ((this.f7987c.hashCode() + ((this.f7986b.hashCode() + (this.f7985a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ClassData(nameResolver=" + this.f7985a + ", classProto=" + this.f7986b + ", metadataVersion=" + this.f7987c + ", sourceElement=" + this.f7988d + ')';
    }
}
