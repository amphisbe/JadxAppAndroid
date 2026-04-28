package com.example.shortsky.data;

import Z1.a;
import b7.InterfaceC0981b;
import com.example.shortsky.model.VideoModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.video.bt.component.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import w1.AbstractC4549a;
import y0.AbstractC4653o;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010(\u001a\u00020)J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\nHÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\nHÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003Jc\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u00020\u0003HÖ\u0001J\t\u00108\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001e\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R\u001e\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\u000b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R\u001e\u0010\f\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010!R\u001e\u0010\r\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0011\"\u0004\b'\u0010\u0013¨\u00069"}, d2 = {"Lcom/example/shortsky/data/DramaData;", "", CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, "", CampaignEx.JSON_KEY_DESC, "", "episode", "factory", RewardPlus.ICON, "id", "", "name", "outId", "collect", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;JI)V", "getComplete", "()I", "setComplete", "(I)V", "getDesc", "()Ljava/lang/String;", "setDesc", "(Ljava/lang/String;)V", "getEpisode", "setEpisode", "getFactory", "setFactory", "getIcon", "setIcon", "getId", "()J", "setId", "(J)V", "getName", "setName", "getOutId", "setOutId", "getCollect", "setCollect", "toVideoModel", "Lcom/example/shortsky/model/VideoModel;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DramaData {

    @InterfaceC0981b("collect")
    private int collect;

    @InterfaceC0981b(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE)
    private int complete;

    @InterfaceC0981b(CampaignEx.JSON_KEY_DESC)
    private String desc;

    @InterfaceC0981b("episode")
    private int episode;

    @InterfaceC0981b("factory")
    private String factory;

    @InterfaceC0981b(RewardPlus.ICON)
    private String icon;

    @InterfaceC0981b("id")
    private long id;

    @InterfaceC0981b("name")
    private String name;

    @InterfaceC0981b("outId")
    private long outId;

    public DramaData() {
        this(0, null, 0, null, null, 0L, null, 0L, 0, 511, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getComplete() {
        return this.complete;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getEpisode() {
        return this.episode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFactory() {
        return this.factory;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getOutId() {
        return this.outId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getCollect() {
        return this.collect;
    }

    public final DramaData copy(int complete, String desc, int episode, String factory, String icon, long id, String name, long outId, int collect) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(name, "name");
        return new DramaData(complete, desc, episode, factory, icon, id, name, outId, collect);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DramaData)) {
            return false;
        }
        DramaData dramaData = (DramaData) other;
        return this.complete == dramaData.complete && Intrinsics.areEqual(this.desc, dramaData.desc) && this.episode == dramaData.episode && Intrinsics.areEqual(this.factory, dramaData.factory) && Intrinsics.areEqual(this.icon, dramaData.icon) && this.id == dramaData.id && Intrinsics.areEqual(this.name, dramaData.name) && this.outId == dramaData.outId && this.collect == dramaData.collect;
    }

    public final int getCollect() {
        return this.collect;
    }

    public final int getComplete() {
        return this.complete;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getEpisode() {
        return this.episode;
    }

    public final String getFactory() {
        return this.factory;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final long getOutId() {
        return this.outId;
    }

    public int hashCode() {
        return Integer.hashCode(this.collect) + AbstractC4549a.c(this.outId, AbstractC3879d.f(AbstractC4549a.c(this.id, AbstractC3879d.f(AbstractC3879d.f(e.a(this.episode, AbstractC3879d.f(Integer.hashCode(this.complete) * 31, 31, this.desc), 31), 31, this.factory), 31, this.icon), 31), 31, this.name), 31);
    }

    public final void setCollect(int i7) {
        this.collect = i7;
    }

    public final void setComplete(int i7) {
        this.complete = i7;
    }

    public final void setDesc(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.desc = str;
    }

    public final void setEpisode(int i7) {
        this.episode = i7;
    }

    public final void setFactory(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.factory = str;
    }

    public final void setIcon(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.icon = str;
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setOutId(long j) {
        this.outId = j;
    }

    public String toString() {
        int i7 = this.complete;
        String str = this.desc;
        int i9 = this.episode;
        String str2 = this.factory;
        String str3 = this.icon;
        long j = this.id;
        String str4 = this.name;
        long j9 = this.outId;
        int i10 = this.collect;
        StringBuilder sbP = a.p(i7, "DramaData(complete=", ", desc=", str, ", episode=");
        AbstractC4653o.c(i9, ", factory=", str2, ", icon=", sbP);
        sbP.append(str3);
        sbP.append(", id=");
        sbP.append(j);
        AbstractC3879d.v(sbP, ", name=", str4, ", outId=");
        sbP.append(j9);
        sbP.append(", collect=");
        sbP.append(i10);
        sbP.append(")");
        return sbP.toString();
    }

    public final VideoModel toVideoModel() {
        return new VideoModel(this.id, this.outId, this.name, this.icon, this.desc, this.episode, this.complete == 1, 0, 0, 0, 0, this.collect == 1, 0L, null, 0, 0, 0, false, false, null, null, 2094976, null);
    }

    public DramaData(int i7, String desc, int i9, String factory, String icon, long j, String name, long j9, int i10) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(name, "name");
        this.complete = i7;
        this.desc = desc;
        this.episode = i9;
        this.factory = factory;
        this.icon = icon;
        this.id = j;
        this.name = name;
        this.outId = j9;
        this.collect = i10;
    }

    public /* synthetic */ DramaData(int i7, String str, int i9, String str2, String str3, long j, String str4, long j9, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i7, (i11 & 2) != 0 ? "" : str, (i11 & 4) != 0 ? 0 : i9, (i11 & 8) != 0 ? "" : str2, (i11 & 16) != 0 ? "" : str3, (i11 & 32) != 0 ? 0L : j, (i11 & 64) == 0 ? str4 : "", (i11 & 128) == 0 ? j9 : 0L, (i11 & 256) == 0 ? i10 : 0);
    }
}
