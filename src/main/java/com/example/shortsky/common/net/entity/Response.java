package com.example.shortsky.common.net.entity;

import Z1.a;
import com.kuaishou.weapon.p0.t;
import com.mbridge.msdk.video.bt.component.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\u0011J>\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00018\u0000HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\b\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/example/shortsky/common/net/entity/Response;", "T", "", "zhuangtai", "", "xinxi", "cuowuma", "", "jieguo", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V", "getZhuangtai", "()Ljava/lang/String;", "getXinxi", "getCuowuma", "()I", "getJieguo", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Lcom/example/shortsky/common/net/entity/Response;", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Response<T> {
    private final int cuowuma;
    private final T jieguo;
    private final String xinxi;
    private final String zhuangtai;

    public Response() {
        this(null, null, 0, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Response copy$default(Response response, String str, String str2, int i7, Object obj, int i9, Object obj2) {
        if ((i9 & 1) != 0) {
            str = response.zhuangtai;
        }
        if ((i9 & 2) != 0) {
            str2 = response.xinxi;
        }
        if ((i9 & 4) != 0) {
            i7 = response.cuowuma;
        }
        if ((i9 & 8) != 0) {
            obj = response.jieguo;
        }
        return response.copy(str, str2, i7, obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getZhuangtai() {
        return this.zhuangtai;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getXinxi() {
        return this.xinxi;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCuowuma() {
        return this.cuowuma;
    }

    public final T component4() {
        return this.jieguo;
    }

    public final Response<T> copy(String zhuangtai, String xinxi, int cuowuma, T jieguo) {
        Intrinsics.checkNotNullParameter(zhuangtai, "zhuangtai");
        Intrinsics.checkNotNullParameter(xinxi, "xinxi");
        return new Response<>(zhuangtai, xinxi, cuowuma, jieguo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Response)) {
            return false;
        }
        Response response = (Response) other;
        return Intrinsics.areEqual(this.zhuangtai, response.zhuangtai) && Intrinsics.areEqual(this.xinxi, response.xinxi) && this.cuowuma == response.cuowuma && Intrinsics.areEqual(this.jieguo, response.jieguo);
    }

    public final int getCuowuma() {
        return this.cuowuma;
    }

    public final T getJieguo() {
        return this.jieguo;
    }

    public final String getXinxi() {
        return this.xinxi;
    }

    public final String getZhuangtai() {
        return this.zhuangtai;
    }

    public int hashCode() {
        int iA = e.a(this.cuowuma, AbstractC3879d.f(this.zhuangtai.hashCode() * 31, 31, this.xinxi), 31);
        T t10 = this.jieguo;
        return iA + (t10 == null ? 0 : t10.hashCode());
    }

    public String toString() {
        String str = this.zhuangtai;
        String str2 = this.xinxi;
        int i7 = this.cuowuma;
        T t10 = this.jieguo;
        StringBuilder sbQ = a.q("Response(zhuangtai=", str, ", xinxi=", str2, ", cuowuma=");
        sbQ.append(i7);
        sbQ.append(", jieguo=");
        sbQ.append(t10);
        sbQ.append(")");
        return sbQ.toString();
    }

    public Response(String zhuangtai, String xinxi, int i7, T t10) {
        Intrinsics.checkNotNullParameter(zhuangtai, "zhuangtai");
        Intrinsics.checkNotNullParameter(xinxi, "xinxi");
        this.zhuangtai = zhuangtai;
        this.xinxi = xinxi;
        this.cuowuma = i7;
        this.jieguo = t10;
    }

    public /* synthetic */ Response(String str, String str2, int i7, Object obj, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? t.f21491h : str, (i9 & 2) != 0 ? "" : str2, (i9 & 4) != 0 ? 0 : i7, (i9 & 8) != 0 ? null : obj);
    }
}
