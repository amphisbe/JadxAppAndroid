package S3;

import A0.p;
import C4.i;
import android.os.Handler;
import android.os.Looper;
import androidx.view.Lifecycle;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import y2.q;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap f7278c = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f7279a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i f7280b;

    public f(Lifecycle lifecycle) {
        p pVar = new p(19, lifecycle, this);
        Handler handler = q.f39287a;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            pVar.run();
        } else {
            q.f39287a.post(pVar);
        }
    }

    public final void a(t8.f popup) {
        Intrinsics.checkNotNullParameter(popup, "popup");
        if (popup.l()) {
            throw new IllegalStateException("此弹窗已经在显示中了");
        }
        ArrayList arrayList = this.f7279a;
        if (arrayList.contains(popup)) {
            return;
        }
        arrayList.add(popup);
        t8.f fVar = (t8.f) arrayList.get(0);
        if (fVar.l()) {
            return;
        }
        fVar.q();
    }

    public final void b(t8.f fVar) {
        i iVar;
        ArrayList arrayList = this.f7279a;
        TypeIntrinsics.asMutableCollection(arrayList).remove(fVar);
        if (!arrayList.isEmpty() || (iVar = this.f7280b) == null) {
            return;
        }
        iVar.invoke();
    }

    public final void c(t8.f fVar) {
        b(fVar);
        for (t8.f fVar2 : this.f7279a) {
            if (!fVar2.l()) {
                fVar2.q();
                return;
            }
        }
    }
}
