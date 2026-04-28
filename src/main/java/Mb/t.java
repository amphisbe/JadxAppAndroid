package mb;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends K9.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CharSequence f34559b;

    public t(CharSequence charSequence) {
        this.f34559b = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f34558a < this.f34559b.length();
    }

    @Override // K9.o
    public final char nextChar() {
        int i7 = this.f34558a;
        this.f34558a = i7 + 1;
        return this.f34559b.charAt(i7);
    }
}
