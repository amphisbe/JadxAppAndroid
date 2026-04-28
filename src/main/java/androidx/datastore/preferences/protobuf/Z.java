package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0743u f9780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f9782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9783d;

    public Z(AbstractC0743u abstractC0743u, String str, Object[] objArr) {
        this.f9780a = abstractC0743u;
        this.f9781b = str;
        this.f9782c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f9783d = cCharAt;
            return;
        }
        int i7 = cCharAt & 8191;
        int i9 = 1;
        int i10 = 13;
        while (true) {
            int i11 = i9 + 1;
            char cCharAt2 = str.charAt(i9);
            if (cCharAt2 < 55296) {
                this.f9783d = i7 | (cCharAt2 << i10);
                return;
            } else {
                i7 |= (cCharAt2 & 8191) << i10;
                i10 += 13;
                i9 = i11;
            }
        }
    }

    public final AbstractC0724a a() {
        return this.f9780a;
    }

    public final Object[] b() {
        return this.f9782c;
    }

    public final String c() {
        return this.f9781b;
    }

    public final int d() {
        return (this.f9783d & 1) == 1 ? 1 : 2;
    }
}
