package G8;

import F8.b;
import K8.h;
import M8.c;
import android.graphics.drawable.Animatable;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends b implements L8.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static String f3305A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static String f3306B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static String f3307C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static String f3308D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static String f3309E;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static String f3310y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static String f3311z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f3312q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f3313r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f3314s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f3315t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f3316u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f3317v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f3318w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f3319x;

    @Override // P8.a, L8.b
    public final boolean a(boolean z3) {
        if (this.f3319x == z3) {
            return true;
        }
        this.f3319x = z3;
        ImageView imageView = this.f3013e;
        if (z3) {
            this.f3012d.setText(this.f3318w);
            imageView.setVisibility(8);
            return true;
        }
        this.f3012d.setText(this.f3312q);
        imageView.setVisibility(0);
        return true;
    }

    @Override // P8.a, L8.a
    public final int e(h hVar, boolean z3) {
        ImageView imageView = this.f3014f;
        Object drawable = imageView.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        } else {
            imageView.animate().rotation(0.0f).setDuration(0L);
        }
        imageView.setVisibility(8);
        if (this.f3319x) {
            return 0;
        }
        this.f3012d.setText(z3 ? this.f3316u : this.f3317v);
        return this.f3019m;
    }

    @Override // F8.b, P8.a, L8.a
    @Deprecated
    public void setPrimaryColors(int... iArr) {
        if (this.f6381b == c.f5809e) {
            super.setPrimaryColors(iArr);
        }
    }
}
