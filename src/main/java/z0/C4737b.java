package z0;

import android.graphics.Bitmap;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import java.util.Arrays;
import y0.C4652n;
import y0.InterfaceC4644f;

/* JADX INFO: renamed from: z0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4737b implements InterfaceC4644f {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final C4737b f39862r = new C4737b("", null, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final C4652n f39863s = new C4652n(17);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f39864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Layout.Alignment f39865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Layout.Alignment f39866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bitmap f39867d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f39868e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f39869f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f39870g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f39871h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f39872i;
    public final float j;
    public final float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f39873l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f39874m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f39875n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f39876o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f39877p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f39878q;

    public C4737b(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f5, int i7, int i9, float f10, int i10, int i11, float f11, float f12, float f13, boolean z3, int i12, int i13, float f14) {
        if (charSequence == null) {
            bitmap.getClass();
        } else {
            A0.b.e(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f39864a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f39864a = charSequence.toString();
        } else {
            this.f39864a = null;
        }
        this.f39865b = alignment;
        this.f39866c = alignment2;
        this.f39867d = bitmap;
        this.f39868e = f5;
        this.f39869f = i7;
        this.f39870g = i9;
        this.f39871h = f10;
        this.f39872i = i10;
        this.j = f12;
        this.k = f13;
        this.f39873l = z3;
        this.f39874m = i12;
        this.f39875n = i11;
        this.f39876o = f11;
        this.f39877p = i13;
        this.f39878q = f14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4737b.class != obj.getClass()) {
            return false;
        }
        C4737b c4737b = (C4737b) obj;
        if (TextUtils.equals(this.f39864a, c4737b.f39864a) && this.f39865b == c4737b.f39865b && this.f39866c == c4737b.f39866c) {
            Bitmap bitmap = c4737b.f39867d;
            Bitmap bitmap2 = this.f39867d;
            if (bitmap2 != null ? !(bitmap == null || !bitmap2.sameAs(bitmap)) : bitmap == null) {
                if (this.f39868e == c4737b.f39868e && this.f39869f == c4737b.f39869f && this.f39870g == c4737b.f39870g && this.f39871h == c4737b.f39871h && this.f39872i == c4737b.f39872i && this.j == c4737b.j && this.k == c4737b.k && this.f39873l == c4737b.f39873l && this.f39874m == c4737b.f39874m && this.f39875n == c4737b.f39875n && this.f39876o == c4737b.f39876o && this.f39877p == c4737b.f39877p && this.f39878q == c4737b.f39878q) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f39864a, this.f39865b, this.f39866c, this.f39867d, Float.valueOf(this.f39868e), Integer.valueOf(this.f39869f), Integer.valueOf(this.f39870g), Float.valueOf(this.f39871h), Integer.valueOf(this.f39872i), Float.valueOf(this.j), Float.valueOf(this.k), Boolean.valueOf(this.f39873l), Integer.valueOf(this.f39874m), Integer.valueOf(this.f39875n), Float.valueOf(this.f39876o), Integer.valueOf(this.f39877p), Float.valueOf(this.f39878q)});
    }
}
