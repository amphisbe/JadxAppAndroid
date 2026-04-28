package b4;

import a5.AbstractC0702b;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.example.shortsky.model.HomeListTitleModel;
import com.example.shortsky.model.SearchHistoryModel;
import com.example.shortsky.model.SectionModel;
import com.example.shortsky.model.WDReward;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;
import org.libpag.PAGView;

/* JADX INFO: renamed from: b4.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0929p extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f11464r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f11465s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Object f11466t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Object f11467u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0929p(View view, View view2, int i7) {
        super(view, 1, null);
        this.f11464r = i7;
        this.f11466t = view2;
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        String name;
        int checkedTextColor;
        long j9;
        long j10;
        long j11;
        long j12;
        long j13;
        long j14;
        long j15;
        long j16;
        switch (this.f11464r) {
            case 0:
                synchronized (this) {
                    j = this.f11465s;
                    this.f11465s = 0L;
                    break;
                }
                SectionModel sectionModel = (SectionModel) this.f11467u;
                long j17 = j & 3;
                if (j17 == 0 || sectionModel == null) {
                    name = null;
                    checkedTextColor = 0;
                } else {
                    name = sectionModel.getName();
                    checkedTextColor = sectionModel.getCheckedTextColor();
                }
                if (j17 != 0) {
                    com.facebook.appevents.i.x((TextView) this.f11466t, name);
                    ((TextView) this.f11466t).setTextColor(checkedTextColor);
                    return;
                }
                return;
            case 1:
                synchronized (this) {
                    j9 = this.f11465s;
                    this.f11465s = 0L;
                    break;
                }
                c4.r rVar = (c4.r) this.f11467u;
                long j18 = j9 & 3;
                boolean z3 = (j18 == 0 || rVar == null) ? false : rVar.f12120b;
                if (j18 != 0) {
                    com.facebook.appevents.i.l((View) this.f11466t, z3);
                    return;
                }
                return;
            case 2:
                synchronized (this) {
                    j10 = this.f11465s;
                    this.f11465s = 0L;
                    break;
                }
                String str = (String) this.f11466t;
                if ((j10 & 3) != 0) {
                    AbstractC0702b.w((ImageView) this.f11467u, str, null, null, 8, false, false, 0, 0, 0, 0);
                    return;
                }
                return;
            case 3:
                synchronized (this) {
                    j11 = this.f11465s;
                    this.f11465s = 0L;
                    break;
                }
                HomeListTitleModel homeListTitleModel = (HomeListTitleModel) this.f11467u;
                long j19 = j11 & 3;
                String title = (j19 == 0 || homeListTitleModel == null) ? null : homeListTitleModel.getTitle();
                if (j19 != 0) {
                    com.bumptech.glide.e.I((TextView) this.f11466t, title);
                    return;
                }
                return;
            case 4:
                synchronized (this) {
                    j12 = this.f11465s;
                    this.f11465s = 0L;
                    break;
                }
                if ((j12 & 2) != 0) {
                    android.support.v4.media.session.a.L((PAGView) this.f11467u, "pag/start_bg.pag", true, 0);
                    return;
                }
                return;
            case 5:
                synchronized (this) {
                    j13 = this.f11465s;
                    this.f11465s = 0L;
                    break;
                }
                WDReward wDReward = (WDReward) this.f11467u;
                long j20 = j13 & 3;
                String coin = (j20 == 0 || wDReward == null) ? null : wDReward.getCoin();
                if (j20 != 0) {
                    com.facebook.appevents.i.x((TextView) this.f11466t, coin);
                    return;
                }
                return;
            case 6:
                synchronized (this) {
                    j14 = this.f11465s;
                    this.f11465s = 0L;
                    break;
                }
                SearchHistoryModel searchHistoryModel = (SearchHistoryModel) this.f11467u;
                long j21 = j14 & 3;
                String name2 = (j21 == 0 || searchHistoryModel == null) ? null : searchHistoryModel.getName();
                if (j21 != 0) {
                    com.facebook.appevents.i.x((ShapeTextView) this.f11466t, name2);
                    return;
                }
                return;
            case 7:
                synchronized (this) {
                    j15 = this.f11465s;
                    this.f11465s = 0L;
                    break;
                }
                CharSequence charSequence = (CharSequence) this.f11467u;
                if ((j15 & 3) != 0) {
                    com.facebook.appevents.i.x((TextView) this.f11466t, charSequence);
                    return;
                }
                return;
            default:
                synchronized (this) {
                    j16 = this.f11465s;
                    this.f11465s = 0L;
                    break;
                }
                String str2 = (String) this.f11467u;
                if ((j16 & 3) != 0) {
                    com.facebook.appevents.i.x((TextView) this.f11466t, str2);
                    return;
                }
                return;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        switch (this.f11464r) {
            case 0:
                synchronized (this) {
                    try {
                        return this.f11465s != 0;
                    } finally {
                    }
                }
            case 1:
                synchronized (this) {
                    try {
                        return this.f11465s != 0;
                    } finally {
                    }
                }
            case 2:
                synchronized (this) {
                    try {
                        return this.f11465s != 0;
                    } finally {
                    }
                }
            case 3:
                synchronized (this) {
                    try {
                        return this.f11465s != 0;
                    } finally {
                    }
                }
            case 4:
                synchronized (this) {
                    try {
                        return this.f11465s != 0;
                    } finally {
                    }
                }
            case 5:
                synchronized (this) {
                    try {
                        return this.f11465s != 0;
                    } finally {
                    }
                }
            case 6:
                synchronized (this) {
                    try {
                        return this.f11465s != 0;
                    } finally {
                    }
                }
            case 7:
                synchronized (this) {
                    try {
                        return this.f11465s != 0;
                    } finally {
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.f11465s != 0;
                    } finally {
                    }
                }
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean g(int i7, int i9, Object obj) {
        switch (this.f11464r) {
            case 0:
                if (i7 != 0) {
                    return false;
                }
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f11465s |= 1;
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
                    this.f11465s |= 1;
                    break;
                }
                return true;
            case 2:
                return false;
            case 3:
                return false;
            case 4:
                return false;
            case 5:
                return false;
            case 6:
                return false;
            case 7:
                return false;
            default:
                return false;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        switch (this.f11464r) {
            case 0:
                if (2 != i7) {
                    return false;
                }
                SectionModel sectionModel = (SectionModel) obj;
                A(0, sectionModel);
                this.f11467u = sectionModel;
                synchronized (this) {
                    this.f11465s |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            case 1:
                if (2 != i7) {
                    return false;
                }
                c4.r rVar = (c4.r) obj;
                A(0, rVar);
                this.f11467u = rVar;
                synchronized (this) {
                    this.f11465s |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            case 2:
                if (2 != i7) {
                    return false;
                }
                this.f11466t = (String) obj;
                synchronized (this) {
                    this.f11465s |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            case 3:
                if (2 != i7) {
                    return false;
                }
                this.f11467u = (HomeListTitleModel) obj;
                synchronized (this) {
                    this.f11465s |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            case 4:
                if (1 != i7) {
                    return false;
                }
                return true;
            case 5:
                if (2 != i7) {
                    return false;
                }
                this.f11467u = (WDReward) obj;
                synchronized (this) {
                    this.f11465s |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            case 6:
                if (2 != i7) {
                    return false;
                }
                this.f11467u = (SearchHistoryModel) obj;
                synchronized (this) {
                    this.f11465s |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            case 7:
                if (2 != i7) {
                    return false;
                }
                this.f11467u = (CharSequence) obj;
                synchronized (this) {
                    this.f11465s |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            default:
                if (2 != i7) {
                    return false;
                }
                this.f11467u = (String) obj;
                synchronized (this) {
                    this.f11465s |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0929p(View view, View view2, int i7, boolean z3) {
        super(view, 0, null);
        this.f11464r = i7;
        this.f11466t = view2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0929p(int i7, View view) {
        this(view, (TextView) AbstractC3574m.f(view, 1, null)[0], 0);
        this.f11464r = i7;
        switch (i7) {
            case 2:
                Object[] objArrF = AbstractC3574m.f(view, 1, null);
                super(view, 0, null);
                this.f11465s = -1L;
                ImageView imageView = (ImageView) objArrF[0];
                this.f11467u = imageView;
                imageView.setTag(null);
                v(view);
                synchronized (this) {
                    this.f11465s = 2L;
                    break;
                }
                i();
                return;
            case 3:
                Object[] objArrF2 = AbstractC3574m.f(view, 1, null);
                super(view, 0, null);
                this.f11465s = -1L;
                TextView textView = (TextView) objArrF2[0];
                this.f11466t = textView;
                textView.setTag(null);
                v(view);
                synchronized (this) {
                    this.f11465s = 2L;
                    break;
                }
                i();
                return;
            case 4:
                Object[] objArrF3 = AbstractC3574m.f(view, 2, null);
                this(view, (FrameLayout) objArrF3[0], 4, false);
                this.f11465s = -1L;
                ((FrameLayout) this.f11466t).setTag(null);
                PAGView pAGView = (PAGView) objArrF3[1];
                this.f11467u = pAGView;
                pAGView.setTag(null);
                v(view);
                synchronized (this) {
                    this.f11465s = 2L;
                    break;
                }
                i();
                return;
            case 5:
                Object[] objArrF4 = AbstractC3574m.f(view, 2, null);
                this(view, (TextView) objArrF4[1], 5, false);
                this.f11465s = -1L;
                ((ShapeLinearLayout) objArrF4[0]).setTag(null);
                ((TextView) this.f11466t).setTag(null);
                v(view);
                synchronized (this) {
                    this.f11465s = 2L;
                    break;
                }
                i();
                return;
            case 6:
            default:
                this.f11465s = -1L;
                ((TextView) this.f11466t).setTag(null);
                v(view);
                synchronized (this) {
                    this.f11465s = 2L;
                    break;
                }
                i();
                return;
            case 7:
                Object[] objArrF5 = AbstractC3574m.f(view, 1, null);
                super(view, 0, null);
                this.f11465s = -1L;
                TextView textView2 = (TextView) objArrF5[0];
                this.f11466t = textView2;
                textView2.setTag(null);
                v(view);
                synchronized (this) {
                    this.f11465s = 2L;
                    break;
                }
                i();
                return;
        }
    }
}
