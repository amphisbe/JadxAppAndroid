package b2;

import android.content.ComponentName;
import android.content.Context;
import m.AbstractC3879d;

/* JADX INFO: renamed from: b2.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0842g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f10502a = androidx.work.r.e("PackageManagerHelper");

    public static void a(Context context, Class cls, boolean z3) {
        String str = f10502a;
        try {
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z3 ? 1 : 2, 1);
            androidx.work.r.c().a(str, cls.getName() + " " + (z3 ? "enabled" : "disabled"), new Throwable[0]);
        } catch (Exception e2) {
            androidx.work.r.c().a(str, AbstractC3879d.n(cls.getName(), " could not be ", z3 ? "enabled" : "disabled"), e2);
        }
    }
}
