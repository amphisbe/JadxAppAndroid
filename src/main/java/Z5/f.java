package Z5;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes3.dex */
public class f extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f8768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Q5.a f8769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ColorStateList f8770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ColorStateList f8771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f8772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PorterDuff.Mode f8773f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Rect f8774g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f8775h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f8776i;
    public float j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f8777l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f8778m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f8779n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f8780o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Paint.Style f8781p;

    public f(k kVar) {
        this.f8770c = null;
        this.f8771d = null;
        this.f8772e = null;
        this.f8773f = PorterDuff.Mode.SRC_IN;
        this.f8774g = null;
        this.f8775h = 1.0f;
        this.f8776i = 1.0f;
        this.k = 255;
        this.f8777l = 0.0f;
        this.f8778m = 0.0f;
        this.f8779n = 0;
        this.f8780o = 0;
        this.f8781p = Paint.Style.FILL_AND_STROKE;
        this.f8768a = kVar;
        this.f8769b = null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        g gVar = new g(this);
        gVar.f8787e = true;
        return gVar;
    }

    public f(f fVar) {
        this.f8770c = null;
        this.f8771d = null;
        this.f8772e = null;
        this.f8773f = PorterDuff.Mode.SRC_IN;
        this.f8774g = null;
        this.f8775h = 1.0f;
        this.f8776i = 1.0f;
        this.k = 255;
        this.f8777l = 0.0f;
        this.f8778m = 0.0f;
        this.f8779n = 0;
        this.f8780o = 0;
        this.f8781p = Paint.Style.FILL_AND_STROKE;
        this.f8768a = fVar.f8768a;
        this.f8769b = fVar.f8769b;
        this.j = fVar.j;
        this.f8770c = fVar.f8770c;
        this.f8771d = fVar.f8771d;
        this.f8773f = fVar.f8773f;
        this.f8772e = fVar.f8772e;
        this.k = fVar.k;
        this.f8775h = fVar.f8775h;
        this.f8780o = fVar.f8780o;
        this.f8776i = fVar.f8776i;
        this.f8777l = fVar.f8777l;
        this.f8778m = fVar.f8778m;
        this.f8779n = fVar.f8779n;
        this.f8781p = fVar.f8781p;
        if (fVar.f8774g != null) {
            this.f8774g = new Rect(fVar.f8774g);
        }
    }
}
