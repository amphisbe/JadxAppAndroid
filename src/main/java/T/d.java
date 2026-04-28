package T;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import kotlin.jvm.internal.Intrinsics;
import ob.C4155k;

/* JADX INFO: loaded from: classes.dex */
public final class d implements f, OnCompleteListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4155k f7403a;

    public /* synthetic */ d(C4155k c4155k) {
        this.f7403a = c4155k;
    }

    public void a(Object obj) {
        U.b e2 = (U.b) obj;
        Intrinsics.checkNotNullParameter(e2, "e");
        C4155k c4155k = this.f7403a;
        if (c4155k.isActive()) {
            c4155k.resumeWith(I4.d.e(e2));
        }
    }

    public void b(Object obj) {
        m result = (m) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        C4155k c4155k = this.f7403a;
        if (c4155k.isActive()) {
            c4155k.resumeWith(result);
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        Exception exception = task.getException();
        C4155k c4155k = this.f7403a;
        if (exception != null) {
            c4155k.resumeWith(I4.d.e(exception));
        } else if (task.isCanceled()) {
            c4155k.l(null);
        } else {
            c4155k.resumeWith(task.getResult());
        }
    }
}
