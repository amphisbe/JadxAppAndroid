package J0;

import g1.InterfaceC3502d;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class j implements InterfaceC3502d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4228d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4225a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4226b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4227c = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f4229e = new int[16];

    public j() {
        this.f4228d = r0.length - 1;
    }

    @Override // g1.InterfaceC3502d
    public int a() {
        return -1;
    }

    public void b(int i7) {
        int i9 = this.f4227c;
        int[] iArr = (int[]) this.f4229e;
        if (i9 == iArr.length) {
            int length = iArr.length << 1;
            if (length < 0) {
                throw new IllegalStateException();
            }
            int[] iArr2 = new int[length];
            int length2 = iArr.length;
            int i10 = this.f4225a;
            int i11 = length2 - i10;
            System.arraycopy(iArr, i10, iArr2, 0, i11);
            System.arraycopy((int[]) this.f4229e, 0, iArr2, i11, i10);
            this.f4225a = 0;
            this.f4226b = this.f4227c - 1;
            this.f4229e = iArr2;
            this.f4228d = length - 1;
        }
        int i12 = (this.f4226b + 1) & this.f4228d;
        this.f4226b = i12;
        ((int[]) this.f4229e)[i12] = i7;
        this.f4227c++;
    }

    public int c() {
        int i7 = this.f4227c;
        if (i7 == 0) {
            throw new NoSuchElementException();
        }
        int[] iArr = (int[]) this.f4229e;
        int i9 = this.f4225a;
        int i10 = iArr[i9];
        this.f4225a = (i9 + 1) & this.f4228d;
        this.f4227c = i7 - 1;
        return i10;
    }

    @Override // g1.InterfaceC3502d
    public int getSampleCount() {
        return this.f4225a;
    }

    @Override // g1.InterfaceC3502d
    public int readNextSampleSize() {
        A0.u uVar = (A0.u) this.f4229e;
        int i7 = this.f4226b;
        if (i7 == 8) {
            return uVar.o();
        }
        if (i7 == 16) {
            return uVar.t();
        }
        int i9 = this.f4227c;
        this.f4227c = i9 + 1;
        if (i9 % 2 != 0) {
            return this.f4228d & 15;
        }
        int iO = uVar.o();
        this.f4228d = iO;
        return (iO & 240) >> 4;
    }
}
