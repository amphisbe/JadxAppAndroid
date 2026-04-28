package com.kuaishou.security.kste.logic.model;

import com.kuaishou.security.kste.logic.model.ScheduleTask;
import java.util.concurrent.ScheduledFuture;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class AutoValue_ScheduleTask extends ScheduleTask {
    public final ScheduledFuture scheduledFutureDelay;
    public final boolean schedulerFinished;
    public final String tag;
    public final boolean taskFinished;

    public final class Builder extends ScheduleTask.Builder {
        public ScheduledFuture scheduledFutureDelay;
        public Boolean schedulerFinished;
        public String tag;
        public Boolean taskFinished;

        @Override // com.kuaishou.security.kste.logic.model.ScheduleTask.Builder
        public ScheduleTask build() {
            String strM = this.tag == null ? " tag" : "";
            if (this.taskFinished == null) {
                strM = AbstractC3879d.m(strM, " taskFinished");
            }
            if (this.schedulerFinished == null) {
                strM = AbstractC3879d.m(strM, " schedulerFinished");
            }
            if (this.scheduledFutureDelay == null) {
                strM = AbstractC3879d.m(strM, " scheduledFutureDelay");
            }
            if (strM.isEmpty()) {
                return new AutoValue_ScheduleTask(this.tag, this.taskFinished.booleanValue(), this.schedulerFinished.booleanValue(), this.scheduledFutureDelay);
            }
            throw new IllegalStateException("Missing required properties:".concat(strM));
        }

        @Override // com.kuaishou.security.kste.logic.model.ScheduleTask.Builder
        public ScheduleTask.Builder scheduledFutureDelay(ScheduledFuture scheduledFuture) {
            if (scheduledFuture == null) {
                throw new NullPointerException("Null scheduledFutureDelay");
            }
            this.scheduledFutureDelay = scheduledFuture;
            return this;
        }

        @Override // com.kuaishou.security.kste.logic.model.ScheduleTask.Builder
        public ScheduleTask.Builder schedulerFinished(boolean z3) {
            this.schedulerFinished = Boolean.valueOf(z3);
            return this;
        }

        @Override // com.kuaishou.security.kste.logic.model.ScheduleTask.Builder
        public ScheduleTask.Builder tag(String str) {
            if (str == null) {
                throw new NullPointerException("Null tag");
            }
            this.tag = str;
            return this;
        }

        @Override // com.kuaishou.security.kste.logic.model.ScheduleTask.Builder
        public ScheduleTask.Builder taskFinished(boolean z3) {
            this.taskFinished = Boolean.valueOf(z3);
            return this;
        }
    }

    public AutoValue_ScheduleTask(String str, boolean z3, boolean z7, ScheduledFuture scheduledFuture) {
        this.tag = str;
        this.taskFinished = z3;
        this.schedulerFinished = z7;
        this.scheduledFutureDelay = scheduledFuture;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ScheduleTask)) {
            return false;
        }
        ScheduleTask scheduleTask = (ScheduleTask) obj;
        return this.tag.equals(scheduleTask.tag()) && this.taskFinished == scheduleTask.taskFinished() && this.schedulerFinished == scheduleTask.schedulerFinished() && this.scheduledFutureDelay.equals(scheduleTask.scheduledFutureDelay());
    }

    public int hashCode() {
        return ((((((this.tag.hashCode() ^ 1000003) * 1000003) ^ (this.taskFinished ? 1231 : 1237)) * 1000003) ^ (this.schedulerFinished ? 1231 : 1237)) * 1000003) ^ this.scheduledFutureDelay.hashCode();
    }

    @Override // com.kuaishou.security.kste.logic.model.ScheduleTask
    public ScheduledFuture scheduledFutureDelay() {
        return this.scheduledFutureDelay;
    }

    @Override // com.kuaishou.security.kste.logic.model.ScheduleTask
    public boolean schedulerFinished() {
        return this.schedulerFinished;
    }

    @Override // com.kuaishou.security.kste.logic.model.ScheduleTask
    public String tag() {
        return this.tag;
    }

    @Override // com.kuaishou.security.kste.logic.model.ScheduleTask
    public boolean taskFinished() {
        return this.taskFinished;
    }

    public String toString() {
        return "ScheduleTask{tag=" + this.tag + ", taskFinished=" + this.taskFinished + ", schedulerFinished=" + this.schedulerFinished + ", scheduledFutureDelay=" + this.scheduledFutureDelay + "}";
    }
}
