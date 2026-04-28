package b4;

import a5.AbstractC0702b;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.example.shortsky.model.FeedbackHistoryModel;
import com.example.shortsky.model.MyItemModel;
import com.example.shortsky.model.WithdrawTypeModel;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0922n0 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f11425r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final LinearLayout f11426s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f11427t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f11428u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Object f11429v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final View f11430w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Object f11431x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0922n0(View view, LinearLayout linearLayout, int i7) {
        super(view, 0, null);
        this.f11425r = i7;
        switch (i7) {
            case 2:
                super(view, 1, null);
                this.f11426s = linearLayout;
                break;
            default:
                this.f11426s = linearLayout;
                break;
        }
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        String stateText;
        int textColor;
        String time;
        String title;
        long j9;
        int icon;
        String title2;
        boolean redDot;
        long j10;
        String showName;
        boolean isSelected;
        int icon2;
        switch (this.f11425r) {
            case 0:
                synchronized (this) {
                    j = this.f11428u;
                    this.f11428u = 0L;
                    break;
                }
                FeedbackHistoryModel feedbackHistoryModel = (FeedbackHistoryModel) this.f11429v;
                long j11 = j & 3;
                if (j11 == 0 || feedbackHistoryModel == null) {
                    stateText = null;
                    textColor = 0;
                    time = null;
                    title = null;
                } else {
                    stateText = feedbackHistoryModel.getStateText();
                    textColor = feedbackHistoryModel.getTextColor();
                    title = feedbackHistoryModel.getTitle();
                    time = feedbackHistoryModel.getTime();
                }
                if (j11 != 0) {
                    com.facebook.appevents.i.x(this.f11427t, title);
                    com.facebook.appevents.i.x((TextView) this.f11430w, time);
                    com.facebook.appevents.i.x((TextView) this.f11431x, stateText);
                    ((TextView) this.f11431x).setTextColor(textColor);
                    return;
                }
                return;
            case 1:
                synchronized (this) {
                    j9 = this.f11428u;
                    this.f11428u = 0L;
                    break;
                }
                MyItemModel myItemModel = (MyItemModel) this.f11431x;
                long j12 = j9 & 3;
                String str = null;
                if (j12 != 0) {
                    if (myItemModel != null) {
                        redDot = myItemModel.getRedDot();
                        title2 = myItemModel.getTitle();
                        icon = myItemModel.getIcon();
                    } else {
                        icon = 0;
                        title2 = null;
                        redDot = false;
                    }
                    if (j12 != 0) {
                        j9 |= redDot ? 8L : 4L;
                    }
                    i = redDot ? 0 : 8;
                    str = title2;
                } else {
                    icon = 0;
                }
                if ((j9 & 3) != 0) {
                    ((ImageView) this.f11429v).setVisibility(i);
                    AbstractC0702b.B((ImageView) this.f11430w, icon);
                    com.facebook.appevents.i.x(this.f11427t, str);
                    return;
                }
                return;
            default:
                synchronized (this) {
                    j10 = this.f11428u;
                    this.f11428u = 0L;
                    break;
                }
                WithdrawTypeModel withdrawTypeModel = (WithdrawTypeModel) this.f11429v;
                long j13 = 3 & j10;
                if (j13 == 0 || withdrawTypeModel == null) {
                    showName = null;
                    isSelected = false;
                    icon2 = 0;
                } else {
                    icon2 = withdrawTypeModel.getIcon();
                    showName = withdrawTypeModel.getShowName();
                    isSelected = withdrawTypeModel.getIsSelected();
                }
                if (j13 != 0) {
                    AbstractC0702b.w((ImageView) this.f11430w, Integer.valueOf(icon2), 0, 0, 0, false, false, 0, 0, 0, 0);
                    com.facebook.appevents.i.x(this.f11427t, showName);
                    com.facebook.appevents.i.z((ImageView) this.f11431x, isSelected);
                }
                if ((j10 & 2) != 0) {
                    com.bumptech.glide.e.H(this.f11427t);
                    return;
                }
                return;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        switch (this.f11425r) {
            case 0:
                synchronized (this) {
                    try {
                        return this.f11428u != 0;
                    } finally {
                    }
                }
            case 1:
                synchronized (this) {
                    try {
                        return this.f11428u != 0;
                    } finally {
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.f11428u != 0;
                    } finally {
                    }
                }
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean g(int i7, int i9, Object obj) {
        switch (this.f11425r) {
            case 0:
                return false;
            case 1:
                if (i7 != 0) {
                    return false;
                }
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f11428u |= 1;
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
                    this.f11428u |= 1;
                    break;
                }
                return true;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        switch (this.f11425r) {
            case 0:
                if (2 != i7) {
                    return false;
                }
                this.f11429v = (FeedbackHistoryModel) obj;
                synchronized (this) {
                    this.f11428u |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            case 1:
                if (2 != i7) {
                    return false;
                }
                MyItemModel myItemModel = (MyItemModel) obj;
                A(0, myItemModel);
                this.f11431x = myItemModel;
                synchronized (this) {
                    this.f11428u |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            default:
                if (2 != i7) {
                    return false;
                }
                WithdrawTypeModel withdrawTypeModel = (WithdrawTypeModel) obj;
                A(0, withdrawTypeModel);
                this.f11429v = withdrawTypeModel;
                synchronized (this) {
                    this.f11428u |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0922n0(int i7, View view) {
        this.f11425r = i7;
        switch (i7) {
            case 2:
                Object[] objArrF = AbstractC3574m.f(view, 4, null);
                this(view, (LinearLayout) objArrF[0], 2);
                this.f11428u = -1L;
                this.f11426s.setTag(null);
                ImageView imageView = (ImageView) objArrF[1];
                this.f11430w = imageView;
                imageView.setTag(null);
                TextView textView = (TextView) objArrF[2];
                this.f11427t = textView;
                textView.setTag(null);
                ImageView imageView2 = (ImageView) objArrF[3];
                this.f11431x = imageView2;
                imageView2.setTag(null);
                v(view);
                synchronized (this) {
                    this.f11428u = 2L;
                    break;
                }
                i();
                return;
            default:
                Object[] objArrF2 = AbstractC3574m.f(view, 4, null);
                this(view, (LinearLayout) objArrF2[0], 0);
                this.f11428u = -1L;
                this.f11426s.setTag(null);
                TextView textView2 = (TextView) objArrF2[1];
                this.f11427t = textView2;
                textView2.setTag(null);
                TextView textView3 = (TextView) objArrF2[2];
                this.f11430w = textView3;
                textView3.setTag(null);
                TextView textView4 = (TextView) objArrF2[3];
                this.f11431x = textView4;
                textView4.setTag(null);
                v(view);
                synchronized (this) {
                    this.f11428u = 2L;
                    break;
                }
                i();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0922n0(View view, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, TextView textView) {
        super(view, 1, null);
        this.f11425r = 1;
        this.f11429v = imageView;
        this.f11430w = imageView2;
        this.f11426s = linearLayout;
        this.f11427t = textView;
    }
}
