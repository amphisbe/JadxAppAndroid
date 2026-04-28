package Ja;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class u extends AbstractC0498e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f4572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4573c = 0;

    public u(byte[] bArr) {
        this.f4572b = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0498e) || size() != ((AbstractC0498e) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (obj instanceof u) {
            return s((u) obj, 0, size());
        }
        if (obj instanceof z) {
            return obj.equals(this);
        }
        String strValueOf = String.valueOf(obj.getClass());
        throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(strValueOf.length() + 49), "Has a new type of ByteString been created? Found ", strValueOf));
    }

    @Override // Ja.AbstractC0498e
    public void h(byte[] bArr, int i7, int i9, int i10) {
        System.arraycopy(this.f4572b, i7, bArr, i9, i10);
    }

    public final int hashCode() {
        int iM = this.f4573c;
        if (iM == 0) {
            int size = size();
            iM = m(size, 0, size);
            if (iM == 0) {
                iM = 1;
            }
            this.f4573c = iM;
        }
        return iM;
    }

    @Override // Ja.AbstractC0498e
    public final int i() {
        return 0;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new t(this);
    }

    @Override // Ja.AbstractC0498e
    public final boolean j() {
        return true;
    }

    @Override // Ja.AbstractC0498e
    public final boolean k() {
        byte[] bArr = this.f4572b;
        return D.c(bArr, 0, bArr.length) == 0;
    }

    @Override // Ja.AbstractC0498e
    public final int m(int i7, int i9, int i10) {
        for (int i11 = i9; i11 < i9 + i10; i11++) {
            i7 = (i7 * 31) + this.f4572b[i11];
        }
        return i7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0019, code lost:
    
        if (r0[r9] > (-65)) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x001c, code lost:
    
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x004d, code lost:
    
        if (r0[r9] > (-65)) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0095, code lost:
    
        if (r0[r8] > (-65)) goto L14;
     */
    @Override // Ja.AbstractC0498e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int n(int r8, int r9, int r10) {
        /*
            r7 = this;
            int r10 = r10 + r9
            byte[] r0 = r7.f4572b
            if (r8 == 0) goto L98
            if (r9 < r10) goto L9
            goto L9c
        L9:
            byte r1 = (byte) r8
            r2 = -65
            r3 = -1
            r4 = -32
            if (r1 >= r4) goto L22
            r8 = -62
            if (r1 < r8) goto L1f
            int r8 = r9 + 1
            r9 = r0[r9]
            if (r9 <= r2) goto L1c
            goto L1f
        L1c:
            r9 = r8
            goto L98
        L1f:
            r8 = r3
            goto L9c
        L22:
            r5 = -16
            if (r1 >= r5) goto L50
            int r8 = r8 >> 8
            int r8 = ~r8
            byte r8 = (byte) r8
            if (r8 != 0) goto L3b
            int r8 = r9 + 1
            r9 = r0[r9]
            if (r8 < r10) goto L38
            int r8 = Ja.D.a(r1, r9)
            goto L9c
        L38:
            r6 = r9
            r9 = r8
            r8 = r6
        L3b:
            if (r8 > r2) goto L1f
            r5 = -96
            if (r1 != r4) goto L43
            if (r8 < r5) goto L1f
        L43:
            r4 = -19
            if (r1 != r4) goto L49
            if (r8 >= r5) goto L1f
        L49:
            int r8 = r9 + 1
            r9 = r0[r9]
            if (r9 <= r2) goto L1c
            goto L1f
        L50:
            int r4 = r8 >> 8
            int r4 = ~r4
            byte r4 = (byte) r4
            if (r4 != 0) goto L63
            int r8 = r9 + 1
            r4 = r0[r9]
            if (r8 < r10) goto L61
            int r8 = Ja.D.a(r1, r4)
            goto L9c
        L61:
            r9 = 0
            goto L69
        L63:
            int r8 = r8 >> 16
            byte r8 = (byte) r8
            r6 = r9
            r9 = r8
            r8 = r6
        L69:
            if (r9 != 0) goto L84
            int r9 = r8 + 1
            r8 = r0[r8]
            if (r9 < r10) goto L81
            r9 = -12
            if (r1 > r9) goto L1f
            if (r4 > r2) goto L1f
            if (r8 <= r2) goto L7a
            goto L1f
        L7a:
            int r9 = r4 << 8
            r9 = r9 ^ r1
            int r8 = r8 << 16
            r8 = r8 ^ r9
            goto L9c
        L81:
            r6 = r9
            r9 = r8
            r8 = r6
        L84:
            if (r4 > r2) goto L1f
            int r1 = r1 << 28
            int r4 = r4 + 112
            int r4 = r4 + r1
            int r1 = r4 >> 30
            if (r1 != 0) goto L1f
            if (r9 > r2) goto L1f
            int r9 = r8 + 1
            r8 = r0[r8]
            if (r8 <= r2) goto L98
            goto L1f
        L98:
            int r8 = Ja.D.c(r0, r9, r10)
        L9c:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Ja.u.n(int, int, int):int");
    }

    @Override // Ja.AbstractC0498e
    public final int o() {
        return this.f4573c;
    }

    @Override // Ja.AbstractC0498e
    public final String p() {
        byte[] bArr = this.f4572b;
        return new String(bArr, 0, bArr.length, "UTF-8");
    }

    @Override // Ja.AbstractC0498e
    public final void r(OutputStream outputStream, int i7, int i9) throws IOException {
        outputStream.write(this.f4572b, i7, i9);
    }

    public final boolean s(u uVar, int i7, int i9) {
        byte[] bArr = uVar.f4572b;
        int length = bArr.length;
        byte[] bArr2 = this.f4572b;
        if (i9 > length) {
            int length2 = bArr2.length;
            StringBuilder sb2 = new StringBuilder(40);
            sb2.append("Length too large: ");
            sb2.append(i9);
            sb2.append(length2);
            throw new IllegalArgumentException(sb2.toString());
        }
        int i10 = i7 + i9;
        int length3 = bArr.length;
        byte[] bArr3 = uVar.f4572b;
        if (i10 <= length3) {
            int i11 = 0;
            while (i11 < i9) {
                if (bArr2[i11] != bArr3[i7]) {
                    return false;
                }
                i11++;
                i7++;
            }
            return true;
        }
        int length4 = bArr3.length;
        StringBuilder sb3 = new StringBuilder(59);
        sb3.append("Ran off end of other: ");
        sb3.append(i7);
        sb3.append(", ");
        sb3.append(i9);
        sb3.append(", ");
        sb3.append(length4);
        throw new IllegalArgumentException(sb3.toString());
    }

    @Override // Ja.AbstractC0498e
    public int size() {
        return this.f4572b.length;
    }
}
