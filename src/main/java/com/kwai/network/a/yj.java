package com.kwai.network.a;

import androidx.annotation.NonNull;
import com.kwai.network.a.qj;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class yj extends gk<aj> {
    public yj(@NonNull qj.b<aj> bVar) {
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
        int iMax = 0;
        int iMax2 = 0;
        for (qj<?> qjVar : this.f22096i.f23849a) {
            cj cjVar2 = qjVar.f23119c.f23130f.f22089c;
            qjVar.a(i14 - (cjVar2.f21891c + cjVar2.f21890b), i15 - (cjVar2.f21889a + cjVar2.f21892d));
            int i16 = qjVar.f23118b.f22859a;
            cj cjVar3 = qjVar.f23119c.f23130f.f22089c;
            iMax2 = Math.max(iMax2, i16 + cjVar3.f21891c + cjVar3.f21890b);
            int i17 = qjVar.f23118b.f22860b;
            cj cjVar4 = qjVar.f23119c.f23130f.f22089c;
            iMax = Math.max(iMax, i17 + cjVar4.f21889a + cjVar4.f21892d);
        }
        if (zB) {
            this.f23118b.f22859a = iB;
        } else {
            nj njVar2 = this.f23118b;
            int i18 = njVar2.f22859a + iMax2;
            njVar2.f22859a = i18;
            njVar2.f22859a = u8.a(this.f23119c.f23130f.f22092f, i18, i7);
        }
        nj njVar3 = this.f23118b;
        if (zB2) {
            njVar3.f22860b = iB2;
            return;
        }
        int i19 = njVar3.f22860b + iMax;
        njVar3.f22860b = i19;
        njVar3.f22860b = u8.a(this.f23119c.f23130f.f22091e, i19, i9);
    }

    @Override // com.kwai.network.a.qj
    public void h() {
        cj cjVar = this.f23119c.f23130f.f22090d;
        int i7 = cjVar.f21891c;
        int i9 = cjVar.f21889a;
        for (qj<?> qjVar : this.f22095h) {
            Map<qj<?>, ij> map = this.k;
            cj cjVar2 = qjVar.f23119c.f23130f.f22089c;
            map.put(qjVar, new ij(cjVar2.f21891c + i7, cjVar2.f21889a + i9));
            qjVar.h();
        }
    }

    @Override // com.kwai.network.a.fk
    @NonNull
    public aj k() {
        return new aj();
    }
}
