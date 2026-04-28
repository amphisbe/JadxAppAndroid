package L1;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Matrix f5272p = new Matrix();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f5273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f5274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f5275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Paint f5276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Paint f5277e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PathMeasure f5278f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f5279g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f5280h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f5281i;
    public float j;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5282l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f5283m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Boolean f5284n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final r.e f5285o;

    public l() {
        this.f5275c = new Matrix();
        this.f5280h = 0.0f;
        this.f5281i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.f5282l = 255;
        this.f5283m = null;
        this.f5284n = null;
        this.f5285o = new r.e();
        this.f5279g = new i();
        this.f5273a = new Path();
        this.f5274b = new Path();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01e6  */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r9v8, types: [android.graphics.PathMeasure] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(L1.i r19, android.graphics.Matrix r20, android.graphics.Canvas r21, int r22, int r23) {
        /*
            Method dump skipped, instruction units count: 558
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: L1.l.a(L1.i, android.graphics.Matrix, android.graphics.Canvas, int, int):void");
    }

    public float getAlpha() {
        return getRootAlpha() / 255.0f;
    }

    public int getRootAlpha() {
        return this.f5282l;
    }

    public void setAlpha(float f5) {
        setRootAlpha((int) (f5 * 255.0f));
    }

    public void setRootAlpha(int i7) {
        this.f5282l = i7;
    }

    public l(l lVar) {
        this.f5275c = new Matrix();
        this.f5280h = 0.0f;
        this.f5281i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.f5282l = 255;
        this.f5283m = null;
        this.f5284n = null;
        r.e eVar = new r.e();
        this.f5285o = eVar;
        this.f5279g = new i(lVar.f5279g, eVar);
        this.f5273a = new Path(lVar.f5273a);
        this.f5274b = new Path(lVar.f5274b);
        this.f5280h = lVar.f5280h;
        this.f5281i = lVar.f5281i;
        this.j = lVar.j;
        this.k = lVar.k;
        this.f5282l = lVar.f5282l;
        this.f5283m = lVar.f5283m;
        String str = lVar.f5283m;
        if (str != null) {
            eVar.put(str, this);
        }
        this.f5284n = lVar.f5284n;
    }
}
