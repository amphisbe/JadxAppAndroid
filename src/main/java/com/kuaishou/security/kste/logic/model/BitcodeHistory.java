package com.kuaishou.security.kste.logic.model;

import android.os.ConditionVariable;

/* JADX INFO: loaded from: classes3.dex */
public final class BitcodeHistory {
    public int bits;
    public String fileMd5;
    public boolean isDoLoaded;
    public boolean loadFinishStatus;
    public boolean singleBCUpdateRetry;
    public ConditionVariable singleConditionVariable;
    public int version;
    public String vmBcPath;
    public String vmBizId;

    public BitcodeHistory(String str, int i7, int i9, String str2, String str3, boolean z3, boolean z7, ConditionVariable conditionVariable, boolean z10) {
        this.vmBizId = str;
        this.version = i7;
        this.bits = i9;
        this.fileMd5 = str2;
        this.vmBcPath = str3;
        this.loadFinishStatus = z3;
        this.isDoLoaded = z7;
        this.singleConditionVariable = conditionVariable;
        this.singleBCUpdateRetry = z10;
    }

    public final String component1() {
        return this.vmBizId;
    }

    public final int component2() {
        return this.version;
    }

    public final int component3() {
        return this.bits;
    }

    public final String component4() {
        return this.fileMd5;
    }

    public final String component5() {
        return this.vmBcPath;
    }

    public final boolean component6() {
        return this.loadFinishStatus;
    }

    public final boolean component7() {
        return this.isDoLoaded;
    }

    public final ConditionVariable component8() {
        return this.singleConditionVariable;
    }

    public final boolean component9() {
        return this.singleBCUpdateRetry;
    }

    public final BitcodeHistory copy(String str, int i7, int i9, String str2, String str3, boolean z3, boolean z7, ConditionVariable conditionVariable, boolean z10) {
        return new BitcodeHistory(str, i7, i9, str2, str3, z3, z7, conditionVariable, z10);
    }

    public final int getBits() {
        return this.bits;
    }

    public final String getFileMd5() {
        return this.fileMd5;
    }

    public final boolean getLoadFinishStatus() {
        return this.loadFinishStatus;
    }

    public final boolean getSingleBCUpdateRetry() {
        return this.singleBCUpdateRetry;
    }

    public final ConditionVariable getSingleConditionVariable() {
        return this.singleConditionVariable;
    }

    public final int getVersion() {
        return this.version;
    }

    public final String getVmBcPath() {
        return this.vmBcPath;
    }

    public final String getVmBizId() {
        return this.vmBizId;
    }

    public final boolean isDoLoaded() {
        return this.isDoLoaded;
    }

    public final void setBits(int i7) {
        this.bits = i7;
    }

    public final void setDoLoaded(boolean z3) {
        this.isDoLoaded = z3;
    }

    public final void setFileMd5(String str) {
        this.fileMd5 = str;
    }

    public final void setLoadFinishStatus(boolean z3) {
        this.loadFinishStatus = z3;
    }

    public final void setSingleBCUpdateRetry(boolean z3) {
        this.singleBCUpdateRetry = z3;
    }

    public final void setSingleConditionVariable(ConditionVariable conditionVariable) {
        this.singleConditionVariable = conditionVariable;
    }

    public final void setVersion(int i7) {
        this.version = i7;
    }

    public final void setVmBcPath(String str) {
        this.vmBcPath = str;
    }

    public final void setVmBizId(String str) {
        this.vmBizId = str;
    }

    public String toString() {
        return "BitcodeHistory(vmBizId=" + this.vmBizId + ", version=" + this.version + ", bits=" + this.bits + ", fileMd5=" + this.fileMd5 + ", vmBcPath=" + this.vmBcPath + ", loadFinishStatus=" + this.loadFinishStatus + ", isDoLoaded=" + this.isDoLoaded + ", singleConditionVariable=" + this.singleConditionVariable + ", singleBCUpdateRetry=" + this.singleBCUpdateRetry + ")";
    }
}
