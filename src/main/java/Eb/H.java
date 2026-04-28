package Eb;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class H extends Z {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f2444l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(String name, I generatedSerializer) {
        super(name, generatedSerializer, 1);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(generatedSerializer, "generatedSerializer");
        this.f2444l = true;
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [J9.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v2, types: [J9.g, java.lang.Object] */
    @Override // Eb.Z
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof H) {
            Cb.g gVar = (Cb.g) obj;
            if (Intrinsics.areEqual(this.f2475a, gVar.h())) {
                H h9 = (H) obj;
                if (h9.f2444l && Arrays.equals((Cb.g[]) this.j.getValue(), (Cb.g[]) h9.j.getValue())) {
                    int iD = gVar.d();
                    int i7 = this.f2477c;
                    if (i7 == iD) {
                        for (int i9 = 0; i9 < i7; i9++) {
                            if (Intrinsics.areEqual(g(i9).h(), gVar.g(i9).h()) && Intrinsics.areEqual(g(i9).getKind(), gVar.g(i9).getKind())) {
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // Eb.Z
    public final int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // Eb.Z, Cb.g
    public final boolean isInline() {
        return this.f2444l;
    }
}
