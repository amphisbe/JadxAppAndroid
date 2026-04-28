package com.example.shortsky.model;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0013\u001a\u00020\u0001J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0001HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/example/shortsky/model/InvitationRecordItemModel;", "", "name", "", "img", "time", "coins", NotificationCompat.CATEGORY_STATUS, "", "<init>", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Z)V", "getName", "()Ljava/lang/String;", "getImg", "()Ljava/lang/Object;", "getTime", "getCoins", "getStatus", "()Z", "getAvatar", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InvitationRecordItemModel {
    private final String coins;
    private final Object img;
    private final String name;
    private final boolean status;
    private final String time;

    public InvitationRecordItemModel(String name, Object img, String time, String coins, boolean z3) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(img, "img");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(coins, "coins");
        this.name = name;
        this.img = img;
        this.time = time;
        this.coins = coins;
        this.status = z3;
    }

    public static /* synthetic */ InvitationRecordItemModel copy$default(InvitationRecordItemModel invitationRecordItemModel, String str, Object obj, String str2, String str3, boolean z3, int i7, Object obj2) {
        if ((i7 & 1) != 0) {
            str = invitationRecordItemModel.name;
        }
        if ((i7 & 2) != 0) {
            obj = invitationRecordItemModel.img;
        }
        Object obj3 = obj;
        if ((i7 & 4) != 0) {
            str2 = invitationRecordItemModel.time;
        }
        String str4 = str2;
        if ((i7 & 8) != 0) {
            str3 = invitationRecordItemModel.coins;
        }
        String str5 = str3;
        if ((i7 & 16) != 0) {
            z3 = invitationRecordItemModel.status;
        }
        return invitationRecordItemModel.copy(str, obj3, str4, str5, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getImg() {
        return this.img;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCoins() {
        return this.coins;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getStatus() {
        return this.status;
    }

    public final InvitationRecordItemModel copy(String name, Object img, String time, String coins, boolean status) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(img, "img");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(coins, "coins");
        return new InvitationRecordItemModel(name, img, time, coins, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvitationRecordItemModel)) {
            return false;
        }
        InvitationRecordItemModel invitationRecordItemModel = (InvitationRecordItemModel) other;
        return Intrinsics.areEqual(this.name, invitationRecordItemModel.name) && Intrinsics.areEqual(this.img, invitationRecordItemModel.img) && Intrinsics.areEqual(this.time, invitationRecordItemModel.time) && Intrinsics.areEqual(this.coins, invitationRecordItemModel.coins) && this.status == invitationRecordItemModel.status;
    }

    public final Object getAvatar() {
        return this.img;
    }

    public final String getCoins() {
        return this.coins;
    }

    public final Object getImg() {
        return this.img;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getStatus() {
        return this.status;
    }

    public final String getTime() {
        return this.time;
    }

    public int hashCode() {
        return Boolean.hashCode(this.status) + AbstractC3879d.f(AbstractC3879d.f((this.img.hashCode() + (this.name.hashCode() * 31)) * 31, 31, this.time), 31, this.coins);
    }

    public String toString() {
        String str = this.name;
        Object obj = this.img;
        String str2 = this.time;
        String str3 = this.coins;
        boolean z3 = this.status;
        StringBuilder sb2 = new StringBuilder("InvitationRecordItemModel(name=");
        sb2.append(str);
        sb2.append(", img=");
        sb2.append(obj);
        sb2.append(", time=");
        AbstractC3879d.w(sb2, str2, ", coins=", str3, ", status=");
        sb2.append(z3);
        sb2.append(")");
        return sb2.toString();
    }
}
