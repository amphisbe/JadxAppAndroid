package J8;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RectF f4424a = new RectF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f4425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f4426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f4427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f4428e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f4429f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f4430g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f4431h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f4432i;
    public int j;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f4433l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f4434m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4435n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Path f4436o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f4437p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public double f4438q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4439r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4440s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4441t;

    public d() {
        Paint paint = new Paint();
        this.f4425b = paint;
        Paint paint2 = new Paint();
        this.f4426c = paint2;
        this.f4427d = 0.0f;
        this.f4428e = 0.0f;
        this.f4429f = 0.0f;
        this.f4430g = 5.0f;
        this.f4431h = 2.5f;
        paint.setStrokeCap(Paint.Cap.SQUARE);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setAntiAlias(true);
    }
}
