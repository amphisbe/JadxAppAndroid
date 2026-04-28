package b4;

import a5.AbstractC0702b;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.example.shortsky.common.view.RadiusCardView;
import com.example.shortsky.model.ClassifyTabModel;
import com.example.shortsky.model.CoinRecordModel;
import com.example.shortsky.model.LanguageModel;
import com.example.shortsky.model.PlayOptionsModel;
import com.example.shortsky.model.PointInfoItemModel;
import com.example.shortsky.model.RewardTaskModel;
import com.example.shortsky.model.SectionIndexModel;
import com.example.shortsky.model.VideoModel;
import com.hjq.shape.builder.ShapeDrawableBuilder;
import com.hjq.shape.view.ShapeTextView;
import h0.AbstractC3574m;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: b4.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0917m extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f11405r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TextView f11406s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final View f11407t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f11408u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Object f11409v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Object f11410w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0917m(int i7, View view, ViewGroup viewGroup) {
        super(view, 1, null);
        this.f11405r = i7;
        this.f11409v = viewGroup;
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        int textColor;
        String name;
        boolean checked;
        int checkedBg;
        long j9;
        int i7;
        int background;
        boolean showMore;
        boolean openMore;
        long j10;
        String createTime;
        int iCoinColor;
        String coin;
        String remark;
        long j11;
        String title;
        String cover;
        long j12;
        boolean checked2;
        String name2;
        boolean zIsShowVip;
        long j13;
        String ranking;
        String rewards;
        String season;
        long j14;
        CharSequence charSequenceRewardStr;
        String jianjie;
        String strBtnText;
        long j15;
        boolean checked3;
        String displayName;
        switch (this.f11405r) {
            case 0:
                synchronized (this) {
                    j = this.f11408u;
                    this.f11408u = 0L;
                    break;
                }
                SectionIndexModel sectionIndexModel = (SectionIndexModel) this.f11410w;
                long j16 = j & 3;
                if (j16 == 0 || sectionIndexModel == null) {
                    textColor = 0;
                    name = null;
                    checked = false;
                    checkedBg = 0;
                } else {
                    name = sectionIndexModel.getName();
                    textColor = sectionIndexModel.getTextColor();
                    checked = sectionIndexModel.getChecked();
                    checkedBg = sectionIndexModel.getCheckedBg();
                }
                if (j16 != 0) {
                    com.facebook.appevents.i.v(checkedBg, this.f11406s);
                    com.facebook.appevents.i.x(this.f11406s, name);
                    this.f11406s.setTextColor(textColor);
                    com.facebook.appevents.i.z((ImageView) this.f11407t, checked);
                    return;
                }
                return;
            case 1:
                synchronized (this) {
                    j9 = this.f11408u;
                    this.f11408u = 0L;
                    break;
                }
                ClassifyTabModel classifyTabModel = (ClassifyTabModel) this.f11410w;
                long j17 = j9 & 3;
                boolean z3 = false;
                String name3 = null;
                if (j17 != 0) {
                    if (classifyTabModel != null) {
                        name3 = classifyTabModel.getName();
                        background = classifyTabModel.getBackground();
                        openMore = classifyTabModel.getOpenMore();
                        showMore = classifyTabModel.getShowMore();
                    } else {
                        showMore = false;
                        background = 0;
                        openMore = false;
                    }
                    if (j17 != 0) {
                        j9 |= openMore ? 8L : 4L;
                    }
                    z3 = showMore;
                    i7 = openMore ? 180 : 0;
                } else {
                    i7 = 0;
                    background = 0;
                }
                if ((j9 & 3) != 0) {
                    com.facebook.appevents.i.x(this.f11406s, name3);
                    com.facebook.appevents.i.z((ImageView) this.f11407t, z3);
                    com.facebook.appevents.i.v(background, (LinearLayout) this.f11409v);
                    if (AbstractC3574m.f32514l >= 11) {
                        ((ImageView) this.f11407t).setRotation(i7);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                synchronized (this) {
                    j10 = this.f11408u;
                    this.f11408u = 0L;
                    break;
                }
                CoinRecordModel coinRecordModel = (CoinRecordModel) this.f11409v;
                long j18 = j10 & 3;
                if (j18 == 0 || coinRecordModel == null) {
                    createTime = null;
                    iCoinColor = 0;
                    coin = null;
                    remark = null;
                } else {
                    createTime = coinRecordModel.getCreateTime();
                    coin = coinRecordModel.getCoin();
                    remark = coinRecordModel.getRemark();
                    iCoinColor = coinRecordModel.coinColor();
                }
                if (j18 != 0) {
                    com.facebook.appevents.i.x(this.f11406s, remark);
                    com.facebook.appevents.i.x((TextView) this.f11410w, createTime);
                    com.facebook.appevents.i.x((TextView) this.f11407t, coin);
                    ((TextView) this.f11407t).setTextColor(iCoinColor);
                    return;
                }
                return;
            case 3:
                synchronized (this) {
                    j11 = this.f11408u;
                    this.f11408u = 0L;
                    break;
                }
                VideoModel videoModel = (VideoModel) this.f11410w;
                long j19 = j11 & 3;
                if (j19 == 0 || videoModel == null) {
                    title = null;
                    cover = null;
                } else {
                    title = videoModel.getTitle();
                    cover = videoModel.getCover();
                }
                if (j19 != 0) {
                    AbstractC0702b.w((ImageView) this.f11407t, cover, null, null, 0, false, false, 0, 0, 0, 0);
                    com.facebook.appevents.i.x(this.f11406s, title);
                    return;
                }
                return;
            case 4:
                synchronized (this) {
                    j12 = this.f11408u;
                    this.f11408u = 0L;
                    break;
                }
                PlayOptionsModel playOptionsModel = (PlayOptionsModel) this.f11410w;
                long j20 = 3 & j12;
                if (j20 == 0 || playOptionsModel == null) {
                    checked2 = false;
                    name2 = null;
                    zIsShowVip = false;
                } else {
                    name2 = playOptionsModel.getName();
                    checked2 = playOptionsModel.getChecked();
                    zIsShowVip = playOptionsModel.isShowVip();
                }
                if ((j12 & 2) != 0) {
                    com.bumptech.glide.e.H(this.f11406s);
                }
                if (j20 != 0) {
                    com.facebook.appevents.i.x(this.f11406s, name2);
                    com.facebook.appevents.i.l(this.f11406s, checked2);
                    com.facebook.appevents.i.z((ImageView) this.f11407t, zIsShowVip);
                    return;
                }
                return;
            case 5:
                synchronized (this) {
                    j13 = this.f11408u;
                    this.f11408u = 0L;
                    break;
                }
                PointInfoItemModel pointInfoItemModel = (PointInfoItemModel) this.f11409v;
                long j21 = j13 & 3;
                if (j21 == 0 || pointInfoItemModel == null) {
                    ranking = null;
                    rewards = null;
                    season = null;
                } else {
                    ranking = pointInfoItemModel.getRanking();
                    rewards = pointInfoItemModel.getRewards();
                    season = pointInfoItemModel.getSeason();
                }
                if (j21 != 0) {
                    com.facebook.appevents.i.x(this.f11406s, ranking);
                    com.facebook.appevents.i.x((TextView) this.f11410w, season);
                    com.facebook.appevents.i.x((TextView) this.f11407t, rewards);
                    return;
                }
                return;
            case 6:
                synchronized (this) {
                    j14 = this.f11408u;
                    this.f11408u = 0L;
                    break;
                }
                RewardTaskModel rewardTaskModel = (RewardTaskModel) this.f11410w;
                long j22 = j14 & 3;
                if (j22 == 0 || rewardTaskModel == null) {
                    charSequenceRewardStr = null;
                    jianjie = null;
                    strBtnText = null;
                } else {
                    charSequenceRewardStr = rewardTaskModel.rewardStr();
                    jianjie = rewardTaskModel.getJianjie();
                    strBtnText = rewardTaskModel.btnText();
                }
                if (j22 != 0) {
                    com.facebook.appevents.i.x((TextView) this.f11407t, charSequenceRewardStr);
                    com.facebook.appevents.i.x((ShapeTextView) this.f11409v, strBtnText);
                    ShapeTextView stv = (ShapeTextView) this.f11409v;
                    Intrinsics.checkNotNullParameter(stv, "stv");
                    if (rewardTaskModel != null) {
                        stv.setEnabled(!rewardTaskModel.getCountTimeEnable());
                        if (rewardTaskModel.getCountTimeEnable()) {
                            stv.setTextColor(-1);
                            ShapeDrawableBuilder shapeDrawableBuilder = stv.getShapeDrawableBuilder();
                            shapeDrawableBuilder.setSolidColor(Color.parseColor("#323441"));
                            shapeDrawableBuilder.setStrokeColor(0);
                            shapeDrawableBuilder.intoBackground();
                        } else if (rewardTaskModel.isVideoTask()) {
                            if (rewardTaskModel.undone() || rewardTaskModel.done()) {
                                stv.setTextColor(-1);
                                ShapeDrawableBuilder shapeDrawableBuilder2 = stv.getShapeDrawableBuilder();
                                shapeDrawableBuilder2.setSolidGradientColors(Color.parseColor("#FF7250"), Color.parseColor("#FF174F"));
                                shapeDrawableBuilder2.setStrokeColor(0);
                                shapeDrawableBuilder2.intoBackground();
                            } else {
                                stv.setTextColor(Color.parseColor("#747786"));
                                ShapeDrawableBuilder shapeDrawableBuilder3 = stv.getShapeDrawableBuilder();
                                shapeDrawableBuilder3.setSolidColor(Color.parseColor("#323441"));
                                shapeDrawableBuilder3.setStrokeColor(0);
                                shapeDrawableBuilder3.intoBackground();
                            }
                        } else if (rewardTaskModel.undone()) {
                            stv.setTextColor(Color.parseColor("#FF6B50"));
                            ShapeDrawableBuilder shapeDrawableBuilder4 = stv.getShapeDrawableBuilder();
                            shapeDrawableBuilder4.setSolidColor(0);
                            shapeDrawableBuilder4.setStrokeColor(Color.parseColor("#FF6751"));
                            shapeDrawableBuilder4.intoBackground();
                        } else if (rewardTaskModel.done()) {
                            stv.setTextColor(-1);
                            ShapeDrawableBuilder shapeDrawableBuilder5 = stv.getShapeDrawableBuilder();
                            shapeDrawableBuilder5.setSolidGradientColors(Color.parseColor("#FF7250"), Color.parseColor("#FF174F"));
                            shapeDrawableBuilder5.setStrokeColor(0);
                            shapeDrawableBuilder5.intoBackground();
                        } else {
                            stv.setTextColor(Color.parseColor("#747786"));
                            ShapeDrawableBuilder shapeDrawableBuilder6 = stv.getShapeDrawableBuilder();
                            shapeDrawableBuilder6.setSolidColor(Color.parseColor("#323441"));
                            shapeDrawableBuilder6.setStrokeColor(0);
                            shapeDrawableBuilder6.intoBackground();
                        }
                    }
                    com.facebook.appevents.i.x(this.f11406s, jianjie);
                    return;
                }
                return;
            default:
                synchronized (this) {
                    j15 = this.f11408u;
                    this.f11408u = 0L;
                    break;
                }
                LanguageModel languageModel = (LanguageModel) this.f11410w;
                long j23 = j15 & 3;
                if (j23 == 0 || languageModel == null) {
                    checked3 = false;
                    displayName = null;
                } else {
                    checked3 = languageModel.getChecked();
                    displayName = languageModel.getDisplayName();
                }
                if (j23 != 0) {
                    com.facebook.appevents.i.x(this.f11406s, displayName);
                    com.facebook.appevents.i.z((ImageView) this.f11407t, checked3);
                    return;
                }
                return;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        switch (this.f11405r) {
            case 0:
                synchronized (this) {
                    try {
                        return this.f11408u != 0;
                    } finally {
                    }
                }
            case 1:
                synchronized (this) {
                    try {
                        return this.f11408u != 0;
                    } finally {
                    }
                }
            case 2:
                synchronized (this) {
                    try {
                        return this.f11408u != 0;
                    } finally {
                    }
                }
            case 3:
                synchronized (this) {
                    try {
                        return this.f11408u != 0;
                    } finally {
                    }
                }
            case 4:
                synchronized (this) {
                    try {
                        return this.f11408u != 0;
                    } finally {
                    }
                }
            case 5:
                synchronized (this) {
                    try {
                        return this.f11408u != 0;
                    } finally {
                    }
                }
            case 6:
                synchronized (this) {
                    try {
                        return this.f11408u != 0;
                    } finally {
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.f11408u != 0;
                    } finally {
                    }
                }
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean g(int i7, int i9, Object obj) {
        switch (this.f11405r) {
            case 0:
                if (i7 != 0) {
                    return false;
                }
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f11408u |= 1;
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
                    this.f11408u |= 1;
                    break;
                }
                return true;
            case 2:
                return false;
            case 3:
                if (i7 != 0) {
                    return false;
                }
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f11408u |= 1;
                    break;
                }
                return true;
            case 4:
                if (i7 != 0) {
                    return false;
                }
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f11408u |= 1;
                    break;
                }
                return true;
            case 5:
                return false;
            case 6:
                if (i7 != 0) {
                    return false;
                }
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f11408u |= 1;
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
                    this.f11408u |= 1;
                    break;
                }
                return true;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        switch (this.f11405r) {
            case 0:
                if (2 != i7) {
                    return false;
                }
                SectionIndexModel sectionIndexModel = (SectionIndexModel) obj;
                A(0, sectionIndexModel);
                this.f11410w = sectionIndexModel;
                synchronized (this) {
                    this.f11408u |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            case 1:
                if (2 != i7) {
                    return false;
                }
                ClassifyTabModel classifyTabModel = (ClassifyTabModel) obj;
                A(0, classifyTabModel);
                this.f11410w = classifyTabModel;
                synchronized (this) {
                    this.f11408u |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            case 2:
                if (2 != i7) {
                    return false;
                }
                this.f11409v = (CoinRecordModel) obj;
                synchronized (this) {
                    this.f11408u |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            case 3:
                if (2 != i7) {
                    return false;
                }
                VideoModel videoModel = (VideoModel) obj;
                A(0, videoModel);
                this.f11410w = videoModel;
                synchronized (this) {
                    this.f11408u |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            case 4:
                if (2 != i7) {
                    return false;
                }
                PlayOptionsModel playOptionsModel = (PlayOptionsModel) obj;
                A(0, playOptionsModel);
                this.f11410w = playOptionsModel;
                synchronized (this) {
                    this.f11408u |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            case 5:
                if (2 != i7) {
                    return false;
                }
                this.f11409v = (PointInfoItemModel) obj;
                synchronized (this) {
                    this.f11408u |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            case 6:
                if (2 != i7) {
                    return false;
                }
                RewardTaskModel rewardTaskModel = (RewardTaskModel) obj;
                A(0, rewardTaskModel);
                this.f11410w = rewardTaskModel;
                synchronized (this) {
                    this.f11408u |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            default:
                if (2 != i7) {
                    return false;
                }
                LanguageModel languageModel = (LanguageModel) obj;
                A(0, languageModel);
                this.f11410w = languageModel;
                synchronized (this) {
                    this.f11408u |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0917m(int i7, View view) {
        this.f11405r = i7;
        switch (i7) {
            case 1:
                Object[] objArrF = AbstractC3574m.f(view, 3, null);
                this(1, view, (LinearLayout) objArrF[0]);
                this.f11408u = -1L;
                TextView textView = (TextView) objArrF[1];
                this.f11406s = textView;
                textView.setTag(null);
                ImageView imageView = (ImageView) objArrF[2];
                this.f11407t = imageView;
                imageView.setTag(null);
                ((LinearLayout) this.f11409v).setTag(null);
                v(view);
                synchronized (this) {
                    this.f11408u = 2L;
                    break;
                }
                i();
                return;
            case 2:
                Object[] objArrF2 = AbstractC3574m.f(view, 4, null);
                super(view, 0, null);
                this.f11408u = -1L;
                ((LinearLayout) objArrF2[0]).setTag(null);
                TextView textView2 = (TextView) objArrF2[1];
                this.f11406s = textView2;
                textView2.setTag(null);
                TextView textView3 = (TextView) objArrF2[2];
                this.f11410w = textView3;
                textView3.setTag(null);
                TextView textView4 = (TextView) objArrF2[3];
                this.f11407t = textView4;
                textView4.setTag(null);
                v(view);
                synchronized (this) {
                    this.f11408u = 2L;
                    break;
                }
                i();
                return;
            case 3:
                Object[] objArrF3 = AbstractC3574m.f(view, 3, null);
                this(3, view, (RadiusCardView) objArrF3[0]);
                this.f11408u = -1L;
                ((RadiusCardView) this.f11409v).setTag(null);
                ImageView imageView2 = (ImageView) objArrF3[1];
                this.f11407t = imageView2;
                imageView2.setTag(null);
                TextView textView5 = (TextView) objArrF3[2];
                this.f11406s = textView5;
                textView5.setTag(null);
                v(view);
                synchronized (this) {
                    this.f11408u = 2L;
                    break;
                }
                i();
                return;
            case 4:
                Object[] objArrF4 = AbstractC3574m.f(view, 3, null);
                TextView textView6 = (TextView) objArrF4[1];
                this.f11405r = 4;
                super(view, 1, null);
                this.f11406s = textView6;
                this.f11408u = -1L;
                this.f11406s.setTag(null);
                FrameLayout frameLayout = (FrameLayout) objArrF4[0];
                this.f11409v = frameLayout;
                frameLayout.setTag(null);
                ImageView imageView3 = (ImageView) objArrF4[2];
                this.f11407t = imageView3;
                imageView3.setTag(null);
                v(view);
                synchronized (this) {
                    this.f11408u = 2L;
                    break;
                }
                i();
                return;
            case 5:
                Object[] objArrF5 = AbstractC3574m.f(view, 4, null);
                super(view, 0, null);
                this.f11408u = -1L;
                ((LinearLayout) objArrF5[0]).setTag(null);
                TextView textView7 = (TextView) objArrF5[1];
                this.f11406s = textView7;
                textView7.setTag(null);
                TextView textView8 = (TextView) objArrF5[2];
                this.f11410w = textView8;
                textView8.setTag(null);
                TextView textView9 = (TextView) objArrF5[3];
                this.f11407t = textView9;
                textView9.setTag(null);
                v(view);
                synchronized (this) {
                    this.f11408u = 2L;
                    break;
                }
                i();
                return;
            case 6:
                Object[] objArrF6 = AbstractC3574m.f(view, 4, null);
                ShapeTextView shapeTextView = (ShapeTextView) objArrF6[3];
                TextView textView10 = (TextView) objArrF6[2];
                this.f11405r = 6;
                super(view, 1, null);
                this.f11409v = shapeTextView;
                this.f11406s = textView10;
                this.f11408u = -1L;
                ((LinearLayout) objArrF6[0]).setTag(null);
                TextView textView11 = (TextView) objArrF6[1];
                this.f11407t = textView11;
                textView11.setTag(null);
                ((ShapeTextView) this.f11409v).setTag(null);
                this.f11406s.setTag(null);
                v(view);
                synchronized (this) {
                    this.f11408u = 2L;
                    break;
                }
                i();
                return;
            case 7:
                Object[] objArrF7 = AbstractC3574m.f(view, 3, null);
                this(7, view, (LinearLayout) objArrF7[0]);
                this.f11408u = -1L;
                ((LinearLayout) this.f11409v).setTag(null);
                TextView textView12 = (TextView) objArrF7[1];
                this.f11406s = textView12;
                textView12.setTag(null);
                ImageView imageView4 = (ImageView) objArrF7[2];
                this.f11407t = imageView4;
                imageView4.setTag(null);
                v(view);
                synchronized (this) {
                    this.f11408u = 2L;
                    break;
                }
                i();
                return;
            default:
                Object[] objArrF8 = AbstractC3574m.f(view, 3, null);
                this(0, view, (FrameLayout) objArrF8[0]);
                this.f11408u = -1L;
                ((FrameLayout) this.f11409v).setTag(null);
                TextView textView13 = (TextView) objArrF8[1];
                this.f11406s = textView13;
                textView13.setTag(null);
                ImageView imageView5 = (ImageView) objArrF8[2];
                this.f11407t = imageView5;
                imageView5.setTag(null);
                v(view);
                synchronized (this) {
                    this.f11408u = 2L;
                    break;
                }
                i();
                return;
        }
    }
}
