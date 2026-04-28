package com.example.shortsky.model;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.texturerender.TextureRenderKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b/\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0006\u0010&\u001a\u00020\bJ\u0006\u0010'\u001a\u00020\bJ\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\bHÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\bHÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\bHÆ\u0003Jm\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\bHÆ\u0001J\u0013\u00103\u001a\u00020\b2\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u00020\u0003HÖ\u0001J\t\u00106\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0012\"\u0004\b\u001d\u0010\u001bR\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0012\"\u0004\b\u001f\u0010\u001bR\u001a\u0010\f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0016\"\u0004\b \u0010\u0018R\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010#R\u001a\u0010\u000e\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0016\"\u0004\b%\u0010\u0018¨\u00067"}, d2 = {"Lcom/example/shortsky/model/UnlockModel;", "", TextureRenderKeys.KEY_IS_INDEX, "", "cover", "", CampaignEx.JSON_KEY_DESC, "isNeedBlock", "", "adType", "adNum", "currentNum", "isAdUnlock", "unlockedStr", "showOldLockView", "<init>", "(ILjava/lang/String;Ljava/lang/String;ZIIIZLjava/lang/String;Z)V", "getIndex", "()I", "getCover", "()Ljava/lang/String;", "getDesc", "()Z", "setNeedBlock", "(Z)V", "getAdType", "setAdType", "(I)V", "getAdNum", "setAdNum", "getCurrentNum", "setCurrentNum", "setAdUnlock", "getUnlockedStr", "setUnlockedStr", "(Ljava/lang/String;)V", "getShowOldLockView", "setShowOldLockView", "lookAdCompleted", "isRewardsVideo", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UnlockModel {
    private int adNum;
    private int adType;
    private final String cover;
    private int currentNum;
    private final String desc;
    private final int index;
    private boolean isAdUnlock;
    private boolean isNeedBlock;
    private boolean showOldLockView;
    private String unlockedStr;

    public UnlockModel(int i7, String cover, String desc, boolean z3, int i9, int i10, int i11, boolean z7, String unlockedStr, boolean z10) {
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(unlockedStr, "unlockedStr");
        this.index = i7;
        this.cover = cover;
        this.desc = desc;
        this.isNeedBlock = z3;
        this.adType = i9;
        this.adNum = i10;
        this.currentNum = i11;
        this.isAdUnlock = z7;
        this.unlockedStr = unlockedStr;
        this.showOldLockView = z10;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getShowOldLockView() {
        return this.showOldLockView;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCover() {
        return this.cover;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsNeedBlock() {
        return this.isNeedBlock;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getAdType() {
        return this.adType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getAdNum() {
        return this.adNum;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getCurrentNum() {
        return this.currentNum;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsAdUnlock() {
        return this.isAdUnlock;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getUnlockedStr() {
        return this.unlockedStr;
    }

    public final UnlockModel copy(int index, String cover, String desc, boolean isNeedBlock, int adType, int adNum, int currentNum, boolean isAdUnlock, String unlockedStr, boolean showOldLockView) {
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(unlockedStr, "unlockedStr");
        return new UnlockModel(index, cover, desc, isNeedBlock, adType, adNum, currentNum, isAdUnlock, unlockedStr, showOldLockView);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnlockModel)) {
            return false;
        }
        UnlockModel unlockModel = (UnlockModel) other;
        return this.index == unlockModel.index && Intrinsics.areEqual(this.cover, unlockModel.cover) && Intrinsics.areEqual(this.desc, unlockModel.desc) && this.isNeedBlock == unlockModel.isNeedBlock && this.adType == unlockModel.adType && this.adNum == unlockModel.adNum && this.currentNum == unlockModel.currentNum && this.isAdUnlock == unlockModel.isAdUnlock && Intrinsics.areEqual(this.unlockedStr, unlockModel.unlockedStr) && this.showOldLockView == unlockModel.showOldLockView;
    }

    public final int getAdNum() {
        return this.adNum;
    }

    public final int getAdType() {
        return this.adType;
    }

    public final String getCover() {
        return this.cover;
    }

    public final int getCurrentNum() {
        return this.currentNum;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getIndex() {
        return this.index;
    }

    public final boolean getShowOldLockView() {
        return this.showOldLockView;
    }

    public final String getUnlockedStr() {
        return this.unlockedStr;
    }

    public int hashCode() {
        return Boolean.hashCode(this.showOldLockView) + AbstractC3879d.f(e.b(e.a(this.currentNum, e.a(this.adNum, e.a(this.adType, e.b(AbstractC3879d.f(AbstractC3879d.f(Integer.hashCode(this.index) * 31, 31, this.cover), 31, this.desc), 31, this.isNeedBlock), 31), 31), 31), 31, this.isAdUnlock), 31, this.unlockedStr);
    }

    public final boolean isAdUnlock() {
        return this.isAdUnlock;
    }

    public final boolean isNeedBlock() {
        return this.isNeedBlock;
    }

    public final boolean isRewardsVideo() {
        return this.adType == 0;
    }

    public final boolean lookAdCompleted() {
        return this.currentNum >= this.adNum;
    }

    public final void setAdNum(int i7) {
        this.adNum = i7;
    }

    public final void setAdType(int i7) {
        this.adType = i7;
    }

    public final void setAdUnlock(boolean z3) {
        this.isAdUnlock = z3;
    }

    public final void setCurrentNum(int i7) {
        this.currentNum = i7;
    }

    public final void setNeedBlock(boolean z3) {
        this.isNeedBlock = z3;
    }

    public final void setShowOldLockView(boolean z3) {
        this.showOldLockView = z3;
    }

    public final void setUnlockedStr(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unlockedStr = str;
    }

    public String toString() {
        int i7 = this.index;
        String str = this.cover;
        String str2 = this.desc;
        boolean z3 = this.isNeedBlock;
        int i9 = this.adType;
        int i10 = this.adNum;
        int i11 = this.currentNum;
        boolean z7 = this.isAdUnlock;
        String str3 = this.unlockedStr;
        boolean z10 = this.showOldLockView;
        StringBuilder sbP = Z1.a.p(i7, "UnlockModel(index=", ", cover=", str, ", desc=");
        sbP.append(str2);
        sbP.append(", isNeedBlock=");
        sbP.append(z3);
        sbP.append(", adType=");
        e.v(sbP, i9, ", adNum=", i10, ", currentNum=");
        sbP.append(i11);
        sbP.append(", isAdUnlock=");
        sbP.append(z7);
        sbP.append(", unlockedStr=");
        sbP.append(str3);
        sbP.append(", showOldLockView=");
        sbP.append(z10);
        sbP.append(")");
        return sbP.toString();
    }

    public /* synthetic */ UnlockModel(int i7, String str, String str2, boolean z3, int i9, int i10, int i11, boolean z7, String str3, boolean z10, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i7, (i12 & 2) != 0 ? "" : str, (i12 & 4) != 0 ? "" : str2, z3, (i12 & 16) != 0 ? 0 : i9, (i12 & 32) != 0 ? 0 : i10, (i12 & 64) != 0 ? 0 : i11, (i12 & 128) != 0 ? false : z7, (i12 & 256) != 0 ? "" : str3, (i12 & 512) != 0 ? false : z10);
    }
}
