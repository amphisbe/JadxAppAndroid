package com.ss.ttm.player;

import android.content.Context;
import android.media.ImageReader;
import android.net.Uri;
import android.os.Handler;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.ss.ttm.player.MediaPlayer;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class MediaPlayerClient {
    public static final int IsAudioVoiceWaitTimeout = 1;
    public static final int IsBuffering = 0;
    public static final int MAX_LOG_LINES = 40;

    public abstract void deselectTrack(int i7);

    public abstract int getCurrentPosition();

    public String getDataSource() {
        return null;
    }

    public double getDoubleOption(int i7, double d9) {
        return d9;
    }

    public abstract int getDuration();

    public float getFloatOption(int i7, float f5) {
        return f5;
    }

    public int getIntOption(int i7, int i9) {
        return i9;
    }

    public long getLongOption(int i7, long j) {
        return j;
    }

    public Object getObjectOption(int i7) {
        return null;
    }

    public abstract int getSelectedTrack(int i7);

    public String getStringOption(int i7) {
        return null;
    }

    public String getSubtitleContent(int i7) {
        return null;
    }

    public abstract MediaPlayer.TrackInfo[] getTrackInfo();

    public abstract int getType();

    public abstract int getVideoHeight();

    public int getVideoType() {
        return 0;
    }

    public abstract int getVideoWidth();

    public abstract boolean isLooping();

    public boolean isMute() {
        return false;
    }

    public abstract boolean isPlaying();

    public void mouseEvent(int i7, int i9, int i10) {
    }

    public abstract void pause();

    public abstract void prepare();

    public abstract void prepareAsync();

    @Deprecated
    public abstract void prevClose();

    public abstract void release();

    public abstract void releaseAsync();

    public abstract void reset();

    public void rotateCamera(float f5, float f10) {
        Log.i(TTPlayerConfiger.TAG, "<MediaPlayerClient.java,rotateCamera,55>rotateCamera is not implemented");
    }

    public abstract void seekTo(int i7);

    public void seekTo(int i7, int i9) {
    }

    public abstract void selectTrack(int i7);

    public void setABRStrategy(ABRStrategy aBRStrategy) {
    }

    public void setAIBarrageInfo(MaskInfo maskInfo) {
    }

    public void setAudioProcessor(AudioProcessor audioProcessor) {
    }

    public void setCacheFile(String str, int i7) {
    }

    public abstract void setDataSource(Context context, Uri uri) throws IllegalStateException, SecurityException, IOException, IllegalArgumentException;

    public abstract void setDataSource(Context context, Uri uri, Map<String, String> map) throws IllegalStateException, SecurityException, IOException, IllegalArgumentException;

    public abstract void setDataSource(IMediaDataSource iMediaDataSource) throws IllegalStateException, SecurityException, IOException, IllegalArgumentException;

    public abstract void setDataSource(FileDescriptor fileDescriptor, long j, long j9) throws IllegalStateException, IOException, IllegalArgumentException;

    public abstract void setDataSource(String str) throws IllegalStateException, SecurityException, IOException, IllegalArgumentException;

    public abstract void setDisplay(SurfaceHolder surfaceHolder);

    public int setDoubleOption(int i7, double d9) {
        return -1;
    }

    public int setFloatOption(int i7, float f5) {
        return -1;
    }

    public int setFloatOptionArray(int[] iArr, float[] fArr) {
        return -1;
    }

    public abstract void setFrameMetadataListener(FrameMetadataListener frameMetadataListener);

    public int setIntOption(int i7, int i9) {
        Log.i(TTPlayerConfiger.TAG, "<MediaPlayerClient.java,setIntOption,65>set os player is not inval");
        return -1;
    }

    public int setIntOptionArray(int[] iArr, int[] iArr2) {
        return -1;
    }

    public void setIsMute(boolean z3) {
    }

    public void setLoadControl(LoadControl loadControl) {
    }

    public int setLongOption(int i7, long j) {
        return -1;
    }

    public int setLongOptionArray(int[] iArr, long[] jArr) {
        return -1;
    }

    public abstract void setLooping(boolean z3);

    public void setMaskInfo(MaskInfo maskInfo) {
    }

    public abstract void setMediaTransport(MediaTransport mediaTransport);

    public abstract void setOnBufferingUpdateListener(MediaPlayer.OnBufferingUpdateListener onBufferingUpdateListener);

    public abstract void setOnCompletionListener(MediaPlayer.OnCompletionListener onCompletionListener);

    public abstract void setOnErrorListener(MediaPlayer.OnErrorListener onErrorListener);

    public abstract void setOnExternInfoListener(MediaPlayer.OnExternInfoListener onExternInfoListener);

    public void setOnImageAvailableListener(ImageReader.OnImageAvailableListener onImageAvailableListener, Handler handler) {
    }

    public abstract void setOnInfoListener(MediaPlayer.OnInfoListener onInfoListener);

    public void setOnLogListener(MediaPlayer.OnLogListener onLogListener) {
    }

    public abstract void setOnPreparedListener(MediaPlayer.OnPreparedListener onPreparedListener);

    public abstract void setOnSARChangedListener(MediaPlayer.onSARChangedListener onsarchangedlistener);

    public abstract void setOnSeekCompleteListener(MediaPlayer.OnSeekCompleteListener onSeekCompleteListener);

    public abstract void setOnVideoSizeChangedListener(MediaPlayer.OnVideoSizeChangedListener onVideoSizeChangedListener);

    public void setPanoVideoControlModel(int i7) {
    }

    public abstract void setPlaybackParams(PlaybackParams playbackParams);

    public abstract void setScreenOnWhilePlaying(boolean z3);

    public void setStrategyParamsTransport(StrategyParamsTransport strategyParamsTransport) {
    }

    public int setStringOption(int i7, String str) {
        return -1;
    }

    public int setStringOptionArray(int[] iArr, String[] strArr) {
        return -1;
    }

    public void setSubInfo(SubInfo subInfo) {
    }

    public abstract void setSurface(Surface surface);

    public abstract void setSurfaceTimeOut(Surface surface, int i7);

    public void setTraitObject(int i7, TraitObject traitObject) {
    }

    public abstract void setVolume(float f5, float f10);

    public abstract void setWakeMode(Context context, int i7);

    public void setupMediaCodec() {
    }

    public abstract void start();

    public abstract void stop();

    public abstract void switchStream(int i7, int i9);

    public abstract void takeScreenshot(MediaPlayer.OnScreenshotListener onScreenshotListener);
}
