package com.kuaishou.security.kste.logic.model;

import com.kuaishou.security.kste.logic.model.AutoValue_ScheduleTask;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ScheduleTask {

    public abstract class Builder {
        public abstract ScheduleTask build();

        public abstract Builder scheduledFutureDelay(ScheduledFuture scheduledFuture);

        public abstract Builder schedulerFinished(boolean z3);

        public abstract Builder tag(String str);

        public abstract Builder taskFinished(boolean z3);
    }

    public static Builder builder() {
        return new AutoValue_ScheduleTask.Builder();
    }

    public static ScheduleTask create(String str, boolean z3, boolean z7, ScheduledFuture scheduledFuture) {
        return builder().tag(str).taskFinished(z3).schedulerFinished(z7).scheduledFutureDelay(scheduledFuture).build();
    }

    public abstract ScheduledFuture scheduledFutureDelay();

    public abstract boolean schedulerFinished();

    public abstract String tag();

    public abstract boolean taskFinished();
}
