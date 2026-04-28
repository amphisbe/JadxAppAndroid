package J;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f4165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f4166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ A5.e f4167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4168e;

    public /* synthetic */ c(String str, Context context, A5.e eVar, int i7, int i9) {
        this.f4164a = i9;
        this.f4165b = str;
        this.f4166c = context;
        this.f4167d = eVar;
        this.f4168e = i7;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f4164a) {
            case 0:
                return f.a(this.f4165b, this.f4166c, this.f4167d, this.f4168e);
            default:
                try {
                    return f.a(this.f4165b, this.f4166c, this.f4167d, this.f4168e);
                } catch (Throwable unused) {
                    return new e(-3);
                }
        }
    }
}
