package com.ss.ttvideoengine.cache;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class CopyCacheItem {
    public String mCustomDir;
    public String mDestPath;
    public String mFileKey;
    public boolean mForceCopyUnfinished;

    @Nullable
    public final CopyCacheListener mListener;
    public boolean mWaitIfCaching;

    public CopyCacheItem(String str, String str2, @Nullable CopyCacheListener copyCacheListener) {
        this.mFileKey = str;
        this.mDestPath = str2;
        this.mListener = copyCacheListener;
        this.mCustomDir = null;
        this.mWaitIfCaching = false;
        this.mForceCopyUnfinished = false;
    }

    public CopyCacheItem(String str, String str2, boolean z3, @Nullable CopyCacheListener copyCacheListener) {
        this.mFileKey = str;
        this.mDestPath = str2;
        this.mListener = copyCacheListener;
        this.mCustomDir = null;
        this.mWaitIfCaching = z3;
        this.mForceCopyUnfinished = false;
    }

    public CopyCacheItem(String str, String str2, boolean z3, boolean z7, @Nullable CopyCacheListener copyCacheListener) {
        this.mFileKey = str;
        this.mDestPath = str2;
        this.mListener = copyCacheListener;
        this.mCustomDir = null;
        this.mWaitIfCaching = z3;
        this.mForceCopyUnfinished = z7;
        if (z7) {
            this.mWaitIfCaching = false;
        }
    }
}
