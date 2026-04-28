package i;

import M.AbstractC0561e0;
import M.P;
import Za.J;
import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: i.F, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3644F extends P4.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f32970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C3646H f32971d;

    public /* synthetic */ C3644F(C3646H c3646h, int i7) {
        this.f32970c = i7;
        this.f32971d = c3646h;
    }

    @Override // M.InterfaceC0583p0
    public final void c() {
        View view;
        C3646H c3646h = this.f32971d;
        switch (this.f32970c) {
            case 0:
                if (c3646h.f32992p && (view = c3646h.f32986h) != null) {
                    view.setTranslationY(0.0f);
                    c3646h.f32983e.setTranslationY(0.0f);
                }
                c3646h.f32983e.setVisibility(8);
                c3646h.f32983e.setTransitioning(false);
                c3646h.f32996t = null;
                J j = c3646h.f32988l;
                if (j != null) {
                    j.n(c3646h.k);
                    c3646h.k = null;
                    c3646h.f32988l = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = c3646h.f32982d;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                    P.c(actionBarOverlayLayout);
                }
                break;
            default:
                c3646h.f32996t = null;
                c3646h.f32983e.requestLayout();
                break;
        }
    }
}
