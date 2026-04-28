package L1;

import a5.AbstractC0702b;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public E.g[] f5269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f5270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5271c;

    public k() {
        this.f5269a = null;
        this.f5271c = 0;
    }

    public E.g[] getPathData() {
        return this.f5269a;
    }

    public String getPathName() {
        return this.f5270b;
    }

    public void setPathData(E.g[] gVarArr) {
        E.g[] gVarArr2 = this.f5269a;
        boolean z3 = false;
        if (gVarArr2 != null && gVarArr != null && gVarArr2.length == gVarArr.length) {
            int i7 = 0;
            while (true) {
                if (i7 >= gVarArr2.length) {
                    z3 = true;
                    break;
                }
                E.g gVar = gVarArr2[i7];
                char c5 = gVar.f2035a;
                E.g gVar2 = gVarArr[i7];
                if (c5 != gVar2.f2035a || gVar.f2036b.length != gVar2.f2036b.length) {
                    break;
                } else {
                    i7++;
                }
            }
        }
        if (!z3) {
            this.f5269a = AbstractC0702b.n(gVarArr);
            return;
        }
        E.g[] gVarArr3 = this.f5269a;
        for (int i9 = 0; i9 < gVarArr.length; i9++) {
            gVarArr3[i9].f2035a = gVarArr[i9].f2035a;
            int i10 = 0;
            while (true) {
                float[] fArr = gVarArr[i9].f2036b;
                if (i10 < fArr.length) {
                    gVarArr3[i9].f2036b[i10] = fArr[i10];
                    i10++;
                }
            }
        }
    }

    public k(k kVar) {
        this.f5269a = null;
        this.f5271c = 0;
        this.f5270b = kVar.f5270b;
        this.f5269a = AbstractC0702b.n(kVar.f5269a);
    }
}
