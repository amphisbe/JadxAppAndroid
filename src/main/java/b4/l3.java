package b4;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.example.shortsky.model.TopTabModel;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class l3 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ConstraintLayout f11400r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TextView f11401s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f11402t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public TopTabModel f11403u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f11404v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(View view) {
        super(view, 1, null);
        Object[] objArrF = AbstractC3574m.f(view, 3, null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrF[0];
        TextView textView = (TextView) objArrF[2];
        TextView textView2 = (TextView) objArrF[1];
        this.f11400r = constraintLayout;
        this.f11401s = textView;
        this.f11402t = textView2;
        this.f11404v = -1L;
        this.f11400r.setTag(null);
        this.f11401s.setTag(null);
        this.f11402t.setTag(null);
        v(view);
        synchronized (this) {
            this.f11404v = 2L;
        }
        i();
    }

    public final void B(TopTabModel topTabModel) {
        A(0, topTabModel);
        this.f11403u = topTabModel;
        synchronized (this) {
            this.f11404v |= 1;
        }
        notifyPropertyChanged(2);
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        String name;
        boolean zIsShowTag;
        String tag;
        synchronized (this) {
            j = this.f11404v;
            this.f11404v = 0L;
        }
        TopTabModel topTabModel = this.f11403u;
        long j9 = j & 3;
        if (j9 == 0 || topTabModel == null) {
            name = null;
            zIsShowTag = false;
            tag = null;
        } else {
            name = topTabModel.getName();
            zIsShowTag = topTabModel.isShowTag();
            tag = topTabModel.getTag();
        }
        if (j9 != 0) {
            com.facebook.appevents.i.z(this.f11401s, zIsShowTag);
            com.facebook.appevents.i.x(this.f11401s, tag);
            com.facebook.appevents.i.x(this.f11402t, name);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11404v != 0;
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
            this.f11404v |= 1;
        }
        return true;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        if (2 != i7) {
            return false;
        }
        B((TopTabModel) obj);
        return true;
    }
}
