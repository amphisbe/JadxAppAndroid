package j1;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final int[] f33329A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final boolean[] f33330B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final int[] f33331C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final int[] f33332D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final int[] f33333E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final int[] f33334F;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f33335w = c(2, 2, 2, 0);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f33336x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f33337y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f33338z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f33339a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SpannableStringBuilder f33340b = new SpannableStringBuilder();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f33341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f33342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f33344f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33345g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f33346h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f33347i;
    public int j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f33348l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f33349m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f33350n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f33351o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f33352p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f33353q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f33354r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f33355s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f33356t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f33357u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f33358v;

    static {
        int iC = c(0, 0, 0, 0);
        f33336x = iC;
        int iC2 = c(0, 0, 0, 3);
        f33337y = new int[]{0, 0, 0, 0, 0, 2, 0};
        f33338z = new int[]{0, 0, 0, 0, 0, 0, 2};
        f33329A = new int[]{3, 3, 3, 3, 3, 3, 1};
        f33330B = new boolean[]{false, false, false, true, true, true, false};
        f33331C = new int[]{iC, iC2, iC, iC, iC2, iC, iC};
        f33332D = new int[]{0, 1, 2, 3, 4, 3, 4};
        f33333E = new int[]{0, 0, 0, 0, 0, 3, 3};
        f33334F = new int[]{iC, iC, iC, iC, iC, iC2, iC2};
    }

    public e() {
        d();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int c(int r4, int r5, int r6, int r7) {
        /*
            r0 = 4
            A0.b.f(r4, r0)
            A0.b.f(r5, r0)
            A0.b.f(r6, r0)
            A0.b.f(r7, r0)
            r0 = 0
            r1 = 1
            r2 = 255(0xff, float:3.57E-43)
            if (r7 == 0) goto L1b
            if (r7 == r1) goto L1b
            r3 = 2
            if (r7 == r3) goto L1f
            r3 = 3
            if (r7 == r3) goto L1d
        L1b:
            r7 = r2
            goto L21
        L1d:
            r7 = r0
            goto L21
        L1f:
            r7 = 127(0x7f, float:1.78E-43)
        L21:
            if (r4 <= r1) goto L25
            r4 = r2
            goto L26
        L25:
            r4 = r0
        L26:
            if (r5 <= r1) goto L2a
            r5 = r2
            goto L2b
        L2a:
            r5 = r0
        L2b:
            if (r6 <= r1) goto L2e
            r0 = r2
        L2e:
            int r4 = android.graphics.Color.argb(r7, r4, r5, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.e.c(int, int, int, int):int");
    }

    public final void a(char c5) {
        SpannableStringBuilder spannableStringBuilder = this.f33340b;
        if (c5 != '\n') {
            spannableStringBuilder.append(c5);
            return;
        }
        ArrayList arrayList = this.f33339a;
        arrayList.add(b());
        spannableStringBuilder.clear();
        if (this.f33352p != -1) {
            this.f33352p = 0;
        }
        if (this.f33353q != -1) {
            this.f33353q = 0;
        }
        if (this.f33354r != -1) {
            this.f33354r = 0;
        }
        if (this.f33356t != -1) {
            this.f33356t = 0;
        }
        while (true) {
            if ((!this.k || arrayList.size() < this.j) && arrayList.size() < 15) {
                return;
            } else {
                arrayList.remove(0);
            }
        }
    }

    public final SpannableString b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f33340b);
        int length = spannableStringBuilder.length();
        if (length > 0) {
            if (this.f33352p != -1) {
                spannableStringBuilder.setSpan(new StyleSpan(2), this.f33352p, length, 33);
            }
            if (this.f33353q != -1) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), this.f33353q, length, 33);
            }
            if (this.f33354r != -1) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f33355s), this.f33354r, length, 33);
            }
            if (this.f33356t != -1) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f33357u), this.f33356t, length, 33);
            }
        }
        return new SpannableString(spannableStringBuilder);
    }

    public final void d() {
        this.f33339a.clear();
        this.f33340b.clear();
        this.f33352p = -1;
        this.f33353q = -1;
        this.f33354r = -1;
        this.f33356t = -1;
        this.f33358v = 0;
        this.f33341c = false;
        this.f33342d = false;
        this.f33343e = 4;
        this.f33344f = false;
        this.f33345g = 0;
        this.f33346h = 0;
        this.f33347i = 0;
        this.j = 15;
        this.k = true;
        this.f33348l = 0;
        this.f33349m = 0;
        this.f33350n = 0;
        int i7 = f33336x;
        this.f33351o = i7;
        this.f33355s = f33335w;
        this.f33357u = i7;
    }

    public final void e(boolean z3, boolean z7) {
        int i7 = this.f33352p;
        SpannableStringBuilder spannableStringBuilder = this.f33340b;
        if (i7 != -1) {
            if (!z3) {
                spannableStringBuilder.setSpan(new StyleSpan(2), this.f33352p, spannableStringBuilder.length(), 33);
                this.f33352p = -1;
            }
        } else if (z3) {
            this.f33352p = spannableStringBuilder.length();
        }
        if (this.f33353q == -1) {
            if (z7) {
                this.f33353q = spannableStringBuilder.length();
            }
        } else {
            if (z7) {
                return;
            }
            spannableStringBuilder.setSpan(new UnderlineSpan(), this.f33353q, spannableStringBuilder.length(), 33);
            this.f33353q = -1;
        }
    }

    public final void f(int i7, int i9) {
        int i10 = this.f33354r;
        SpannableStringBuilder spannableStringBuilder = this.f33340b;
        if (i10 != -1 && this.f33355s != i7) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f33355s), this.f33354r, spannableStringBuilder.length(), 33);
        }
        if (i7 != f33335w) {
            this.f33354r = spannableStringBuilder.length();
            this.f33355s = i7;
        }
        if (this.f33356t != -1 && this.f33357u != i9) {
            spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f33357u), this.f33356t, spannableStringBuilder.length(), 33);
        }
        if (i9 != f33336x) {
            this.f33356t = spannableStringBuilder.length();
            this.f33357u = i9;
        }
    }
}
