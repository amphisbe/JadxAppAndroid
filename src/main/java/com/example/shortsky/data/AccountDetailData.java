package com.example.shortsky.data;

import Z1.a;
import b7.InterfaceC0981b;
import com.mbridge.msdk.video.bt.component.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003JE\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\t\u0010'\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001e\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\u001e\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001e\u0010\t\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013¨\u0006("}, d2 = {"Lcom/example/shortsky/data/AccountDetailData;", "", "id", "", "email", "", "mobile", "account", "realName", "cpf", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()I", "setId", "(I)V", "getEmail", "()Ljava/lang/String;", "setEmail", "(Ljava/lang/String;)V", "getMobile", "setMobile", "getAccount", "setAccount", "getRealName", "setRealName", "getCpf", "setCpf", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AccountDetailData {

    @InterfaceC0981b("account")
    private String account;

    @InterfaceC0981b("cpf")
    private String cpf;

    @InterfaceC0981b("email")
    private String email;

    @InterfaceC0981b("id")
    private int id;

    @InterfaceC0981b("mobile")
    private String mobile;

    @InterfaceC0981b("realName")
    private String realName;

    public AccountDetailData() {
        this(0, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ AccountDetailData copy$default(AccountDetailData accountDetailData, int i7, String str, String str2, String str3, String str4, String str5, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i7 = accountDetailData.id;
        }
        if ((i9 & 2) != 0) {
            str = accountDetailData.email;
        }
        String str6 = str;
        if ((i9 & 4) != 0) {
            str2 = accountDetailData.mobile;
        }
        String str7 = str2;
        if ((i9 & 8) != 0) {
            str3 = accountDetailData.account;
        }
        String str8 = str3;
        if ((i9 & 16) != 0) {
            str4 = accountDetailData.realName;
        }
        String str9 = str4;
        if ((i9 & 32) != 0) {
            str5 = accountDetailData.cpf;
        }
        return accountDetailData.copy(i7, str6, str7, str8, str9, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMobile() {
        return this.mobile;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAccount() {
        return this.account;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRealName() {
        return this.realName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCpf() {
        return this.cpf;
    }

    public final AccountDetailData copy(int id, String email, String mobile, String account, String realName, String cpf) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(realName, "realName");
        Intrinsics.checkNotNullParameter(cpf, "cpf");
        return new AccountDetailData(id, email, mobile, account, realName, cpf);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountDetailData)) {
            return false;
        }
        AccountDetailData accountDetailData = (AccountDetailData) other;
        return this.id == accountDetailData.id && Intrinsics.areEqual(this.email, accountDetailData.email) && Intrinsics.areEqual(this.mobile, accountDetailData.mobile) && Intrinsics.areEqual(this.account, accountDetailData.account) && Intrinsics.areEqual(this.realName, accountDetailData.realName) && Intrinsics.areEqual(this.cpf, accountDetailData.cpf);
    }

    public final String getAccount() {
        return this.account;
    }

    public final String getCpf() {
        return this.cpf;
    }

    public final String getEmail() {
        return this.email;
    }

    public final int getId() {
        return this.id;
    }

    public final String getMobile() {
        return this.mobile;
    }

    public final String getRealName() {
        return this.realName;
    }

    public int hashCode() {
        return this.cpf.hashCode() + AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(Integer.hashCode(this.id) * 31, 31, this.email), 31, this.mobile), 31, this.account), 31, this.realName);
    }

    public final void setAccount(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.account = str;
    }

    public final void setCpf(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cpf = str;
    }

    public final void setEmail(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.email = str;
    }

    public final void setId(int i7) {
        this.id = i7;
    }

    public final void setMobile(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mobile = str;
    }

    public final void setRealName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.realName = str;
    }

    public String toString() {
        int i7 = this.id;
        String str = this.email;
        String str2 = this.mobile;
        String str3 = this.account;
        String str4 = this.realName;
        String str5 = this.cpf;
        StringBuilder sbP = a.p(i7, "AccountDetailData(id=", ", email=", str, ", mobile=");
        AbstractC3879d.w(sbP, str2, ", account=", str3, ", realName=");
        return e.j(sbP, str4, ", cpf=", str5, ")");
    }

    public AccountDetailData(int i7, String email, String mobile, String account, String realName, String cpf) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(realName, "realName");
        Intrinsics.checkNotNullParameter(cpf, "cpf");
        this.id = i7;
        this.email = email;
        this.mobile = mobile;
        this.account = account;
        this.realName = realName;
        this.cpf = cpf;
    }

    public /* synthetic */ AccountDetailData(int i7, String str, String str2, String str3, String str4, String str5, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? 0 : i7, (i9 & 2) != 0 ? "" : str, (i9 & 4) != 0 ? "" : str2, (i9 & 8) != 0 ? "" : str3, (i9 & 16) != 0 ? "" : str4, (i9 & 32) == 0 ? str5 : "");
    }
}
