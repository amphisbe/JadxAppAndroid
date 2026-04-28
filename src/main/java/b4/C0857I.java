package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.view.MutableLiveData;
import androidx.viewpager2.widget.ViewPager2;
import com.drake.statelayout.StateLayout;
import com.formal.shortsky.R;
import com.hjq.bar.TitleBar;
import h0.AbstractC3574m;
import net.lucode.hackware.magicindicator.MagicIndicator;

/* JADX INFO: renamed from: b4.I, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0857I extends AbstractC0856H {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final SparseIntArray f10783A;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f10784y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f10785z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10783A = sparseIntArray;
        sparseIntArray.put(R.id.tv_coin, 4);
        sparseIntArray.put(R.id.tv_coin_str, 5);
        sparseIntArray.put(R.id.indicator, 6);
        sparseIntArray.put(R.id.vp2, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0857I(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 8, f10783A);
        super(view, (MagicIndicator) objArrF[6], (StateLayout) objArrF[2], (TitleBar) objArrF[1], (TextView) objArrF[4], (TextView) objArrF[5], (ViewPager2) objArrF[7]);
        this.f10785z = -1L;
        ((LinearLayout) objArrF[0]).setTag(null);
        TextView textView = (TextView) objArrF[3];
        this.f10784y = textView;
        textView.setTag(null);
        this.f10760s.setTag(null);
        this.f10761t.setTag(null);
        v(view);
        synchronized (this) {
            this.f10785z = 4L;
        }
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f10785z;
            this.f10785z = 0L;
        }
        P3.e eVar = this.f10765x;
        long j9 = 7 & j;
        P3.g gVar = null;
        if (j9 != 0) {
            MutableLiveData mutableLiveData = eVar != null ? eVar.f6312b : null;
            z(0, mutableLiveData);
            if (mutableLiveData != null) {
                gVar = (P3.g) mutableLiveData.getValue();
            }
        }
        if ((j & 4) != 0) {
            com.bumptech.glide.e.I(this.f10784y, "balance_me");
            com.facebook.appevents.g.F(this.f10761t, "exchange_card");
        }
        if (j9 != 0) {
            com.bumptech.glide.d.n(this.f10760s, gVar);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10785z != 0;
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
            this.f10785z |= 1;
        }
        return true;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        if (1 != i7) {
            return false;
        }
        this.f10765x = (P3.e) obj;
        synchronized (this) {
            this.f10785z |= 2;
        }
        notifyPropertyChanged(1);
        i();
        return true;
    }
}
