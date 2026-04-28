package b4;

import a.AbstractC0687a;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.MutableLiveData;
import com.formal.shortsky.R;
import com.hjq.bar.TitleBar;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class Y2 extends X2 {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final SparseIntArray f11078C;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final V6.c f11079A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f11080B;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f11081y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f11082z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11078C = sparseIntArray;
        sparseIntArray.put(R.id.rv, 7);
        sparseIntArray.put(R.id.add, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Y2(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 9, f11078C);
        super(view, (ImageView) objArrF[8], (EditText) objArrF[3], (TextView) objArrF[2], (RecyclerView) objArrF[7], (ShapeTextView) objArrF[6], (TitleBar) objArrF[1]);
        this.f11079A = new V6.c(this, 23);
        this.f11080B = -1L;
        this.f11061s.setTag(null);
        this.f11062t.setTag(null);
        ((LinearLayout) objArrF[0]).setTag(null);
        TextView textView = (TextView) objArrF[4];
        this.f11081y = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArrF[5];
        this.f11082z = textView2;
        textView2.setTag(null);
        this.f11064v.setTag(null);
        this.f11065w.setTag(null);
        v(view);
        synchronized (this) {
            this.f11080B = 4L;
        }
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        String str;
        synchronized (this) {
            j = this.f11080B;
            this.f11080B = 0L;
        }
        o4.q qVar = this.f11066x;
        long j9 = 7 & j;
        String strI = null;
        if (j9 != 0) {
            MutableLiveData mutableLiveData = qVar != null ? qVar.f35472c : null;
            z(0, mutableLiveData);
            String content = mutableLiveData != null ? (String) mutableLiveData.getValue() : null;
            if (qVar != null) {
                Intrinsics.checkNotNullParameter(content, "content");
                strI = com.applovin.impl.N.i(content.length(), "/500");
            }
            str = strI;
            strI = content;
        } else {
            str = null;
        }
        if (j9 != 0) {
            com.facebook.appevents.i.x(this.f11061s, strI);
            com.facebook.appevents.i.x(this.f11081y, str);
        }
        if ((j & 4) != 0) {
            AbstractC0687a.u(this.f11061s, "problem_description_tips");
            com.facebook.appevents.i.y(this.f11061s, this.f11079A);
            com.bumptech.glide.e.I(this.f11062t, "problem_description");
            com.bumptech.glide.e.I(this.f11082z, "problem_image");
            com.bumptech.glide.e.I(this.f11064v, "submit");
            com.facebook.appevents.g.F(this.f11065w, "help_contact");
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11080B != 0;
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
            this.f11080B |= 1;
        }
        return true;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        if (1 != i7) {
            return false;
        }
        this.f11066x = (o4.q) obj;
        synchronized (this) {
            this.f11080B |= 2;
        }
        notifyPropertyChanged(1);
        i();
        return true;
    }
}
