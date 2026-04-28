package com.example.shortsky.model;

import E4.i0;
import E4.l0;
import T3.C0627c;
import T3.C0628d;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.example.shortsky.common.language.e;
import com.example.shortsky.data.ZiXunInfo;
import com.formal.shortsky.R;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import h0.AbstractC3562a;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import ob.AbstractC4133C;
import ob.x0;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0000\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\r\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BÛ\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\n\u0012\b\b\u0002\u0010\u000f\u001a\u00020\n\u0012\b\b\u0002\u0010\u0010\u001a\u00020\n\u0012\b\b\u0002\u0010\u0011\u001a\u00020\n\u0012\b\b\u0002\u0010\u0012\u001a\u00020\f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\n\u0012\b\b\u0002\u0010\u0017\u001a\u00020\n\u0012\b\b\u0002\u0010\u0018\u001a\u00020\n\u0012\b\b\u0002\u0010\u0019\u001a\u00020\f\u0012\b\b\u0002\u0010\u001a\u001a\u00020\f\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\n¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0006¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\f2\u0006\u0010%\u001a\u00020\n¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\f2\u0006\u0010%\u001a\u00020\n¢\u0006\u0004\b(\u0010'J\r\u0010)\u001a\u00020\n¢\u0006\u0004\b)\u0010\"J\r\u0010*\u001a\u00020\u0006¢\u0006\u0004\b*\u0010$J\u0015\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020\f¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\n¢\u0006\u0004\b/\u0010\"J\r\u00100\u001a\u00020\u0006¢\u0006\u0004\b0\u0010$J\r\u00101\u001a\u00020\u0006¢\u0006\u0004\b1\u0010$J\r\u00102\u001a\u00020\u0006¢\u0006\u0004\b2\u0010$J\u001d\u00106\u001a\u00020,2\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u00020\n¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\n¢\u0006\u0004\b8\u0010\"J\u0010\u00109\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b9\u0010:J\u0010\u0010;\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b;\u0010:J\u0010\u0010<\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b<\u0010$J\u0010\u0010=\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b=\u0010$J\u0010\u0010>\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b>\u0010$J\u0010\u0010?\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b?\u0010\"J\u0010\u0010@\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b@\u0010 J\u0010\u0010A\u001a\u00020\nHÆ\u0003¢\u0006\u0004\bA\u0010\"J\u0010\u0010B\u001a\u00020\nHÆ\u0003¢\u0006\u0004\bB\u0010\"J\u0010\u0010C\u001a\u00020\nHÆ\u0003¢\u0006\u0004\bC\u0010\"J\u0010\u0010D\u001a\u00020\nHÆ\u0003¢\u0006\u0004\bD\u0010\"J\u0010\u0010E\u001a\u00020\fHÆ\u0003¢\u0006\u0004\bE\u0010 J\u0010\u0010F\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\bF\u0010:J\u0012\u0010G\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\bG\u0010HJ\u0010\u0010I\u001a\u00020\nHÆ\u0003¢\u0006\u0004\bI\u0010\"J\u0010\u0010J\u001a\u00020\nHÆ\u0003¢\u0006\u0004\bJ\u0010\"J\u0010\u0010K\u001a\u00020\nHÆ\u0003¢\u0006\u0004\bK\u0010\"J\u0010\u0010L\u001a\u00020\fHÆ\u0003¢\u0006\u0004\bL\u0010 J\u0010\u0010M\u001a\u00020\fHÆ\u0003¢\u0006\u0004\bM\u0010 J\u0010\u0010N\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\bN\u0010$J\u0010\u0010O\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\bO\u0010$Jä\u0001\u0010P\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\f2\b\b\u0002\u0010\u0013\u001a\u00020\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0016\u001a\u00020\n2\b\b\u0002\u0010\u0017\u001a\u00020\n2\b\b\u0002\u0010\u0018\u001a\u00020\n2\b\b\u0002\u0010\u0019\u001a\u00020\f2\b\b\u0002\u0010\u001a\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\bP\u0010QJ\u0010\u0010R\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\bR\u0010$J\u0010\u0010S\u001a\u00020\nHÖ\u0001¢\u0006\u0004\bS\u0010\"J\u001a\u0010V\u001a\u00020\f2\b\u0010U\u001a\u0004\u0018\u00010THÖ\u0003¢\u0006\u0004\bV\u0010WR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010X\u001a\u0004\bY\u0010:R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010X\u001a\u0004\bZ\u0010:R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010[\u001a\u0004\b\\\u0010$R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010[\u001a\u0004\b]\u0010$R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010[\u001a\u0004\b^\u0010$R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010_\u001a\u0004\b`\u0010\"R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010a\u001a\u0004\b\r\u0010 \"\u0004\bb\u0010.R\"\u0010\u000e\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010_\u001a\u0004\bc\u0010\"\"\u0004\bd\u0010eR\"\u0010\u000f\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010_\u001a\u0004\bf\u0010\"\"\u0004\bg\u0010eR\"\u0010\u0010\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010_\u001a\u0004\bh\u0010\"\"\u0004\bi\u0010eR\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010_\u001a\u0004\bj\u0010\"\"\u0004\bk\u0010eR\"\u0010\u0012\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010a\u001a\u0004\bl\u0010 \"\u0004\bm\u0010.R\"\u0010\u0013\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010X\u001a\u0004\bn\u0010:\"\u0004\bo\u0010pR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010q\u001a\u0004\br\u0010HR\"\u0010\u0016\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010_\u001a\u0004\bs\u0010\"\"\u0004\bt\u0010eR\"\u0010\u0017\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010_\u001a\u0004\bu\u0010\"\"\u0004\bv\u0010eR\"\u0010\u0018\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010_\u001a\u0004\bw\u0010\"\"\u0004\bx\u0010eR\u0017\u0010\u0019\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0019\u0010a\u001a\u0004\b\u0019\u0010 R\u0017\u0010\u001a\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001a\u0010a\u001a\u0004\by\u0010 R\u0017\u0010\u001b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010[\u001a\u0004\bz\u0010$R\u0017\u0010\u001c\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010[\u001a\u0004\b{\u0010$R/\u0010}\u001a\u0004\u0018\u00010|8\u0006@\u0006X\u0086\u000e¢\u0006\u001d\n\u0004\b}\u0010~\u0012\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R.\u0010\u0085\u0001\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u001d\n\u0005\b\u0085\u0001\u0010a\u0012\u0006\b\u0088\u0001\u0010\u0084\u0001\u001a\u0005\b\u0086\u0001\u0010 \"\u0005\b\u0087\u0001\u0010.R.\u0010\u0089\u0001\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u001d\n\u0005\b\u0089\u0001\u0010a\u0012\u0006\b\u008c\u0001\u0010\u0084\u0001\u001a\u0005\b\u008a\u0001\u0010 \"\u0005\b\u008b\u0001\u0010.R2\u0010\u008e\u0001\u001a\u00030\u008d\u00018\u0006@\u0006X\u0086\u000e¢\u0006 \n\u0006\b\u008e\u0001\u0010\u008f\u0001\u0012\u0006\b\u0094\u0001\u0010\u0084\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001¨\u0006\u0095\u0001"}, d2 = {"Lcom/example/shortsky/model/VideoModel;", "Landroid/os/Parcelable;", "Lh0/a;", "", "id", "outId", "", CampaignEx.JSON_KEY_TITLE, "cover", CampaignEx.JSON_KEY_DESC, "", "total", "", "isCompleted", "unlockedIndex", "adType", "adNum", "adRemain", "collectState", "collectNum", "Lcom/example/shortsky/data/ZiXunInfo;", "ziXunInfo", "coin", "todayAdUnlockNum", "todayAdUnlockedNum", "isVip", "useAli", "factory", "shareUrl", "<init>", "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZIIIIZJLcom/example/shortsky/data/ZiXunInfo;IIIZZLjava/lang/String;Ljava/lang/String;)V", "isCollected", "()Z", "getLocalIndex", "()I", "getIndexText", "()Ljava/lang/String;", "playIndex", "isNeedBlock", "(I)Z", "showBlockIcon", "getCanBeUnlockedIndex", "currentIndexText", "isCollect", "LJ9/A;", "saveToCollect", "(Z)V", "getCollectIcon", "getStateText", "getTotalText2", "getTodayUnlockedStr", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "component1", "()J", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "()Lcom/example/shortsky/data/ZiXunInfo;", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZIIIIZJLcom/example/shortsky/data/ZiXunInfo;IIIZZLjava/lang/String;Ljava/lang/String;)Lcom/example/shortsky/model/VideoModel;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "J", "getId", "getOutId", "Ljava/lang/String;", "getTitle", "getCover", "getDesc", "I", "getTotal", "Z", "setCompleted", "getUnlockedIndex", "setUnlockedIndex", "(I)V", "getAdType", "setAdType", "getAdNum", "setAdNum", "getAdRemain", "setAdRemain", "getCollectState", "setCollectState", "getCollectNum", "setCollectNum", "(J)V", "Lcom/example/shortsky/data/ZiXunInfo;", "getZiXunInfo", "getCoin", "setCoin", "getTodayAdUnlockNum", "setTodayAdUnlockNum", "getTodayAdUnlockedNum", "setTodayAdUnlockedNum", "getUseAli", "getFactory", "getShareUrl", "Lcom/bytedance/sdk/shortplay/api/ShortPlay;", "shortPlay", "Lcom/bytedance/sdk/shortplay/api/ShortPlay;", "getShortPlay", "()Lcom/bytedance/sdk/shortplay/api/ShortPlay;", "setShortPlay", "(Lcom/bytedance/sdk/shortplay/api/ShortPlay;)V", "getShortPlay$annotations", "()V", "editState", "getEditState", "setEditState", "getEditState$annotations", "checked", "getChecked", "setChecked", "getChecked$annotations", "", "titleSpanned", "Ljava/lang/CharSequence;", "getTitleSpanned", "()Ljava/lang/CharSequence;", "setTitleSpanned", "(Ljava/lang/CharSequence;)V", "getTitleSpanned$annotations", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class VideoModel extends AbstractC3562a implements Parcelable {
    public static final Parcelable.Creator<VideoModel> CREATOR = new Creator();
    private int adNum;
    private int adRemain;
    private int adType;
    private boolean checked;
    private int coin;
    private long collectNum;
    private boolean collectState;
    private final String cover;
    private final String desc;
    private boolean editState;
    private final String factory;
    private final long id;
    private boolean isCompleted;
    private final boolean isVip;
    private final long outId;
    private final String shareUrl;
    private ShortPlay shortPlay;
    private final String title;
    private CharSequence titleSpanned;
    private int todayAdUnlockNum;
    private int todayAdUnlockedNum;
    private final int total;
    private int unlockedIndex;
    private final boolean useAli;
    private final ZiXunInfo ziXunInfo;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<VideoModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VideoModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VideoModel(parcel.readLong(), parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt() != 0, parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt() != 0, parcel.readLong(), (ZiXunInfo) parcel.readParcelable(VideoModel.class.getClassLoader()), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VideoModel[] newArray(int i7) {
            return new VideoModel[i7];
        }
    }

    public VideoModel() {
        this(0L, 0L, null, null, null, 0, false, 0, 0, 0, 0, false, 0L, null, 0, 0, 0, false, false, null, null, 2097151, null);
    }

    public static /* synthetic */ void getChecked$annotations() {
    }

    public static /* synthetic */ void getEditState$annotations() {
    }

    public static /* synthetic */ void getShortPlay$annotations() {
    }

    public static /* synthetic */ void getTitleSpanned$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getAdNum() {
        return this.adNum;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getAdRemain() {
        return this.adRemain;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getCollectState() {
        return this.collectState;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final long getCollectNum() {
        return this.collectNum;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final ZiXunInfo getZiXunInfo() {
        return this.ziXunInfo;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getCoin() {
        return this.coin;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getTodayAdUnlockNum() {
        return this.todayAdUnlockNum;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getTodayAdUnlockedNum() {
        return this.todayAdUnlockedNum;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getIsVip() {
        return this.isVip;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getUseAli() {
        return this.useAli;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getOutId() {
        return this.outId;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getFactory() {
        return this.factory;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getShareUrl() {
        return this.shareUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCover() {
        return this.cover;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsCompleted() {
        return this.isCompleted;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getUnlockedIndex() {
        return this.unlockedIndex;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getAdType() {
        return this.adType;
    }

    public final VideoModel copy(long id, long outId, String title, String cover, String desc, int total, boolean isCompleted, int unlockedIndex, int adType, int adNum, int adRemain, boolean collectState, long collectNum, ZiXunInfo ziXunInfo, int coin, int todayAdUnlockNum, int todayAdUnlockedNum, boolean isVip, boolean useAli, String factory, String shareUrl) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(shareUrl, "shareUrl");
        return new VideoModel(id, outId, title, cover, desc, total, isCompleted, unlockedIndex, adType, adNum, adRemain, collectState, collectNum, ziXunInfo, coin, todayAdUnlockNum, todayAdUnlockedNum, isVip, useAli, factory, shareUrl);
    }

    public final String currentIndexText() {
        return e.b("content_ep", String.valueOf(getLocalIndex()));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoModel)) {
            return false;
        }
        VideoModel videoModel = (VideoModel) other;
        return this.id == videoModel.id && this.outId == videoModel.outId && Intrinsics.areEqual(this.title, videoModel.title) && Intrinsics.areEqual(this.cover, videoModel.cover) && Intrinsics.areEqual(this.desc, videoModel.desc) && this.total == videoModel.total && this.isCompleted == videoModel.isCompleted && this.unlockedIndex == videoModel.unlockedIndex && this.adType == videoModel.adType && this.adNum == videoModel.adNum && this.adRemain == videoModel.adRemain && this.collectState == videoModel.collectState && this.collectNum == videoModel.collectNum && Intrinsics.areEqual(this.ziXunInfo, videoModel.ziXunInfo) && this.coin == videoModel.coin && this.todayAdUnlockNum == videoModel.todayAdUnlockNum && this.todayAdUnlockedNum == videoModel.todayAdUnlockedNum && this.isVip == videoModel.isVip && this.useAli == videoModel.useAli && Intrinsics.areEqual(this.factory, videoModel.factory) && Intrinsics.areEqual(this.shareUrl, videoModel.shareUrl);
    }

    public final int getAdNum() {
        return this.adNum;
    }

    public final int getAdRemain() {
        return this.adRemain;
    }

    public final int getAdType() {
        return this.adType;
    }

    public final int getCanBeUnlockedIndex() {
        return this.unlockedIndex + 1;
    }

    public final boolean getChecked() {
        return this.checked;
    }

    public final int getCoin() {
        return this.coin;
    }

    public final int getCollectIcon() {
        return isCollected() ? R.drawable.my_collect_icon_current : R.drawable.my_collect_icon_default;
    }

    public final long getCollectNum() {
        return this.collectNum;
    }

    public final boolean getCollectState() {
        return this.collectState;
    }

    public final String getCover() {
        return this.cover;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final boolean getEditState() {
        return this.editState;
    }

    public final String getFactory() {
        return this.factory;
    }

    public final long getId() {
        return this.id;
    }

    public final String getIndexText() {
        return getLocalIndex() + " / " + this.total;
    }

    public final int getLocalIndex() {
        l0 l0Var = l0.f2293a;
        return l0.d(this.id).getIndex();
    }

    public final long getOutId() {
        return this.outId;
    }

    public final String getShareUrl() {
        return this.shareUrl;
    }

    public final ShortPlay getShortPlay() {
        return this.shortPlay;
    }

    public final String getStateText() {
        return this.isCompleted ? e.a("content_completed") : e.a("content_updated");
    }

    public final String getTitle() {
        return this.title;
    }

    public final CharSequence getTitleSpanned() {
        return this.titleSpanned;
    }

    public final int getTodayAdUnlockNum() {
        return this.todayAdUnlockNum;
    }

    public final int getTodayAdUnlockedNum() {
        return this.todayAdUnlockedNum;
    }

    public final String getTodayUnlockedStr() {
        int i7 = this.todayAdUnlockNum;
        return i7 > 0 ? AbstractC4549a.f("(", Math.min(this.todayAdUnlockedNum, i7), "/", this.todayAdUnlockNum, ")") : "";
    }

    public final int getTotal() {
        return this.total;
    }

    public final String getTotalText2() {
        return this.isCompleted ? e.b("content_episodes_total", String.valueOf(this.total)) : e.b("content_ep_total", String.valueOf(this.total));
    }

    public final int getUnlockedIndex() {
        return this.unlockedIndex;
    }

    public final boolean getUseAli() {
        return this.useAli;
    }

    public final ZiXunInfo getZiXunInfo() {
        return this.ziXunInfo;
    }

    public int hashCode() {
        int iC = AbstractC4549a.c(this.collectNum, com.mbridge.msdk.video.bt.component.e.b(com.mbridge.msdk.video.bt.component.e.a(this.adRemain, com.mbridge.msdk.video.bt.component.e.a(this.adNum, com.mbridge.msdk.video.bt.component.e.a(this.adType, com.mbridge.msdk.video.bt.component.e.a(this.unlockedIndex, com.mbridge.msdk.video.bt.component.e.b(com.mbridge.msdk.video.bt.component.e.a(this.total, AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC4549a.c(this.outId, Long.hashCode(this.id) * 31, 31), 31, this.title), 31, this.cover), 31, this.desc), 31), 31, this.isCompleted), 31), 31), 31), 31), 31, this.collectState), 31);
        ZiXunInfo ziXunInfo = this.ziXunInfo;
        return this.shareUrl.hashCode() + AbstractC3879d.f(com.mbridge.msdk.video.bt.component.e.b(com.mbridge.msdk.video.bt.component.e.b(com.mbridge.msdk.video.bt.component.e.a(this.todayAdUnlockedNum, com.mbridge.msdk.video.bt.component.e.a(this.todayAdUnlockNum, com.mbridge.msdk.video.bt.component.e.a(this.coin, (iC + (ziXunInfo == null ? 0 : ziXunInfo.hashCode())) * 31, 31), 31), 31), 31, this.isVip), 31, this.useAli), 31, this.factory);
    }

    public final boolean isCollected() {
        return this.collectState;
    }

    public final boolean isCompleted() {
        return this.isCompleted;
    }

    public final boolean isNeedBlock(int playIndex) {
        return false;
    }

    public final boolean isVip() {
        return this.isVip;
    }

    public final void saveToCollect(boolean isCollect) {
        this.collectState = isCollect;
        if (isCollect) {
            this.collectNum++;
        } else {
            this.collectNum--;
        }
        l0 l0Var = l0.f2293a;
        Intrinsics.checkNotNullParameter(this, "model");
        LinkedHashMap linkedHashMap = l0.f2295c;
        Object c0628d = linkedHashMap.get(Long.valueOf(getId()));
        if (c0628d == null) {
            c0628d = new C0628d(com.example.shortsky.b.b());
            linkedHashMap.put(Long.valueOf(getId()), c0628d);
        }
        C0628d c0628d2 = (C0628d) c0628d;
        i0 block = new i0(this, null);
        Intrinsics.checkNotNullParameter(block, "block");
        Boolean bool = c0628d2.f7516c;
        if (bool == null) {
            c0628d2.f7516c = Boolean.valueOf(isCollect);
        } else if (!Intrinsics.areEqual(bool, Boolean.valueOf(isCollect))) {
            x0 x0Var = c0628d2.f7515b;
            if (x0Var != null) {
                x0Var.a(null);
                return;
            }
            return;
        }
        x0 x0Var2 = c0628d2.f7515b;
        if (x0Var2 != null) {
            x0Var2.a(null);
        }
        c0628d2.f7515b = AbstractC4133C.w(c0628d2.f7514a, null, null, new C0627c(c0628d2, block, null), 3);
    }

    public final void setAdNum(int i7) {
        this.adNum = i7;
    }

    public final void setAdRemain(int i7) {
        this.adRemain = i7;
    }

    public final void setAdType(int i7) {
        this.adType = i7;
    }

    public final void setChecked(boolean z3) {
        this.checked = z3;
    }

    public final void setCoin(int i7) {
        this.coin = i7;
    }

    public final void setCollectNum(long j) {
        this.collectNum = j;
    }

    public final void setCollectState(boolean z3) {
        this.collectState = z3;
    }

    public final void setCompleted(boolean z3) {
        this.isCompleted = z3;
    }

    public final void setEditState(boolean z3) {
        this.editState = z3;
    }

    public final void setShortPlay(ShortPlay shortPlay) {
        this.shortPlay = shortPlay;
    }

    public final void setTitleSpanned(CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<set-?>");
        this.titleSpanned = charSequence;
    }

    public final void setTodayAdUnlockNum(int i7) {
        this.todayAdUnlockNum = i7;
    }

    public final void setTodayAdUnlockedNum(int i7) {
        this.todayAdUnlockedNum = i7;
    }

    public final void setUnlockedIndex(int i7) {
        this.unlockedIndex = i7;
    }

    public final boolean showBlockIcon(int playIndex) {
        return false;
    }

    public String toString() {
        long j = this.id;
        long j9 = this.outId;
        String str = this.title;
        String str2 = this.cover;
        String str3 = this.desc;
        int i7 = this.total;
        boolean z3 = this.isCompleted;
        int i9 = this.unlockedIndex;
        int i10 = this.adType;
        int i11 = this.adNum;
        int i12 = this.adRemain;
        boolean z7 = this.collectState;
        long j10 = this.collectNum;
        ZiXunInfo ziXunInfo = this.ziXunInfo;
        int i13 = this.coin;
        int i14 = this.todayAdUnlockNum;
        int i15 = this.todayAdUnlockedNum;
        boolean z10 = this.isVip;
        boolean z11 = this.useAli;
        String str4 = this.factory;
        String str5 = this.shareUrl;
        StringBuilder sbR = AbstractC3879d.r(j, "VideoModel(id=", ", outId=");
        sbR.append(j9);
        sbR.append(", title=");
        sbR.append(str);
        AbstractC3879d.w(sbR, ", cover=", str2, ", desc=", str3);
        sbR.append(", total=");
        sbR.append(i7);
        sbR.append(", isCompleted=");
        sbR.append(z3);
        sbR.append(", unlockedIndex=");
        sbR.append(i9);
        sbR.append(", adType=");
        sbR.append(i10);
        sbR.append(", adNum=");
        sbR.append(i11);
        sbR.append(", adRemain=");
        sbR.append(i12);
        sbR.append(", collectState=");
        sbR.append(z7);
        sbR.append(", collectNum=");
        sbR.append(j10);
        sbR.append(", ziXunInfo=");
        sbR.append(ziXunInfo);
        sbR.append(", coin=");
        sbR.append(i13);
        sbR.append(", todayAdUnlockNum=");
        sbR.append(i14);
        sbR.append(", todayAdUnlockedNum=");
        sbR.append(i15);
        sbR.append(", isVip=");
        sbR.append(z10);
        sbR.append(", useAli=");
        sbR.append(z11);
        sbR.append(", factory=");
        sbR.append(str4);
        return Z1.a.m(sbR, ", shareUrl=", str5, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.id);
        dest.writeLong(this.outId);
        dest.writeString(this.title);
        dest.writeString(this.cover);
        dest.writeString(this.desc);
        dest.writeInt(this.total);
        dest.writeInt(this.isCompleted ? 1 : 0);
        dest.writeInt(this.unlockedIndex);
        dest.writeInt(this.adType);
        dest.writeInt(this.adNum);
        dest.writeInt(this.adRemain);
        dest.writeInt(this.collectState ? 1 : 0);
        dest.writeLong(this.collectNum);
        dest.writeParcelable(this.ziXunInfo, flags);
        dest.writeInt(this.coin);
        dest.writeInt(this.todayAdUnlockNum);
        dest.writeInt(this.todayAdUnlockedNum);
        dest.writeInt(this.isVip ? 1 : 0);
        dest.writeInt(this.useAli ? 1 : 0);
        dest.writeString(this.factory);
        dest.writeString(this.shareUrl);
    }

    public /* synthetic */ VideoModel(long j, long j9, String str, String str2, String str3, int i7, boolean z3, int i9, int i10, int i11, int i12, boolean z7, long j10, ZiXunInfo ziXunInfo, int i13, int i14, int i15, boolean z10, boolean z11, String str4, String str5, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this((i16 & 1) != 0 ? 0L : j, (i16 & 2) != 0 ? 0L : j9, (i16 & 4) != 0 ? "" : str, (i16 & 8) != 0 ? "" : str2, (i16 & 16) != 0 ? "" : str3, (i16 & 32) != 0 ? 0 : i7, (i16 & 64) != 0 ? false : z3, (i16 & 128) != 0 ? 0 : i9, (i16 & 256) != 0 ? 0 : i10, (i16 & 512) != 0 ? 0 : i11, (i16 & 1024) != 0 ? 0 : i12, (i16 & 2048) != 0 ? false : z7, (i16 & 4096) != 0 ? 0L : j10, (i16 & 8192) != 0 ? null : ziXunInfo, (i16 & 16384) != 0 ? 0 : i13, (i16 & 32768) != 0 ? 0 : i14, (i16 & 65536) != 0 ? 0 : i15, (i16 & 131072) != 0 ? false : z10, (i16 & 262144) != 0 ? false : z11, (i16 & 524288) != 0 ? "" : str4, (i16 & 1048576) != 0 ? "" : str5);
    }

    public VideoModel(long j, long j9, String title, String cover, String desc, int i7, boolean z3, int i9, int i10, int i11, int i12, boolean z7, long j10, ZiXunInfo ziXunInfo, int i13, int i14, int i15, boolean z10, boolean z11, String factory, String shareUrl) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(shareUrl, "shareUrl");
        this.id = j;
        this.outId = j9;
        this.title = title;
        this.cover = cover;
        this.desc = desc;
        this.total = i7;
        this.isCompleted = z3;
        this.unlockedIndex = i9;
        this.adType = i10;
        this.adNum = i11;
        this.adRemain = i12;
        this.collectState = z7;
        this.collectNum = j10;
        this.ziXunInfo = ziXunInfo;
        this.coin = i13;
        this.todayAdUnlockNum = i14;
        this.todayAdUnlockedNum = i15;
        this.isVip = z10;
        this.useAli = z11;
        this.factory = factory;
        this.shareUrl = shareUrl;
        this.titleSpanned = "";
    }
}
