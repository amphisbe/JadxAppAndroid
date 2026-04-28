package b4;

import a5.AbstractC0702b;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.example.shortsky.model.HomeBannerModel;
import com.hjq.shape.view.ShapeImageView;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class Q0 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public HomeBannerModel f10926r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final FrameLayout f10927s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ShapeImageView f10928t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TextView f10929u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ImageView f10930v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f10931w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q0(View view) {
        super(view, 0, null);
        Object[] objArrF = AbstractC3574m.f(view, 4, null);
        this.f10931w = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrF[0];
        this.f10927s = frameLayout;
        frameLayout.setTag(null);
        ShapeImageView shapeImageView = (ShapeImageView) objArrF[1];
        this.f10928t = shapeImageView;
        shapeImageView.setTag(null);
        TextView textView = (TextView) objArrF[2];
        this.f10929u = textView;
        textView.setTag(null);
        ImageView imageView = (ImageView) objArrF[3];
        this.f10930v = imageView;
        imageView.setTag(null);
        v(view);
        synchronized (this) {
            this.f10931w = 2L;
        }
        i();
    }

    public final void B(HomeBannerModel homeBannerModel) {
        this.f10926r = homeBannerModel;
        synchronized (this) {
            this.f10931w |= 1;
        }
        notifyPropertyChanged(2);
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        boolean zIsVideoType;
        String str;
        String title;
        synchronized (this) {
            j = this.f10931w;
            this.f10931w = 0L;
        }
        HomeBannerModel homeBannerModel = this.f10926r;
        long j9 = j & 3;
        if (j9 == 0 || homeBannerModel == null) {
            zIsVideoType = false;
            str = null;
            title = null;
        } else {
            zIsVideoType = homeBannerModel.isVideoType();
            String coverUrl = homeBannerModel.getCoverUrl();
            title = homeBannerModel.getTitle();
            str = coverUrl;
        }
        if (j9 != 0) {
            AbstractC0702b.w(this.f10928t, str, null, null, 14, false, false, 0, 0, 0, 0);
            com.facebook.appevents.i.x(this.f10929u, title);
            com.facebook.appevents.i.z(this.f10929u, zIsVideoType);
            com.facebook.appevents.i.z(this.f10930v, zIsVideoType);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f10931w != 0;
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
        B((HomeBannerModel) obj);
        return true;
    }
}
