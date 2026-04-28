package com.ss.ttm.player;

import android.media.AudioTrack;

/* JADX INFO: loaded from: classes3.dex */
class AudioTrackBuffer {
    AudioTrack AudioTrack;
    int audioFormat;
    int channelsLayout;
    int contentType;
    int sampleRate;
    int sessionId;
    int streamType;
    int trackBufferSize;

    public AudioTrackBuffer(AudioTrack audioTrack, int i7, int i9, int i10, int i11, int i12, int i13, int i14) {
        this.AudioTrack = audioTrack;
        this.streamType = i7;
        this.sampleRate = i9;
        this.channelsLayout = i10;
        this.audioFormat = i11;
        this.trackBufferSize = i12;
        this.sessionId = i13;
        this.contentType = i14;
    }
}
