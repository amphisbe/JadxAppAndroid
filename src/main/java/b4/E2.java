package b4;

import android.graphics.Color;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.example.shortsky.model.RewardTaskModel;
import com.formal.shortsky.R;
import com.hjq.shape.builder.ShapeDrawableBuilder;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class E2 extends D2 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final SparseIntArray f10653x;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextView f10654v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f10655w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10653x = sparseIntArray;
        sparseIntArray.put(R.id.rv, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public E2(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 5, f10653x);
        super(view, (RecyclerView) objArrF[4], (TextView) objArrF[1], (ShapeTextView) objArrF[3]);
        this.f10655w = -1L;
        ((LinearLayout) objArrF[0]).setTag(null);
        TextView textView = (TextView) objArrF[2];
        this.f10654v = textView;
        textView.setTag(null);
        this.f10632s.setTag(null);
        this.f10633t.setTag(null);
        v(view);
        synchronized (this) {
            this.f10655w = 2L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        String watchDramaCoinSum;
        String strWatchBtnText;
        synchronized (this) {
            j = this.f10655w;
            this.f10655w = 0L;
        }
        RewardTaskModel rewardTaskModel = this.f10634u;
        long j9 = 3 & j;
        if (j9 == 0 || rewardTaskModel == null) {
            watchDramaCoinSum = null;
            strWatchBtnText = null;
        } else {
            watchDramaCoinSum = rewardTaskModel.getWatchDramaCoinSum();
            strWatchBtnText = rewardTaskModel.watchBtnText();
        }
        if ((j & 2) != 0) {
            com.bumptech.glide.e.I(this.f10654v, "tast_darams_desc");
        }
        if (j9 != 0) {
            com.facebook.appevents.i.x(this.f10632s, watchDramaCoinSum);
            com.facebook.appevents.i.x(this.f10633t, strWatchBtnText);
            ShapeTextView stv = this.f10633t;
            Intrinsics.checkNotNullParameter(stv, "stv");
            if (rewardTaskModel == null) {
                return;
            }
            if (rewardTaskModel.getWdRewardStart() == null && rewardTaskModel.getWdRewardGet() == null) {
                stv.setTextColor(Color.parseColor("#747786"));
                ShapeDrawableBuilder shapeDrawableBuilder = stv.getShapeDrawableBuilder();
                shapeDrawableBuilder.setSolidColor(Color.parseColor("#323441"));
                shapeDrawableBuilder.setStrokeColor(0);
                shapeDrawableBuilder.intoBackground();
                return;
            }
            stv.setTextColor(-1);
            ShapeDrawableBuilder shapeDrawableBuilder2 = stv.getShapeDrawableBuilder();
            shapeDrawableBuilder2.setSolidGradientColors(Color.parseColor("#FF7250"), Color.parseColor("#FF174F"));
            shapeDrawableBuilder2.setStrokeColor(0);
            shapeDrawableBuilder2.intoBackground();
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10655w != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean g(int i7, int i9, Object obj) {
        if (i7 != 0) {
            return false;
        }
        if (i9 != 0) {
            return false;
        }
        synchronized (this) {
            this.f10655w |= 1;
        }
        return true;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        if (2 != i7) {
            return false;
        }
        RewardTaskModel rewardTaskModel = (RewardTaskModel) obj;
        A(0, rewardTaskModel);
        this.f10634u = rewardTaskModel;
        synchronized (this) {
            this.f10655w |= 1;
        }
        notifyPropertyChanged(2);
        i();
        return true;
    }
}
