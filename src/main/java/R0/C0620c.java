package R0;

import java.util.ArrayList;
import y0.H;

/* JADX INFO: renamed from: R0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0620c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f6829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f6833e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f6834f;

    public C0620c(ArrayList arrayList, int i7, int i9, int i10, float f5, String str) {
        this.f6829a = arrayList;
        this.f6830b = i7;
        this.f6831c = i9;
        this.f6832d = i10;
        this.f6833e = f5;
        this.f6834f = str;
    }

    public static C0620c a(A0.u uVar) throws H {
        byte[] bArr;
        int i7;
        int i9;
        float f5;
        String str;
        try {
            uVar.z(4);
            int iO = (uVar.o() & 3) + 1;
            if (iO == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iO2 = uVar.o() & 31;
            int i10 = 0;
            while (true) {
                bArr = A0.b.f20a;
                if (i10 >= iO2) {
                    break;
                }
                int iT = uVar.t();
                int i11 = uVar.f68a;
                uVar.z(iT);
                byte[] bArr2 = uVar.f70c;
                byte[] bArr3 = new byte[iT + 4];
                System.arraycopy(bArr, 0, bArr3, 0, 4);
                System.arraycopy(bArr2, i11, bArr3, 4, iT);
                arrayList.add(bArr3);
                i10++;
            }
            int iO3 = uVar.o();
            for (int i12 = 0; i12 < iO3; i12++) {
                int iT2 = uVar.t();
                int i13 = uVar.f68a;
                uVar.z(iT2);
                byte[] bArr4 = uVar.f70c;
                byte[] bArr5 = new byte[iT2 + 4];
                System.arraycopy(bArr, 0, bArr5, 0, 4);
                System.arraycopy(bArr4, i13, bArr5, 4, iT2);
                arrayList.add(bArr5);
            }
            if (iO2 > 0) {
                z zVarQ = AbstractC0619b.q(iO, ((byte[]) arrayList.get(0)).length, (byte[]) arrayList.get(0));
                int i14 = zVarQ.f6921e;
                int i15 = zVarQ.f6922f;
                float f10 = zVarQ.f6923g;
                str = String.format("avc1.%02X%02X%02X", Integer.valueOf(zVarQ.f6917a), Integer.valueOf(zVarQ.f6918b), Integer.valueOf(zVarQ.f6919c));
                i7 = i14;
                i9 = i15;
                f5 = f10;
            } else {
                i7 = -1;
                i9 = -1;
                f5 = 1.0f;
                str = null;
            }
            return new C0620c(arrayList, iO, i7, i9, f5, str);
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw H.a("Error parsing AVC config", e2);
        }
    }
}
