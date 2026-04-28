package com.kwai.network.a;

/* JADX INFO: loaded from: classes3.dex */
public final class l0 extends AbstractC3138e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String[] f22561b;

    public l0() {
        a();
    }

    public l0 a() {
        this.f22560a = 0;
        this.f22561b = C3140g.f22108c;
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
                this.f22560a = c3134a.g();
            } else if (iJ == 18) {
                int iA = C3140g.a(c3134a, 18);
                String[] strArr = this.f22561b;
                int length = strArr == null ? 0 : strArr.length;
                int i7 = iA + length;
                String[] strArr2 = new String[i7];
                if (length != 0) {
                    System.arraycopy(strArr, 0, strArr2, 0, length);
                }
                while (length < i7 - 1) {
                    strArr2[length] = c3134a.i();
                    c3134a.j();
                    length++;
                }
                strArr2[length] = c3134a.i();
                this.f22561b = strArr2;
            } else if (iJ == 24) {
                c3134a.g();
            } else if (!c3134a.f(iJ)) {
                break;
            }
        }
        return this;
    }
}
