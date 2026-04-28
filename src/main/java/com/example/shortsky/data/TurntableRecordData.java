package com.example.shortsky.data;

import K9.q;
import K9.w;
import Z1.a;
import b7.InterfaceC0981b;
import com.example.shortsky.model.PageModel;
import com.example.shortsky.model.WinningRecordModel;
import com.mbridge.msdk.video.bt.component.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001!B+\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J-\u0010\u001a\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011¨\u0006\""}, d2 = {"Lcom/example/shortsky/data/TurntableRecordData;", "", "liebiao", "", "Lcom/example/shortsky/data/TurntableRecordData$Liebiao;", "yema", "", "zuidaYema", "<init>", "(Ljava/util/List;II)V", "getLiebiao", "()Ljava/util/List;", "setLiebiao", "(Ljava/util/List;)V", "getYema", "()I", "setYema", "(I)V", "getZuidaYema", "setZuidaYema", "toPageModel", "Lcom/example/shortsky/model/PageModel;", "Lcom/example/shortsky/model/WinningRecordModel;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "Liebiao", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTurntableRecordData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TurntableRecordData.kt\ncom/example/shortsky/data/TurntableRecordData\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,39:1\n1557#2:40\n1628#2,3:41\n*S KotlinDebug\n*F\n+ 1 TurntableRecordData.kt\ncom/example/shortsky/data/TurntableRecordData\n*L\n29#1:40\n29#1:41,3\n*E\n"})
public final /* data */ class TurntableRecordData {

    @InterfaceC0981b("liebiao")
    private List<Liebiao> liebiao;

    @InterfaceC0981b("yema")
    private int yema;

    @InterfaceC0981b("zuida_yema")
    private int zuidaYema;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J1\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\r¨\u0006 "}, d2 = {"Lcom/example/shortsky/data/TurntableRecordData$Liebiao;", "", "coin", "", "createTime", "", "id", "logType", "<init>", "(ILjava/lang/String;II)V", "getCoin", "()I", "setCoin", "(I)V", "getCreateTime", "()Ljava/lang/String;", "setCreateTime", "(Ljava/lang/String;)V", "getId", "setId", "getLogType", "setLogType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Liebiao {

        @InterfaceC0981b("coin")
        private int coin;

        @InterfaceC0981b("create_time")
        private String createTime;

        @InterfaceC0981b("id")
        private int id;

        @InterfaceC0981b("log_type")
        private int logType;

        public Liebiao() {
            this(0, null, 0, 0, 15, null);
        }

        public static /* synthetic */ Liebiao copy$default(Liebiao liebiao, int i7, String str, int i9, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i7 = liebiao.coin;
            }
            if ((i11 & 2) != 0) {
                str = liebiao.createTime;
            }
            if ((i11 & 4) != 0) {
                i9 = liebiao.id;
            }
            if ((i11 & 8) != 0) {
                i10 = liebiao.logType;
            }
            return liebiao.copy(i7, str, i9, i10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getCoin() {
            return this.coin;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCreateTime() {
            return this.createTime;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getLogType() {
            return this.logType;
        }

        public final Liebiao copy(int coin, String createTime, int id, int logType) {
            Intrinsics.checkNotNullParameter(createTime, "createTime");
            return new Liebiao(coin, createTime, id, logType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Liebiao)) {
                return false;
            }
            Liebiao liebiao = (Liebiao) other;
            return this.coin == liebiao.coin && Intrinsics.areEqual(this.createTime, liebiao.createTime) && this.id == liebiao.id && this.logType == liebiao.logType;
        }

        public final int getCoin() {
            return this.coin;
        }

        public final String getCreateTime() {
            return this.createTime;
        }

        public final int getId() {
            return this.id;
        }

        public final int getLogType() {
            return this.logType;
        }

        public int hashCode() {
            return Integer.hashCode(this.logType) + e.a(this.id, AbstractC3879d.f(Integer.hashCode(this.coin) * 31, 31, this.createTime), 31);
        }

        public final void setCoin(int i7) {
            this.coin = i7;
        }

        public final void setCreateTime(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.createTime = str;
        }

        public final void setId(int i7) {
            this.id = i7;
        }

        public final void setLogType(int i7) {
            this.logType = i7;
        }

        public String toString() {
            int i7 = this.coin;
            String str = this.createTime;
            int i9 = this.id;
            int i10 = this.logType;
            StringBuilder sbP = a.p(i7, "Liebiao(coin=", ", createTime=", str, ", id=");
            sbP.append(i9);
            sbP.append(", logType=");
            sbP.append(i10);
            sbP.append(")");
            return sbP.toString();
        }

        public Liebiao(int i7, String createTime, int i9, int i10) {
            Intrinsics.checkNotNullParameter(createTime, "createTime");
            this.coin = i7;
            this.createTime = createTime;
            this.id = i9;
            this.logType = i10;
        }

        public /* synthetic */ Liebiao(int i7, String str, int i9, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 0 : i7, (i11 & 2) != 0 ? "" : str, (i11 & 4) != 0 ? 0 : i9, (i11 & 8) != 0 ? 0 : i10);
        }
    }

    public TurntableRecordData() {
        this(null, 0, 0, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TurntableRecordData copy$default(TurntableRecordData turntableRecordData, List list, int i7, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = turntableRecordData.liebiao;
        }
        if ((i10 & 2) != 0) {
            i7 = turntableRecordData.yema;
        }
        if ((i10 & 4) != 0) {
            i9 = turntableRecordData.zuidaYema;
        }
        return turntableRecordData.copy(list, i7, i9);
    }

    public final List<Liebiao> component1() {
        return this.liebiao;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getYema() {
        return this.yema;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getZuidaYema() {
        return this.zuidaYema;
    }

    public final TurntableRecordData copy(List<Liebiao> liebiao, int yema, int zuidaYema) {
        Intrinsics.checkNotNullParameter(liebiao, "liebiao");
        return new TurntableRecordData(liebiao, yema, zuidaYema);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TurntableRecordData)) {
            return false;
        }
        TurntableRecordData turntableRecordData = (TurntableRecordData) other;
        return Intrinsics.areEqual(this.liebiao, turntableRecordData.liebiao) && this.yema == turntableRecordData.yema && this.zuidaYema == turntableRecordData.zuidaYema;
    }

    public final List<Liebiao> getLiebiao() {
        return this.liebiao;
    }

    public final int getYema() {
        return this.yema;
    }

    public final int getZuidaYema() {
        return this.zuidaYema;
    }

    public int hashCode() {
        return Integer.hashCode(this.zuidaYema) + e.a(this.yema, this.liebiao.hashCode() * 31, 31);
    }

    public final void setLiebiao(List<Liebiao> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.liebiao = list;
    }

    public final void setYema(int i7) {
        this.yema = i7;
    }

    public final void setZuidaYema(int i7) {
        this.zuidaYema = i7;
    }

    public final PageModel<WinningRecordModel> toPageModel() {
        List<Liebiao> list = this.liebiao;
        ArrayList arrayList = new ArrayList(q.k0(list, 10));
        for (Liebiao liebiao : list) {
            arrayList.add(new WinningRecordModel(String.valueOf(liebiao.getCoin()), liebiao.getCreateTime()));
        }
        return new PageModel<>(this.yema < this.zuidaYema, arrayList);
    }

    public String toString() {
        List<Liebiao> list = this.liebiao;
        int i7 = this.yema;
        int i9 = this.zuidaYema;
        StringBuilder sb2 = new StringBuilder("TurntableRecordData(liebiao=");
        sb2.append(list);
        sb2.append(", yema=");
        sb2.append(i7);
        sb2.append(", zuidaYema=");
        return AbstractC3879d.p(sb2, i9, ")");
    }

    public TurntableRecordData(List<Liebiao> liebiao, int i7, int i9) {
        Intrinsics.checkNotNullParameter(liebiao, "liebiao");
        this.liebiao = liebiao;
        this.yema = i7;
        this.zuidaYema = i9;
    }

    public /* synthetic */ TurntableRecordData(List list, int i7, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? w.f4882a : list, (i10 & 2) != 0 ? 0 : i7, (i10 & 4) != 0 ? 0 : i9);
    }
}
