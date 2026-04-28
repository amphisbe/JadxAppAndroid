package H0;

import F0.V;
import androidx.media3.common.Player$Listener;
import com.applovin.impl.y3;
import com.ss.ttvideoengine.TTVideoEngineImpl;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f3625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3626c;

    public /* synthetic */ k(int i7, Object obj, boolean z3) {
        this.f3624a = i7;
        this.f3626c = obj;
        this.f3625b = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z3 = this.f3625b;
        Object obj = this.f3626c;
        switch (this.f3624a) {
            case 0:
                l lVar = (l) obj;
                lVar.getClass();
                int i7 = A0.A.f7a;
                V v10 = lVar.f3628b.f2706a;
                if (v10.f2726u != z3) {
                    v10.f2726u = z3;
                    v10.f2714g.onSkipSilenceEnabledChanged(z3);
                    Iterator it = v10.f2713f.iterator();
                    while (it.hasNext()) {
                        ((Player$Listener) it.next()).onSkipSilenceEnabledChanged(v10.f2726u);
                    }
                    break;
                }
                break;
            case 1:
                ((y3) obj).a(z3);
                break;
            default:
                ((TTVideoEngineImpl) obj).lambda$_renderStart$9(z3);
                break;
        }
    }
}
