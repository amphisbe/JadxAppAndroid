package b4;

import a5.AbstractC0702b;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.example.shortsky.model.FeedbackDetailsModel;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeLinearLayout;
import h0.AbstractC3574m;
import java.util.List;

/* JADX INFO: renamed from: b4.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0910k0 extends AbstractC0906j0 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ImageView f11376t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TextView f11377u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextView f11378v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f11379w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f11380x;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0910k0(View view) {
        Object[] objArrF = AbstractC3574m.f(view, 6, null);
        super((RecyclerView) objArrF[5], view);
        this.f11380x = -1L;
        this.f11328r.setTag(null);
        ((ShapeLinearLayout) objArrF[0]).setTag(null);
        ImageView imageView = (ImageView) objArrF[1];
        this.f11376t = imageView;
        imageView.setTag(null);
        TextView textView = (TextView) objArrF[2];
        this.f11377u = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArrF[3];
        this.f11378v = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArrF[4];
        this.f11379w = textView3;
        textView3.setTag(null);
        v(view);
        synchronized (this) {
            this.f11380x = 2L;
        }
        i();
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        String str;
        Object obj;
        String str2;
        String str3;
        String str4;
        String time;
        Object avatar;
        String name;
        synchronized (this) {
            j = this.f11380x;
            this.f11380x = 0L;
        }
        FeedbackDetailsModel feedbackDetailsModel = this.f11329s;
        long j9 = j & 3;
        List<String> list = null;
        if (j9 != 0) {
            if (feedbackDetailsModel != null) {
                String content = feedbackDetailsModel.getContent();
                List<String> imageList = feedbackDetailsModel.getImageList();
                avatar = feedbackDetailsModel.getAvatar();
                name = feedbackDetailsModel.getName();
                time = feedbackDetailsModel.getTime();
                str4 = content;
                list = imageList;
            } else {
                str4 = null;
                time = null;
                avatar = null;
                name = null;
            }
            z = (list != null ? list.size() : 0) > 0;
            str2 = str4;
            str3 = time;
            obj = avatar;
            str = name;
        } else {
            str = null;
            obj = null;
            str2 = null;
            str3 = null;
        }
        if (j9 != 0) {
            com.facebook.appevents.i.z(this.f11328r, z);
            AbstractC0702b.w(this.f11376t, obj, Integer.valueOf(R.drawable.my_img_head), Integer.valueOf(R.drawable.my_img_head), 0, false, false, 0, 0, 0, 0);
            com.facebook.appevents.i.x(this.f11377u, str);
            com.facebook.appevents.i.x(this.f11378v, str3);
            com.facebook.appevents.i.x(this.f11379w, str2);
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11380x != 0;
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
        this.f11329s = (FeedbackDetailsModel) obj;
        synchronized (this) {
            this.f11380x |= 1;
        }
        notifyPropertyChanged(2);
        i();
        return true;
    }
}
