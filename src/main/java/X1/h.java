package x1;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.view.InputEvent;
import kotlin.jvm.internal.Intrinsics;
import v1.C4512a;
import z1.C4739b;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public static final g a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb2 = new StringBuilder("AdServicesInfo.version=");
        int i7 = Build.VERSION.SDK_INT;
        C4512a c4512a = C4512a.f38069a;
        sb2.append(i7 >= 30 ? c4512a.a() : 0);
        Log.d("MeasurementManager", sb2.toString());
        C4739b c4739b = (i7 >= 30 ? c4512a.a() : 0) >= 5 ? new C4739b(context) : null;
        if (c4739b != null) {
            return new g(c4739b);
        }
        return null;
    }

    public abstract j6.c b();

    public abstract j6.c c(Uri uri, InputEvent inputEvent);

    public abstract j6.c d(Uri uri);
}
