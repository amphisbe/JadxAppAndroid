package p5;

import android.content.Context;
import d4.C3303a;
import n7.C4039a;
import n7.C4040b;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements q5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3303a f36033b;

    public /* synthetic */ e(C3303a c3303a, int i7) {
        this.f36032a = i7;
        this.f36033b = c3303a;
    }

    @Override // I9.a
    public final Object get() {
        switch (this.f36032a) {
            case 0:
                return new d((Context) this.f36033b.f31009b, new C4040b(), new C4039a());
            default:
                String packageName = ((Context) this.f36033b.f31009b).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
        }
    }
}
