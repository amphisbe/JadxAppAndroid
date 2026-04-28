package b4;

import a5.AbstractC0702b;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.example.shortsky.model.VideoModel;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class T0 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f10976r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final LinearLayout f10977s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public VideoModel f10978t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ImageView f10979u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final TextView f10980v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f10981w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ T0(View view, LinearLayout linearLayout, int i7) {
        super(view, 1, null);
        this.f10976r = i7;
        this.f10977s = linearLayout;
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        String title;
        String cover;
        long j9;
        String title2;
        String cover2;
        long j10;
        String title3;
        String cover3;
        long j11;
        String title4;
        String cover4;
        switch (this.f10976r) {
            case 0:
                synchronized (this) {
                    j = this.f10981w;
                    this.f10981w = 0L;
                    break;
                }
                VideoModel videoModel = this.f10978t;
                long j12 = j & 3;
                if (j12 == 0 || videoModel == null) {
                    title = null;
                    cover = null;
                } else {
                    title = videoModel.getTitle();
                    cover = videoModel.getCover();
                }
                if (j12 != 0) {
                    AbstractC0702b.w(this.f10979u, cover, null, null, 8, false, false, 0, 0, 0, 0);
                    com.facebook.appevents.i.x(this.f10980v, title);
                    return;
                }
                return;
            case 1:
                synchronized (this) {
                    j9 = this.f10981w;
                    this.f10981w = 0L;
                    break;
                }
                VideoModel videoModel2 = this.f10978t;
                long j13 = j9 & 3;
                if (j13 == 0 || videoModel2 == null) {
                    title2 = null;
                    cover2 = null;
                } else {
                    title2 = videoModel2.getTitle();
                    cover2 = videoModel2.getCover();
                }
                if (j13 != 0) {
                    AbstractC0702b.w(this.f10979u, cover2, null, null, 8, false, false, 0, 0, 0, 0);
                    com.facebook.appevents.i.x(this.f10980v, title2);
                    return;
                }
                return;
            case 2:
                synchronized (this) {
                    j10 = this.f10981w;
                    this.f10981w = 0L;
                    break;
                }
                VideoModel videoModel3 = this.f10978t;
                long j14 = j10 & 3;
                if (j14 == 0 || videoModel3 == null) {
                    title3 = null;
                    cover3 = null;
                } else {
                    title3 = videoModel3.getTitle();
                    cover3 = videoModel3.getCover();
                }
                if (j14 != 0) {
                    AbstractC0702b.w(this.f10979u, cover3, null, null, 8, false, false, 0, 0, 0, 0);
                    com.facebook.appevents.i.x(this.f10980v, title3);
                    return;
                }
                return;
            default:
                synchronized (this) {
                    j11 = this.f10981w;
                    this.f10981w = 0L;
                    break;
                }
                VideoModel videoModel4 = this.f10978t;
                long j15 = j11 & 3;
                if (j15 == 0 || videoModel4 == null) {
                    title4 = null;
                    cover4 = null;
                } else {
                    title4 = videoModel4.getTitle();
                    cover4 = videoModel4.getCover();
                }
                if (j15 != 0) {
                    AbstractC0702b.w(this.f10979u, cover4, null, null, 8, false, false, 0, 0, 0, 0);
                    com.facebook.appevents.i.x(this.f10980v, title4);
                    return;
                }
                return;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        switch (this.f10976r) {
            case 0:
                synchronized (this) {
                    try {
                        return this.f10981w != 0;
                    } finally {
                    }
                }
            case 1:
                synchronized (this) {
                    try {
                        return this.f10981w != 0;
                    } finally {
                    }
                }
            case 2:
                synchronized (this) {
                    try {
                        return this.f10981w != 0;
                    } finally {
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.f10981w != 0;
                    } finally {
                    }
                }
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean g(int i7, int i9, Object obj) {
        switch (this.f10976r) {
            case 0:
                if (i7 != 0) {
                    return false;
                }
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f10981w |= 1;
                    break;
                }
                return true;
            case 1:
                if (i7 != 0) {
                    return false;
                }
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f10981w |= 1;
                    break;
                }
                return true;
            case 2:
                if (i7 != 0) {
                    return false;
                }
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f10981w |= 1;
                    break;
                }
                return true;
            default:
                if (i7 != 0) {
                    return false;
                }
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f10981w |= 1;
                    break;
                }
                return true;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        switch (this.f10976r) {
            case 0:
                if (2 != i7) {
                    return false;
                }
                VideoModel videoModel = (VideoModel) obj;
                A(0, videoModel);
                this.f10978t = videoModel;
                synchronized (this) {
                    this.f10981w |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            case 1:
                if (2 != i7) {
                    return false;
                }
                VideoModel videoModel2 = (VideoModel) obj;
                A(0, videoModel2);
                this.f10978t = videoModel2;
                synchronized (this) {
                    this.f10981w |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            case 2:
                if (2 != i7) {
                    return false;
                }
                VideoModel videoModel3 = (VideoModel) obj;
                A(0, videoModel3);
                this.f10978t = videoModel3;
                synchronized (this) {
                    this.f10981w |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            default:
                if (2 != i7) {
                    return false;
                }
                VideoModel videoModel4 = (VideoModel) obj;
                A(0, videoModel4);
                this.f10978t = videoModel4;
                synchronized (this) {
                    this.f10981w |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public T0(int i7, View view) {
        this.f10976r = i7;
        switch (i7) {
            case 1:
                Object[] objArrF = AbstractC3574m.f(view, 3, null);
                this(view, (LinearLayout) objArrF[0], 1);
                this.f10981w = -1L;
                this.f10977s.setTag(null);
                ImageView imageView = (ImageView) objArrF[1];
                this.f10979u = imageView;
                imageView.setTag(null);
                TextView textView = (TextView) objArrF[2];
                this.f10980v = textView;
                textView.setTag(null);
                v(view);
                synchronized (this) {
                    this.f10981w = 2L;
                    break;
                }
                i();
                return;
            case 2:
                Object[] objArrF2 = AbstractC3574m.f(view, 3, null);
                this(view, (LinearLayout) objArrF2[0], 2);
                this.f10981w = -1L;
                this.f10977s.setTag(null);
                ImageView imageView2 = (ImageView) objArrF2[1];
                this.f10979u = imageView2;
                imageView2.setTag(null);
                TextView textView2 = (TextView) objArrF2[2];
                this.f10980v = textView2;
                textView2.setTag(null);
                v(view);
                synchronized (this) {
                    this.f10981w = 2L;
                    break;
                }
                i();
                return;
            case 3:
                Object[] objArrF3 = AbstractC3574m.f(view, 3, null);
                this(view, (LinearLayout) objArrF3[0], 3);
                this.f10981w = -1L;
                this.f10977s.setTag(null);
                ImageView imageView3 = (ImageView) objArrF3[1];
                this.f10979u = imageView3;
                imageView3.setTag(null);
                TextView textView3 = (TextView) objArrF3[2];
                this.f10980v = textView3;
                textView3.setTag(null);
                v(view);
                synchronized (this) {
                    this.f10981w = 2L;
                    break;
                }
                i();
                return;
            default:
                Object[] objArrF4 = AbstractC3574m.f(view, 3, null);
                this(view, (LinearLayout) objArrF4[0], 0);
                this.f10981w = -1L;
                this.f10977s.setTag(null);
                ImageView imageView4 = (ImageView) objArrF4[1];
                this.f10979u = imageView4;
                imageView4.setTag(null);
                TextView textView4 = (TextView) objArrF4[2];
                this.f10980v = textView4;
                textView4.setTag(null);
                v(view);
                synchronized (this) {
                    this.f10981w = 2L;
                    break;
                }
                i();
                return;
        }
    }
}
