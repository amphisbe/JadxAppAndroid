package b4;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.example.shortsky.model.HelpTitleModel;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class N0 extends M0 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f10884t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f10885u;

    /* JADX WARN: Illegal instructions before constructor call */
    public N0(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 2, null);
        super(view, (LinearLayout) objArrF[0]);
        this.f10885u = -1L;
        this.f10863r.setTag(null);
        TextView textView = (TextView) objArrF[1];
        this.f10884t = textView;
        textView.setTag(null);
        v(view);
        synchronized (this) {
            this.f10885u = 2L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        synchronized (this) {
            j = this.f10885u;
            this.f10885u = 0L;
        }
        HelpTitleModel.ContentModel contentModel = this.f10864s;
        long j9 = j & 3;
        String name = (j9 == 0 || contentModel == null) ? null : contentModel.getName();
        if (j9 != 0) {
            com.facebook.appevents.i.x(this.f10884t, name);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10885u != 0;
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
        this.f10864s = (HelpTitleModel.ContentModel) obj;
        synchronized (this) {
            this.f10885u |= 1;
        }
        notifyPropertyChanged(2);
        i();
        return true;
    }
}
