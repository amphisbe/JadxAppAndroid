package A5;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f188b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        d dVar = (d) obj;
        int i7 = this.f188b;
        int i9 = dVar.f188b;
        return i7 != i9 ? i7 - i9 : this.f187a - dVar.f187a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Order{order=");
        sb2.append(this.f188b);
        sb2.append(", index=");
        return com.mbridge.msdk.video.bt.component.e.h(sb2, this.f187a, '}');
    }
}
