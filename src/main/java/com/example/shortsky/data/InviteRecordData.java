package com.example.shortsky.data;

import K9.w;
import Z1.a;
import androidx.core.app.NotificationCompat;
import b7.InterfaceC0981b;
import com.example.shortsky.common.language.e;
import com.example.shortsky.model.InvitationRecordItemModel;
import com.formal.shortsky.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\"B5\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J7\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001e\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012¨\u0006#"}, d2 = {"Lcom/example/shortsky/data/InviteRecordData;", "", "inviteRewardList", "", "Lcom/example/shortsky/data/InviteRecordData$InviteReward;", "currPage", "", "totalPage", "totalCount", "<init>", "(Ljava/util/List;III)V", "getInviteRewardList", "()Ljava/util/List;", "setInviteRewardList", "(Ljava/util/List;)V", "getCurrPage", "()I", "setCurrPage", "(I)V", "getTotalPage", "setTotalPage", "getTotalCount", "setTotalCount", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "InviteReward", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InviteRecordData {

    @InterfaceC0981b("curr_page")
    private int currPage;

    @InterfaceC0981b("invite_reward_list")
    private List<InviteReward> inviteRewardList;

    @InterfaceC0981b("total_count")
    private int totalCount;

    @InterfaceC0981b("total_page")
    private int totalPage;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003JE\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\t\u0010*\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001e\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\u001e\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001e\u0010\t\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000f¨\u0006+"}, d2 = {"Lcom/example/shortsky/data/InviteRecordData$InviteReward;", "", "id", "", "img", "", "name", "createTime", "coin", NotificationCompat.CATEGORY_STATUS, "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getId", "()I", "setId", "(I)V", "getImg", "()Ljava/lang/String;", "setImg", "(Ljava/lang/String;)V", "getName", "setName", "getCreateTime", "setCreateTime", "getCoin", "setCoin", "getStatus", "setStatus", "toInvitationRecordItemModel", "Lcom/example/shortsky/model/InvitationRecordItemModel;", "type", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nInviteRecordData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InviteRecordData.kt\ncom/example/shortsky/data/InviteRecordData$InviteReward\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,58:1\n1#2:59\n*E\n"})
    public static final /* data */ class InviteReward {

        @InterfaceC0981b("coin")
        private String coin;

        @InterfaceC0981b("create_time")
        private String createTime;

        @InterfaceC0981b("id")
        private int id;

        @InterfaceC0981b("img")
        private String img;

        @InterfaceC0981b("name")
        private String name;

        @InterfaceC0981b(NotificationCompat.CATEGORY_STATUS)
        private int status;

        public InviteReward() {
            this(0, null, null, null, null, 0, 63, null);
        }

        public static /* synthetic */ InviteReward copy$default(InviteReward inviteReward, int i7, String str, String str2, String str3, String str4, int i9, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                i7 = inviteReward.id;
            }
            if ((i10 & 2) != 0) {
                str = inviteReward.img;
            }
            String str5 = str;
            if ((i10 & 4) != 0) {
                str2 = inviteReward.name;
            }
            String str6 = str2;
            if ((i10 & 8) != 0) {
                str3 = inviteReward.createTime;
            }
            String str7 = str3;
            if ((i10 & 16) != 0) {
                str4 = inviteReward.coin;
            }
            String str8 = str4;
            if ((i10 & 32) != 0) {
                i9 = inviteReward.status;
            }
            return inviteReward.copy(i7, str5, str6, str7, str8, i9);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getImg() {
            return this.img;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCreateTime() {
            return this.createTime;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getCoin() {
            return this.coin;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getStatus() {
            return this.status;
        }

        public final InviteReward copy(int id, String img, String name, String createTime, String coin, int status) {
            Intrinsics.checkNotNullParameter(img, "img");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(createTime, "createTime");
            Intrinsics.checkNotNullParameter(coin, "coin");
            return new InviteReward(id, img, name, createTime, coin, status);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InviteReward)) {
                return false;
            }
            InviteReward inviteReward = (InviteReward) other;
            return this.id == inviteReward.id && Intrinsics.areEqual(this.img, inviteReward.img) && Intrinsics.areEqual(this.name, inviteReward.name) && Intrinsics.areEqual(this.createTime, inviteReward.createTime) && Intrinsics.areEqual(this.coin, inviteReward.coin) && this.status == inviteReward.status;
        }

        public final String getCoin() {
            return this.coin;
        }

        public final String getCreateTime() {
            return this.createTime;
        }

        public final int getId() {
            return this.id;
        }

        public final String getImg() {
            return this.img;
        }

        public final String getName() {
            return this.name;
        }

        public final int getStatus() {
            return this.status;
        }

        public int hashCode() {
            return Integer.hashCode(this.status) + AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(Integer.hashCode(this.id) * 31, 31, this.img), 31, this.name), 31, this.createTime), 31, this.coin);
        }

        public final void setCoin(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.coin = str;
        }

        public final void setCreateTime(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.createTime = str;
        }

        public final void setId(int i7) {
            this.id = i7;
        }

        public final void setImg(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.img = str;
        }

        public final void setName(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.name = str;
        }

        public final void setStatus(int i7) {
            this.status = i7;
        }

        public final InvitationRecordItemModel toInvitationRecordItemModel(int type) {
            Object objValueOf;
            String strA = this.status == 5 ? e.a("user_cancelled") : this.name;
            if (this.status == 5) {
                objValueOf = Integer.valueOf(R.drawable.my_img_head);
            } else {
                String str = this.img;
                int length = str.length();
                objValueOf = str;
                if (length == 0) {
                    objValueOf = Integer.valueOf(R.drawable.my_account_head);
                }
            }
            return new InvitationRecordItemModel(strA, objValueOf, this.createTime, this.coin, type == 1);
        }

        public String toString() {
            int i7 = this.id;
            String str = this.img;
            String str2 = this.name;
            String str3 = this.createTime;
            String str4 = this.coin;
            int i9 = this.status;
            StringBuilder sbP = a.p(i7, "InviteReward(id=", ", img=", str, ", name=");
            AbstractC3879d.w(sbP, str2, ", createTime=", str3, ", coin=");
            sbP.append(str4);
            sbP.append(", status=");
            sbP.append(i9);
            sbP.append(")");
            return sbP.toString();
        }

        public InviteReward(int i7, String img, String name, String createTime, String coin, int i9) {
            Intrinsics.checkNotNullParameter(img, "img");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(createTime, "createTime");
            Intrinsics.checkNotNullParameter(coin, "coin");
            this.id = i7;
            this.img = img;
            this.name = name;
            this.createTime = createTime;
            this.coin = coin;
            this.status = i9;
        }

        public /* synthetic */ InviteReward(int i7, String str, String str2, String str3, String str4, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? 0 : i7, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? "" : str3, (i10 & 16) == 0 ? str4 : "", (i10 & 32) != 0 ? 0 : i9);
        }
    }

    public InviteRecordData() {
        this(null, 0, 0, 0, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InviteRecordData copy$default(InviteRecordData inviteRecordData, List list, int i7, int i9, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = inviteRecordData.inviteRewardList;
        }
        if ((i11 & 2) != 0) {
            i7 = inviteRecordData.currPage;
        }
        if ((i11 & 4) != 0) {
            i9 = inviteRecordData.totalPage;
        }
        if ((i11 & 8) != 0) {
            i10 = inviteRecordData.totalCount;
        }
        return inviteRecordData.copy(list, i7, i9, i10);
    }

    public final List<InviteReward> component1() {
        return this.inviteRewardList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCurrPage() {
        return this.currPage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTotalPage() {
        return this.totalPage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTotalCount() {
        return this.totalCount;
    }

    public final InviteRecordData copy(List<InviteReward> inviteRewardList, int currPage, int totalPage, int totalCount) {
        Intrinsics.checkNotNullParameter(inviteRewardList, "inviteRewardList");
        return new InviteRecordData(inviteRewardList, currPage, totalPage, totalCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InviteRecordData)) {
            return false;
        }
        InviteRecordData inviteRecordData = (InviteRecordData) other;
        return Intrinsics.areEqual(this.inviteRewardList, inviteRecordData.inviteRewardList) && this.currPage == inviteRecordData.currPage && this.totalPage == inviteRecordData.totalPage && this.totalCount == inviteRecordData.totalCount;
    }

    public final int getCurrPage() {
        return this.currPage;
    }

    public final List<InviteReward> getInviteRewardList() {
        return this.inviteRewardList;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public final int getTotalPage() {
        return this.totalPage;
    }

    public int hashCode() {
        return Integer.hashCode(this.totalCount) + com.mbridge.msdk.video.bt.component.e.a(this.totalPage, com.mbridge.msdk.video.bt.component.e.a(this.currPage, this.inviteRewardList.hashCode() * 31, 31), 31);
    }

    public final void setCurrPage(int i7) {
        this.currPage = i7;
    }

    public final void setInviteRewardList(List<InviteReward> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.inviteRewardList = list;
    }

    public final void setTotalCount(int i7) {
        this.totalCount = i7;
    }

    public final void setTotalPage(int i7) {
        this.totalPage = i7;
    }

    public String toString() {
        return "InviteRecordData(inviteRewardList=" + this.inviteRewardList + ", currPage=" + this.currPage + ", totalPage=" + this.totalPage + ", totalCount=" + this.totalCount + ")";
    }

    public InviteRecordData(List<InviteReward> inviteRewardList, int i7, int i9, int i10) {
        Intrinsics.checkNotNullParameter(inviteRewardList, "inviteRewardList");
        this.inviteRewardList = inviteRewardList;
        this.currPage = i7;
        this.totalPage = i9;
        this.totalCount = i10;
    }

    public /* synthetic */ InviteRecordData(List list, int i7, int i9, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? w.f4882a : list, (i11 & 2) != 0 ? 0 : i7, (i11 & 4) != 0 ? 0 : i9, (i11 & 8) != 0 ? 0 : i10);
    }
}
