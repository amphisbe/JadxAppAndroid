package h6;

/* JADX INFO: loaded from: classes3.dex */
public final class r0 extends W {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object[] f32756i;
    public static final r0 j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f32757d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f32758e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient Object[] f32759f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient int f32760g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient int f32761h;

    static {
        Object[] objArr = new Object[0];
        f32756i = objArr;
        j = new r0(objArr, 0, objArr, 0, 0);
    }

    public r0(Object[] objArr, int i7, Object[] objArr2, int i9, int i10) {
        this.f32757d = objArr;
        this.f32758e = i7;
        this.f32759f = objArr2;
        this.f32760g = i9;
        this.f32761h = i10;
    }

    @Override // h6.F
    public final int c(int i7, Object[] objArr) {
        Object[] objArr2 = this.f32757d;
        int i9 = this.f32761h;
        System.arraycopy(objArr2, 0, objArr, i7, i9);
        return i7 + i9;
    }

    @Override // h6.F, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f32759f;
            if (objArr.length != 0) {
                int iO = AbstractC3622t.o(obj);
                while (true) {
                    int i7 = iO & this.f32760g;
                    Object obj2 = objArr[i7];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iO = i7 + 1;
                }
            }
        }
        return false;
    }

    @Override // h6.F
    public final Object[] g() {
        return this.f32757d;
    }

    @Override // h6.F
    public final int h() {
        return this.f32761h;
    }

    @Override // h6.W, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f32758e;
    }

    @Override // h6.F
    public final int i() {
        return 0;
    }

    @Override // h6.F
    public final boolean j() {
        return false;
    }

    @Override // h6.F
    /* JADX INFO: renamed from: k */
    public final B0 iterator() {
        return b().listIterator(0);
    }

    @Override // h6.W
    public final M o() {
        return M.l(this.f32761h, this.f32757d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f32761h;
    }
}
