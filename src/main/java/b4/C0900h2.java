package b4;

import a5.AbstractC0702b;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.layout.ShapeLinearLayout;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.h2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0900h2 extends AbstractC0895g2 {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final SparseIntArray f11290C;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final TextView f11291A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f11292B;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f11293y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f11294z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11290C = sparseIntArray;
        sparseIntArray.put(R.id.confirm, 8);
        sparseIntArray.put(R.id.close, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0900h2(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 10, f11290C);
        super(view, (ImageView) objArrF[5], (ImageView) objArrF[3], (TextView) objArrF[6], (ImageView) objArrF[9], (ShapeLinearLayout) objArrF[8], (TextView) objArrF[7]);
        this.f11292B = -1L;
        this.f11250r.setTag(null);
        this.f11251s.setTag(null);
        this.f11252t.setTag(null);
        ((ShapeFrameLayout) objArrF[0]).setTag(null);
        TextView textView = (TextView) objArrF[1];
        this.f11293y = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArrF[2];
        this.f11294z = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArrF[4];
        this.f11291A = textView3;
        textView3.setTag(null);
        this.f11255w.setTag(null);
        v(view);
        synchronized (this) {
            this.f11292B = 2L;
        }
        i();
    }

    @Override // b4.AbstractC0895g2
    public final void B(x4.m mVar) {
        this.f11256x = mVar;
        synchronized (this) {
            this.f11292B |= 1;
        }
        notifyPropertyChanged(2);
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        String str;
        String tips;
        String energy;
        boolean z3;
        boolean z7;
        boolean z10;
        String btnText;
        synchronized (this) {
            j = this.f11292B;
            this.f11292B = 0L;
        }
        x4.m mVar = this.f11256x;
        long j9 = 3 & j;
        String str2 = null;
        Integer num = null;
        if (j9 != 0) {
            if (mVar != null) {
                String coin = mVar.getCoin();
                Integer btnIcon = mVar.getBtnIcon();
                tips = mVar.getTips();
                energy = mVar.getEnergy();
                btnText = mVar.getBtnText();
                str = coin;
                num = btnIcon;
            } else {
                str = null;
                btnText = null;
                tips = null;
                energy = null;
            }
            int iJ = AbstractC3574m.j(num);
            boolean z11 = num != null;
            z10 = tips != null;
            String str3 = btnText;
            z3 = z11;
            str2 = str3;
            z7 = energy != null ? 1 : 0;
            i = iJ;
        } else {
            str = null;
            tips = null;
            energy = null;
            z3 = false;
            z7 = 0;
            z10 = false;
        }
        if (j9 != 0) {
            AbstractC0702b.B(this.f11250r, i);
            com.facebook.appevents.i.z(this.f11250r, z3);
            com.facebook.appevents.i.z(this.f11251s, z7);
            com.facebook.appevents.i.x(this.f11252t, str2);
            com.facebook.appevents.i.x(this.f11294z, str);
            com.facebook.appevents.i.x(this.f11291A, energy);
            com.facebook.appevents.i.z(this.f11291A, z7);
            com.facebook.appevents.i.x(this.f11255w, tips);
            com.facebook.appevents.i.z(this.f11255w, z10);
        }
        if ((j & 2) != 0) {
            com.bumptech.glide.e.I(this.f11293y, "receiving_title");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11292B != 0;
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
        B((x4.m) obj);
        return true;
    }
}
