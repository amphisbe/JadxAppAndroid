package com.example.shortsky.data;

import kotlin.Metadata;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/example/shortsky/data/DramaUnlockData;", "", "adRemain", "", "unlock", "<init>", "(II)V", "getAdRemain", "()I", "getUnlock", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DramaUnlockData {
    private final int adRemain;
    private final int unlock;

    public DramaUnlockData(int i7, int i9) {
        this.adRemain = i7;
        this.unlock = i9;
    }

    public static /* synthetic */ DramaUnlockData copy$default(DramaUnlockData dramaUnlockData, int i7, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i7 = dramaUnlockData.adRemain;
        }
        if ((i10 & 2) != 0) {
            i9 = dramaUnlockData.unlock;
        }
        return dramaUnlockData.copy(i7, i9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getAdRemain() {
        return this.adRemain;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getUnlock() {
        return this.unlock;
    }

    public final DramaUnlockData copy(int adRemain, int unlock) {
        return new DramaUnlockData(adRemain, unlock);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DramaUnlockData)) {
            return false;
        }
        DramaUnlockData dramaUnlockData = (DramaUnlockData) other;
        return this.adRemain == dramaUnlockData.adRemain && this.unlock == dramaUnlockData.unlock;
    }

    public final int getAdRemain() {
        return this.adRemain;
    }

    public final int getUnlock() {
        return this.unlock;
    }

    public int hashCode() {
        return Integer.hashCode(this.unlock) + (Integer.hashCode(this.adRemain) * 31);
    }

    public String toString() {
        return AbstractC4549a.f("DramaUnlockData(adRemain=", this.adRemain, ", unlock=", this.unlock, ")");
    }
}
