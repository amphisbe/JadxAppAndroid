package o2;

import Pb.D;
import Pb.Q;
import android.graphics.Bitmap;
import com.mbridge.msdk.foundation.download.Command;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;
import mb.u;
import u2.g;

/* JADX INFO: renamed from: o2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4100c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q f35368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4099b f35369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Date f35370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f35371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Date f35372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f35373f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Date f35374g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f35375h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f35376i;
    public final String j;
    public final int k;

    public C4100c(Q q10, C4099b c4099b) {
        int i7;
        this.f35368a = q10;
        this.f35369b = c4099b;
        this.k = -1;
        if (c4099b != null) {
            this.f35375h = c4099b.f35364c;
            this.f35376i = c4099b.f35365d;
            D d9 = c4099b.f35367f;
            int size = d9.size();
            for (int i9 = 0; i9 < size; i9++) {
                String strG = d9.g(i9);
                if (u.J(strG, "Date")) {
                    Intrinsics.checkNotNullParameter("Date", "name");
                    String strB = d9.b("Date");
                    this.f35370c = strB != null ? Ub.d.a(strB) : null;
                    this.f35371d = d9.j(i9);
                } else if (u.J(strG, "Expires")) {
                    Intrinsics.checkNotNullParameter("Expires", "name");
                    String strB2 = d9.b("Expires");
                    this.f35374g = strB2 != null ? Ub.d.a(strB2) : null;
                } else if (u.J(strG, "Last-Modified")) {
                    Intrinsics.checkNotNullParameter("Last-Modified", "name");
                    String strB3 = d9.b("Last-Modified");
                    this.f35372e = strB3 != null ? Ub.d.a(strB3) : null;
                    this.f35373f = d9.j(i9);
                } else if (u.J(strG, Command.HTTP_HEADER_ETAG)) {
                    this.j = d9.j(i9);
                } else if (u.J(strG, "Age")) {
                    String strJ = d9.j(i9);
                    Bitmap.Config[] configArr = g.f37762a;
                    Long lR0 = u.r0(strJ);
                    if (lR0 != null) {
                        long jLongValue = lR0.longValue();
                        i7 = jLongValue > 2147483647L ? Integer.MAX_VALUE : jLongValue < 0 ? 0 : (int) jLongValue;
                    } else {
                        i7 = -1;
                    }
                    this.k = i7;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0153  */
    /* JADX WARN: Type inference failed for: r5v1, types: [J9.g, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final o2.C4101d a() {
        /*
            Method dump skipped, instruction units count: 395
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o2.C4100c.a():o2.d");
    }
}
