package b4;

import a5.AbstractC0702b;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeLinearLayout;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class X1 extends W1 {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final SparseIntArray f11053B;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f11054A;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextView f11055v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f11056w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f11057x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ImageView f11058y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f11059z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11053B = sparseIntArray;
        sparseIntArray.put(R.id.confirm, 7);
        sparseIntArray.put(R.id.close, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public X1(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 9, f11053B);
        super(view, (ImageView) objArrF[8], (ShapeLinearLayout) objArrF[7], (TextView) objArrF[6]);
        this.f11054A = -1L;
        ((LinearLayout) objArrF[0]).setTag(null);
        TextView textView = (TextView) objArrF[1];
        this.f11055v = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArrF[2];
        this.f11056w = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArrF[3];
        this.f11057x = textView3;
        textView3.setTag(null);
        ImageView imageView = (ImageView) objArrF[4];
        this.f11058y = imageView;
        imageView.setTag(null);
        TextView textView4 = (TextView) objArrF[5];
        this.f11059z = textView4;
        textView4.setTag(null);
        this.f11044t.setTag(null);
        v(view);
        synchronized (this) {
            this.f11054A = 2L;
        }
        i();
    }

    @Override // b4.W1
    public final void B(x4.g gVar) {
        this.f11045u = gVar;
        synchronized (this) {
            this.f11054A |= 1;
        }
        notifyPropertyChanged(2);
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        String btnText;
        String tips;
        String coins;
        boolean z3;
        boolean z7;
        CharSequence charSequence;
        synchronized (this) {
            j = this.f11054A;
            this.f11054A = 0L;
        }
        x4.g gVar = this.f11045u;
        long j9 = 3 & j;
        CharSequence charSequence2 = null;
        Integer num = null;
        if (j9 != 0) {
            if (gVar != null) {
                CharSequence title = gVar.getTitle();
                Integer btnIcon = gVar.getBtnIcon();
                tips = gVar.getTips();
                coins = gVar.getCoins();
                btnText = gVar.getBtnText();
                charSequence = title;
                num = btnIcon;
            } else {
                charSequence = null;
                btnText = null;
                tips = null;
                coins = null;
            }
            int iJ = AbstractC3574m.j(num);
            boolean z10 = num != null;
            charSequence2 = charSequence;
            z3 = z10;
            z7 = tips != null ? 1 : 0;
            i = iJ;
        } else {
            btnText = null;
            tips = null;
            coins = null;
            z3 = false;
            z7 = 0;
        }
        if (j9 != 0) {
            com.facebook.appevents.i.x(this.f11055v, charSequence2);
            com.facebook.appevents.i.x(this.f11056w, coins);
            AbstractC0702b.B(this.f11058y, i);
            com.facebook.appevents.i.z(this.f11058y, z3);
            com.facebook.appevents.i.x(this.f11059z, btnText);
            com.facebook.appevents.i.x(this.f11044t, tips);
            com.facebook.appevents.i.z(this.f11044t, z7);
        }
        if ((j & 2) != 0) {
            com.bumptech.glide.e.I(this.f11057x, "coins");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11054A != 0;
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
        B((x4.g) obj);
        return true;
    }
}
