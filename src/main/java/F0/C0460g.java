package F0;

import android.text.TextUtils;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import m.AbstractC3879d;
import y0.C4655q;

/* JADX INFO: renamed from: F0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0460g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4655q f2771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C4655q f2772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2774e;

    public C0460g(String str, C4655q c4655q, C4655q c4655q2, int i7, int i9) {
        A0.b.e(i7 == 0 || i9 == 0);
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException();
        }
        this.f2770a = str;
        c4655q.getClass();
        this.f2771b = c4655q;
        c4655q2.getClass();
        this.f2772c = c4655q2;
        this.f2773d = i7;
        this.f2774e = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0460g.class != obj.getClass()) {
            return false;
        }
        C0460g c0460g = (C0460g) obj;
        return this.f2773d == c0460g.f2773d && this.f2774e == c0460g.f2774e && this.f2770a.equals(c0460g.f2770a) && this.f2771b.equals(c0460g.f2771b) && this.f2772c.equals(c0460g.f2772c);
    }

    public final int hashCode() {
        return this.f2772c.hashCode() + ((this.f2771b.hashCode() + AbstractC3879d.f((((TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + this.f2773d) * 31) + this.f2774e) * 31, 31, this.f2770a)) * 31);
    }
}
