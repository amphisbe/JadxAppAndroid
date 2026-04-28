package b4;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.example.shortsky.model.CollectAddModel;
import com.example.shortsky.model.InviteRuleModel;
import com.example.shortsky.model.PointRuleModel;
import com.example.shortsky.model.WDReward;
import com.example.shortsky.model.WinningRecordModel;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.m1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0919m1 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f11413r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TextView f11414s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f11415t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Object f11416u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Object f11417v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0919m1(View view, TextView textView, int i7) {
        super(view, 0, null);
        this.f11413r = i7;
        this.f11414s = textView;
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        String coins;
        String text;
        long j9;
        String content;
        String title;
        long j10;
        long j11;
        int max;
        String strProgressStr;
        int leftCoin;
        long j12;
        long j13;
        String coins2;
        String time;
        switch (this.f11413r) {
            case 0:
                synchronized (this) {
                    j = this.f11415t;
                    this.f11415t = 0L;
                    break;
                }
                InviteRuleModel inviteRuleModel = (InviteRuleModel) this.f11416u;
                long j14 = j & 3;
                if (j14 == 0 || inviteRuleModel == null) {
                    coins = null;
                    text = null;
                } else {
                    coins = inviteRuleModel.getCoins();
                    text = inviteRuleModel.getText();
                }
                if (j14 != 0) {
                    com.facebook.appevents.i.x(this.f11414s, coins);
                    com.facebook.appevents.i.x((TextView) this.f11417v, text);
                    return;
                }
                return;
            case 1:
                synchronized (this) {
                    j9 = this.f11415t;
                    this.f11415t = 0L;
                    break;
                }
                PointRuleModel pointRuleModel = (PointRuleModel) this.f11416u;
                long j15 = 3 & j9;
                if (j15 == 0 || pointRuleModel == null) {
                    content = null;
                    title = null;
                } else {
                    content = pointRuleModel.getContent();
                    title = pointRuleModel.getTitle();
                }
                if (j15 != 0) {
                    com.facebook.appevents.i.x((ShapeTextView) this.f11417v, title);
                    com.facebook.appevents.i.x(this.f11414s, content);
                }
                if ((j9 & 2) != 0) {
                    com.bumptech.glide.e.H(this.f11414s);
                    return;
                }
                return;
            case 2:
                synchronized (this) {
                    j10 = this.f11415t;
                    this.f11415t = 0L;
                    break;
                }
                WDReward wDReward = (WDReward) this.f11416u;
                long j16 = 3 & j10;
                String coin = (j16 == 0 || wDReward == null) ? null : wDReward.getCoin();
                if ((j10 & 2) != 0) {
                    com.bumptech.glide.e.I((ShapeTextView) this.f11417v, "reward_received");
                }
                if (j16 != 0) {
                    com.facebook.appevents.i.x(this.f11414s, coin);
                    return;
                }
                return;
            case 3:
                synchronized (this) {
                    j11 = this.f11415t;
                    this.f11415t = 0L;
                    break;
                }
                WDReward wDReward2 = (WDReward) this.f11416u;
                long j17 = j11 & 3;
                if (j17 == 0 || wDReward2 == null) {
                    max = 0;
                    strProgressStr = null;
                    leftCoin = 0;
                } else {
                    max = wDReward2.getMax();
                    strProgressStr = wDReward2.progressStr();
                    leftCoin = wDReward2.getLeftCoin();
                }
                if (j17 != 0) {
                    ((ProgressBar) this.f11417v).setMax(max);
                    ((ProgressBar) this.f11417v).setProgress(leftCoin);
                    com.facebook.appevents.i.x(this.f11414s, strProgressStr);
                    return;
                }
                return;
            case 4:
                synchronized (this) {
                    j12 = this.f11415t;
                    this.f11415t = 0L;
                    break;
                }
                CollectAddModel collectAddModel = (CollectAddModel) this.f11417v;
                long j18 = 3 & j12;
                boolean isShow = (j18 == 0 || collectAddModel == null) ? false : collectAddModel.getIsShow();
                if (j18 != 0) {
                    com.facebook.appevents.i.z((FrameLayout) this.f11416u, isShow);
                }
                if ((j12 & 2) != 0) {
                    com.bumptech.glide.e.H(this.f11414s);
                    com.bumptech.glide.e.I(this.f11414s, "mylist_button_add");
                    return;
                }
                return;
            default:
                synchronized (this) {
                    j13 = this.f11415t;
                    this.f11415t = 0L;
                    break;
                }
                WinningRecordModel winningRecordModel = (WinningRecordModel) this.f11416u;
                long j19 = j13 & 3;
                if (j19 == 0 || winningRecordModel == null) {
                    coins2 = null;
                    time = null;
                } else {
                    coins2 = winningRecordModel.getCoins();
                    time = winningRecordModel.getTime();
                }
                if (j19 != 0) {
                    com.facebook.appevents.i.x(this.f11414s, coins2);
                    com.facebook.appevents.i.x((TextView) this.f11417v, time);
                    return;
                }
                return;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        switch (this.f11413r) {
            case 0:
                synchronized (this) {
                    try {
                        return this.f11415t != 0;
                    } finally {
                    }
                }
            case 1:
                synchronized (this) {
                    try {
                        return this.f11415t != 0;
                    } finally {
                    }
                }
            case 2:
                synchronized (this) {
                    try {
                        return this.f11415t != 0;
                    } finally {
                    }
                }
            case 3:
                synchronized (this) {
                    try {
                        return this.f11415t != 0;
                    } finally {
                    }
                }
            case 4:
                synchronized (this) {
                    try {
                        return this.f11415t != 0;
                    } finally {
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.f11415t != 0;
                    } finally {
                    }
                }
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean g(int i7, int i9, Object obj) {
        switch (this.f11413r) {
            case 0:
                return false;
            case 1:
                return false;
            case 2:
                return false;
            case 3:
                return false;
            case 4:
                if (i7 != 0) {
                    return false;
                }
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f11415t |= 1;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        switch (this.f11413r) {
            case 0:
                if (2 != i7) {
                    return false;
                }
                this.f11416u = (InviteRuleModel) obj;
                synchronized (this) {
                    this.f11415t |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            case 1:
                if (2 != i7) {
                    return false;
                }
                this.f11416u = (PointRuleModel) obj;
                synchronized (this) {
                    this.f11415t |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            case 2:
                if (2 != i7) {
                    return false;
                }
                this.f11416u = (WDReward) obj;
                synchronized (this) {
                    this.f11415t |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            case 3:
                if (2 != i7) {
                    return false;
                }
                this.f11416u = (WDReward) obj;
                synchronized (this) {
                    this.f11415t |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            case 4:
                if (2 != i7) {
                    return false;
                }
                CollectAddModel collectAddModel = (CollectAddModel) obj;
                A(0, collectAddModel);
                this.f11417v = collectAddModel;
                synchronized (this) {
                    this.f11415t |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            default:
                if (2 != i7) {
                    return false;
                }
                this.f11416u = (WinningRecordModel) obj;
                synchronized (this) {
                    this.f11415t |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0919m1(int i7, View view) {
        super(view, 0, null);
        this.f11413r = i7;
        switch (i7) {
            case 1:
                Object[] objArrF = AbstractC3574m.f(view, 3, null);
                super(view, 0, null);
                this.f11415t = -1L;
                ((LinearLayout) objArrF[0]).setTag(null);
                ShapeTextView shapeTextView = (ShapeTextView) objArrF[1];
                this.f11417v = shapeTextView;
                shapeTextView.setTag(null);
                TextView textView = (TextView) objArrF[2];
                this.f11414s = textView;
                textView.setTag(null);
                v(view);
                synchronized (this) {
                    this.f11415t = 2L;
                    break;
                }
                i();
                return;
            case 2:
                Object[] objArrF2 = AbstractC3574m.f(view, 3, null);
                this(view, (TextView) objArrF2[1], 2);
                this.f11415t = -1L;
                ((ShapeLinearLayout) objArrF2[0]).setTag(null);
                ShapeTextView shapeTextView2 = (ShapeTextView) objArrF2[2];
                this.f11417v = shapeTextView2;
                shapeTextView2.setTag(null);
                this.f11414s.setTag(null);
                v(view);
                synchronized (this) {
                    this.f11415t = 2L;
                    break;
                }
                i();
                return;
            case 3:
                Object[] objArrF3 = AbstractC3574m.f(view, 3, null);
                this(view, (TextView) objArrF3[1], 3);
                this.f11415t = -1L;
                ((ShapeLinearLayout) objArrF3[0]).setTag(null);
                ProgressBar progressBar = (ProgressBar) objArrF3[2];
                this.f11417v = progressBar;
                progressBar.setTag(null);
                this.f11414s.setTag(null);
                v(view);
                synchronized (this) {
                    this.f11415t = 2L;
                    break;
                }
                i();
                return;
            case 4:
                Object[] objArrF4 = AbstractC3574m.f(view, 2, null);
                FrameLayout frameLayout = (FrameLayout) objArrF4[0];
                this.f11413r = 4;
                super(view, 1, null);
                this.f11416u = frameLayout;
                this.f11415t = -1L;
                ((FrameLayout) this.f11416u).setTag(null);
                TextView textView2 = (TextView) objArrF4[1];
                this.f11414s = textView2;
                textView2.setTag(null);
                v(view);
                synchronized (this) {
                    this.f11415t = 2L;
                    break;
                }
                i();
                return;
            case 5:
                Object[] objArrF5 = AbstractC3574m.f(view, 3, null);
                super(view, 0, null);
                this.f11415t = -1L;
                ((LinearLayout) objArrF5[0]).setTag(null);
                TextView textView3 = (TextView) objArrF5[1];
                this.f11414s = textView3;
                textView3.setTag(null);
                TextView textView4 = (TextView) objArrF5[2];
                this.f11417v = textView4;
                textView4.setTag(null);
                v(view);
                synchronized (this) {
                    this.f11415t = 2L;
                    break;
                }
                i();
                return;
            default:
                Object[] objArrF6 = AbstractC3574m.f(view, 3, null);
                this.f11415t = -1L;
                ((ShapeLinearLayout) objArrF6[0]).setTag(null);
                TextView textView5 = (TextView) objArrF6[1];
                this.f11414s = textView5;
                textView5.setTag(null);
                TextView textView6 = (TextView) objArrF6[2];
                this.f11417v = textView6;
                textView6.setTag(null);
                v(view);
                synchronized (this) {
                    this.f11415t = 2L;
                    break;
                }
                i();
                return;
        }
    }
}
