package m1;

import android.graphics.Color;
import android.util.Log;
import com.facebook.appevents.n;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f34475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f34476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f34477e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f34478f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f34479g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f34480h;

    public e(String str, int i7, Integer num, float f5, boolean z3, boolean z7, boolean z10, boolean z11) {
        this.f34473a = str;
        this.f34474b = i7;
        this.f34475c = num;
        this.f34476d = f5;
        this.f34477e = z3;
        this.f34478f = z7;
        this.f34479g = z10;
        this.f34480h = z11;
    }

    public static int a(String str) {
        boolean z3;
        try {
            int i7 = Integer.parseInt(str.trim());
            switch (i7) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    z3 = true;
                    break;
                default:
                    z3 = false;
                    break;
            }
            if (z3) {
                return i7;
            }
        } catch (NumberFormatException unused) {
        }
        String strValueOf = String.valueOf(str);
        Log.w("SsaStyle", strValueOf.length() != 0 ? "Ignoring unknown alignment: ".concat(strValueOf) : new String("Ignoring unknown alignment: "));
        return -1;
    }

    public static boolean b(String str) {
        try {
            int i7 = Integer.parseInt(str);
            return i7 == 1 || i7 == -1;
        } catch (NumberFormatException e2) {
            A0.b.s("SsaStyle", AbstractC3879d.l(AbstractC3879d.g(33, str), "Failed to parse boolean value: '", str, "'"), e2);
            return false;
        }
    }

    public static Integer c(String str) {
        try {
            long j = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            A0.b.e(j <= 4294967295L);
            return Integer.valueOf(Color.argb(n.i(((j >> 24) & 255) ^ 255), n.i(j & 255), n.i((j >> 8) & 255), n.i((j >> 16) & 255)));
        } catch (IllegalArgumentException e2) {
            A0.b.s("SsaStyle", AbstractC3879d.l(AbstractC3879d.g(36, str), "Failed to parse color expression: '", str, "'"), e2);
            return null;
        }
    }
}
