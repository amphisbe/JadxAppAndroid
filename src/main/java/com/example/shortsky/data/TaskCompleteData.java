package com.example.shortsky.data;

import b7.InterfaceC0981b;
import com.mbridge.msdk.video.bt.component.e;
import kotlin.Metadata;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/example/shortsky/data/TaskCompleteData;", "", "wanchengZhuangtai", "", "xuwancheng", "yiwancheng", "<init>", "(III)V", "getWanchengZhuangtai", "()I", "getXuwancheng", "getYiwancheng", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TaskCompleteData {

    @InterfaceC0981b("wancheng_zhuangtai")
    private final int wanchengZhuangtai;

    @InterfaceC0981b("xuwancheng")
    private final int xuwancheng;

    @InterfaceC0981b("yiwancheng")
    private final int yiwancheng;

    public TaskCompleteData(int i7, int i9, int i10) {
        this.wanchengZhuangtai = i7;
        this.xuwancheng = i9;
        this.yiwancheng = i10;
    }

    public static /* synthetic */ TaskCompleteData copy$default(TaskCompleteData taskCompleteData, int i7, int i9, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i7 = taskCompleteData.wanchengZhuangtai;
        }
        if ((i11 & 2) != 0) {
            i9 = taskCompleteData.xuwancheng;
        }
        if ((i11 & 4) != 0) {
            i10 = taskCompleteData.yiwancheng;
        }
        return taskCompleteData.copy(i7, i9, i10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getWanchengZhuangtai() {
        return this.wanchengZhuangtai;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getXuwancheng() {
        return this.xuwancheng;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getYiwancheng() {
        return this.yiwancheng;
    }

    public final TaskCompleteData copy(int wanchengZhuangtai, int xuwancheng, int yiwancheng) {
        return new TaskCompleteData(wanchengZhuangtai, xuwancheng, yiwancheng);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaskCompleteData)) {
            return false;
        }
        TaskCompleteData taskCompleteData = (TaskCompleteData) other;
        return this.wanchengZhuangtai == taskCompleteData.wanchengZhuangtai && this.xuwancheng == taskCompleteData.xuwancheng && this.yiwancheng == taskCompleteData.yiwancheng;
    }

    public final int getWanchengZhuangtai() {
        return this.wanchengZhuangtai;
    }

    public final int getXuwancheng() {
        return this.xuwancheng;
    }

    public final int getYiwancheng() {
        return this.yiwancheng;
    }

    public int hashCode() {
        return Integer.hashCode(this.yiwancheng) + e.a(this.xuwancheng, Integer.hashCode(this.wanchengZhuangtai) * 31, 31);
    }

    public String toString() {
        int i7 = this.wanchengZhuangtai;
        int i9 = this.xuwancheng;
        return AbstractC3879d.p(AbstractC3879d.s("TaskCompleteData(wanchengZhuangtai=", i7, ", xuwancheng=", i9, ", yiwancheng="), this.yiwancheng, ")");
    }
}
