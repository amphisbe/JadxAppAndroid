package b4;

import a5.AbstractC0702b;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.example.shortsky.model.HelpTitleModel;
import com.hjq.shape.layout.ShapeLinearLayout;
import h0.AbstractC3574m;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class P0 extends O0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ImageView f10910u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextView f10911v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ImageView f10912w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final View f10913x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f10914y;

    /* JADX WARN: Illegal instructions before constructor call */
    public P0(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 6, null);
        super(view, (RecyclerView) objArrF[5], (ShapeLinearLayout) objArrF[0]);
        this.f10914y = -1L;
        this.f10894r.setTag(null);
        this.f10895s.setTag(null);
        ImageView imageView = (ImageView) objArrF[1];
        this.f10910u = imageView;
        imageView.setTag(null);
        TextView textView = (TextView) objArrF[2];
        this.f10911v = textView;
        textView.setTag(null);
        ImageView imageView2 = (ImageView) objArrF[3];
        this.f10912w = imageView2;
        imageView2.setTag(null);
        View view2 = (View) objArrF[4];
        this.f10913x = view2;
        view2.setTag(null);
        v(view);
        synchronized (this) {
            this.f10914y = 2L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        String icon;
        String str;
        boolean z3;
        int i7;
        List<HelpTitleModel.ContentModel> list;
        String title;
        boolean checked;
        synchronized (this) {
            j = this.f10914y;
            this.f10914y = 0L;
        }
        HelpTitleModel helpTitleModel = this.f10896t;
        long j9 = j & 3;
        List<HelpTitleModel.ContentModel> list2 = null;
        if (j9 != 0) {
            if (helpTitleModel != null) {
                checked = helpTitleModel.getChecked();
                title = helpTitleModel.getTitle();
                icon = helpTitleModel.getIcon();
                list = helpTitleModel.getList();
            } else {
                list = null;
                title = null;
                icon = null;
                checked = false;
            }
            if (j9 != 0) {
                j |= checked ? 8L : 4L;
            }
            i7 = checked ? 0 : -90;
            str = title;
            boolean z7 = checked;
            list2 = list;
            z3 = z7;
        } else {
            icon = null;
            str = null;
            z3 = false;
            i7 = 0;
        }
        if ((j & 3) != 0) {
            Q3.b.a(this.f10894r, list2);
            com.facebook.appevents.i.z(this.f10894r, z3);
            AbstractC0702b.w(this.f10910u, icon, 0, 0, 0, false, false, 0, 0, 0, 0);
            com.facebook.appevents.i.x(this.f10911v, str);
            com.facebook.appevents.i.z(this.f10913x, z3);
            if (AbstractC3574m.f32514l >= 11) {
                this.f10912w.setRotation(i7);
            }
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10914y != 0;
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
            this.f10914y |= 1;
        }
        return true;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        if (2 != i7) {
            return false;
        }
        HelpTitleModel helpTitleModel = (HelpTitleModel) obj;
        A(0, helpTitleModel);
        this.f10896t = helpTitleModel;
        synchronized (this) {
            this.f10914y |= 1;
        }
        notifyPropertyChanged(2);
        i();
        return true;
    }
}
