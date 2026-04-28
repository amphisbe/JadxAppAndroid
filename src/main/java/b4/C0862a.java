package b4;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.hjq.bar.TitleBar;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0862a extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ShapeTextView f11095r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TitleBar f11096s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f11097t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TextView f11098u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextView f11099v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f11100w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ShapeTextView f11101x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f11102y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0862a(View view) {
        super(view, 0, null);
        Object[] objArrF = AbstractC3574m.f(view, 8, null);
        ShapeTextView shapeTextView = (ShapeTextView) objArrF[6];
        TitleBar titleBar = (TitleBar) objArrF[1];
        this.f11095r = shapeTextView;
        this.f11096s = titleBar;
        this.f11102y = -1L;
        this.f11095r.setTag(null);
        ((LinearLayout) objArrF[0]).setTag(null);
        TextView textView = (TextView) objArrF[2];
        this.f11097t = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArrF[3];
        this.f11098u = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArrF[4];
        this.f11099v = textView3;
        textView3.setTag(null);
        TextView textView4 = (TextView) objArrF[5];
        this.f11100w = textView4;
        textView4.setTag(null);
        ShapeTextView shapeTextView2 = (ShapeTextView) objArrF[7];
        this.f11101x = shapeTextView2;
        shapeTextView2.setTag(null);
        this.f11096s.setTag(null);
        v(view);
        synchronized (this) {
            this.f11102y = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f11102y;
            this.f11102y = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.I(this.f11095r, "account_cancel_confirm");
            com.bumptech.glide.e.I(this.f11097t, "account_cancel_tip0");
            com.bumptech.glide.e.I(this.f11098u, "account_cancel_tip1");
            com.bumptech.glide.e.I(this.f11099v, "account_cancel_tip2");
            com.bumptech.glide.e.I(this.f11100w, "account_cancel_tip3");
            com.bumptech.glide.e.I(this.f11101x, "account_cancel_tip4");
            com.facebook.appevents.g.F(this.f11096s, "account_cancel");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11102y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean g(int i7, int i9, Object obj) {
        return false;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        return true;
    }
}
