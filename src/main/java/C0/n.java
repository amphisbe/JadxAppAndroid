package C0;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class n implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f697b;

    public n(Context context, p pVar) {
        this.f696a = context.getApplicationContext();
        this.f697b = pVar;
    }

    @Override // C0.i
    public final j createDataSource() {
        return new o(this.f696a, this.f697b.createDataSource());
    }
}
