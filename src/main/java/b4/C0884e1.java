package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.model.InviteExtraRewardsModel;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.layout.ShapeRecyclerView;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;
import java.util.List;

/* JADX INFO: renamed from: b4.e1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0884e1 extends AbstractC0879d1 {
    public static final SparseIntArray H;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final ShapeLinearLayout f11198A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final TextView f11199B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TextView f11200C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final TextView f11201D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final ProgressBar f11202E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final TextView f11203F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public long f11204G;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f11205x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ShapeTextView f11206y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f11207z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.state, 13);
        sparseIntArray.put(R.id.close, 14);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0884e1(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 15, H);
        super(view, (ImageView) objArrF[14], (ShapeTextView) objArrF[12], (ShapeRecyclerView) objArrF[7], (StateLayout) objArrF[13], (ShapeTextView) objArrF[5]);
        this.f11204G = -1L;
        this.f11177s.setTag(null);
        ((ShapeFrameLayout) objArrF[0]).setTag(null);
        TextView textView = (TextView) objArrF[1];
        this.f11205x = textView;
        textView.setTag(null);
        ShapeTextView shapeTextView = (ShapeTextView) objArrF[10];
        this.f11206y = shapeTextView;
        shapeTextView.setTag(null);
        TextView textView2 = (TextView) objArrF[11];
        this.f11207z = textView2;
        textView2.setTag(null);
        ShapeLinearLayout shapeLinearLayout = (ShapeLinearLayout) objArrF[2];
        this.f11198A = shapeLinearLayout;
        shapeLinearLayout.setTag(null);
        TextView textView3 = (TextView) objArrF[3];
        this.f11199B = textView3;
        textView3.setTag(null);
        TextView textView4 = (TextView) objArrF[4];
        this.f11200C = textView4;
        textView4.setTag(null);
        TextView textView5 = (TextView) objArrF[6];
        this.f11201D = textView5;
        textView5.setTag(null);
        ProgressBar progressBar = (ProgressBar) objArrF[8];
        this.f11202E = progressBar;
        progressBar.setTag(null);
        TextView textView6 = (TextView) objArrF[9];
        this.f11203F = textView6;
        textView6.setTag(null);
        this.f11178t.setTag(null);
        this.f11180v.setTag(null);
        v(view);
        synchronized (this) {
            this.f11204G = 2L;
        }
        i();
    }

    @Override // b4.AbstractC0879d1
    public final void B(u4.e eVar) {
        this.f11181w = eVar;
        synchronized (this) {
            this.f11204G |= 1;
        }
        notifyPropertyChanged(2);
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        int i7;
        int num;
        String str;
        List<InviteExtraRewardsModel> list;
        String strI;
        String inviteRewards;
        String tips;
        synchronized (this) {
            j = this.f11204G;
            this.f11204G = 0L;
        }
        u4.e eVar = this.f11181w;
        long j9 = j & 3;
        boolean z3 = false;
        String str2 = null;
        List<InviteExtraRewardsModel> list2 = null;
        if (j9 != 0) {
            if (eVar != null) {
                int maxNum = eVar.getMaxNum();
                list2 = eVar.getList();
                num = eVar.getNum();
                boolean hideTitle = eVar.getHideTitle();
                tips = eVar.getTips();
                inviteRewards = eVar.getInviteRewards();
                i7 = maxNum;
                z3 = hideTitle;
            } else {
                i7 = 0;
                num = 0;
                inviteRewards = null;
                tips = null;
            }
            if (j9 != 0) {
                j |= z3 ? 8L : 4L;
            }
            strI = com.applovin.impl.N.i(i7, "");
            String strI2 = com.applovin.impl.N.i(num, "/");
            str = strI2 + i7;
            list = list2;
            str2 = z3 ? "event_get_extra_reward" : "profile_invite";
        } else {
            i7 = 0;
            num = 0;
            str = null;
            list = null;
            strI = null;
            inviteRewards = null;
            tips = null;
        }
        if ((2 & j) != 0) {
            com.bumptech.glide.e.I(this.f11177s, "invite_button");
            com.bumptech.glide.e.H(this.f11206y);
            com.bumptech.glide.e.I(this.f11200C, "event_per_invite");
            com.bumptech.glide.e.I(this.f11201D, "event_get_extra_reward");
            com.bumptech.glide.e.H(this.f11203F);
            com.bumptech.glide.e.H(this.f11180v);
            com.bumptech.glide.e.I(this.f11180v, "event_view_rules");
        }
        if ((j & 3) != 0) {
            com.bumptech.glide.e.I(this.f11205x, str2);
            com.facebook.appevents.i.x(this.f11206y, strI);
            com.facebook.appevents.i.x(this.f11207z, tips);
            com.facebook.appevents.i.w(this.f11198A, z3);
            com.facebook.appevents.i.x(this.f11199B, inviteRewards);
            com.facebook.appevents.i.w(this.f11201D, z3);
            this.f11202E.setMax(i7);
            this.f11202E.setProgress(num);
            com.facebook.appevents.i.x(this.f11203F, str);
            Q3.b.a(this.f11178t, list);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11204G != 0;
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
        if (2 != i7) {
            return false;
        }
        B((u4.e) obj);
        return true;
    }
}
