package V5;

import S.b;
import android.R;
import android.content.res.ColorStateList;
import com.facebook.appevents.g;
import n.C3936D;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends C3936D {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[][] f7943c = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ColorStateList f7944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7945b;

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f7944a == null) {
            int iP = g.p(com.formal.shortsky.R.attr.colorControlActivated, this);
            int iP2 = g.p(com.formal.shortsky.R.attr.colorOnSurface, this);
            int iP3 = g.p(com.formal.shortsky.R.attr.colorSurface, this);
            this.f7944a = new ColorStateList(f7943c, new int[]{g.t(1.0f, iP3, iP), g.t(0.54f, iP3, iP2), g.t(0.38f, iP3, iP2), g.t(0.38f, iP3, iP2)});
        }
        return this.f7944a;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f7945b && b.a(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z3) {
        this.f7945b = z3;
        if (z3) {
            b.c(this, getMaterialThemeColorsTintList());
        } else {
            b.c(this, null);
        }
    }
}
