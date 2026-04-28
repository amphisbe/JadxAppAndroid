package com.kwai.network.a;

import androidx.annotation.NonNull;
import com.kwai.network.a.qj;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ck extends gk<aj> {
    public ck(@NonNull qj.b<aj> bVar) {
        super(bVar);
    }

    @Override // com.kwai.network.a.qj
    public void a(int i7, int i9) {
        if (this.f22095h.size() > 1) {
            u8.d((bl) ((yk) this.f23119c.f23132h).a(bl.class), "key = " + this.f23119c.f23131g.f22310a + " SquareLayoutRender can only have one child");
            qj<?> qjVarRemove = this.f22095h.remove(0);
            this.f22095h.clear();
            this.f22095h.add(qjVarRemove);
        }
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
        int iA = u8.a(iB, iB2);
        nj njVar = this.f23118b;
        njVar.f22859a = iA;
        njVar.f22860b = iA;
        cj cjVar = this.f23119c.f23130f.f22090d;
        int i10 = (iA - cjVar.f21891c) - cjVar.f21890b;
        int i11 = (iA - cjVar.f21889a) - cjVar.f21892d;
        for (qj<?> qjVar : this.f22096i.f23849a) {
            fj fjVar = qjVar.f23119c.f23130f;
            cj cjVar2 = fjVar.f22089c;
            int i12 = cjVar2.f21891c + cjVar2.f21890b;
            int i13 = cjVar2.f21889a + cjVar2.f21892d;
            fjVar.f22092f = -1;
            fjVar.f22091e = -1;
            qjVar.a(i10 - i12, i11 - i13);
        }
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
