package com.example.shortsky.model;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/example/shortsky/model/RewardTaskTypeModel;", "", CampaignEx.JSON_KEY_TITLE, "", "taskList", "", "Lcom/example/shortsky/model/RewardTaskModel;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getTaskList", "()Ljava/util/List;", "setTaskList", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RewardTaskTypeModel {
    private List<RewardTaskModel> taskList;
    private final String title;

    public RewardTaskTypeModel(String title, List<RewardTaskModel> taskList) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(taskList, "taskList");
        this.title = title;
        this.taskList = taskList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RewardTaskTypeModel copy$default(RewardTaskTypeModel rewardTaskTypeModel, String str, List list, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = rewardTaskTypeModel.title;
        }
        if ((i7 & 2) != 0) {
            list = rewardTaskTypeModel.taskList;
        }
        return rewardTaskTypeModel.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final List<RewardTaskModel> component2() {
        return this.taskList;
    }

    public final RewardTaskTypeModel copy(String title, List<RewardTaskModel> taskList) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(taskList, "taskList");
        return new RewardTaskTypeModel(title, taskList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardTaskTypeModel)) {
            return false;
        }
        RewardTaskTypeModel rewardTaskTypeModel = (RewardTaskTypeModel) other;
        return Intrinsics.areEqual(this.title, rewardTaskTypeModel.title) && Intrinsics.areEqual(this.taskList, rewardTaskTypeModel.taskList);
    }

    public final List<RewardTaskModel> getTaskList() {
        return this.taskList;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.taskList.hashCode() + (this.title.hashCode() * 31);
    }

    public final void setTaskList(List<RewardTaskModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.taskList = list;
    }

    public String toString() {
        return "RewardTaskTypeModel(title=" + this.title + ", taskList=" + this.taskList + ")";
    }
}
