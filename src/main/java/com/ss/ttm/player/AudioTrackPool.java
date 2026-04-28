package com.ss.ttm.player;

import android.media.AudioTrack;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttm.utils.AVLogger;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class AudioTrackPool {
    private static final String TAG = "AudioTrackPool";
    private static volatile AudioTrackPool instance;
    private AtomicInteger trackPoolSizeLimit = new AtomicInteger(1);
    private Queue<AudioTrackBuffer> trackPool = new LinkedBlockingQueue();

    private AudioTrackPool() {
        setAudioTrackPoolSize(TTPlayerConfiger.getValue(47, 1));
    }

    public static AudioTrackPool getInstance() {
        if (instance == null) {
            synchronized (AudioTrackPool.class) {
                try {
                    if (instance == null) {
                        instance = new AudioTrackPool();
                        AVLogger.d(TAG, "AudioTrackPool log: Construct AudioTrackPool!");
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public AudioTrack getReuseAudioTrack(int i7, int i9, int i10, int i11, int i12, int i13, int i14) {
        AudioTrackBuffer next;
        if (this.trackPool.isEmpty()) {
            AVLogger.Debug(TAG, this, "AudioTrackPool log: trackPool is empty!");
            return null;
        }
        synchronized (this) {
            try {
                Iterator<AudioTrackBuffer> it = this.trackPool.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (next.streamType == i7 && next.sampleRate == i9 && next.channelsLayout == i10 && next.audioFormat == i11 && next.trackBufferSize == i12 && next.sessionId == i13 && next.contentType == i14) {
                        break;
                    }
                }
                if (next != null) {
                    this.trackPool.remove(next);
                    if (next.AudioTrack.getPlayState() == 1) {
                        AVLogger.Debug(TAG, this, "AudioTrackPool log: find best-matched AudioTrack: " + next.AudioTrack + " ,mContentType:" + i14 + " ,mStreamType:" + i7 + " ,mSampleRate:" + i9 + " ,mChannelsLayout:" + i10 + " ,mAudioFormat:" + i11 + " ,mTrackBufferSize:" + i12);
                        return next.AudioTrack;
                    }
                    releaseAudioTrack(next.AudioTrack);
                }
                StringBuilder sbS = AbstractC3879d.s("AudioTrackPool log: find best-matched AudioTrack fail,mContentType:", i14, " ,mStreamType:", i7, " ,mSampleRate:");
                e.v(sbS, i9, " ,mChannelsLayout:", i10, " ,mAudioFormat:");
                sbS.append(i11);
                sbS.append(" ,mTrackBufferSize:");
                sbS.append(i12);
                AVLogger.Debug(TAG, this, sbS.toString());
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void pushAudioTrackBack(AudioTrack audioTrack, boolean z3, int i7, int i9, int i10, int i11, int i12, int i13, int i14) {
        if (audioTrack == null) {
            AVLogger.Debug(TAG, this, "AudioTrackPool log: audioTrack is null!");
            return;
        }
        if (z3) {
            AVLogger.Debug(TAG, this, "AudioTrackPool log: force release AudioTrack:" + audioTrack);
            releaseAudioTrack(audioTrack);
            return;
        }
        synchronized (this) {
            try {
                if (audioTrack.getPlayState() != 1) {
                    audioTrack.stop();
                }
                AudioTrackBuffer audioTrackBuffer = new AudioTrackBuffer(audioTrack, i7, i9, i10, i11, i12, i13, i14);
                if (this.trackPool.size() >= this.trackPoolSizeLimit.get()) {
                    AudioTrack audioTrack2 = this.trackPool.poll().AudioTrack;
                    if (audioTrack2 != null) {
                        AVLogger.Debug(TAG, this, "AudioTrackPool log: start release AudioTrack! AudioTrack: " + audioTrack2);
                        releaseAudioTrack(audioTrack2);
                        if (this.trackPool.offer(audioTrackBuffer)) {
                            AVLogger.Debug(TAG, this, "AudioTrackPool log: pushback AudioTrack success! AudioTrack: " + audioTrack + ", poolSize: " + this.trackPool.size() + ", mContentType:" + i14 + ", mStreamType:" + i7 + ", mSampleRate:" + i9 + ", mChannelsLayout:" + i10 + ", mAudioFormat:" + i11 + ", mTrackBufferSize:" + i12);
                        }
                    }
                } else if (this.trackPool.offer(audioTrackBuffer)) {
                    AVLogger.Debug(TAG, this, "AudioTrackPool log: pushback AudioTrack success! AudioTrack: " + audioTrack + ", poolSize: " + this.trackPool.size() + ", mContentType:" + i14 + ", mStreamType:" + i7 + ", mSampleRate:" + i9 + ", mChannelsLayout:" + i10 + ", mAudioFormat:" + i11 + ", mTrackBufferSize:" + i12);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void releaseAudioTrack(final AudioTrack audioTrack) {
        if (audioTrack != null) {
            try {
                AVThreadPool.addTask(new Runnable() { // from class: com.ss.ttm.player.AudioTrackPool.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AVLogger.Debug(AudioTrackPool.TAG, this, "AudioTrackPool log: release AudioTrack task");
                        audioTrack.flush();
                        audioTrack.release();
                    }
                });
            } catch (Throwable th) {
                AVLogger.Error(TAG, this, "AudioTrackPool log: create close thread fail: " + th);
                audioTrack.flush();
                audioTrack.release();
            }
        }
    }

    public void setAudioTrackPoolSize(int i7) {
        AVLogger.d(TAG, "AudioTrackPool log: set audioTrack pool size:" + i7);
        this.trackPoolSizeLimit.set(i7);
    }
}
