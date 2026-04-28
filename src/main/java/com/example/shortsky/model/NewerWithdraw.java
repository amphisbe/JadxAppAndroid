package com.example.shortsky.model;

import androidx.core.app.NotificationCompat;
import b7.InterfaceC0981b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/example/shortsky/model/NewerWithdraw;", "", "money", "", "moneyFormat", NotificationCompat.CATEGORY_STATUS, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getMoney", "()Ljava/lang/String;", "getMoneyFormat", "getStatus", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class NewerWithdraw {

    @InterfaceC0981b("money")
    private final String money;

    @InterfaceC0981b("money_format")
    private final String moneyFormat;

    @InterfaceC0981b(NotificationCompat.CATEGORY_STATUS)
    private final int status;

    public NewerWithdraw() {
        this(null, null, 0, 7, null);
    }

    public static /* synthetic */ NewerWithdraw copy$default(NewerWithdraw newerWithdraw, String str, String str2, int i7, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = newerWithdraw.money;
        }
        if ((i9 & 2) != 0) {
            str2 = newerWithdraw.moneyFormat;
        }
        if ((i9 & 4) != 0) {
            i7 = newerWithdraw.status;
        }
        return newerWithdraw.copy(str, str2, i7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMoney() {
        return this.money;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMoneyFormat() {
        return this.moneyFormat;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    public final NewerWithdraw copy(String money, String moneyFormat, int status) {
        Intrinsics.checkNotNullParameter(money, "money");
        Intrinsics.checkNotNullParameter(moneyFormat, "moneyFormat");
        return new NewerWithdraw(money, moneyFormat, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewerWithdraw)) {
            return false;
        }
        NewerWithdraw newerWithdraw = (NewerWithdraw) other;
        return Intrinsics.areEqual(this.money, newerWithdraw.money) && Intrinsics.areEqual(this.moneyFormat, newerWithdraw.moneyFormat) && this.status == newerWithdraw.status;
    }

    public final String getMoney() {
        return this.money;
    }

    public final String getMoneyFormat() {
        return this.moneyFormat;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        return Integer.hashCode(this.status) + AbstractC3879d.f(this.money.hashCode() * 31, 31, this.moneyFormat);
    }

    public String toString() {
        String str = this.money;
        String str2 = this.moneyFormat;
        return AbstractC3879d.p(Z1.a.q("NewerWithdraw(money=", str, ", moneyFormat=", str2, ", status="), this.status, ")");
    }

    public NewerWithdraw(String money, String moneyFormat, int i7) {
        Intrinsics.checkNotNullParameter(money, "money");
        Intrinsics.checkNotNullParameter(moneyFormat, "moneyFormat");
        this.money = money;
        this.moneyFormat = moneyFormat;
        this.status = i7;
    }

    public /* synthetic */ NewerWithdraw(String str, String str2, int i7, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? "" : str, (i9 & 2) != 0 ? "" : str2, (i9 & 4) != 0 ? 0 : i7);
    }
}
