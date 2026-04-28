package I2;

import B2.h;
import H2.p;
import H2.q;
import J4.i;
import android.content.Context;
import android.net.Uri;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class e implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f3908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f3909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Class f3910d;

    public e(Context context, q qVar, q qVar2, Class cls) {
        this.f3907a = context.getApplicationContext();
        this.f3908b = qVar;
        this.f3909c = qVar2;
        this.f3910d = cls;
    }

    @Override // H2.q
    public final boolean a(Object obj) {
        return Build.VERSION.SDK_INT >= 29 && i.q((Uri) obj);
    }

    @Override // H2.q
    public final p b(Object obj, int i7, int i9, h hVar) {
        Uri uri = (Uri) obj;
        return new p(new W2.b(uri), new d(this.f3907a, this.f3908b, this.f3909c, uri, i7, i9, hVar, this.f3910d));
    }
}
