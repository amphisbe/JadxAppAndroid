package L1;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class m extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f5287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ColorStateList f5288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public PorterDuff.Mode f5289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bitmap f5291f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f5292g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f5293h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5294i;
    public boolean j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Paint f5295l;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.f5286a;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new o(this);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        return new o(this);
    }
}
