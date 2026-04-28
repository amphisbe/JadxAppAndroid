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

/* JADX INFO: renamed from: b4.b2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0870b2 extends AbstractC0865a2 {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final SparseIntArray f11131C;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final TextView f11132A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f11133B;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextView f11134v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f11135w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ImageView f11136x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f11137y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ImageView f11138z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11131C = sparseIntArray;
        sparseIntArray.put(R.id.confirm, 8);
        sparseIntArray.put(R.id.close, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0870b2(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 10, f11131C);
        super(view, (ImageView) objArrF[9], (ShapeLinearLayout) objArrF[8], (TextView) objArrF[7]);
        this.f11133B = -1L;
        ((ShapeFrameLayout) objArrF[0]).setTag(null);
        TextView textView = (TextView) objArrF[1];
        this.f11134v = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArrF[2];
        this.f11135w = textView2;
        textView2.setTag(null);
        ImageView imageView = (ImageView) objArrF[3];
        this.f11136x = imageView;
        imageView.setTag(null);
        TextView textView3 = (TextView) objArrF[4];
        this.f11137y = textView3;
        textView3.setTag(null);
        ImageView imageView2 = (ImageView) objArrF[5];
        this.f11138z = imageView2;
        imageView2.setTag(null);
        TextView textView4 = (TextView) objArrF[6];
        this.f11132A = textView4;
        textView4.setTag(null);
        this.f11110t.setTag(null);
        v(view);
        synchronized (this) {
            this.f11133B = 2L;
        }
        i();
    }

    @Override // b4.AbstractC0865a2
    public final void B(x4.k kVar) {
        this.f11111u = kVar;
        synchronized (this) {
            this.f11133B |= 1;
        }
        notifyPropertyChanged(2);
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        String point;
        String btnText;
        String tips;
        boolean z3;
        boolean z7;
        boolean z10;
        boolean z11;
        boolean z12;
        int iJ;
        String str;
        String title;
        Integer btnIcon;
        synchronized (this) {
            j = this.f11133B;
            this.f11133B = 0L;
        }
        x4.k kVar = this.f11111u;
        long j9 = j & 3;
        String content = null;
        if (j9 != 0) {
            if (kVar != null) {
                content = kVar.getContent();
                point = kVar.getPoint();
                title = kVar.getTitle();
                btnIcon = kVar.getBtnIcon();
                tips = kVar.getTips();
                btnText = kVar.getBtnText();
            } else {
                point = null;
                btnText = null;
                title = null;
                btnIcon = null;
                tips = null;
            }
            z10 = content != null;
            z11 = point != null;
            z12 = title != null;
            iJ = AbstractC3574m.j(btnIcon);
            z7 = btnIcon != null;
            str = content;
            content = title;
            z3 = tips != null;
        } else {
            point = null;
            btnText = null;
            tips = null;
            z3 = false;
            z7 = false;
            z10 = false;
            z11 = false;
            z12 = false;
            iJ = 0;
            str = null;
        }
        if (j9 != 0) {
            com.facebook.appevents.i.x(this.f11134v, content);
            com.facebook.appevents.i.z(this.f11134v, z12);
            com.facebook.appevents.i.x(this.f11135w, str);
            com.facebook.appevents.i.z(this.f11135w, z10);
            com.facebook.appevents.i.z(this.f11136x, z11);
            com.facebook.appevents.i.x(this.f11137y, point);
            com.facebook.appevents.i.z(this.f11137y, z11);
            AbstractC0702b.B(this.f11138z, iJ);
            com.facebook.appevents.i.z(this.f11138z, z7);
            com.facebook.appevents.i.x(this.f11132A, btnText);
            com.facebook.appevents.i.x(this.f11110t, tips);
            com.facebook.appevents.i.z(this.f11110t, z3);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11133B != 0;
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
        B((x4.k) obj);
        return true;
    }
}
