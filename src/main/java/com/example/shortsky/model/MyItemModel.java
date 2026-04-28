package com.example.shortsky.model;

import E4.b0;
import com.example.shortsky.data.UserSignData;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import h0.AbstractC3562a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001d\u0010\u0013\"\u0004\b\u001e\u0010\u001cR\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001f\u0010\u0013\"\u0004\b \u0010\u001cR\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010!\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010\u000fR\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0019\u001a\u0004\b$\u0010\u0013\"\u0004\b%\u0010\u001c¨\u0006&"}, d2 = {"Lcom/example/shortsky/model/MyItemModel;", "Lh0/a;", "", RewardPlus.ICON, "", "iconUrl", CampaignEx.JSON_KEY_TITLE, "url", "", "redDot", "coin", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "LJ9/A;", "updateRedOt", "(Z)V", "showCoin", "()Z", "coinText", "()Ljava/lang/String;", "I", "getIcon", "()I", "setIcon", "(I)V", "Ljava/lang/String;", "getIconUrl", "setIconUrl", "(Ljava/lang/String;)V", "getTitle", "setTitle", "getUrl", "setUrl", "Z", "getRedDot", "setRedDot", "getCoin", "setCoin", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyItemModel extends AbstractC3562a {
    private String coin;
    private int icon;
    private String iconUrl;
    private boolean redDot;
    private String title;
    private String url;

    public MyItemModel() {
        this(0, null, null, null, false, null, 63, null);
    }

    public final String coinText() {
        return Z1.a.l("+", this.coin);
    }

    public final String getCoin() {
        return this.coin;
    }

    public final int getIcon() {
        return this.icon;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final boolean getRedDot() {
        return this.redDot;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setCoin(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.coin = str;
    }

    public final void setIcon(int i7) {
        this.icon = i7;
    }

    public final void setIconUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.iconUrl = str;
    }

    public final void setRedDot(boolean z3) {
        this.redDot = z3;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final void setUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }

    public final boolean showCoin() {
        b0 b0Var = b0.f2232a;
        UserSignData signData = b0.f2233b.getSignData();
        return (signData == null || signData.getYiqiandao() != 1) && this.coin.length() > 0;
    }

    public final void updateRedOt(boolean redDot) {
        if (this.redDot == redDot) {
            return;
        }
        this.redDot = redDot;
        notifyChange();
    }

    public /* synthetic */ MyItemModel(int i7, String str, String str2, String str3, boolean z3, String str4, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? 0 : i7, (i9 & 2) != 0 ? "" : str, (i9 & 4) != 0 ? "" : str2, (i9 & 8) != 0 ? "" : str3, (i9 & 16) == 0 ? z3 : false, (i9 & 32) != 0 ? "" : str4);
    }

    public MyItemModel(int i7, String iconUrl, String title, String url, boolean z3, String coin) {
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(coin, "coin");
        this.icon = i7;
        this.iconUrl = iconUrl;
        this.title = title;
        this.url = url;
        this.redDot = z3;
        this.coin = coin;
    }
}
