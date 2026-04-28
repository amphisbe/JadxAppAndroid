package com.kwai.network.a;

import androidx.annotation.NonNull;
import com.kwai.network.a.qj;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class ek extends gk<aj> {
    public ek(@NonNull qj.b<aj> bVar) {
        super(bVar);
    }

    @Override // com.kwai.network.a.qj
    public void a(int i7, int i9) {
        int iB = u8.b(i7, this.f23119c.f23130f.f22094h);
        int iB2 = u8.b(i9, this.f23119c.f23130f.f22093g);
        boolean zB = u8.b(this.f23119c.f23130f.f22092f);
        boolean zB2 = u8.b(this.f23119c.f23130f.f22091e);
        if (zB) {
            iB = u8.a(i7, this.f23119c.f23130f.f22092f);
        }
        if (zB2) {
            iB2 = u8.a(i9, this.f23119c.f23130f.f22091e);
        }
        nj njVar = this.f23118b;
        cj cjVar = this.f23119c.f23130f.f22090d;
        int i10 = cjVar.f21891c;
        int i11 = cjVar.f21890b;
        njVar.f22859a = i10 + i11;
        int i12 = cjVar.f21889a;
        int i13 = cjVar.f21892d;
        njVar.f22860b = i12 + i13;
        int i14 = (iB - i10) - i11;
        int i15 = (iB2 - i12) - i13;
        Iterator<qj<?>> it = this.f22096i.f23849a.iterator();
        int i16 = 0;
        int i17 = 0;
        int iMax = 0;
        int i18 = 0;
        while (it.hasNext()) {
            qj<?> next = it.next();
            fj fjVar = next.f23119c.f23130f;
            Iterator<qj<?>> it2 = it;
            int i19 = fjVar.f22088b;
            if (i19 > 0) {
                i16 += i19;
                fjVar.f22091e = -1;
                cj cjVar2 = fjVar.f22089c;
                i17 += cjVar2.f21889a + cjVar2.f21892d;
            } else {
                cj cjVar3 = fjVar.f22089c;
                next.a(i14 - (cjVar3.f21891c + cjVar3.f21890b), i15 - (cjVar3.f21889a + cjVar3.f21892d));
                nj njVar2 = next.f23118b;
                int i20 = njVar2.f22860b;
                cj cjVar4 = next.f23119c.f23130f.f22089c;
                int i21 = i20 + cjVar4.f21889a + cjVar4.f21892d;
                i15 -= i21;
                i18 += i21;
                iMax = Math.max(iMax, njVar2.f22859a + cjVar4.f21891c + cjVar4.f21890b);
            }
            it = it2;
        }
        if (i16 > 0) {
            int i22 = i15 - i17;
            for (qj<?> qjVar : this.f22096i.f23849a) {
                fj fjVar2 = qjVar.f23119c.f23130f;
                int i23 = fjVar2.f22088b;
                cj cjVar5 = fjVar2.f22089c;
                int i24 = cjVar5.f21891c + cjVar5.f21890b;
                if (i23 > 0) {
                    qjVar.a(i14 - i24, (int) Math.floor(((i22 * 1.0f) * i23) / i16));
                    nj njVar3 = qjVar.f23118b;
                    int i25 = njVar3.f22860b;
                    cj cjVar6 = qjVar.f23119c.f23130f.f22089c;
                    int i26 = i25 + cjVar6.f21889a + cjVar6.f21892d + i18;
                    iMax = Math.max(iMax, njVar3.f22859a + cjVar6.f21891c + cjVar6.f21890b);
                    i18 = i26;
                }
            }
        }
        if (zB) {
            this.f23118b.f22859a = iB;
        } else {
            nj njVar4 = this.f23118b;
            int i27 = njVar4.f22859a + iMax;
            njVar4.f22859a = i27;
            njVar4.f22859a = u8.a(this.f23119c.f23130f.f22092f, i27, i7);
        }
        nj njVar5 = this.f23118b;
        if (zB2) {
            njVar5.f22860b = iB2;
            return;
        }
        int i28 = njVar5.f22860b + i18;
        njVar5.f22860b = i28;
        njVar5.f22860b = u8.a(this.f23119c.f23130f.f22091e, i28, i9);
    }

    @Override // com.kwai.network.a.qj
    public void h() {
        cj cjVar = this.f23119c.f23130f.f22090d;
        int i7 = cjVar.f21891c;
        int i9 = cjVar.f21889a;
        int i10 = this.f23118b.f22860b;
        for (qj<?> qjVar : this.f22095h) {
            cj cjVar2 = qjVar.f23119c.f23130f.f22089c;
            int i11 = i9 + cjVar2.f21889a;
            this.k.put(qjVar, new ij(cjVar2.f21891c + i7, i11));
            i9 = i11 + qjVar.f23118b.f22860b + qjVar.f23119c.f23130f.f22089c.f21892d;
            qjVar.h();
        }
    }

    @Override // com.kwai.network.a.fk
    @NonNull
    public aj k() {
        return new aj();
    }
}
