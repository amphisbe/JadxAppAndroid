package P6;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f6370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TaskCompletionSource f6371b;

    public g(k kVar, TaskCompletionSource taskCompletionSource) {
        this.f6370a = kVar;
        this.f6371b = taskCompletionSource;
    }

    @Override // P6.j
    public final boolean a(Exception exc) {
        this.f6371b.trySetException(exc);
        return true;
    }

    @Override // P6.j
    public final boolean b(Q6.a aVar) {
        if (aVar.f6710b != 4 || this.f6370a.a(aVar)) {
            return false;
        }
        String str = aVar.f6711c;
        if (str == null) {
            throw new NullPointerException("Null token");
        }
        this.f6371b.setResult(new a(str, aVar.f6713e, aVar.f6714f));
        return true;
    }
}
