package E;

import android.content.res.Resources;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final android.support.v4.media.session.a f2037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r.j f2038b;

    static {
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 29) {
            f2037a = new k();
        } else if (i7 >= 28) {
            f2037a = new j();
        } else {
            f2037a = new i();
        }
        f2038b = new r.j(16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Typeface a(android.content.Context r16, D.e r17, android.content.res.Resources r18, int r19, java.lang.String r20, int r21, int r22, D.b r23, boolean r24) {
        /*
            Method dump skipped, instruction units count: 443
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: E.h.a(android.content.Context, D.e, android.content.res.Resources, int, java.lang.String, int, int, D.b, boolean):android.graphics.Typeface");
    }

    public static String b(Resources resources, int i7, String str, int i9, int i10) {
        return resources.getResourcePackageName(i7) + '-' + str + '-' + i9 + '-' + i7 + '-' + i10;
    }
}
