package com.example.shortsky.model;

import android.graphics.Color;
import com.example.shortsky.common.language.e;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0010\u001a\u00020\u0005J\u0006\u0010\u0011\u001a\u00020\u0003J\u0006\u0010\u0012\u001a\u00020\u0005J\u0006\u0010\u0013\u001a\u00020\u0014J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/example/shortsky/model/FeedbackHistoryModel;", "", "id", "", CampaignEx.JSON_KEY_TITLE, "", "time", "state", "<init>", "(ILjava/lang/String;Ljava/lang/String;I)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "getTime", "getState", "getStateText", "getTextColor", "getTips", "isClose", "", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFeedbackHistoryModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeedbackHistoryModel.kt\ncom/example/shortsky/model/FeedbackHistoryModel\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,59:1\n470#2:60\n470#2:61\n470#2:62\n*S KotlinDebug\n*F\n+ 1 FeedbackHistoryModel.kt\ncom/example/shortsky/model/FeedbackHistoryModel\n*L\n31#1:60\n35#1:61\n39#1:62\n*E\n"})
public final /* data */ class FeedbackHistoryModel {
    private final int id;
    private final int state;
    private final String time;
    private final String title;

    public FeedbackHistoryModel() {
        this(0, null, null, 0, 15, null);
    }

    public static /* synthetic */ FeedbackHistoryModel copy$default(FeedbackHistoryModel feedbackHistoryModel, int i7, String str, String str2, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i7 = feedbackHistoryModel.id;
        }
        if ((i10 & 2) != 0) {
            str = feedbackHistoryModel.title;
        }
        if ((i10 & 4) != 0) {
            str2 = feedbackHistoryModel.time;
        }
        if ((i10 & 8) != 0) {
            i9 = feedbackHistoryModel.state;
        }
        return feedbackHistoryModel.copy(i7, str, str2, i9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getState() {
        return this.state;
    }

    public final FeedbackHistoryModel copy(int id, String title, String time, int state) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(time, "time");
        return new FeedbackHistoryModel(id, title, time, state);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeedbackHistoryModel)) {
            return false;
        }
        FeedbackHistoryModel feedbackHistoryModel = (FeedbackHistoryModel) other;
        return this.id == feedbackHistoryModel.id && Intrinsics.areEqual(this.title, feedbackHistoryModel.title) && Intrinsics.areEqual(this.time, feedbackHistoryModel.time) && this.state == feedbackHistoryModel.state;
    }

    public final int getId() {
        return this.id;
    }

    public final int getState() {
        return this.state;
    }

    public final String getStateText() {
        int i7 = this.state;
        return i7 != 1 ? i7 != 3 ? e.a("feedback_reply_pending") : e.a("feedback_reply_closed") : e.a("feedback_reply_replyed");
    }

    public final int getTextColor() {
        int i7 = this.state;
        return i7 != 1 ? i7 != 3 ? Color.parseColor("#40C000") : Color.parseColor("#747786") : Color.parseColor("#FF6F17");
    }

    public final String getTime() {
        return this.time;
    }

    public final String getTips() {
        int i7 = this.state;
        return i7 != 1 ? i7 != 3 ? e.a("feedback_reply_tip2") : e.a("feedback_reply_tip3") : e.a("feedback_reply_tip1");
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return Integer.hashCode(this.state) + AbstractC3879d.f(AbstractC3879d.f(Integer.hashCode(this.id) * 31, 31, this.title), 31, this.time);
    }

    public final boolean isClose() {
        return this.state == 3;
    }

    public String toString() {
        int i7 = this.id;
        String str = this.title;
        String str2 = this.time;
        int i9 = this.state;
        StringBuilder sbP = Z1.a.p(i7, "FeedbackHistoryModel(id=", ", title=", str, ", time=");
        sbP.append(str2);
        sbP.append(", state=");
        sbP.append(i9);
        sbP.append(")");
        return sbP.toString();
    }

    public FeedbackHistoryModel(int i7, String title, String time, int i9) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(time, "time");
        this.id = i7;
        this.title = title;
        this.time = time;
        this.state = i9;
    }

    public /* synthetic */ FeedbackHistoryModel(int i7, String str, String str2, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0 : i7, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? 0 : i9);
    }
}
