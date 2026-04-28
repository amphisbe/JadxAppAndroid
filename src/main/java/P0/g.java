package P0;

import A0.A;
import F0.C0464k;
import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f6203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f6204b;

    public g(h hVar, J0.l lVar) {
        this.f6204b = hVar;
        Handler handlerL = A.l(this);
        this.f6203a = handlerL;
        lVar.p(this, handlerL);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        int i7 = message.arg1;
        int i9 = message.arg2;
        int i10 = A.f7a;
        long j = ((((long) i7) & 4294967295L) << 32) | (4294967295L & ((long) i9));
        h hVar = this.f6204b;
        if (this == hVar.f6241k1) {
            if (j == Long.MAX_VALUE) {
                hVar.f4302w0 = true;
            } else {
                try {
                    hVar.j0(j);
                    hVar.r0();
                    hVar.f4306y0.getClass();
                    hVar.q0();
                    hVar.T(j);
                } catch (C0464k e2) {
                    hVar.f4304x0 = e2;
                }
            }
        }
        return true;
    }
}
