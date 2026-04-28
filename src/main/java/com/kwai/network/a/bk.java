package com.kwai.network.a;

import androidx.annotation.NonNull;
import com.kwai.network.a.qj;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class bk extends gk<aj> {
    public bk(@NonNull qj.b<aj> bVar) {
        super(bVar);
    }

    @Override // com.kwai.network.a.qj
    public void a(int i7, int i9) {
        int i10;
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
        int i11 = cjVar.f21891c;
        int i12 = cjVar.f21890b;
        njVar.f22859a = i11 + i12;
        int i13 = cjVar.f21889a;
        int i14 = cjVar.f21892d;
        njVar.f22860b = i13 + i14;
        int i15 = (iB - i11) - i12;
        int i16 = (iB2 - i13) - i14;
        Iterator<qj<?>> it = this.f22096i.f23849a.iterator();
        int i17 = 0;
        int i18 = 0;
        int iMax = 0;
        int i19 = 0;
        while (it.hasNext()) {
            qj<?> next = it.next();
            fj fjVar = next.f23119c.f23130f;
            Iterator<qj<?>> it2 = it;
            int i20 = fjVar.f22088b;
            if (i20 > 0) {
                i17 += i20;
                fjVar.f22092f = -1;
                cj cjVar2 = fjVar.f22089c;
                i18 += cjVar2.f21891c + cjVar2.f21890b;
            } else {
                cj cjVar3 = fjVar.f22089c;
                next.a(i15 - (cjVar3.f21891c + cjVar3.f21890b), i16 - (cjVar3.f21889a + cjVar3.f21892d));
                nj njVar2 = next.f23118b;
                int i21 = njVar2.f22859a;
                cj cjVar4 = next.f23119c.f23130f.f22089c;
                int i22 = i21 + cjVar4.f21891c + cjVar4.f21890b;
                i15 -= i22;
                i19 += i22;
                iMax = Math.max(iMax, njVar2.f22860b + cjVar4.f21889a + cjVar4.f21892d);
            }
            it = it2;
        }
        if (i17 > 0) {
            int i23 = i15 - i18;
            for (qj<?> qjVar : this.f22096i.f23849a) {
                fj fjVar2 = qjVar.f23119c.f23130f;
                int i24 = fjVar2.f22088b;
                cj cjVar5 = fjVar2.f22089c;
                int i25 = cjVar5.f21889a + cjVar5.f21892d;
                if (i24 > 0) {
                    float f5 = ((i23 * 1.0f) * i24) / i17;
                    i10 = i17;
                    qjVar.a((int) Math.floor(f5), i16 - i25);
                    nj njVar3 = qjVar.f23118b;
                    int i26 = njVar3.f22859a;
                    cj cjVar6 = qjVar.f23119c.f23130f.f22089c;
                    int i27 = i26 + cjVar6.f21891c + cjVar6.f21890b + i19;
                    iMax = Math.max(iMax, njVar3.f22860b + cjVar6.f21889a + cjVar6.f21892d);
                    i19 = i27;
                } else {
                    i10 = i17;
                }
                i17 = i10;
            }
        }
        if (zB) {
            this.f23118b.f22859a = iB;
        } else {
            nj njVar4 = this.f23118b;
            int i28 = njVar4.f22859a + i19;
            njVar4.f22859a = i28;
            njVar4.f22859a = u8.a(this.f23119c.f23130f.f22092f, i28, i7);
        }
        nj njVar5 = this.f23118b;
        if (zB2) {
            njVar5.f22860b = iB2;
            return;
        }
        int i29 = njVar5.f22860b + iMax;
        njVar5.f22860b = i29;
        njVar5.f22860b = u8.a(this.f23119c.f23130f.f22091e, i29, i9);
    }

    @Override // com.kwai.network.a.qj
    public void h() {
        cj cjVar = this.f23119c.f23130f.f22090d;
        int i7 = cjVar.f21891c;
        int i9 = cjVar.f21889a;
        int i10 = this.f23118b.f22859a;
        for (qj<?> qjVar : this.f22095h) {
            cj cjVar2 = qjVar.f23119c.f23130f.f22089c;
            int i11 = i7 + cjVar2.f21891c;
            this.k.put(qjVar, new ij(i11, cjVar2.f21889a + i9));
            i7 = i11 + qjVar.f23118b.f22859a + qjVar.f23119c.f23130f.f22089c.f21890b;
            qjVar.h();
        }
    }

    @Override // com.kwai.network.a.fk
    @NonNull
    public aj k() {
        return new aj();
    }
}
