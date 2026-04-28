package r3;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f36907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f36908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f36909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f36910d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f36907a == fVar.f36907a && this.f36908b == fVar.f36908b && this.f36909c == fVar.f36909c && this.f36910d == fVar.f36910d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final int hashCode() {
        boolean z3 = this.f36907a;
        ?? r02 = z3;
        if (z3) {
            r02 = 1;
        }
        int i7 = r02 * 31;
        boolean z7 = this.f36908b;
        ?? r22 = z7;
        if (z7) {
            r22 = 1;
        }
        int i9 = (i7 + r22) * 31;
        boolean z10 = this.f36909c;
        ?? r23 = z10;
        if (z10) {
            r23 = 1;
        }
        int i10 = (i9 + r23) * 31;
        boolean z11 = this.f36910d;
        return i10 + (z11 ? 1 : z11);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Edge(left=");
        sb2.append(this.f36907a);
        sb2.append(", top=");
        sb2.append(this.f36908b);
        sb2.append(", right=");
        sb2.append(this.f36909c);
        sb2.append(", bottom=");
        return Z1.a.o(sb2, this.f36910d, ')');
    }
}
