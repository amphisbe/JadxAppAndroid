package n;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: n.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3986r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3984q f34800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f34801b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f34802c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f34803d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f34804e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f34805f;

    public C3986r(C3984q c3984q) {
        this.f34800a = c3984q;
    }

    public final void a() {
        C3984q c3984q = this.f34800a;
        Drawable checkMarkDrawable = c3984q.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.f34803d || this.f34804e) {
                Drawable drawableMutate = checkMarkDrawable.mutate();
                if (this.f34803d) {
                    F.a.h(drawableMutate, this.f34801b);
                }
                if (this.f34804e) {
                    F.a.i(drawableMutate, this.f34802c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(c3984q.getDrawableState());
                }
                c3984q.setCheckMarkDrawable(drawableMutate);
            }
        }
    }
}
