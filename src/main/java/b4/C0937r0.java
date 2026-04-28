package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;
import com.formal.shortsky.R;
import com.hjq.bar.TitleBar;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0937r0 extends AbstractC0934q0 {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final SparseIntArray f11511C;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final ShapeTextView f11512A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f11513B;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f11514y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f11515z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11511C = sparseIntArray;
        sparseIntArray.put(R.id.ll_coin, 8);
        sparseIntArray.put(R.id.listState, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0937r0(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 10, f11511C);
        super(view, (StateLayout) objArrF[9], (LinearLayout) objArrF[8], (RecyclerView) objArrF[6], (StateLayout) objArrF[2], (TitleBar) objArrF[1], (TextView) objArrF[3]);
        this.f11513B = -1L;
        ((LinearLayout) objArrF[0]).setTag(null);
        TextView textView = (TextView) objArrF[4];
        this.f11514y = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArrF[5];
        this.f11515z = textView2;
        textView2.setTag(null);
        ShapeTextView shapeTextView = (ShapeTextView) objArrF[7];
        this.f11512A = shapeTextView;
        shapeTextView.setTag(null);
        this.f11483t.setTag(null);
        this.f11484u.setTag(null);
        this.f11485v.setTag(null);
        this.f11486w.setTag(null);
        v(view);
        synchronized (this) {
            this.f11513B = 16L;
        }
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0076  */
    @Override // h0.AbstractC3574m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            r18 = this;
            r1 = r18
            monitor-enter(r18)
            long r2 = r1.f11513B     // Catch: java.lang.Throwable -> Lbb
            r4 = 0
            r1.f11513B = r4     // Catch: java.lang.Throwable -> Lbb
            monitor-exit(r18)     // Catch: java.lang.Throwable -> Lbb
            k4.y r0 = r1.f11487x
            r6 = 31
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 28
            r9 = 26
            r11 = 25
            if (r6 == 0) goto L79
            long r14 = r2 & r11
            int r6 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r6 == 0) goto L32
            if (r0 == 0) goto L24
            androidx.lifecycle.MutableLiveData r6 = r0.f6312b
            goto L25
        L24:
            r6 = 0
        L25:
            r14 = 0
            r1.z(r14, r6)
            if (r6 == 0) goto L32
            java.lang.Object r6 = r6.getValue()
            P3.g r6 = (P3.g) r6
            goto L33
        L32:
            r6 = 0
        L33:
            long r14 = r2 & r9
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r14 == 0) goto L58
            if (r0 == 0) goto L3e
            androidx.lifecycle.MutableLiveData r14 = r0.f33873d
            goto L3f
        L3e:
            r14 = 0
        L3f:
            r15 = 1
            r1.z(r15, r14)
            if (r14 == 0) goto L4c
            java.lang.Object r14 = r14.getValue()
            com.example.shortsky.data.Yue r14 = (com.example.shortsky.data.Yue) r14
            goto L4d
        L4c:
            r14 = 0
        L4d:
            if (r14 == 0) goto L58
            java.lang.String r15 = r14.getJinbi()
            java.lang.String r14 = r14.getBaoshi()
            goto L5a
        L58:
            r14 = 0
            r15 = 0
        L5a:
            long r16 = r2 & r7
            int r16 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r16 == 0) goto L76
            if (r0 == 0) goto L65
            androidx.lifecycle.MutableLiveData r0 = r0.f33872c
            goto L66
        L65:
            r0 = 0
        L66:
            r13 = 2
            r1.z(r13, r0)
            if (r0 == 0) goto L76
            java.lang.Object r0 = r0.getValue()
            r13 = r0
            java.util.List r13 = (java.util.List) r13
            r0 = r13
            r13 = r14
            goto L7d
        L76:
            r13 = r14
            r0 = 0
            goto L7d
        L79:
            r0 = 0
            r6 = 0
            r13 = 0
            r15 = 0
        L7d:
            long r9 = r9 & r2
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r9 == 0) goto L8c
            android.widget.TextView r9 = r1.f11514y
            com.facebook.appevents.i.x(r9, r13)
            android.widget.TextView r9 = r1.f11486w
            com.facebook.appevents.i.x(r9, r15)
        L8c:
            r9 = 16
            long r9 = r9 & r2
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r9 == 0) goto La6
            android.widget.TextView r9 = r1.f11515z
            com.bumptech.glide.e.H(r9)
            com.hjq.shape.view.ShapeTextView r9 = r1.f11512A
            java.lang.String r10 = "card_details_statement"
            com.bumptech.glide.e.I(r9, r10)
            com.hjq.bar.TitleBar r9 = r1.f11485v
            java.lang.String r10 = "exchange_card"
            com.facebook.appevents.g.F(r9, r10)
        La6:
            long r7 = r7 & r2
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 == 0) goto Lb0
            androidx.recyclerview.widget.RecyclerView r7 = r1.f11483t
            Q3.b.a(r7, r0)
        Lb0:
            long r2 = r2 & r11
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto Lba
            com.drake.statelayout.StateLayout r0 = r1.f11484u
            com.bumptech.glide.d.n(r0, r6)
        Lba:
            return
        Lbb:
            r0 = move-exception
            monitor-exit(r18)     // Catch: java.lang.Throwable -> Lbb
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b4.C0937r0.b():void");
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11513B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean g(int i7, int i9, Object obj) {
        if (i7 == 0) {
            if (i9 != 0) {
                return false;
            }
            synchronized (this) {
                this.f11513B |= 1;
            }
            return true;
        }
        if (i7 == 1) {
            if (i9 != 0) {
                return false;
            }
            synchronized (this) {
                this.f11513B |= 2;
            }
            return true;
        }
        if (i7 != 2) {
            return false;
        }
        if (i9 != 0) {
            return false;
        }
        synchronized (this) {
            this.f11513B |= 4;
        }
        return true;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        if (1 != i7) {
            return false;
        }
        this.f11487x = (k4.y) obj;
        synchronized (this) {
            this.f11513B |= 8;
        }
        notifyPropertyChanged(1);
        i();
        return true;
    }
}
