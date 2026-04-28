package com.ss.ttm.player;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@JNINamespace("PLAYER")
public class SidxListObject extends NativeObject {
    private long mBitrate;
    private int mEndIndex;
    private String mFileId;
    private List<SidxItem> mItems = new ArrayList();
    private int mMediaType;
    private int mStartIndex;
    private int mTotalNum;

    public static class SidxItem {
        private long mDuration;
        private int mIndex;
        private long mOffset;
        private long mSize;
        private long mTimestamp;

        public SidxItem(int i7, long j, long j9, long j10, long j11) {
            this.mIndex = i7;
            this.mOffset = j;
            this.mTimestamp = j9;
            this.mDuration = j10;
            this.mSize = j11;
        }

        public long getDuration() {
            return this.mDuration;
        }

        public int getIndex() {
            return this.mIndex;
        }

        public long getOffset() {
            return this.mOffset;
        }

        public long getSize() {
            return this.mSize;
        }

        public long getTimestamp() {
            return this.mTimestamp;
        }
    }

    @CalledByNative
    public SidxListObject(int i7, int i9, int i10, int i11, long j, String str) {
        this.mMediaType = i7;
        this.mTotalNum = i9;
        this.mStartIndex = i10;
        this.mEndIndex = i11;
        this.mBitrate = j;
        this.mFileId = str;
    }

    @CalledByNative
    public void addItem(int i7, long j, long j9, long j10, long j11) {
        this.mItems.add(new SidxItem(i7, j, j9, j10, j11));
    }

    public long getBitrate() {
        return this.mBitrate;
    }

    public int getEndIndex() {
        return this.mEndIndex;
    }

    public String getFileId() {
        return this.mFileId;
    }

    public SidxItem getItem(int i7) {
        if (i7 < 0 || i7 >= this.mItems.size()) {
            return null;
        }
        return this.mItems.get(i7);
    }

    public int getMediaType() {
        return this.mMediaType;
    }

    public int getStartIndex() {
        return this.mStartIndex;
    }

    public int getTotalNum() {
        return this.mTotalNum;
    }
}
