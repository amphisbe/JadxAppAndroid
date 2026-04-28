package com.example.shortsky.data;

import androidx.core.app.NotificationCompat;
import b7.InterfaceC0981b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/example/shortsky/data/NewerGiftData;", "", NotificationCompat.CATEGORY_STATUS, "", "coin", "", "<init>", "(ILjava/lang/String;)V", "getStatus", "()I", "setStatus", "(I)V", "getCoin", "()Ljava/lang/String;", "setCoin", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class NewerGiftData {

    @InterfaceC0981b("coin")
    private String coin;

    @InterfaceC0981b(NotificationCompat.CATEGORY_STATUS)
    private int status;

    public NewerGiftData() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ NewerGiftData copy$default(NewerGiftData newerGiftData, int i7, String str, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i7 = newerGiftData.status;
        }
        if ((i9 & 2) != 0) {
            str = newerGiftData.coin;
        }
        return newerGiftData.copy(i7, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCoin() {
        return this.coin;
    }

    public final NewerGiftData copy(int status, String coin) {
        Intrinsics.checkNotNullParameter(coin, "coin");
        return new NewerGiftData(status, coin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewerGiftData)) {
            return false;
        }
        NewerGiftData newerGiftData = (NewerGiftData) other;
        return this.status == newerGiftData.status && Intrinsics.areEqual(this.coin, newerGiftData.coin);
    }

    public final String getCoin() {
        return this.coin;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        return this.coin.hashCode() + (Integer.hashCode(this.status) * 31);
    }

    public final void setCoin(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.coin = str;
    }

    public final void setStatus(int i7) {
        this.status = i7;
    }

    public String toString() {
        return "NewerGiftData(status=" + this.status + ", coin=" + this.coin + ")";
    }

    public NewerGiftData(int i7, String coin) {
        Intrinsics.checkNotNullParameter(coin, "coin");
        this.status = i7;
        this.coin = coin;
    }

    public /* synthetic */ NewerGiftData(int i7, String str, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? 0 : i7, (i9 & 2) != 0 ? "" : str);
    }
}
