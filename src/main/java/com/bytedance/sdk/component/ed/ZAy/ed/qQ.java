package com.bytedance.sdk.component.ed.ZAy.ed;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class qQ extends pc {
    final transient int[] CjQ;
    final transient byte[][] qQ;

    public qQ(ZAy zAy, int i7) {
        super(null);
        JEb.ZAy(zAy.ed, 0L, i7);
        ys ysVar = zAy.ZAy;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i10 < i7) {
            int i12 = ysVar.JXf;
            int i13 = ysVar.ed;
            if (i12 == i13) {
                throw new AssertionError("s.limit == s.pos");
            }
            i10 += i12 - i13;
            i11++;
            ysVar = ysVar.HFI;
        }
        this.qQ = new byte[i11][];
        this.CjQ = new int[i11 * 2];
        ys ysVar2 = zAy.ZAy;
        int i14 = 0;
        while (i9 < i7) {
            byte[][] bArr = this.qQ;
            bArr[i14] = ysVar2.ZAy;
            int i15 = ysVar2.JXf;
            int i16 = ysVar2.ed;
            int i17 = (i15 - i16) + i9;
            i9 = i17 > i7 ? i7 : i17;
            int[] iArr = this.CjQ;
            iArr[i14] = i9;
            iArr[bArr.length + i14] = i16;
            ysVar2.f18243pc = true;
            i14++;
            ysVar2 = ysVar2.HFI;
        }
    }

    private pc ys() {
        return new pc(pc());
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.ed.pc
    public int JXf() {
        return this.CjQ[this.qQ.length - 1];
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.ed.pc
    public String ZAy() {
        return ys().ZAy();
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.ed.pc
    public String ed() {
        return ys().ed();
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.ed.pc
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof pc) {
            pc pcVar = (pc) obj;
            if (pcVar.JXf() == JXf() && ZAy(0, pcVar, 0, JXf())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.ed.pc
    public int hashCode() {
        int i7 = this.ys;
        if (i7 != 0) {
            return i7;
        }
        int length = this.qQ.length;
        int i9 = 0;
        int i10 = 1;
        int i11 = 0;
        while (i9 < length) {
            byte[] bArr = this.qQ[i9];
            int[] iArr = this.CjQ;
            int i12 = iArr[length + i9];
            int i13 = iArr[i9];
            int i14 = (i13 - i11) + i12;
            while (i12 < i14) {
                i10 = (i10 * 31) + bArr[i12];
                i12++;
            }
            i9++;
            i11 = i13;
        }
        this.ys = i10;
        return i10;
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.ed.pc
    public byte[] pc() {
        int[] iArr = this.CjQ;
        byte[][] bArr = this.qQ;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i7 = 0;
        int i9 = 0;
        while (i7 < length) {
            int[] iArr2 = this.CjQ;
            int i10 = iArr2[length + i7];
            int i11 = iArr2[i7];
            System.arraycopy(this.qQ[i7], i10, bArr2, i9, i11 - i9);
            i7++;
            i9 = i11;
        }
        return bArr2;
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.ed.pc
    public String toString() {
        return ys().toString();
    }

    private int ed(int i7) {
        int iBinarySearch = Arrays.binarySearch(this.CjQ, 0, this.qQ.length, i7 + 1);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.ed.pc
    public pc ZAy(int i7, int i9) {
        return ys().ZAy(i7, i9);
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.ed.pc
    public byte ZAy(int i7) {
        JEb.ZAy(this.CjQ[this.qQ.length - 1], i7, 1L);
        int iEd = ed(i7);
        int i9 = iEd == 0 ? 0 : this.CjQ[iEd - 1];
        int[] iArr = this.CjQ;
        byte[][] bArr = this.qQ;
        return bArr[iEd][(i7 - i9) + iArr[bArr.length + iEd]];
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.ed.pc
    public boolean ZAy(int i7, pc pcVar, int i9, int i10) {
        if (i7 < 0 || i7 > JXf() - i10) {
            return false;
        }
        int iEd = ed(i7);
        while (i10 > 0) {
            int i11 = iEd == 0 ? 0 : this.CjQ[iEd - 1];
            int iMin = Math.min(i10, ((this.CjQ[iEd] - i11) + i11) - i7);
            int[] iArr = this.CjQ;
            byte[][] bArr = this.qQ;
            if (!pcVar.ZAy(i9, bArr[iEd], (i7 - i11) + iArr[bArr.length + iEd], iMin)) {
                return false;
            }
            i7 += iMin;
            i9 += iMin;
            i10 -= iMin;
            iEd++;
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.ed.pc
    public boolean ZAy(int i7, byte[] bArr, int i9, int i10) {
        if (i7 < 0 || i7 > JXf() - i10 || i9 < 0 || i9 > bArr.length - i10) {
            return false;
        }
        int iEd = ed(i7);
        while (i10 > 0) {
            int i11 = iEd == 0 ? 0 : this.CjQ[iEd - 1];
            int iMin = Math.min(i10, ((this.CjQ[iEd] - i11) + i11) - i7);
            int[] iArr = this.CjQ;
            byte[][] bArr2 = this.qQ;
            if (!JEb.ZAy(bArr2[iEd], (i7 - i11) + iArr[bArr2.length + iEd], bArr, i9, iMin)) {
                return false;
            }
            i7 += iMin;
            i9 += iMin;
            i10 -= iMin;
            iEd++;
        }
        return true;
    }
}
