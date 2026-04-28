package O2;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6082b;

    public /* synthetic */ f(Object obj, int i7) {
        this.f6081a = i7;
        this.f6082b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f6081a) {
            case 0:
                int i7 = message.what;
                g gVar = (g) this.f6082b;
                if (i7 == 1) {
                    gVar.b((d) message.obj);
                    return true;
                }
                if (i7 == 2) {
                    gVar.f6086d.i((d) message.obj);
                }
                return false;
            default:
                if (message.what != 0) {
                    return false;
                }
                Y1.h hVar = (Y1.h) this.f6082b;
                b6.i iVar = (b6.i) message.obj;
                synchronized (hVar.f8618b) {
                    if (((b6.i) hVar.f8620d) == iVar || ((b6.i) hVar.f8621e) == iVar) {
                        hVar.f(iVar, 2);
                    }
                    break;
                }
                return true;
        }
    }
}
