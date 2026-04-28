package com.example.shortsky.data;

import b7.InterfaceC0981b;
import com.example.shortsky.model.SignModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J/\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/example/shortsky/data/QiandaoShuju;", "", "lianqianTianshu", "", "liebiao", "", "Lcom/example/shortsky/model/SignModel;", "yiqiandao", "<init>", "(ILjava/util/List;I)V", "getLianqianTianshu", "()I", "getLiebiao", "()Ljava/util/List;", "getYiqiandao", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class QiandaoShuju {

    @InterfaceC0981b("lianqian_tianshu")
    private final int lianqianTianshu;

    @InterfaceC0981b("liebiao")
    private final List<SignModel> liebiao;

    @InterfaceC0981b("yiqiandao")
    private final int yiqiandao;

    public QiandaoShuju() {
        this(0, null, 0, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QiandaoShuju copy$default(QiandaoShuju qiandaoShuju, int i7, List list, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i7 = qiandaoShuju.lianqianTianshu;
        }
        if ((i10 & 2) != 0) {
            list = qiandaoShuju.liebiao;
        }
        if ((i10 & 4) != 0) {
            i9 = qiandaoShuju.yiqiandao;
        }
        return qiandaoShuju.copy(i7, list, i9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getLianqianTianshu() {
        return this.lianqianTianshu;
    }

    public final List<SignModel> component2() {
        return this.liebiao;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getYiqiandao() {
        return this.yiqiandao;
    }

    public final QiandaoShuju copy(int lianqianTianshu, List<SignModel> liebiao, int yiqiandao) {
        return new QiandaoShuju(lianqianTianshu, liebiao, yiqiandao);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QiandaoShuju)) {
            return false;
        }
        QiandaoShuju qiandaoShuju = (QiandaoShuju) other;
        return this.lianqianTianshu == qiandaoShuju.lianqianTianshu && Intrinsics.areEqual(this.liebiao, qiandaoShuju.liebiao) && this.yiqiandao == qiandaoShuju.yiqiandao;
    }

    public final int getLianqianTianshu() {
        return this.lianqianTianshu;
    }

    public final List<SignModel> getLiebiao() {
        return this.liebiao;
    }

    public final int getYiqiandao() {
        return this.yiqiandao;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.lianqianTianshu) * 31;
        List<SignModel> list = this.liebiao;
        return Integer.hashCode(this.yiqiandao) + ((iHashCode + (list == null ? 0 : list.hashCode())) * 31);
    }

    public String toString() {
        int i7 = this.lianqianTianshu;
        List<SignModel> list = this.liebiao;
        int i9 = this.yiqiandao;
        StringBuilder sb2 = new StringBuilder("QiandaoShuju(lianqianTianshu=");
        sb2.append(i7);
        sb2.append(", liebiao=");
        sb2.append(list);
        sb2.append(", yiqiandao=");
        return AbstractC3879d.p(sb2, i9, ")");
    }

    public QiandaoShuju(int i7, List<SignModel> list, int i9) {
        this.lianqianTianshu = i7;
        this.liebiao = list;
        this.yiqiandao = i9;
    }

    public /* synthetic */ QiandaoShuju(int i7, List list, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0 : i7, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? 0 : i9);
    }
}
