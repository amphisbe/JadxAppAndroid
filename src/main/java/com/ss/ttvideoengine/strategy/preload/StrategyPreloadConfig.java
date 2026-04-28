package com.ss.ttvideoengine.strategy.preload;

import com.mbridge.msdk.video.bt.component.e;

/* JADX INFO: loaded from: classes4.dex */
public class StrategyPreloadConfig {
    public static final int DEFAULT_COUNT = 3;
    public static final int DEFAULT_COUNT_LIMIT = 10;
    public static final int DEFAULT_SIZE = 800;
    public static final int DEFAULT_START_BUFFER_LIMIT = 14;
    public static final int DEFAULT_STOP_BUFFER_LIMIT = 5;
    private final int count;
    private final int size;
    private final int startBufferLimit;
    private final int stopBufferLimit;

    public int getCount() {
        return this.count;
    }

    public int getSize() {
        return this.size;
    }

    public int getStartBufferLimit() {
        return this.startBufferLimit;
    }

    public int getStopBufferLimit() {
        return this.stopBufferLimit;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("StrategyPreloadConfig{count=");
        sb2.append(this.count);
        sb2.append(", size=");
        sb2.append(this.size);
        sb2.append(", startBufferLimit=");
        sb2.append(this.startBufferLimit);
        sb2.append(", stopBufferLimit=");
        return e.h(sb2, this.stopBufferLimit, '}');
    }

    private StrategyPreloadConfig(Builder builder) {
        this.count = builder.count;
        this.size = builder.size;
        this.startBufferLimit = builder.startBufferLimit;
        this.stopBufferLimit = builder.stopBufferLimit;
    }

    public static class Builder {
        private int count;
        private int size;
        private int startBufferLimit;
        private int stopBufferLimit;

        public Builder() {
            this.count = 3;
            this.size = 800;
            this.startBufferLimit = 14;
            this.stopBufferLimit = 5;
        }

        public StrategyPreloadConfig build() {
            return new StrategyPreloadConfig(this);
        }

        public Builder setCount(int i7) {
            if (i7 > 0) {
                this.count = i7;
            }
            return this;
        }

        public Builder setSize(int i7) {
            if (i7 > 0) {
                this.size = i7;
            }
            return this;
        }

        public Builder setStartBufferLimit(int i7) {
            if (i7 > 0) {
                this.startBufferLimit = i7;
            }
            return this;
        }

        public Builder setStopBufferLimit(int i7) {
            if (i7 > 0) {
                this.stopBufferLimit = i7;
            }
            return this;
        }

        public Builder(StrategyPreloadConfig strategyPreloadConfig) {
            this.count = strategyPreloadConfig.getCount();
            this.size = strategyPreloadConfig.getSize();
            this.startBufferLimit = strategyPreloadConfig.getStartBufferLimit();
            this.stopBufferLimit = strategyPreloadConfig.getStopBufferLimit();
        }
    }
}
