package com.mbridge.msdk.out;

import com.mbridge.msdk.system.NoProGuard;
import com.mbridge.msdk.video.bt.component.e;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class RewardInfo implements Serializable, NoProGuard {
    private boolean isCompleteView;
    private int rewardAlertStatus;
    private String rewardAmount;
    private String rewardName;

    public RewardInfo(boolean z3, int i7) {
        this.isCompleteView = z3;
        this.rewardAlertStatus = i7;
    }

    public int getRewardAlertStatus() {
        return this.rewardAlertStatus;
    }

    public String getRewardAmount() {
        return this.rewardAmount;
    }

    public String getRewardName() {
        return this.rewardName;
    }

    public boolean isCompleteView() {
        return this.isCompleteView;
    }

    public void setCompleteView(boolean z3) {
        this.isCompleteView = z3;
    }

    public void setRewardAlertStatus(int i7) {
        this.rewardAlertStatus = i7;
    }

    public void setRewardAmount(String str) {
        this.rewardAmount = str;
    }

    public void setRewardName(String str) {
        this.rewardName = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("RewardInfo{isCompleteView=");
        sb2.append(this.isCompleteView);
        sb2.append(", rewardName='");
        sb2.append(this.rewardName);
        sb2.append("', rewardAmount='");
        sb2.append(this.rewardAmount);
        sb2.append("', rewardAlertStatus=");
        return e.h(sb2, this.rewardAlertStatus, '}');
    }

    public RewardInfo(boolean z3, String str, String str2) {
        this.isCompleteView = z3;
        this.rewardName = str;
        this.rewardAmount = str2;
    }

    public RewardInfo(boolean z3, String str, String str2, int i7) {
        this.isCompleteView = z3;
        this.rewardName = str;
        this.rewardAmount = str2;
        this.rewardAlertStatus = i7;
    }
}
