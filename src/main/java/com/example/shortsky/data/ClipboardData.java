package com.example.shortsky.data;

import Z1.a;
import b7.InterfaceC0981b;
import com.mbridge.msdk.video.bt.component.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/example/shortsky/data/ClipboardData;", "", "rId", "", "uuid", "", "deliveryParam", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getRId", "()I", "setRId", "(I)V", "getUuid", "()Ljava/lang/String;", "setUuid", "(Ljava/lang/String;)V", "getDeliveryParam", "setDeliveryParam", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ClipboardData {

    @InterfaceC0981b("delivery_param")
    private String deliveryParam;

    @InterfaceC0981b("r_id")
    private int rId;

    @InterfaceC0981b("uuid")
    private String uuid;

    public ClipboardData() {
        this(0, null, null, 7, null);
    }

    public static /* synthetic */ ClipboardData copy$default(ClipboardData clipboardData, int i7, String str, String str2, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i7 = clipboardData.rId;
        }
        if ((i9 & 2) != 0) {
            str = clipboardData.uuid;
        }
        if ((i9 & 4) != 0) {
            str2 = clipboardData.deliveryParam;
        }
        return clipboardData.copy(i7, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRId() {
        return this.rId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeliveryParam() {
        return this.deliveryParam;
    }

    public final ClipboardData copy(int rId, String uuid, String deliveryParam) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(deliveryParam, "deliveryParam");
        return new ClipboardData(rId, uuid, deliveryParam);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClipboardData)) {
            return false;
        }
        ClipboardData clipboardData = (ClipboardData) other;
        return this.rId == clipboardData.rId && Intrinsics.areEqual(this.uuid, clipboardData.uuid) && Intrinsics.areEqual(this.deliveryParam, clipboardData.deliveryParam);
    }

    public final String getDeliveryParam() {
        return this.deliveryParam;
    }

    public final int getRId() {
        return this.rId;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        return this.deliveryParam.hashCode() + AbstractC3879d.f(Integer.hashCode(this.rId) * 31, 31, this.uuid);
    }

    public final void setDeliveryParam(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deliveryParam = str;
    }

    public final void setRId(int i7) {
        this.rId = i7;
    }

    public final void setUuid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uuid = str;
    }

    public String toString() {
        int i7 = this.rId;
        String str = this.uuid;
        return e.i(a.p(i7, "ClipboardData(rId=", ", uuid=", str, ", deliveryParam="), this.deliveryParam, ")");
    }

    public ClipboardData(int i7, String uuid, String deliveryParam) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(deliveryParam, "deliveryParam");
        this.rId = i7;
        this.uuid = uuid;
        this.deliveryParam = deliveryParam;
    }

    public /* synthetic */ ClipboardData(int i7, String str, String str2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? 0 : i7, (i9 & 2) != 0 ? "" : str, (i9 & 4) != 0 ? "" : str2);
    }
}
