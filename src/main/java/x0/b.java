package X0;

import A0.t;
import A0.u;
import g6.d;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import y0.F;

/* JADX INFO: loaded from: classes.dex */
public final class b extends fc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8279a;

    @Override // fc.a
    public final F k(W0.a aVar, ByteBuffer byteBuffer) {
        switch (this.f8279a) {
            case 0:
                if (byteBuffer.get() == 116) {
                    t tVar = new t(byteBuffer.array(), byteBuffer.limit());
                    int i7 = 12;
                    tVar.q(12);
                    int iF = (tVar.f() + tVar.h(12)) - 4;
                    tVar.q(44);
                    tVar.r(tVar.h(12));
                    tVar.q(16);
                    ArrayList arrayList = new ArrayList();
                    while (tVar.f() < iF) {
                        tVar.q(48);
                        int iH = tVar.h(8);
                        tVar.q(4);
                        int iF2 = tVar.f() + tVar.h(i7);
                        String str = null;
                        String str2 = null;
                        while (tVar.f() < iF2) {
                            int iH2 = tVar.h(8);
                            int iH3 = tVar.h(8);
                            int iF3 = tVar.f() + iH3;
                            if (iH2 == 2) {
                                int iH4 = tVar.h(16);
                                tVar.q(8);
                                if (iH4 == 3) {
                                    while (tVar.f() < iF3) {
                                        int iH5 = tVar.h(8);
                                        Charset charset = d.f32330a;
                                        byte[] bArr = new byte[iH5];
                                        tVar.j(iH5, bArr);
                                        String str3 = new String(bArr, charset);
                                        int iH6 = tVar.h(8);
                                        for (int i9 = 0; i9 < iH6; i9++) {
                                            tVar.r(tVar.h(8));
                                        }
                                        str = str3;
                                    }
                                }
                            } else if (iH2 == 21) {
                                Charset charset2 = d.f32330a;
                                byte[] bArr2 = new byte[iH3];
                                tVar.j(iH3, bArr2);
                                str2 = new String(bArr2, charset2);
                            }
                            tVar.n(iF3 * 8);
                        }
                        tVar.n(iF2 * 8);
                        if (str != null && str2 != null) {
                            arrayList.add(new a(iH, str2.length() != 0 ? str.concat(str2) : new String(str)));
                        }
                        i7 = 12;
                    }
                    if (!arrayList.isEmpty()) {
                        return new F(arrayList);
                    }
                }
                return null;
            default:
                u uVar = new u(byteBuffer.array(), byteBuffer.limit());
                String strK = uVar.k();
                strK.getClass();
                String strK2 = uVar.k();
                strK2.getClass();
                return new F(new Y0.a(strK, strK2, uVar.j(), uVar.j(), Arrays.copyOfRange(uVar.f70c, uVar.f68a, uVar.f69b)));
        }
    }
}
