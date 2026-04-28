package com.example.shortsky.data;

import b7.InterfaceC0981b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/example/shortsky/data/WatchDramaData;", "", "leftCoin", "", "jinbiXinxi", "Lcom/example/shortsky/data/JinbiInfoData;", "<init>", "(ILcom/example/shortsky/data/JinbiInfoData;)V", "getLeftCoin", "()I", "getJinbiXinxi", "()Lcom/example/shortsky/data/JinbiInfoData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WatchDramaData {

    @InterfaceC0981b("jinbi_xinxi")
    private final JinbiInfoData jinbiXinxi;

    @InterfaceC0981b("left_coin")
    private final int leftCoin;

    public WatchDramaData() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ WatchDramaData copy$default(WatchDramaData watchDramaData, int i7, JinbiInfoData jinbiInfoData, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i7 = watchDramaData.leftCoin;
        }
        if ((i9 & 2) != 0) {
            jinbiInfoData = watchDramaData.jinbiXinxi;
        }
        return watchDramaData.copy(i7, jinbiInfoData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getLeftCoin() {
        return this.leftCoin;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JinbiInfoData getJinbiXinxi() {
        return this.jinbiXinxi;
    }

    public final WatchDramaData copy(int leftCoin, JinbiInfoData jinbiXinxi) {
        Intrinsics.checkNotNullParameter(jinbiXinxi, "jinbiXinxi");
        return new WatchDramaData(leftCoin, jinbiXinxi);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchDramaData)) {
            return false;
        }
        WatchDramaData watchDramaData = (WatchDramaData) other;
        return this.leftCoin == watchDramaData.leftCoin && Intrinsics.areEqual(this.jinbiXinxi, watchDramaData.jinbiXinxi);
    }

    public final JinbiInfoData getJinbiXinxi() {
        return this.jinbiXinxi;
    }

    public final int getLeftCoin() {
        return this.leftCoin;
    }

    public int hashCode() {
        return this.jinbiXinxi.hashCode() + (Integer.hashCode(this.leftCoin) * 31);
    }

    public String toString() {
        return "WatchDramaData(leftCoin=" + this.leftCoin + ", jinbiXinxi=" + this.jinbiXinxi + ")";
    }

    public WatchDramaData(int i7, JinbiInfoData jinbiXinxi) {
        Intrinsics.checkNotNullParameter(jinbiXinxi, "jinbiXinxi");
        this.leftCoin = i7;
        this.jinbiXinxi = jinbiXinxi;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ WatchDramaData(int r17, com.example.shortsky.data.JinbiInfoData r18, int r19, kotlin.jvm.internal.DefaultConstructorMarker r20) {
        /*
            r16 = this;
            r0 = r19 & 1
            if (r0 == 0) goto L6
            r0 = 0
            goto L8
        L6:
            r0 = r17
        L8:
            r1 = r19 & 2
            if (r1 == 0) goto L23
            com.example.shortsky.data.JinbiInfoData r1 = new com.example.shortsky.data.JinbiInfoData
            r14 = 2047(0x7ff, float:2.868E-42)
            r15 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r2 = r1
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r2 = r16
            goto L27
        L23:
            r2 = r16
            r1 = r18
        L27:
            r2.<init>(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.shortsky.data.WatchDramaData.<init>(int, com.example.shortsky.data.JinbiInfoData, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
