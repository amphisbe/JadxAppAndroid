package b4;

import a5.AbstractC0702b;
import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.example.shortsky.model.InvitationRecordItemModel;
import com.example.shortsky.model.MyItemModel;
import com.example.shortsky.model.PointRaceTaskModel;
import com.example.shortsky.model.RedeemRecordModel;
import com.example.shortsky.model.RewardBoxTaskModel;
import com.example.shortsky.model.RewardTaskModel;
import com.example.shortsky.model.ShapeViewModel;
import com.example.shortsky.model.VideoModel;
import com.example.shortsky.model.WithdrawItemModel;
import com.hjq.shape.builder.ShapeDrawableBuilder;
import com.hjq.shape.view.ShapeTextView;
import de.hdodenhof.circleimageview.CircleImageView;
import h0.AbstractC3574m;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: b4.G, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0855G extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f10716r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TextView f10717s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final View f10718t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Object f10719u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final View f10720v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f10721w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Object f10722x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Object f10723y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0855G(View view, View view2, int i7) {
        super(view, 1, null);
        this.f10716r = i7;
        this.f10722x = view2;
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        String stateText;
        String str;
        String cover;
        String desc;
        String totalText2;
        long j9;
        String time;
        Object obj;
        String str2;
        String str3;
        boolean z3;
        long j10;
        String str4;
        int i7;
        String strCoinText;
        boolean zShowCoin;
        int icon;
        long j11;
        CharSequence title;
        int btnBg;
        int progress;
        int max;
        int btnTextColor;
        int icon2;
        CharSequence desc2;
        String btnText;
        long j12;
        CharSequence charSequenceActiveScoreStr;
        boolean zShowActiveScore;
        CharSequence charSequenceRewardStr;
        String jianjie;
        String strBtnText;
        long j13;
        String coin;
        String statusStr;
        String createTime;
        String refundCause;
        int i9;
        int i10;
        String name;
        int iCoinColor;
        boolean zShowRefundCause;
        int iStutusColor;
        long j14;
        int i11;
        int icon3;
        int num;
        String title2;
        String progressStr;
        String text;
        ShapeViewModel btnShapeModel;
        long j15;
        boolean checked;
        String title3;
        boolean editState;
        String str5;
        String cover2;
        long j16;
        String amount;
        boolean isSelected;
        int selectedCoinsColor;
        boolean isShowTag;
        int selectedAmountColor;
        String tag;
        String coins;
        switch (this.f10716r) {
            case 0:
                synchronized (this) {
                    j = this.f10721w;
                    this.f10721w = 0L;
                    break;
                }
                VideoModel videoModel = (VideoModel) this.f10722x;
                long j17 = j & 3;
                if (j17 == 0 || videoModel == null) {
                    stateText = null;
                    str = null;
                    cover = null;
                    desc = null;
                    totalText2 = null;
                } else {
                    stateText = videoModel.getStateText();
                    String title4 = videoModel.getTitle();
                    totalText2 = videoModel.getTotalText2();
                    desc = videoModel.getDesc();
                    cover = videoModel.getCover();
                    str = title4;
                }
                if (j17 != 0) {
                    AbstractC0702b.w((ImageView) this.f10723y, cover, null, null, 8, false, false, 0, 0, 0, 0);
                    com.facebook.appevents.i.x(this.f10717s, str);
                    com.facebook.appevents.i.x((TextView) this.f10718t, stateText);
                    com.facebook.appevents.i.x((TextView) this.f10719u, totalText2);
                    com.facebook.appevents.i.x((TextView) this.f10720v, desc);
                    return;
                }
                return;
            case 1:
                synchronized (this) {
                    j9 = this.f10721w;
                    this.f10721w = 0L;
                    break;
                }
                InvitationRecordItemModel invitationRecordItemModel = (InvitationRecordItemModel) this.f10722x;
                long j18 = 3 & j9;
                if (j18 == 0 || invitationRecordItemModel == null) {
                    time = null;
                    obj = null;
                    str2 = null;
                    str3 = null;
                    z3 = false;
                } else {
                    Object avatar = invitationRecordItemModel.getAvatar();
                    String name2 = invitationRecordItemModel.getName();
                    String coins2 = invitationRecordItemModel.getCoins();
                    boolean status = invitationRecordItemModel.getStatus();
                    time = invitationRecordItemModel.getTime();
                    str3 = name2;
                    str2 = coins2;
                    z3 = status;
                    obj = avatar;
                }
                if (j18 != 0) {
                    boolean z7 = z3;
                    AbstractC0702b.w((CircleImageView) this.f10723y, obj, null, null, 0, false, false, 0, 0, 0, 0);
                    com.facebook.appevents.i.x(this.f10717s, str3);
                    com.facebook.appevents.i.x((TextView) this.f10718t, time);
                    com.facebook.appevents.i.x((TextView) this.f10719u, str2);
                    com.facebook.appevents.i.z((TextView) this.f10719u, z7);
                    com.facebook.appevents.i.w((TextView) this.f10720v, z7);
                }
                if ((j9 & 2) != 0) {
                    com.bumptech.glide.e.I((TextView) this.f10720v, "invite_activate_fail");
                    return;
                }
                return;
            case 2:
                synchronized (this) {
                    j10 = this.f10721w;
                    this.f10721w = 0L;
                    break;
                }
                MyItemModel myItemModel = (MyItemModel) this.f10719u;
                long j19 = j10 & 3;
                String title5 = null;
                if (j19 != 0) {
                    if (myItemModel != null) {
                        title5 = myItemModel.getTitle();
                        icon = myItemModel.getIcon();
                        strCoinText = myItemModel.coinText();
                        zShowCoin = myItemModel.showCoin();
                    } else {
                        strCoinText = null;
                        zShowCoin = false;
                        icon = 0;
                    }
                    if (j19 != 0) {
                        j10 |= zShowCoin ? 8L : 4L;
                    }
                    i = zShowCoin ? 0 : 8;
                    str4 = title5;
                    i7 = i;
                    i = icon;
                    title5 = strCoinText;
                } else {
                    str4 = null;
                    i7 = 0;
                }
                if ((j10 & 3) != 0) {
                    AbstractC0702b.B((ImageView) this.f10723y, i);
                    ((LinearLayout) this.f10720v).setVisibility(i7);
                    com.facebook.appevents.i.x((TextView) this.f10718t, title5);
                    com.facebook.appevents.i.x(this.f10717s, str4);
                    return;
                }
                return;
            case 3:
                synchronized (this) {
                    j11 = this.f10721w;
                    this.f10721w = 0L;
                    break;
                }
                PointRaceTaskModel pointRaceTaskModel = (PointRaceTaskModel) this.f10722x;
                long j20 = j11 & 3;
                if (j20 == 0 || pointRaceTaskModel == null) {
                    title = null;
                    btnBg = 0;
                    progress = 0;
                    max = 0;
                    btnTextColor = 0;
                    icon2 = 0;
                    desc2 = null;
                    btnText = null;
                } else {
                    btnBg = pointRaceTaskModel.getBtnBg();
                    progress = pointRaceTaskModel.getProgress();
                    max = pointRaceTaskModel.getMax();
                    title = pointRaceTaskModel.getTitle();
                    btnTextColor = pointRaceTaskModel.getBtnTextColor();
                    btnText = pointRaceTaskModel.getBtnText();
                    icon2 = pointRaceTaskModel.getIcon();
                    desc2 = pointRaceTaskModel.getDesc();
                }
                if (j20 != 0) {
                    AbstractC0702b.B((ImageView) this.f10723y, icon2);
                    com.facebook.appevents.i.x((TextView) this.f10718t, title);
                    com.facebook.appevents.i.x((TextView) this.f10719u, desc2);
                    ((ProgressBar) this.f10720v).setMax(max);
                    ((ProgressBar) this.f10720v).setProgress(progress);
                    com.facebook.appevents.i.v(btnBg, this.f10717s);
                    com.facebook.appevents.i.x(this.f10717s, btnText);
                    this.f10717s.setTextColor(btnTextColor);
                    return;
                }
                return;
            case 4:
                synchronized (this) {
                    j12 = this.f10721w;
                    this.f10721w = 0L;
                    break;
                }
                RewardTaskModel rewardTaskModel = (RewardTaskModel) this.f10723y;
                long j21 = j12 & 3;
                if (j21 == 0 || rewardTaskModel == null) {
                    charSequenceActiveScoreStr = null;
                    zShowActiveScore = false;
                    charSequenceRewardStr = null;
                    jianjie = null;
                    strBtnText = null;
                } else {
                    charSequenceActiveScoreStr = rewardTaskModel.activeScoreStr();
                    zShowActiveScore = rewardTaskModel.showActiveScore();
                    charSequenceRewardStr = rewardTaskModel.rewardStr();
                    jianjie = rewardTaskModel.getJianjie();
                    strBtnText = rewardTaskModel.btnText();
                }
                if (j21 != 0) {
                    com.facebook.appevents.i.x(this.f10717s, charSequenceRewardStr);
                    com.facebook.appevents.i.z((LinearLayout) this.f10720v, zShowActiveScore);
                    com.facebook.appevents.i.x((TextView) this.f10718t, charSequenceActiveScoreStr);
                    com.facebook.appevents.i.x((TextView) this.f10719u, jianjie);
                    com.facebook.appevents.i.x((ShapeTextView) this.f10722x, strBtnText);
                    ShapeTextView stv = (ShapeTextView) this.f10722x;
                    Intrinsics.checkNotNullParameter(stv, "stv");
                    if (rewardTaskModel == null) {
                        return;
                    }
                    stv.setEnabled(!rewardTaskModel.getCountTimeEnable());
                    if (rewardTaskModel.getCountTimeEnable()) {
                        stv.setTextColor(Color.parseColor("#A17C7C"));
                        ShapeDrawableBuilder shapeDrawableBuilder = stv.getShapeDrawableBuilder();
                        shapeDrawableBuilder.setSolidColor(Color.parseColor("#F0E5E5"));
                        shapeDrawableBuilder.setStrokeColor(0);
                        shapeDrawableBuilder.intoBackground();
                        return;
                    }
                    if (rewardTaskModel.isVideoTask()) {
                        if (rewardTaskModel.undone() || rewardTaskModel.done()) {
                            stv.setTextColor(-1);
                            ShapeDrawableBuilder shapeDrawableBuilder2 = stv.getShapeDrawableBuilder();
                            shapeDrawableBuilder2.setSolidGradientColors(Color.parseColor("#FF7250"), Color.parseColor("#FF174F"));
                            shapeDrawableBuilder2.setStrokeColor(0);
                            shapeDrawableBuilder2.intoBackground();
                            return;
                        }
                        return;
                    }
                    if (rewardTaskModel.undone()) {
                        stv.setTextColor(Color.parseColor("#FF2E4F"));
                        ShapeDrawableBuilder shapeDrawableBuilder3 = stv.getShapeDrawableBuilder();
                        shapeDrawableBuilder3.setSolidColor(0);
                        shapeDrawableBuilder3.setStrokeColor(Color.parseColor("#FF6751"));
                        shapeDrawableBuilder3.intoBackground();
                        return;
                    }
                    if (rewardTaskModel.done()) {
                        stv.setTextColor(-1);
                        ShapeDrawableBuilder shapeDrawableBuilder4 = stv.getShapeDrawableBuilder();
                        shapeDrawableBuilder4.setSolidGradientColors(Color.parseColor("#FF7250"), Color.parseColor("#FF174F"));
                        shapeDrawableBuilder4.setStrokeColor(0);
                        shapeDrawableBuilder4.intoBackground();
                        return;
                    }
                    stv.setTextColor(Color.parseColor("#A17C7C"));
                    ShapeDrawableBuilder shapeDrawableBuilder5 = stv.getShapeDrawableBuilder();
                    shapeDrawableBuilder5.setSolidColor(Color.parseColor("#F0E5E5"));
                    shapeDrawableBuilder5.setStrokeColor(0);
                    shapeDrawableBuilder5.intoBackground();
                    return;
                }
                return;
            case 5:
                synchronized (this) {
                    j13 = this.f10721w;
                    this.f10721w = 0L;
                    break;
                }
                RedeemRecordModel redeemRecordModel = (RedeemRecordModel) this.f10722x;
                long j22 = j13 & 3;
                String str6 = null;
                if (j22 != 0) {
                    if (redeemRecordModel != null) {
                        zShowRefundCause = redeemRecordModel.showRefundCause();
                        coin = redeemRecordModel.getCoin();
                        statusStr = redeemRecordModel.getStatusStr();
                        name = redeemRecordModel.getName();
                        createTime = redeemRecordModel.getCreateTime();
                        refundCause = redeemRecordModel.getRefundCause();
                        iStutusColor = redeemRecordModel.stutusColor();
                        iCoinColor = redeemRecordModel.coinColor();
                    } else {
                        coin = null;
                        statusStr = null;
                        name = null;
                        createTime = null;
                        refundCause = null;
                        iCoinColor = 0;
                        zShowRefundCause = false;
                        iStutusColor = 0;
                    }
                    if (j22 != 0) {
                        j13 |= zShowRefundCause ? 8L : 4L;
                    }
                    i10 = zShowRefundCause ? 0 : 8;
                    str6 = name;
                    i = iCoinColor;
                    i9 = iStutusColor;
                } else {
                    coin = null;
                    statusStr = null;
                    createTime = null;
                    refundCause = null;
                    i9 = 0;
                    i10 = 0;
                }
                if ((j13 & 3) != 0) {
                    com.facebook.appevents.i.x(this.f10717s, str6);
                    com.facebook.appevents.i.x((TextView) this.f10718t, createTime);
                    com.facebook.appevents.i.x((TextView) this.f10719u, coin);
                    ((TextView) this.f10719u).setTextColor(i);
                    com.facebook.appevents.i.x((TextView) this.f10720v, statusStr);
                    ((TextView) this.f10720v).setTextColor(i9);
                    com.facebook.appevents.i.x((ShapeTextView) this.f10723y, refundCause);
                    ((ShapeTextView) this.f10723y).setVisibility(i10);
                    return;
                }
                return;
            case 6:
                synchronized (this) {
                    j14 = this.f10721w;
                    this.f10721w = 0L;
                    break;
                }
                RewardBoxTaskModel rewardBoxTaskModel = (RewardBoxTaskModel) this.f10719u;
                long j23 = 3 & j14;
                int maxNum = 0;
                ShapeViewModel shapeViewModel = null;
                Integer textColor = null;
                if (j23 != 0) {
                    if (rewardBoxTaskModel != null) {
                        maxNum = rewardBoxTaskModel.getMaxNum();
                        title2 = rewardBoxTaskModel.getTitle();
                        icon3 = rewardBoxTaskModel.getIcon();
                        num = rewardBoxTaskModel.getNum();
                        progressStr = rewardBoxTaskModel.getProgressStr();
                        btnShapeModel = rewardBoxTaskModel.getBtnShapeModel();
                    } else {
                        icon3 = 0;
                        num = 0;
                        btnShapeModel = null;
                        title2 = null;
                        progressStr = null;
                    }
                    if (btnShapeModel != null) {
                        textColor = btnShapeModel.getTextColor();
                        text = btnShapeModel.getText();
                    } else {
                        text = null;
                    }
                    int iJ = AbstractC3574m.j(textColor);
                    shapeViewModel = btnShapeModel;
                    i11 = maxNum;
                    maxNum = iJ;
                } else {
                    i11 = 0;
                    icon3 = 0;
                    num = 0;
                    title2 = null;
                    progressStr = null;
                    text = null;
                }
                if ((j14 & 2) != 0) {
                    com.bumptech.glide.e.H((ShapeTextView) this.f10722x);
                    com.bumptech.glide.e.H(this.f10717s);
                }
                if (j23 != 0) {
                    com.bumptech.glide.c.x((ShapeTextView) this.f10722x, shapeViewModel);
                    com.facebook.appevents.i.x((ShapeTextView) this.f10722x, text);
                    ((ShapeTextView) this.f10722x).setTextColor(maxNum);
                    AbstractC0702b.w((ImageView) this.f10723y, Integer.valueOf(icon3), null, null, 0, false, false, 0, 0, 0, 0);
                    com.facebook.appevents.i.x(this.f10717s, title2);
                    ((ProgressBar) this.f10720v).setMax(i11);
                    ((ProgressBar) this.f10720v).setProgress(num);
                    com.facebook.appevents.i.x((TextView) this.f10718t, progressStr);
                    return;
                }
                return;
            case 7:
                synchronized (this) {
                    j15 = this.f10721w;
                    this.f10721w = 0L;
                    break;
                }
                VideoModel videoModel2 = (VideoModel) this.f10722x;
                long j24 = j15 & 3;
                if (j24 == 0 || videoModel2 == null) {
                    checked = false;
                    title3 = null;
                    editState = false;
                    str5 = null;
                    cover2 = null;
                } else {
                    checked = videoModel2.getChecked();
                    title3 = videoModel2.getTitle();
                    String indexText = videoModel2.getIndexText();
                    editState = videoModel2.getEditState();
                    cover2 = videoModel2.getCover();
                    str5 = indexText;
                }
                if (j24 != 0) {
                    AbstractC0702b.w((ImageView) this.f10723y, cover2, null, null, 8, false, false, 0, 0, 0, 0);
                    com.facebook.appevents.i.x((ShapeTextView) this.f10719u, str5);
                    com.facebook.appevents.i.l((ImageView) this.f10720v, checked);
                    com.facebook.appevents.i.z((ImageView) this.f10720v, editState);
                    com.facebook.appevents.i.x(this.f10717s, title3);
                    return;
                }
                return;
            default:
                synchronized (this) {
                    j16 = this.f10721w;
                    this.f10721w = 0L;
                    break;
                }
                WithdrawItemModel withdrawItemModel = (WithdrawItemModel) this.f10723y;
                long j25 = j16 & 3;
                if (j25 == 0 || withdrawItemModel == null) {
                    amount = null;
                    isSelected = false;
                    selectedCoinsColor = 0;
                    isShowTag = false;
                    selectedAmountColor = 0;
                    tag = null;
                    coins = null;
                } else {
                    isSelected = withdrawItemModel.getIsSelected();
                    amount = withdrawItemModel.getAmount();
                    selectedCoinsColor = withdrawItemModel.getSelectedCoinsColor();
                    coins = withdrawItemModel.getCoins();
                    isShowTag = withdrawItemModel.getIsShowTag();
                    selectedAmountColor = withdrawItemModel.getSelectedAmountColor();
                    tag = withdrawItemModel.getTag();
                }
                if (j25 != 0) {
                    com.facebook.appevents.i.l((LinearLayout) this.f10719u, isSelected);
                    com.facebook.appevents.i.x(this.f10717s, amount);
                    this.f10717s.setTextColor(selectedAmountColor);
                    com.facebook.appevents.i.x((TextView) this.f10718t, coins);
                    ((TextView) this.f10718t).setTextColor(selectedCoinsColor);
                    com.facebook.appevents.i.z((ShapeTextView) this.f10720v, isShowTag);
                    com.facebook.appevents.i.x((ShapeTextView) this.f10720v, tag);
                    return;
                }
                return;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        switch (this.f10716r) {
            case 0:
                synchronized (this) {
                    try {
                        return this.f10721w != 0;
                    } finally {
                    }
                }
            case 1:
                synchronized (this) {
                    try {
                        return this.f10721w != 0;
                    } finally {
                    }
                }
            case 2:
                synchronized (this) {
                    try {
                        return this.f10721w != 0;
                    } finally {
                    }
                }
            case 3:
                synchronized (this) {
                    try {
                        return this.f10721w != 0;
                    } finally {
                    }
                }
            case 4:
                synchronized (this) {
                    try {
                        return this.f10721w != 0;
                    } finally {
                    }
                }
            case 5:
                synchronized (this) {
                    try {
                        return this.f10721w != 0;
                    } finally {
                    }
                }
            case 6:
                synchronized (this) {
                    try {
                        return this.f10721w != 0;
                    } finally {
                    }
                }
            case 7:
                synchronized (this) {
                    try {
                        return this.f10721w != 0;
                    } finally {
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.f10721w != 0;
                    } finally {
                    }
                }
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean g(int i7, int i9, Object obj) {
        switch (this.f10716r) {
            case 0:
                if (i7 != 0) {
                    return false;
                }
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f10721w |= 1;
                    break;
                }
                return true;
            case 1:
                return false;
            case 2:
                if (i7 != 0) {
                    return false;
                }
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f10721w |= 1;
                    break;
                }
                return true;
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
                    this.f10721w |= 1;
                    break;
                }
                return true;
            case 5:
                return false;
            case 6:
                return false;
            case 7:
                if (i7 != 0) {
                    return false;
                }
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f10721w |= 1;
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
                    this.f10721w |= 1;
                    break;
                }
                return true;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        switch (this.f10716r) {
            case 0:
                if (2 != i7) {
                    return false;
                }
                VideoModel videoModel = (VideoModel) obj;
                A(0, videoModel);
                this.f10722x = videoModel;
                synchronized (this) {
                    this.f10721w |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            case 1:
                if (2 != i7) {
                    return false;
                }
                this.f10722x = (InvitationRecordItemModel) obj;
                synchronized (this) {
                    this.f10721w |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            case 2:
                if (2 != i7) {
                    return false;
                }
                MyItemModel myItemModel = (MyItemModel) obj;
                A(0, myItemModel);
                this.f10719u = myItemModel;
                synchronized (this) {
                    this.f10721w |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            case 3:
                if (2 != i7) {
                    return false;
                }
                this.f10722x = (PointRaceTaskModel) obj;
                synchronized (this) {
                    this.f10721w |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            case 4:
                if (2 != i7) {
                    return false;
                }
                RewardTaskModel rewardTaskModel = (RewardTaskModel) obj;
                A(0, rewardTaskModel);
                this.f10723y = rewardTaskModel;
                synchronized (this) {
                    this.f10721w |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            case 5:
                if (2 != i7) {
                    return false;
                }
                this.f10722x = (RedeemRecordModel) obj;
                synchronized (this) {
                    this.f10721w |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            case 6:
                if (2 != i7) {
                    return false;
                }
                this.f10719u = (RewardBoxTaskModel) obj;
                synchronized (this) {
                    this.f10721w |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            case 7:
                if (2 != i7) {
                    return false;
                }
                VideoModel videoModel2 = (VideoModel) obj;
                A(0, videoModel2);
                this.f10722x = videoModel2;
                synchronized (this) {
                    this.f10721w |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            default:
                if (2 != i7) {
                    return false;
                }
                WithdrawItemModel withdrawItemModel = (WithdrawItemModel) obj;
                A(0, withdrawItemModel);
                this.f10723y = withdrawItemModel;
                synchronized (this) {
                    this.f10721w |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0855G(int i7, View view) {
        super(view, 1, null);
        this.f10716r = i7;
        switch (i7) {
            case 1:
                Object[] objArrF = AbstractC3574m.f(view, 6, null);
                super(view, 0, null);
                this.f10721w = -1L;
                ((LinearLayout) objArrF[0]).setTag(null);
                CircleImageView circleImageView = (CircleImageView) objArrF[1];
                this.f10723y = circleImageView;
                circleImageView.setTag(null);
                TextView textView = (TextView) objArrF[2];
                this.f10717s = textView;
                textView.setTag(null);
                TextView textView2 = (TextView) objArrF[3];
                this.f10718t = textView2;
                textView2.setTag(null);
                TextView textView3 = (TextView) objArrF[4];
                this.f10719u = textView3;
                textView3.setTag(null);
                TextView textView4 = (TextView) objArrF[5];
                this.f10720v = textView4;
                textView4.setTag(null);
                v(view);
                synchronized (this) {
                    this.f10721w = 2L;
                    break;
                }
                i();
                return;
            case 2:
                Object[] objArrF2 = AbstractC3574m.f(view, 5, null);
                ImageView imageView = (ImageView) objArrF2[1];
                LinearLayout linearLayout = (LinearLayout) objArrF2[0];
                TextView textView5 = (TextView) objArrF2[2];
                this.f10716r = 2;
                super(view, 1, null);
                this.f10723y = imageView;
                this.f10722x = linearLayout;
                this.f10717s = textView5;
                this.f10721w = -1L;
                ((ImageView) this.f10723y).setTag(null);
                ((LinearLayout) this.f10722x).setTag(null);
                LinearLayout linearLayout2 = (LinearLayout) objArrF2[3];
                this.f10720v = linearLayout2;
                linearLayout2.setTag(null);
                TextView textView6 = (TextView) objArrF2[4];
                this.f10718t = textView6;
                textView6.setTag(null);
                this.f10717s.setTag(null);
                v(view);
                synchronized (this) {
                    this.f10721w = 2L;
                    break;
                }
                i();
                return;
            case 3:
                Object[] objArrF3 = AbstractC3574m.f(view, 6, null);
                TextView textView7 = (TextView) objArrF3[5];
                this.f10716r = 3;
                super(view, 0, null);
                this.f10717s = textView7;
                this.f10721w = -1L;
                ((LinearLayout) objArrF3[0]).setTag(null);
                ImageView imageView2 = (ImageView) objArrF3[1];
                this.f10723y = imageView2;
                imageView2.setTag(null);
                TextView textView8 = (TextView) objArrF3[2];
                this.f10718t = textView8;
                textView8.setTag(null);
                TextView textView9 = (TextView) objArrF3[3];
                this.f10719u = textView9;
                textView9.setTag(null);
                ProgressBar progressBar = (ProgressBar) objArrF3[4];
                this.f10720v = progressBar;
                progressBar.setTag(null);
                this.f10717s.setTag(null);
                v(view);
                synchronized (this) {
                    this.f10721w = 2L;
                    break;
                }
                i();
                return;
            case 4:
                Object[] objArrF4 = AbstractC3574m.f(view, 6, null);
                this(view, (ShapeTextView) objArrF4[5], 4);
                this.f10721w = -1L;
                ((LinearLayout) objArrF4[0]).setTag(null);
                TextView textView10 = (TextView) objArrF4[1];
                this.f10717s = textView10;
                textView10.setTag(null);
                LinearLayout linearLayout3 = (LinearLayout) objArrF4[2];
                this.f10720v = linearLayout3;
                linearLayout3.setTag(null);
                TextView textView11 = (TextView) objArrF4[3];
                this.f10718t = textView11;
                textView11.setTag(null);
                TextView textView12 = (TextView) objArrF4[4];
                this.f10719u = textView12;
                textView12.setTag(null);
                ((ShapeTextView) this.f10722x).setTag(null);
                v(view);
                synchronized (this) {
                    this.f10721w = 2L;
                    break;
                }
                i();
                return;
            case 5:
                Object[] objArrF5 = AbstractC3574m.f(view, 6, null);
                super(view, 0, null);
                this.f10721w = -1L;
                ((LinearLayout) objArrF5[0]).setTag(null);
                TextView textView13 = (TextView) objArrF5[1];
                this.f10717s = textView13;
                textView13.setTag(null);
                TextView textView14 = (TextView) objArrF5[2];
                this.f10718t = textView14;
                textView14.setTag(null);
                TextView textView15 = (TextView) objArrF5[3];
                this.f10719u = textView15;
                textView15.setTag(null);
                TextView textView16 = (TextView) objArrF5[4];
                this.f10720v = textView16;
                textView16.setTag(null);
                ShapeTextView shapeTextView = (ShapeTextView) objArrF5[5];
                this.f10723y = shapeTextView;
                shapeTextView.setTag(null);
                v(view);
                synchronized (this) {
                    this.f10721w = 2L;
                    break;
                }
                i();
                return;
            case 6:
                Object[] objArrF6 = AbstractC3574m.f(view, 6, null);
                ShapeTextView shapeTextView2 = (ShapeTextView) objArrF6[5];
                this.f10716r = 6;
                super(view, 0, null);
                this.f10722x = shapeTextView2;
                this.f10721w = -1L;
                ((ShapeTextView) this.f10722x).setTag(null);
                ((LinearLayout) objArrF6[0]).setTag(null);
                ImageView imageView3 = (ImageView) objArrF6[1];
                this.f10723y = imageView3;
                imageView3.setTag(null);
                TextView textView17 = (TextView) objArrF6[2];
                this.f10717s = textView17;
                textView17.setTag(null);
                ProgressBar progressBar2 = (ProgressBar) objArrF6[3];
                this.f10720v = progressBar2;
                progressBar2.setTag(null);
                TextView textView18 = (TextView) objArrF6[4];
                this.f10718t = textView18;
                textView18.setTag(null);
                v(view);
                synchronized (this) {
                    this.f10721w = 2L;
                    break;
                }
                i();
                return;
            case 7:
                Object[] objArrF7 = AbstractC3574m.f(view, 5, null);
                LinearLayout linearLayout4 = (LinearLayout) objArrF7[0];
                this.f10716r = 7;
                super(view, 1, null);
                this.f10718t = linearLayout4;
                this.f10721w = -1L;
                ImageView imageView4 = (ImageView) objArrF7[1];
                this.f10723y = imageView4;
                imageView4.setTag(null);
                ShapeTextView shapeTextView3 = (ShapeTextView) objArrF7[2];
                this.f10719u = shapeTextView3;
                shapeTextView3.setTag(null);
                ImageView imageView5 = (ImageView) objArrF7[3];
                this.f10720v = imageView5;
                imageView5.setTag(null);
                TextView textView19 = (TextView) objArrF7[4];
                this.f10717s = textView19;
                textView19.setTag(null);
                ((LinearLayout) this.f10718t).setTag(null);
                v(view);
                synchronized (this) {
                    this.f10721w = 2L;
                    break;
                }
                i();
                return;
            case 8:
                Object[] objArrF8 = AbstractC3574m.f(view, 5, null);
                this(view, (FrameLayout) objArrF8[0], 8);
                this.f10721w = -1L;
                ((FrameLayout) this.f10722x).setTag(null);
                LinearLayout linearLayout5 = (LinearLayout) objArrF8[1];
                this.f10719u = linearLayout5;
                linearLayout5.setTag(null);
                TextView textView20 = (TextView) objArrF8[2];
                this.f10717s = textView20;
                textView20.setTag(null);
                TextView textView21 = (TextView) objArrF8[3];
                this.f10718t = textView21;
                textView21.setTag(null);
                ShapeTextView shapeTextView4 = (ShapeTextView) objArrF8[4];
                this.f10720v = shapeTextView4;
                shapeTextView4.setTag(null);
                v(view);
                synchronized (this) {
                    this.f10721w = 2L;
                    break;
                }
                i();
                return;
            default:
                Object[] objArrF9 = AbstractC3574m.f(view, 6, null);
                this.f10721w = -1L;
                ((LinearLayout) objArrF9[0]).setTag(null);
                ImageView imageView6 = (ImageView) objArrF9[1];
                this.f10723y = imageView6;
                imageView6.setTag(null);
                TextView textView22 = (TextView) objArrF9[2];
                this.f10717s = textView22;
                textView22.setTag(null);
                TextView textView23 = (TextView) objArrF9[3];
                this.f10718t = textView23;
                textView23.setTag(null);
                TextView textView24 = (TextView) objArrF9[4];
                this.f10719u = textView24;
                textView24.setTag(null);
                TextView textView25 = (TextView) objArrF9[5];
                this.f10720v = textView25;
                textView25.setTag(null);
                v(view);
                synchronized (this) {
                    this.f10721w = 2L;
                    break;
                }
                i();
                return;
        }
    }
}
