package A0;

import android.os.Handler;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class w implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayList f72b = new ArrayList(50);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f73a;

    public w(Handler handler) {
        this.f73a = handler;
    }

    public static v b() {
        v vVar;
        ArrayList arrayList = f72b;
        synchronized (arrayList) {
            try {
                vVar = arrayList.isEmpty() ? new v() : (v) arrayList.remove(arrayList.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return vVar;
    }

    public final v a(int i7, Object obj) {
        v vVarB = b();
        vVarB.f71a = this.f73a.obtainMessage(i7, obj);
        return vVarB;
    }

    public final boolean c(int i7) {
        return this.f73a.sendEmptyMessage(i7);
    }
}
