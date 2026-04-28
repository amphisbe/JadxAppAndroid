package R0;

import java.util.Collections;
import java.util.List;
import y0.H;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f6893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f6895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f6896d;

    public u(List list, int i7, float f5, String str) {
        this.f6893a = list;
        this.f6894b = i7;
        this.f6895c = f5;
        this.f6896d = str;
    }

    public static u a(A0.u uVar) throws H {
        int i7;
        try {
            uVar.z(21);
            int iO = uVar.o() & 3;
            int iO2 = uVar.o();
            int i9 = uVar.f68a;
            int i10 = 0;
            int i11 = 0;
            for (int i12 = 0; i12 < iO2; i12++) {
                uVar.z(1);
                int iT = uVar.t();
                for (int i13 = 0; i13 < iT; i13++) {
                    int iT2 = uVar.t();
                    i11 += iT2 + 4;
                    uVar.z(iT2);
                }
            }
            uVar.y(i9);
            byte[] bArr = new byte[i11];
            float f5 = 1.0f;
            String strC = null;
            int i14 = 0;
            int i15 = 0;
            while (i14 < iO2) {
                int iO3 = uVar.o() & 127;
                int iT3 = uVar.t();
                int i16 = i10;
                while (i16 < iT3) {
                    int iT4 = uVar.t();
                    System.arraycopy(AbstractC0619b.f6825t, i10, bArr, i15, 4);
                    int i17 = i15 + 4;
                    System.arraycopy(uVar.f70c, uVar.f68a, bArr, i17, iT4);
                    if (iO3 == 33 && i16 == 0) {
                        x xVarO = AbstractC0619b.o(i17, i17 + iT4, bArr);
                        float f10 = xVarO.f6914g;
                        i7 = iO2;
                        strC = A0.b.c(xVarO.f6908a, xVarO.f6909b, xVarO.f6910c, xVarO.f6911d, xVarO.f6912e, xVarO.f6913f);
                        f5 = f10;
                    } else {
                        i7 = iO2;
                    }
                    i15 = i17 + iT4;
                    uVar.z(iT4);
                    i16++;
                    iO2 = i7;
                    i10 = 0;
                }
                i14++;
                i10 = 0;
            }
            return new u(i11 == 0 ? Collections.emptyList() : Collections.singletonList(bArr), iO + 1, f5, strC);
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw H.a("Error parsing HEVC config", e2);
        }
    }
}
