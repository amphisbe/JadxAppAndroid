package b4;

import a5.AbstractC0702b;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.example.shortsky.model.GiftCardModel;
import com.example.shortsky.model.InviteExtraRewardsModel;
import com.example.shortsky.model.InviteKolSubsidiesModel;
import com.example.shortsky.model.PointRaceRankModel;
import com.example.shortsky.model.ShapeViewModel;
import com.example.shortsky.model.VideoModel;
import com.example.shortsky.model.VipItemModel;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import de.hdodenhof.circleimageview.CircleImageView;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.B, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0850B extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f10586r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TextView f10587s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f10588t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final View f10589u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f10590v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Object f10591w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Object f10592x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Object f10593y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final View f10594z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0850B(View view, LinearLayout linearLayout, int i7) {
        super(view, 1, null);
        this.f10586r = i7;
        this.f10591w = linearLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        boolean isSelected;
        String price;
        String title;
        String desc;
        String flag;
        boolean zIsShowFlag;
        long j9;
        String strPriceStr;
        boolean zShowDiamond;
        String diamond;
        String reward;
        String name;
        String str;
        long j10;
        String coinsStr;
        String text;
        String desc2;
        String vipStr;
        boolean z3;
        boolean z7;
        ShapeViewModel btnShapeModel;
        int vipDayNum;
        int coins;
        long j11;
        String coinStr;
        int activeTextColor;
        String activeText;
        String indexStr;
        String tag;
        boolean zIsShowTag;
        int coinsTextColor;
        int coinsIntColor;
        int indexBg;
        boolean activeState;
        long j12;
        boolean z10;
        String str2;
        String str3;
        String str4;
        String str5;
        int index;
        String points;
        String rewards;
        String indexStr2;
        String avatar;
        String name2;
        int icon;
        long j13;
        String stateText;
        CharSequence titleSpanned;
        String totalText2;
        String desc3;
        String str6;
        long j14;
        String title2;
        boolean checked;
        int i7;
        boolean editState;
        String str7;
        String cover;
        switch (this.f10586r) {
            case 0:
                synchronized (this) {
                    j = this.f10590v;
                    this.f10590v = 0L;
                    break;
                }
                VipItemModel vipItemModel = (VipItemModel) this.f10592x;
                long j15 = 3 & j;
                if (j15 == 0 || vipItemModel == null) {
                    isSelected = false;
                    price = null;
                    title = null;
                    desc = null;
                    flag = null;
                    zIsShowFlag = false;
                } else {
                    price = vipItemModel.getPrice();
                    title = vipItemModel.getTitle();
                    desc = vipItemModel.getDesc();
                    flag = vipItemModel.getFlag();
                    isSelected = vipItemModel.getIsSelected();
                    zIsShowFlag = vipItemModel.isShowFlag();
                }
                if (j15 != 0) {
                    com.facebook.appevents.i.l((LinearLayout) this.f10591w, isSelected);
                    com.facebook.appevents.i.x(this.f10587s, title);
                    com.facebook.appevents.i.x(this.f10588t, desc);
                    com.facebook.appevents.i.x((ShapeTextView) this.f10594z, price);
                    com.facebook.appevents.i.x((TextView) this.f10589u, flag);
                    com.facebook.appevents.i.z((TextView) this.f10589u, zIsShowFlag);
                }
                if ((j & 2) != 0) {
                    com.bumptech.glide.e.H(this.f10588t);
                    return;
                }
                return;
            case 1:
                synchronized (this) {
                    j9 = this.f10590v;
                    this.f10590v = 0L;
                    break;
                }
                GiftCardModel giftCardModel = (GiftCardModel) this.f10592x;
                long j16 = j9 & 3;
                if (j16 == 0 || giftCardModel == null) {
                    strPriceStr = null;
                    zShowDiamond = false;
                    diamond = null;
                    reward = null;
                    name = null;
                    str = null;
                } else {
                    strPriceStr = giftCardModel.priceStr();
                    diamond = giftCardModel.getDiamond();
                    reward = giftCardModel.getReward();
                    name = giftCardModel.getName();
                    String logoMiddle = giftCardModel.getLogoMiddle();
                    zShowDiamond = giftCardModel.showDiamond();
                    str = logoMiddle;
                }
                if (j16 != 0) {
                    AbstractC0702b.w((ImageView) this.f10593y, str, Integer.valueOf(R.drawable.my_gift_card_map_big), Integer.valueOf(R.drawable.my_gift_card_map_big), 10, false, false, 0, 0, 0, 0);
                    com.facebook.appevents.i.x((TextView) this.f10589u, reward);
                    com.facebook.appevents.i.z((TextView) this.f10594z, zShowDiamond);
                    com.facebook.appevents.i.x((TextView) this.f10594z, diamond);
                    com.facebook.appevents.i.x(this.f10587s, name);
                    com.facebook.appevents.i.x(this.f10588t, strPriceStr);
                    return;
                }
                return;
            case 2:
                synchronized (this) {
                    j10 = this.f10590v;
                    this.f10590v = 0L;
                    break;
                }
                InviteExtraRewardsModel inviteExtraRewardsModel = (InviteExtraRewardsModel) this.f10591w;
                long j17 = 3 & j10;
                ShapeViewModel shapeViewModel = null;
                Integer textColor = null;
                if (j17 != 0) {
                    if (inviteExtraRewardsModel != null) {
                        vipDayNum = inviteExtraRewardsModel.getVipDayNum();
                        coins = inviteExtraRewardsModel.getCoins();
                        desc2 = inviteExtraRewardsModel.getDesc();
                        vipStr = inviteExtraRewardsModel.getVipStr();
                        btnShapeModel = inviteExtraRewardsModel.getBtnShapeModel();
                        coinsStr = inviteExtraRewardsModel.getCoinsStr();
                    } else {
                        coinsStr = null;
                        desc2 = null;
                        vipStr = null;
                        btnShapeModel = null;
                        vipDayNum = 0;
                        coins = 0;
                    }
                    z3 = vipDayNum > 0;
                    iJ = coins > 0 ? 1 : 0;
                    if (btnShapeModel != null) {
                        textColor = btnShapeModel.getTextColor();
                        text = btnShapeModel.getText();
                    } else {
                        text = null;
                    }
                    int i9 = iJ;
                    iJ = AbstractC3574m.j(textColor);
                    shapeViewModel = btnShapeModel;
                    z7 = i9;
                } else {
                    coinsStr = null;
                    text = null;
                    desc2 = null;
                    vipStr = null;
                    z3 = false;
                    z7 = 0;
                }
                if ((j10 & 2) != 0) {
                    com.bumptech.glide.e.H((ShapeTextView) this.f10594z);
                    com.bumptech.glide.e.H(this.f10587s);
                    com.bumptech.glide.e.H(this.f10588t);
                }
                if (j17 != 0) {
                    com.bumptech.glide.c.x((ShapeTextView) this.f10594z, shapeViewModel);
                    com.facebook.appevents.i.x((ShapeTextView) this.f10594z, text);
                    ((ShapeTextView) this.f10594z).setTextColor(iJ);
                    com.facebook.appevents.i.z((ImageView) this.f10592x, z3);
                    com.facebook.appevents.i.z(this.f10587s, z3);
                    com.facebook.appevents.i.x(this.f10587s, vipStr);
                    com.facebook.appevents.i.z((ImageView) this.f10593y, z7);
                    com.facebook.appevents.i.z(this.f10588t, z7);
                    com.facebook.appevents.i.x(this.f10588t, coinsStr);
                    com.facebook.appevents.i.x((TextView) this.f10589u, desc2);
                    return;
                }
                return;
            case 3:
                synchronized (this) {
                    j11 = this.f10590v;
                    this.f10590v = 0L;
                    break;
                }
                InviteKolSubsidiesModel inviteKolSubsidiesModel = (InviteKolSubsidiesModel) this.f10591w;
                long j18 = 3 & j11;
                if (j18 == 0 || inviteKolSubsidiesModel == null) {
                    coinStr = null;
                    activeTextColor = 0;
                    activeText = null;
                    indexStr = null;
                    tag = null;
                    zIsShowTag = false;
                    coinsTextColor = 0;
                    coinsIntColor = 0;
                    indexBg = 0;
                    activeState = false;
                } else {
                    coinStr = inviteKolSubsidiesModel.getCoinStr();
                    activeTextColor = inviteKolSubsidiesModel.getActiveTextColor();
                    coinsTextColor = inviteKolSubsidiesModel.getCoinsTextColor();
                    activeText = inviteKolSubsidiesModel.getActiveText();
                    indexStr = inviteKolSubsidiesModel.getIndexStr();
                    tag = inviteKolSubsidiesModel.getTag();
                    coinsIntColor = inviteKolSubsidiesModel.getCoinsIntColor();
                    indexBg = inviteKolSubsidiesModel.getIndexBg();
                    activeState = inviteKolSubsidiesModel.getActiveState();
                    zIsShowTag = inviteKolSubsidiesModel.isShowTag();
                }
                if (j18 != 0) {
                    com.facebook.appevents.i.l((FrameLayout) this.f10593y, activeState);
                    com.facebook.appevents.i.x(this.f10587s, coinStr);
                    this.f10587s.setTextColor(coinsIntColor);
                    this.f10588t.setTextColor(coinsTextColor);
                    com.facebook.appevents.i.x((TextView) this.f10589u, activeText);
                    ((TextView) this.f10589u).setTextColor(activeTextColor);
                    com.facebook.appevents.i.v(indexBg, (TextView) this.f10592x);
                    com.facebook.appevents.i.x((TextView) this.f10592x, indexStr);
                    com.facebook.appevents.i.z((TextView) this.f10594z, zIsShowTag);
                    com.facebook.appevents.i.x((TextView) this.f10594z, tag);
                }
                if ((j11 & 2) != 0) {
                    com.bumptech.glide.e.I(this.f10588t, "coins");
                    com.bumptech.glide.e.H((TextView) this.f10589u);
                    return;
                }
                return;
            case 4:
                synchronized (this) {
                    j12 = this.f10590v;
                    this.f10590v = 0L;
                    break;
                }
                PointRaceRankModel pointRaceRankModel = (PointRaceRankModel) this.f10591w;
                long j19 = 3 & j12;
                String str8 = null;
                if (j19 != 0) {
                    if (pointRaceRankModel != null) {
                        icon = pointRaceRankModel.getIcon();
                        rewards = pointRaceRankModel.getRewards();
                        index = pointRaceRankModel.getIndex();
                        indexStr2 = pointRaceRankModel.getIndexStr();
                        avatar = pointRaceRankModel.getAvatar();
                        name2 = pointRaceRankModel.getName();
                        points = pointRaceRankModel.getPoints();
                    } else {
                        index = 0;
                        points = null;
                        rewards = null;
                        indexStr2 = null;
                        avatar = null;
                        name2 = null;
                        icon = 0;
                    }
                    str4 = points;
                    z10 = index > 3 ? 1 : 0;
                    i = icon;
                    str8 = indexStr2;
                    str2 = avatar;
                    str5 = name2;
                    str3 = rewards;
                } else {
                    z10 = 0;
                    str2 = null;
                    str3 = null;
                    str4 = null;
                    str5 = null;
                }
                if (j19 != 0) {
                    AbstractC0702b.B((ImageView) this.f10592x, i);
                    com.facebook.appevents.i.w((ImageView) this.f10592x, z10);
                    com.facebook.appevents.i.x(this.f10587s, str8);
                    com.facebook.appevents.i.z(this.f10587s, z10);
                    AbstractC0702b.w((CircleImageView) this.f10593y, str2, Integer.valueOf(R.drawable.my_img_head), Integer.valueOf(R.drawable.my_img_head), 0, false, false, 0, 0, 0, 0);
                    com.facebook.appevents.i.x(this.f10588t, str5);
                    com.facebook.appevents.i.x((TextView) this.f10589u, str4);
                    com.facebook.appevents.i.x((TextView) this.f10594z, str3);
                }
                if ((j12 & 2) != 0) {
                    com.bumptech.glide.e.H(this.f10588t);
                    return;
                }
                return;
            case 5:
                synchronized (this) {
                    j13 = this.f10590v;
                    this.f10590v = 0L;
                    break;
                }
                VideoModel videoModel = (VideoModel) this.f10592x;
                long j20 = j13 & 3;
                if (j20 == 0 || videoModel == null) {
                    stateText = null;
                    titleSpanned = null;
                    totalText2 = null;
                    desc3 = null;
                    str6 = null;
                } else {
                    stateText = videoModel.getStateText();
                    totalText2 = videoModel.getTotalText2();
                    desc3 = videoModel.getDesc();
                    String cover2 = videoModel.getCover();
                    titleSpanned = videoModel.getTitleSpanned();
                    str6 = cover2;
                }
                if (j20 != 0) {
                    AbstractC0702b.w((ImageView) this.f10593y, str6, null, null, 8, false, false, 0, 0, 0, 0);
                    com.facebook.appevents.i.x(this.f10587s, titleSpanned);
                    com.facebook.appevents.i.x(this.f10588t, stateText);
                    com.facebook.appevents.i.x((TextView) this.f10589u, totalText2);
                    com.facebook.appevents.i.x((TextView) this.f10594z, desc3);
                    return;
                }
                return;
            default:
                synchronized (this) {
                    j14 = this.f10590v;
                    this.f10590v = 0L;
                    break;
                }
                VideoModel videoModel2 = (VideoModel) this.f10593y;
                long j21 = j14 & 3;
                if (j21 == 0 || videoModel2 == null) {
                    title2 = null;
                    checked = false;
                    i7 = 0;
                    editState = false;
                    str7 = null;
                    cover = null;
                } else {
                    checked = videoModel2.getChecked();
                    title2 = videoModel2.getTitle();
                    String indexText = videoModel2.getIndexText();
                    int collectIcon = videoModel2.getCollectIcon();
                    editState = videoModel2.getEditState();
                    cover = videoModel2.getCover();
                    str7 = indexText;
                    i7 = collectIcon;
                }
                if (j21 != 0) {
                    AbstractC0702b.B((ImageView) this.f10592x, i7);
                    com.facebook.appevents.i.w((ImageView) this.f10592x, editState);
                    AbstractC0702b.w((ImageView) this.f10589u, cover, null, null, 8, false, false, 0, 0, 0, 0);
                    com.facebook.appevents.i.x(this.f10587s, title2);
                    com.facebook.appevents.i.x(this.f10588t, str7);
                    com.facebook.appevents.i.l((ImageView) this.f10594z, checked);
                    com.facebook.appevents.i.z((ImageView) this.f10594z, editState);
                    return;
                }
                return;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        switch (this.f10586r) {
            case 0:
                synchronized (this) {
                    try {
                        return this.f10590v != 0;
                    } finally {
                    }
                }
            case 1:
                synchronized (this) {
                    try {
                        return this.f10590v != 0;
                    } finally {
                    }
                }
            case 2:
                synchronized (this) {
                    try {
                        return this.f10590v != 0;
                    } finally {
                    }
                }
            case 3:
                synchronized (this) {
                    try {
                        return this.f10590v != 0;
                    } finally {
                    }
                }
            case 4:
                synchronized (this) {
                    try {
                        return this.f10590v != 0;
                    } finally {
                    }
                }
            case 5:
                synchronized (this) {
                    try {
                        return this.f10590v != 0;
                    } finally {
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.f10590v != 0;
                    } finally {
                    }
                }
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean g(int i7, int i9, Object obj) {
        switch (this.f10586r) {
            case 0:
                if (i7 != 0) {
                    return false;
                }
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f10590v |= 1;
                    break;
                }
                return true;
            case 1:
                return false;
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
                    this.f10590v |= 1;
                    break;
                }
                return true;
            case 4:
                return false;
            case 5:
                if (i7 != 0) {
                    return false;
                }
                if (i9 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.f10590v |= 1;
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
                    this.f10590v |= 1;
                    break;
                }
                return true;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        switch (this.f10586r) {
            case 0:
                if (2 != i7) {
                    return false;
                }
                VipItemModel vipItemModel = (VipItemModel) obj;
                A(0, vipItemModel);
                this.f10592x = vipItemModel;
                synchronized (this) {
                    this.f10590v |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            case 1:
                if (2 != i7) {
                    return false;
                }
                this.f10592x = (GiftCardModel) obj;
                synchronized (this) {
                    this.f10590v |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            case 2:
                if (2 != i7) {
                    return false;
                }
                this.f10591w = (InviteExtraRewardsModel) obj;
                synchronized (this) {
                    this.f10590v |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            case 3:
                if (2 != i7) {
                    return false;
                }
                InviteKolSubsidiesModel inviteKolSubsidiesModel = (InviteKolSubsidiesModel) obj;
                A(0, inviteKolSubsidiesModel);
                this.f10591w = inviteKolSubsidiesModel;
                synchronized (this) {
                    this.f10590v |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            case 4:
                if (2 != i7) {
                    return false;
                }
                this.f10591w = (PointRaceRankModel) obj;
                synchronized (this) {
                    this.f10590v |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            case 5:
                if (2 != i7) {
                    return false;
                }
                VideoModel videoModel = (VideoModel) obj;
                A(0, videoModel);
                this.f10592x = videoModel;
                synchronized (this) {
                    this.f10590v |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
            default:
                if (2 != i7) {
                    return false;
                }
                VideoModel videoModel2 = (VideoModel) obj;
                A(0, videoModel2);
                this.f10593y = videoModel2;
                synchronized (this) {
                    this.f10590v |= 1;
                    break;
                }
                notifyPropertyChanged(2);
                i();
                return true;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0850B(int i7, View view) {
        this.f10586r = i7;
        switch (i7) {
            case 1:
                Object[] objArrF = AbstractC3574m.f(view, 6, null);
                ShapeLinearLayout shapeLinearLayout = (ShapeLinearLayout) objArrF[0];
                TextView textView = (TextView) objArrF[2];
                TextView textView2 = (TextView) objArrF[3];
                this.f10586r = 1;
                super(view, 0, null);
                this.f10591w = shapeLinearLayout;
                this.f10587s = textView;
                this.f10588t = textView2;
                this.f10590v = -1L;
                ImageView imageView = (ImageView) objArrF[1];
                this.f10593y = imageView;
                imageView.setTag(null);
                TextView textView3 = (TextView) objArrF[4];
                this.f10589u = textView3;
                textView3.setTag(null);
                TextView textView4 = (TextView) objArrF[5];
                this.f10594z = textView4;
                textView4.setTag(null);
                ((ShapeLinearLayout) this.f10591w).setTag(null);
                this.f10587s.setTag(null);
                this.f10588t.setTag(null);
                v(view);
                synchronized (this) {
                    this.f10590v = 2L;
                    break;
                }
                i();
                return;
            case 2:
                Object[] objArrF2 = AbstractC3574m.f(view, 7, null);
                ShapeTextView shapeTextView = (ShapeTextView) objArrF2[6];
                this.f10586r = 2;
                super(view, 0, null);
                this.f10594z = shapeTextView;
                this.f10590v = -1L;
                ((ShapeTextView) this.f10594z).setTag(null);
                ((LinearLayout) objArrF2[0]).setTag(null);
                ImageView imageView2 = (ImageView) objArrF2[1];
                this.f10592x = imageView2;
                imageView2.setTag(null);
                TextView textView5 = (TextView) objArrF2[2];
                this.f10587s = textView5;
                textView5.setTag(null);
                ImageView imageView3 = (ImageView) objArrF2[3];
                this.f10593y = imageView3;
                imageView3.setTag(null);
                TextView textView6 = (TextView) objArrF2[4];
                this.f10588t = textView6;
                textView6.setTag(null);
                TextView textView7 = (TextView) objArrF2[5];
                this.f10589u = textView7;
                textView7.setTag(null);
                v(view);
                synchronized (this) {
                    this.f10590v = 2L;
                    break;
                }
                i();
                return;
            case 3:
                Object[] objArrF3 = AbstractC3574m.f(view, 6, null);
                FrameLayout frameLayout = (FrameLayout) objArrF3[0];
                this.f10586r = 3;
                super(view, 1, null);
                this.f10593y = frameLayout;
                this.f10590v = -1L;
                ((FrameLayout) this.f10593y).setTag(null);
                TextView textView8 = (TextView) objArrF3[1];
                this.f10587s = textView8;
                textView8.setTag(null);
                TextView textView9 = (TextView) objArrF3[2];
                this.f10588t = textView9;
                textView9.setTag(null);
                TextView textView10 = (TextView) objArrF3[3];
                this.f10589u = textView10;
                textView10.setTag(null);
                TextView textView11 = (TextView) objArrF3[4];
                this.f10592x = textView11;
                textView11.setTag(null);
                TextView textView12 = (TextView) objArrF3[5];
                this.f10594z = textView12;
                textView12.setTag(null);
                v(view);
                synchronized (this) {
                    this.f10590v = 2L;
                    break;
                }
                i();
                return;
            case 4:
                Object[] objArrF4 = AbstractC3574m.f(view, 7, null);
                super(view, 0, null);
                this.f10590v = -1L;
                ((LinearLayout) objArrF4[0]).setTag(null);
                ImageView imageView4 = (ImageView) objArrF4[1];
                this.f10592x = imageView4;
                imageView4.setTag(null);
                TextView textView13 = (TextView) objArrF4[2];
                this.f10587s = textView13;
                textView13.setTag(null);
                CircleImageView circleImageView = (CircleImageView) objArrF4[3];
                this.f10593y = circleImageView;
                circleImageView.setTag(null);
                TextView textView14 = (TextView) objArrF4[4];
                this.f10588t = textView14;
                textView14.setTag(null);
                TextView textView15 = (TextView) objArrF4[5];
                this.f10589u = textView15;
                textView15.setTag(null);
                TextView textView16 = (TextView) objArrF4[6];
                this.f10594z = textView16;
                textView16.setTag(null);
                v(view);
                synchronized (this) {
                    this.f10590v = 2L;
                    break;
                }
                i();
                return;
            case 5:
                Object[] objArrF5 = AbstractC3574m.f(view, 6, null);
                this(view, (LinearLayout) objArrF5[0], 5);
                this.f10590v = -1L;
                ((LinearLayout) this.f10591w).setTag(null);
                ImageView imageView5 = (ImageView) objArrF5[1];
                this.f10593y = imageView5;
                imageView5.setTag(null);
                TextView textView17 = (TextView) objArrF5[2];
                this.f10587s = textView17;
                textView17.setTag(null);
                TextView textView18 = (TextView) objArrF5[3];
                this.f10588t = textView18;
                textView18.setTag(null);
                TextView textView19 = (TextView) objArrF5[4];
                this.f10589u = textView19;
                textView19.setTag(null);
                TextView textView20 = (TextView) objArrF5[5];
                this.f10594z = textView20;
                textView20.setTag(null);
                v(view);
                synchronized (this) {
                    this.f10590v = 2L;
                    break;
                }
                i();
                return;
            case 6:
                Object[] objArrF6 = AbstractC3574m.f(view, 6, null);
                ImageView imageView6 = (ImageView) objArrF6[4];
                LinearLayout linearLayout = (LinearLayout) objArrF6[0];
                this.f10586r = 6;
                super(view, 1, null);
                this.f10592x = imageView6;
                this.f10591w = linearLayout;
                this.f10590v = -1L;
                ((ImageView) this.f10592x).setTag(null);
                ImageView imageView7 = (ImageView) objArrF6[1];
                this.f10589u = imageView7;
                imageView7.setTag(null);
                TextView textView21 = (TextView) objArrF6[2];
                this.f10587s = textView21;
                textView21.setTag(null);
                TextView textView22 = (TextView) objArrF6[3];
                this.f10588t = textView22;
                textView22.setTag(null);
                ImageView imageView8 = (ImageView) objArrF6[5];
                this.f10594z = imageView8;
                imageView8.setTag(null);
                ((LinearLayout) this.f10591w).setTag(null);
                v(view);
                synchronized (this) {
                    this.f10590v = 2L;
                    break;
                }
                i();
                return;
            default:
                Object[] objArrF7 = AbstractC3574m.f(view, 6, null);
                this(view, (LinearLayout) objArrF7[1], 0);
                this.f10590v = -1L;
                ((LinearLayout) this.f10591w).setTag(null);
                FrameLayout frameLayout2 = (FrameLayout) objArrF7[0];
                this.f10593y = frameLayout2;
                frameLayout2.setTag(null);
                TextView textView23 = (TextView) objArrF7[2];
                this.f10587s = textView23;
                textView23.setTag(null);
                TextView textView24 = (TextView) objArrF7[3];
                this.f10588t = textView24;
                textView24.setTag(null);
                ShapeTextView shapeTextView2 = (ShapeTextView) objArrF7[4];
                this.f10594z = shapeTextView2;
                shapeTextView2.setTag(null);
                TextView textView25 = (TextView) objArrF7[5];
                this.f10589u = textView25;
                textView25.setTag(null);
                v(view);
                synchronized (this) {
                    this.f10590v = 2L;
                    break;
                }
                i();
                return;
        }
    }
}
