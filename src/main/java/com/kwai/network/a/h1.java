package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class h1 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f22225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f22226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f22227d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f22228e;

    public h1() {
        a();
    }

    public h1 a() {
        this.f22224a = 0;
        this.f22225b = "";
        this.f22226c = C3140g.f22106a;
        this.f22227d = 0L;
        this.f22228e = 0L;
        return this;
    }

    @Override // com.kwai.network.a.AbstractC3138e
    public AbstractC3138e a(C3134a c3134a) throws C3136c {
        while (true) {
            int iJ = c3134a.j();
            if (iJ == 0) {
                break;
            }
            if (iJ == 8) {
                this.f22224a = c3134a.g();
            } else if (iJ == 18) {
                this.f22225b = c3134a.i();
            } else if (iJ == 24) {
                int iA = C3140g.a(c3134a, 24);
                int[] iArr = this.f22226c;
                int length = iArr == null ? 0 : iArr.length;
                int i7 = iA + length;
                int[] iArr2 = new int[i7];
                if (length != 0) {
                    System.arraycopy(iArr, 0, iArr2, 0, length);
                }
                while (length < i7 - 1) {
                    iArr2[length] = c3134a.g();
                    c3134a.j();
                    length++;
                }
                iArr2[length] = c3134a.g();
                this.f22226c = iArr2;
            } else if (iJ == 26) {
                int iB = c3134a.b(c3134a.g());
                int iB2 = c3134a.b();
                int i9 = 0;
                while (c3134a.a() > 0) {
                    c3134a.g();
                    i9++;
                }
                c3134a.e(iB2);
                int[] iArr3 = this.f22226c;
                int length2 = iArr3 == null ? 0 : iArr3.length;
                int i10 = i9 + length2;
                int[] iArr4 = new int[i10];
                if (length2 != 0) {
                    System.arraycopy(iArr3, 0, iArr4, 0, length2);
                }
                while (length2 < i10) {
                    iArr4[length2] = c3134a.g();
                    length2++;
                }
                this.f22226c = iArr4;
                c3134a.f21705g = iB;
                c3134a.k();
            } else if (iJ == 32) {
                this.f22227d = c3134a.h();
            } else if (iJ == 40) {
                this.f22228e = c3134a.h();
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
