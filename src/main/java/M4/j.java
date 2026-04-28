package M4;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.facebook.internal.C3012t;
import com.facebook.internal.r;
import com.facebook.v;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import mb.u;

/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f5681a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f5682b = new AtomicBoolean(false);

    public static final void a() {
        if (Y4.a.b(j.class)) {
            return;
        }
        try {
            if (f5682b.get()) {
                if (f5681a.b()) {
                    C3012t c3012t = C3012t.f19738a;
                    if (C3012t.b(r.IapLoggingLib2)) {
                        d.e(v.a());
                        return;
                    }
                }
                c.b();
            }
        } catch (Throwable th) {
            Y4.a.a(j.class, th);
        }
    }

    public final boolean b() {
        if (Y4.a.b(this)) {
            return false;
        }
        try {
            Context contextA = v.a();
            ApplicationInfo applicationInfo = contextA.getPackageManager().getApplicationInfo(contextA.getPackageName(), 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "context.packageManager.getApplicationInfo(\n              context.packageName, PackageManager.GET_META_DATA)");
            String string = applicationInfo.metaData.getString("com.google.android.play.billingclient.version");
            if (string == null) {
                return false;
            }
            return Integer.parseInt((String) u.d0(string, new String[]{"."}, 3, 2).get(0)) >= 2;
        } catch (Exception unused) {
            return false;
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return false;
        }
    }
}
