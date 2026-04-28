package F0;

import L0.C0549v;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.UUID;
import m.AbstractC3879d;
import y0.AbstractC4645g;
import y0.C4655q;

/* JADX INFO: renamed from: F0.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0464k extends y0.J {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f2804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C4655q f2806f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2807g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0549v f2808h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f2809i;

    public C0464k(int i7, int i9, Exception exc) {
        this(i7, exc, i9, null, -1, null, 4, false);
    }

    public final C0464k a(C0549v c0549v) {
        String message = getMessage();
        int i7 = A0.A.f7a;
        return new C0464k(message, getCause(), this.f38979a, this.f2803c, this.f2804d, this.f2805e, this.f2806f, this.f2807g, c0549v, this.f38980b, this.f2809i);
    }

    public C0464k(String str, Throwable th, int i7, int i9, String str2, int i10, C4655q c4655q, int i11, C0549v c0549v, long j, boolean z3) {
        super(str, th, i7, j);
        A0.b.e(!z3 || i9 == 1);
        A0.b.e(th != null || i9 == 3);
        this.f2803c = i9;
        this.f2804d = str2;
        this.f2805e = i10;
        this.f2806f = c4655q;
        this.f2807g = i11;
        this.f2808h = c0549v;
        this.f2809i = z3;
    }

    public C0464k(int i7, Exception exc, int i9, String str, int i10, C4655q c4655q, int i11, boolean z3) {
        String string;
        String str2;
        if (i7 == 0) {
            string = "Source error";
        } else if (i7 == 1) {
            String strValueOf = String.valueOf(c4655q);
            UUID uuid = AbstractC4645g.f39107a;
            int i12 = A0.A.f7a;
            if (i11 == 0) {
                str2 = "NO";
            } else if (i11 == 1) {
                str2 = "NO_UNSUPPORTED_TYPE";
            } else if (i11 == 2) {
                str2 = "NO_UNSUPPORTED_DRM";
            } else if (i11 == 3) {
                str2 = "NO_EXCEEDS_CAPABILITIES";
            } else if (i11 == 4) {
                str2 = "YES";
            } else {
                throw new IllegalStateException();
            }
            StringBuilder sb2 = new StringBuilder(str2.length() + strValueOf.length() + AbstractC3879d.g(53, str));
            sb2.append(str);
            sb2.append(" error, index=");
            sb2.append(i10);
            sb2.append(", format=");
            string = Z1.a.m(sb2, strValueOf, ", format_supported=", str2);
        } else if (i7 != 3) {
            string = "Unexpected runtime error";
        } else {
            string = "Remote error";
        }
        if (!TextUtils.isEmpty(null)) {
            String strValueOf2 = String.valueOf(string);
            StringBuilder sb3 = new StringBuilder("null".length() + strValueOf2.length() + 2);
            sb3.append(strValueOf2);
            sb3.append(": null");
            string = sb3.toString();
        }
        this(string, exc, i9, i7, str, i10, c4655q, i11, null, SystemClock.elapsedRealtime(), z3);
    }
}
