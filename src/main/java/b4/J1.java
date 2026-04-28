package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeFrameLayout;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class J1 extends S {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final SparseIntArray f10807w;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TextView f10808s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f10809t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TextView f10810u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f10811v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10807w = sparseIntArray;
        sparseIntArray.put(R.id.inviteTipsLayout, 5);
        sparseIntArray.put(R.id.content, 6);
        sparseIntArray.put(R.id.url, 7);
        sparseIntArray.put(R.id.copy, 8);
        sparseIntArray.put(R.id.switchText, 9);
        sparseIntArray.put(R.id.twitter, 10);
        sparseIntArray.put(R.id.facebook, 11);
        sparseIntArray.put(R.id.whatsapp, 12);
        sparseIntArray.put(R.id.telegram, 13);
        sparseIntArray.put(R.id.others, 14);
        sparseIntArray.put(R.id.close, 15);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public J1(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 16, f10807w);
        TextView textView = (TextView) objArrF[2];
        super(view, textView);
        this.f10811v = -1L;
        ((TextView) this.f10959r).setTag(null);
        ((ShapeFrameLayout) objArrF[0]).setTag(null);
        TextView textView2 = (TextView) objArrF[1];
        this.f10808s = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArrF[3];
        this.f10809t = textView3;
        textView3.setTag(null);
        TextView textView4 = (TextView) objArrF[4];
        this.f10810u = textView4;
        textView4.setTag(null);
        v(view);
        synchronized (this) {
            this.f10811v = 1L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f10811v;
            this.f10811v = 0L;
        }
        if ((j & 1) != 0) {
            com.bumptech.glide.e.H((TextView) this.f10959r);
            com.bumptech.glide.e.I(this.f10808s, "profile_invite");
            com.bumptech.glide.e.I(this.f10809t, "copy");
            com.bumptech.glide.e.I(this.f10810u, "share_replacement");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10811v != 0;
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
