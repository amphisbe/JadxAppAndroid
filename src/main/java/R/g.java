package r;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f36555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36558d;

    public g() {
        int iHighestOneBit = Integer.bitCount(8) != 1 ? Integer.highestOneBit(7) << 1 : 8;
        this.f36558d = iHighestOneBit - 1;
        this.f36555a = new int[iHighestOneBit];
    }

    public final void a(int i7) {
        int[] iArr = this.f36555a;
        int i9 = this.f36557c;
        iArr[i9] = i7;
        int i10 = this.f36558d & (i9 + 1);
        this.f36557c = i10;
        int i11 = this.f36556b;
        if (i10 == i11) {
            int length = iArr.length;
            int i12 = length - i11;
            int i13 = length << 1;
            if (i13 < 0) {
                throw new RuntimeException("Max array capacity exceeded");
            }
            int[] iArr2 = new int[i13];
            System.arraycopy(iArr, i11, iArr2, 0, i12);
            System.arraycopy(this.f36555a, 0, iArr2, i12, this.f36556b);
            this.f36555a = iArr2;
            this.f36556b = 0;
            this.f36557c = length;
            this.f36558d = i13 - 1;
        }
    }
}
