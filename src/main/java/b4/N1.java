package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.example.shortsky.common.view.slider.SliderTouchAreaView;
import com.example.shortsky.modules.drama.custom.CustomCollectView;
import com.example.shortsky.modules.drama.custom.CustomPSErrorView;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import com.litao.slider.NiftySlider;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class N1 extends M1 {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final SparseIntArray f10886J;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final FrameLayout f10887G;
    public final TextView H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public long f10888I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10886J = sparseIntArray;
        sparseIntArray.put(R.id.sliderTouchView, 2);
        sparseIntArray.put(R.id.controlFl, 3);
        sparseIntArray.put(R.id.controlLayout, 4);
        sparseIntArray.put(R.id.bottomAngle, 5);
        sparseIntArray.put(R.id.anthologyView, 6);
        sparseIntArray.put(R.id.anthologyTv, 7);
        sparseIntArray.put(R.id.sliderText, 8);
        sparseIntArray.put(R.id.time, 9);
        sparseIntArray.put(R.id.speed, 10);
        sparseIntArray.put(R.id.resolution, 11);
        sparseIntArray.put(R.id.slider, 12);
        sparseIntArray.put(R.id.collectView, 13);
        sparseIntArray.put(R.id.share, 14);
        sparseIntArray.put(R.id.vip, 15);
        sparseIntArray.put(R.id.errorView, 16);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public N1(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 17, f10886J);
        super(view, (TextView) objArrF[7], (ShapeLinearLayout) objArrF[6], (View) objArrF[5], (CustomCollectView) objArrF[13], (FrameLayout) objArrF[3], (FrameLayout) objArrF[4], (CustomPSErrorView) objArrF[16], (ShapeTextView) objArrF[11], (LinearLayout) objArrF[14], (NiftySlider) objArrF[12], (ShapeTextView) objArrF[8], (SliderTouchAreaView) objArrF[2], (ShapeTextView) objArrF[10], (TextView) objArrF[9], (LinearLayout) objArrF[15]);
        this.f10888I = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrF[0];
        this.f10887G = frameLayout;
        frameLayout.setTag(null);
        TextView textView = (TextView) objArrF[1];
        this.H = textView;
        textView.setTag(null);
        v(view);
        synchronized (this) {
            this.f10888I = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f10888I;
            this.f10888I = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.I(this.H, "share");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10888I != 0;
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
