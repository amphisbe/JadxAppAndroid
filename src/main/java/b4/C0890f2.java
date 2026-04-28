package b4;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;
import com.formal.shortsky.R;
import com.hjq.bar.TitleBar;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.f2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0890f2 extends AbstractC0885e2 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final SparseIntArray f11227y;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final FrameLayout f11228v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f11229w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f11230x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11227y = sparseIntArray;
        sparseIntArray.put(R.id.topBar, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0890f2(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 5, f11227y);
        super(view, (RecyclerView) objArrF[3], (StateLayout) objArrF[1], (TitleBar) objArrF[4]);
        this.f11230x = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrF[0];
        this.f11228v = frameLayout;
        frameLayout.setTag(null);
        TextView textView = (TextView) objArrF[2];
        this.f11229w = textView;
        textView.setTag(null);
        this.f11208r.setTag(null);
        this.f11209s.setTag(null);
        v(view);
        synchronized (this) {
            this.f11230x = 16L;
        }
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    @Override // h0.AbstractC3574m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            r17 = this;
            r1 = r17
            monitor-enter(r17)
            long r2 = r1.f11230x     // Catch: java.lang.Throwable -> L8c
            r4 = 0
            r1.f11230x = r4     // Catch: java.lang.Throwable -> L8c
            monitor-exit(r17)     // Catch: java.lang.Throwable -> L8c
            w4.E r0 = r1.f11211u
            r6 = 31
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 28
            r9 = 26
            r11 = 25
            r13 = 0
            if (r6 == 0) goto L6a
            long r14 = r2 & r11
            int r6 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r6 == 0) goto L33
            if (r0 == 0) goto L25
            androidx.lifecycle.MutableLiveData r6 = r0.f38477f
            goto L26
        L25:
            r6 = r13
        L26:
            r14 = 0
            r1.z(r14, r6)
            if (r6 == 0) goto L33
            java.lang.Object r6 = r6.getValue()
            java.lang.String r6 = (java.lang.String) r6
            goto L34
        L33:
            r6 = r13
        L34:
            long r14 = r2 & r9
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r14 == 0) goto L4d
            if (r0 == 0) goto L3f
            androidx.lifecycle.MutableLiveData r14 = r0.f6312b
            goto L40
        L3f:
            r14 = r13
        L40:
            r15 = 1
            r1.z(r15, r14)
            if (r14 == 0) goto L4d
            java.lang.Object r14 = r14.getValue()
            P3.g r14 = (P3.g) r14
            goto L4e
        L4d:
            r14 = r13
        L4e:
            long r15 = r2 & r7
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r15 == 0) goto L67
            if (r0 == 0) goto L59
            androidx.lifecycle.MutableLiveData r0 = r0.f38475d
            goto L5a
        L59:
            r0 = r13
        L5a:
            r15 = 2
            r1.z(r15, r0)
            if (r0 == 0) goto L67
            java.lang.Object r0 = r0.getValue()
            r13 = r0
            java.util.List r13 = (java.util.List) r13
        L67:
            r0 = r13
            r13 = r6
            goto L6c
        L6a:
            r0 = r13
            r14 = r0
        L6c:
            long r11 = r11 & r2
            int r6 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r6 == 0) goto L76
            android.widget.TextView r6 = r1.f11229w
            com.facebook.appevents.i.x(r6, r13)
        L76:
            long r6 = r2 & r7
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r6 == 0) goto L81
            androidx.recyclerview.widget.RecyclerView r6 = r1.f11208r
            Q3.b.a(r6, r0)
        L81:
            long r2 = r2 & r9
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L8b
            com.drake.statelayout.StateLayout r0 = r1.f11209s
            com.bumptech.glide.d.n(r0, r14)
        L8b:
            return
        L8c:
            r0 = move-exception
            monitor-exit(r17)     // Catch: java.lang.Throwable -> L8c
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b4.C0890f2.b():void");
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11230x != 0;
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
                this.f11230x |= 1;
            }
            return true;
        }
        if (i7 == 1) {
            if (i9 != 0) {
                return false;
            }
            synchronized (this) {
                this.f11230x |= 2;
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
            this.f11230x |= 4;
        }
        return true;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        if (1 != i7) {
            return false;
        }
        this.f11211u = (w4.E) obj;
        synchronized (this) {
            this.f11230x |= 8;
        }
        notifyPropertyChanged(1);
        i();
        return true;
    }
}
