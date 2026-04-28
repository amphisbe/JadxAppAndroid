package com.example.shortsky.data;

import b7.InterfaceC0981b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.bt.component.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003JE\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010#\u001a\u00020\u00032\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR\u001e\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001e\u0010\t\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013¨\u0006("}, d2 = {"Lcom/example/shortsky/data/UpgradeData;", "", "constraint", "", "name", "", CampaignEx.JSON_KEY_TITLE, "update", "updateLog", "url", "<init>", "(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getConstraint", "()Z", "setConstraint", "(Z)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getTitle", "setTitle", "getUpdate", "setUpdate", "getUpdateLog", "setUpdateLog", "getUrl", "setUrl", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UpgradeData {

    @InterfaceC0981b("constraint")
    private boolean constraint;

    @InterfaceC0981b("name")
    private String name;

    @InterfaceC0981b(CampaignEx.JSON_KEY_TITLE)
    private String title;

    @InterfaceC0981b("update")
    private boolean update;

    @InterfaceC0981b("update_log")
    private String updateLog;

    @InterfaceC0981b("url")
    private String url;

    public UpgradeData() {
        this(false, null, null, false, null, null, 63, null);
    }

    public static /* synthetic */ UpgradeData copy$default(UpgradeData upgradeData, boolean z3, String str, String str2, boolean z7, String str3, String str4, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z3 = upgradeData.constraint;
        }
        if ((i7 & 2) != 0) {
            str = upgradeData.name;
        }
        String str5 = str;
        if ((i7 & 4) != 0) {
            str2 = upgradeData.title;
        }
        String str6 = str2;
        if ((i7 & 8) != 0) {
            z7 = upgradeData.update;
        }
        boolean z10 = z7;
        if ((i7 & 16) != 0) {
            str3 = upgradeData.updateLog;
        }
        String str7 = str3;
        if ((i7 & 32) != 0) {
            str4 = upgradeData.url;
        }
        return upgradeData.copy(z3, str5, str6, z10, str7, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getConstraint() {
        return this.constraint;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getUpdate() {
        return this.update;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUpdateLog() {
        return this.updateLog;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final UpgradeData copy(boolean constraint, String name, String title, boolean update, String updateLog, String url) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(updateLog, "updateLog");
        Intrinsics.checkNotNullParameter(url, "url");
        return new UpgradeData(constraint, name, title, update, updateLog, url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpgradeData)) {
            return false;
        }
        UpgradeData upgradeData = (UpgradeData) other;
        return this.constraint == upgradeData.constraint && Intrinsics.areEqual(this.name, upgradeData.name) && Intrinsics.areEqual(this.title, upgradeData.title) && this.update == upgradeData.update && Intrinsics.areEqual(this.updateLog, upgradeData.updateLog) && Intrinsics.areEqual(this.url, upgradeData.url);
    }

    public final boolean getConstraint() {
        return this.constraint;
    }

    public final String getName() {
        return this.name;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean getUpdate() {
        return this.update;
    }

    public final String getUpdateLog() {
        return this.updateLog;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return this.url.hashCode() + AbstractC3879d.f(e.b(AbstractC3879d.f(AbstractC3879d.f(Boolean.hashCode(this.constraint) * 31, 31, this.name), 31, this.title), 31, this.update), 31, this.updateLog);
    }

    public final void setConstraint(boolean z3) {
        this.constraint = z3;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final void setUpdate(boolean z3) {
        this.update = z3;
    }

    public final void setUpdateLog(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.updateLog = str;
    }

    public final void setUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }

    public String toString() {
        boolean z3 = this.constraint;
        String str = this.name;
        String str2 = this.title;
        boolean z7 = this.update;
        String str3 = this.updateLog;
        String str4 = this.url;
        StringBuilder sb2 = new StringBuilder("UpgradeData(constraint=");
        sb2.append(z3);
        sb2.append(", name=");
        sb2.append(str);
        sb2.append(", title=");
        sb2.append(str2);
        sb2.append(", update=");
        sb2.append(z7);
        sb2.append(", updateLog=");
        return e.j(sb2, str3, ", url=", str4, ")");
    }

    public UpgradeData(boolean z3, String name, String title, boolean z7, String updateLog, String url) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(updateLog, "updateLog");
        Intrinsics.checkNotNullParameter(url, "url");
        this.constraint = z3;
        this.name = name;
        this.title = title;
        this.update = z7;
        this.updateLog = updateLog;
        this.url = url;
    }

    public /* synthetic */ UpgradeData(boolean z3, String str, String str2, boolean z7, String str3, String str4, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? false : z3, (i7 & 2) != 0 ? "" : str, (i7 & 4) != 0 ? "" : str2, (i7 & 8) == 0 ? z7 : false, (i7 & 16) != 0 ? "" : str3, (i7 & 32) != 0 ? "" : str4);
    }
}
