package P6;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TaskCompletionSource f6372a;

    public h(TaskCompletionSource taskCompletionSource) {
        this.f6372a = taskCompletionSource;
    }

    @Override // P6.j
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // P6.j
    public final boolean b(Q6.a aVar) {
        int i7 = aVar.f6710b;
        if (i7 != 3 && i7 != 4 && i7 != 5) {
            return false;
        }
        this.f6372a.trySetResult(aVar.f6709a);
        return true;
    }
}
