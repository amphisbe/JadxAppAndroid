package J4;

import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f4363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4364b;

    public e(View view, String viewMapKey) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(viewMapKey, "viewMapKey");
        this.f4363a = new WeakReference(view);
        this.f4364b = viewMapKey;
    }

    public final View a() {
        WeakReference weakReference = this.f4363a;
        if (weakReference == null) {
            return null;
        }
        return (View) weakReference.get();
    }
}
