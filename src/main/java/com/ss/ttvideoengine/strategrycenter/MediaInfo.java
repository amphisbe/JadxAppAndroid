package com.ss.ttvideoengine.strategrycenter;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class MediaInfo {
    private int mComments;
    private double mDuration;
    private String mFormat;
    private int mLikes;
    private String mMediaID;
    private List<Representation> mRepresentations;
    private int mUserComment;
    private int mUserLike;
    private int mUserShare;

    public int getComments() {
        return this.mComments;
    }

    public double getDuration() {
        return this.mDuration;
    }

    public String getFormat() {
        return this.mFormat;
    }

    public int getLikes() {
        return this.mLikes;
    }

    public String getMediaID() {
        return this.mMediaID;
    }

    public int getUserComment() {
        return this.mUserComment;
    }

    public int getUserLike() {
        return this.mUserLike;
    }

    public int getUserShare() {
        return this.mUserShare;
    }

    public void setComments(int i7) {
        this.mComments = i7;
    }

    public void setDuration(double d9) {
        this.mDuration = d9;
    }

    public void setFormat(String str) {
        this.mFormat = str;
    }

    public void setLikes(int i7) {
        this.mLikes = i7;
    }

    public void setMediaID(String str) {
        this.mMediaID = str;
    }

    public void setUserComment(int i7) {
        this.mUserComment = i7;
    }

    public void setUserLike(int i7) {
        this.mUserLike = i7;
    }

    public void setUserShare(int i7) {
        this.mUserShare = i7;
    }
}
