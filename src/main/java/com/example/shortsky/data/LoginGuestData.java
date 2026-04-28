package com.example.shortsky.data;

import Z1.a;
import b7.InterfaceC0981b;
import com.mbridge.msdk.video.bt.component.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003JG\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0003HÖ\u0001J\t\u0010+\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\u000b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u000f\"\u0004\b\u001f\u0010\u0011¨\u0006,"}, d2 = {"Lcom/example/shortsky/data/LoginGuestData;", "", "yonghuId", "", "pingju", "", "xinyonghu", "jinbiXinxi", "Lcom/example/shortsky/data/JinbiInfoData;", "dramaId", "", "dramaEpisode", "<init>", "(ILjava/lang/String;ILcom/example/shortsky/data/JinbiInfoData;JI)V", "getYonghuId", "()I", "setYonghuId", "(I)V", "getPingju", "()Ljava/lang/String;", "setPingju", "(Ljava/lang/String;)V", "getXinyonghu", "setXinyonghu", "getJinbiXinxi", "()Lcom/example/shortsky/data/JinbiInfoData;", "getDramaId", "()J", "setDramaId", "(J)V", "getDramaEpisode", "setDramaEpisode", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LoginGuestData {

    @InterfaceC0981b("dramaEpisode")
    private int dramaEpisode;

    @InterfaceC0981b("dramaId")
    private long dramaId;

    @InterfaceC0981b("jinbi_xinxi")
    private final JinbiInfoData jinbiXinxi;

    @InterfaceC0981b("pingju")
    private String pingju;

    @InterfaceC0981b("xinyonghu")
    private int xinyonghu;

    @InterfaceC0981b("yonghu_id")
    private int yonghuId;

    public LoginGuestData() {
        this(0, null, 0, null, 0L, 0, 63, null);
    }

    public static /* synthetic */ LoginGuestData copy$default(LoginGuestData loginGuestData, int i7, String str, int i9, JinbiInfoData jinbiInfoData, long j, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i7 = loginGuestData.yonghuId;
        }
        if ((i11 & 2) != 0) {
            str = loginGuestData.pingju;
        }
        String str2 = str;
        if ((i11 & 4) != 0) {
            i9 = loginGuestData.xinyonghu;
        }
        int i12 = i9;
        if ((i11 & 8) != 0) {
            jinbiInfoData = loginGuestData.jinbiXinxi;
        }
        JinbiInfoData jinbiInfoData2 = jinbiInfoData;
        if ((i11 & 16) != 0) {
            j = loginGuestData.dramaId;
        }
        long j9 = j;
        if ((i11 & 32) != 0) {
            i10 = loginGuestData.dramaEpisode;
        }
        return loginGuestData.copy(i7, str2, i12, jinbiInfoData2, j9, i10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getYonghuId() {
        return this.yonghuId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPingju() {
        return this.pingju;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getXinyonghu() {
        return this.xinyonghu;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final JinbiInfoData getJinbiXinxi() {
        return this.jinbiXinxi;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getDramaId() {
        return this.dramaId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getDramaEpisode() {
        return this.dramaEpisode;
    }

    public final LoginGuestData copy(int yonghuId, String pingju, int xinyonghu, JinbiInfoData jinbiXinxi, long dramaId, int dramaEpisode) {
        Intrinsics.checkNotNullParameter(pingju, "pingju");
        return new LoginGuestData(yonghuId, pingju, xinyonghu, jinbiXinxi, dramaId, dramaEpisode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoginGuestData)) {
            return false;
        }
        LoginGuestData loginGuestData = (LoginGuestData) other;
        return this.yonghuId == loginGuestData.yonghuId && Intrinsics.areEqual(this.pingju, loginGuestData.pingju) && this.xinyonghu == loginGuestData.xinyonghu && Intrinsics.areEqual(this.jinbiXinxi, loginGuestData.jinbiXinxi) && this.dramaId == loginGuestData.dramaId && this.dramaEpisode == loginGuestData.dramaEpisode;
    }

    public final int getDramaEpisode() {
        return this.dramaEpisode;
    }

    public final long getDramaId() {
        return this.dramaId;
    }

    public final JinbiInfoData getJinbiXinxi() {
        return this.jinbiXinxi;
    }

    public final String getPingju() {
        return this.pingju;
    }

    public final int getXinyonghu() {
        return this.xinyonghu;
    }

    public final int getYonghuId() {
        return this.yonghuId;
    }

    public int hashCode() {
        int iA = e.a(this.xinyonghu, AbstractC3879d.f(Integer.hashCode(this.yonghuId) * 31, 31, this.pingju), 31);
        JinbiInfoData jinbiInfoData = this.jinbiXinxi;
        return Integer.hashCode(this.dramaEpisode) + AbstractC4549a.c(this.dramaId, (iA + (jinbiInfoData == null ? 0 : jinbiInfoData.hashCode())) * 31, 31);
    }

    public final void setDramaEpisode(int i7) {
        this.dramaEpisode = i7;
    }

    public final void setDramaId(long j) {
        this.dramaId = j;
    }

    public final void setPingju(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pingju = str;
    }

    public final void setXinyonghu(int i7) {
        this.xinyonghu = i7;
    }

    public final void setYonghuId(int i7) {
        this.yonghuId = i7;
    }

    public String toString() {
        int i7 = this.yonghuId;
        String str = this.pingju;
        int i9 = this.xinyonghu;
        JinbiInfoData jinbiInfoData = this.jinbiXinxi;
        long j = this.dramaId;
        int i10 = this.dramaEpisode;
        StringBuilder sbP = a.p(i7, "LoginGuestData(yonghuId=", ", pingju=", str, ", xinyonghu=");
        sbP.append(i9);
        sbP.append(", jinbiXinxi=");
        sbP.append(jinbiInfoData);
        sbP.append(", dramaId=");
        sbP.append(j);
        sbP.append(", dramaEpisode=");
        sbP.append(i10);
        sbP.append(")");
        return sbP.toString();
    }

    public LoginGuestData(int i7, String pingju, int i9, JinbiInfoData jinbiInfoData, long j, int i10) {
        Intrinsics.checkNotNullParameter(pingju, "pingju");
        this.yonghuId = i7;
        this.pingju = pingju;
        this.xinyonghu = i9;
        this.jinbiXinxi = jinbiInfoData;
        this.dramaId = j;
        this.dramaEpisode = i10;
    }

    public /* synthetic */ LoginGuestData(int i7, String str, int i9, JinbiInfoData jinbiInfoData, long j, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i7, (i11 & 2) != 0 ? "" : str, (i11 & 4) == 0 ? i9 : 0, (i11 & 8) != 0 ? null : jinbiInfoData, (i11 & 16) != 0 ? 0L : j, (i11 & 32) != 0 ? 1 : i10);
    }
}
