package Y5;

import android.graphics.Paint;
import android.graphics.Path;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f8630i = new int[3];
    public static final float[] j = {0.0f, 0.5f, 1.0f};
    public static final int[] k = new int[4];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float[] f8631l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f8632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f8633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f8634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f8637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f8638g = new Path();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f8639h;

    public a() {
        Paint paint = new Paint();
        this.f8639h = paint;
        Paint paint2 = new Paint();
        this.f8632a = paint2;
        this.f8635d = E.a.i(-16777216, 68);
        this.f8636e = E.a.i(-16777216, 20);
        this.f8637f = E.a.i(-16777216, 0);
        paint2.setColor(this.f8635d);
        paint.setColor(0);
        Paint paint3 = new Paint(4);
        this.f8633b = paint3;
        paint3.setStyle(Paint.Style.FILL);
        this.f8634c = new Paint(paint3);
    }
}
