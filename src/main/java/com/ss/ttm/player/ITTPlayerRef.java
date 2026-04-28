package com.ss.ttm.player;

import android.content.Context;
import android.media.ImageReader;
import android.os.Handler;
import android.util.Log;
import android.view.Surface;
import com.ss.ttm.player.MediaPlayer;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ITTPlayerRef {
    public static synchronized ITTPlayerRef create(Context context, TTPlayerClient tTPlayerClient, HashMap<Integer, Integer> map) {
        TTPlayerRef tTPlayerRefCreate;
        try {
            tTPlayerRefCreate = TTPlayerRef.create(tTPlayerClient, context, (map == null || map.get(33) == null) ? 1 : map.get(33).intValue(), (map == null || map.get(43) == null) ? 0 : map.get(43).intValue());
            if (tTPlayerRefCreate != null && TTPlayerConfiger.isPrintInfo()) {
                Log.i(TTPlayerConfiger.TAG, "---------->ttplayer on<------------");
            }
            if (tTPlayerRefCreate == null) {
                Log.i(TTPlayerConfiger.TAG, TTPlayerConfiger.getValue(16, "not find start service info."));
                Integer num = map != null ? map.get(100) : 0;
                if (map == null || num == null || num.intValue() != 1) {
                    if (!TTPlayerConfiger.getValue(7, false) && TTPlayerConfiger.getValue(10, 0) < 3) {
                        TTPlayerConfiger.setValue(7, true);
                    }
                } else if (map.get(7).intValue() == 0 && map.get(10).intValue() < 3) {
                    map.put(7, 1);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return tTPlayerRefCreate;
    }

    public static void setGlobalIntOptionForKey(int i7, int i9) {
        TTPlayerRef.setGlobalIntOptionForKey(i7, i9);
    }

    public abstract void close();

    public abstract Context getContext();

    public abstract double getDoubleOption(int i7, double d9);

    public abstract float getFloatOption(int i7, float f5);

    public abstract int getIntOption(int i7, int i9);

    public abstract int getLifeId();

    public abstract long getLongOption(int i7, long j);

    public abstract Object getObjectOption(int i7);

    public abstract String getStringOption(int i7);

    public abstract String getSubtitleContent(int i7);

    public abstract MediaPlayer.TrackInfo[] getTrackInfo();

    public abstract int getType();

    public void invalid() {
    }

    public abstract boolean isValid();

    public abstract void mouseEvent(int i7, int i9, int i10);

    public abstract void pause();

    public abstract void prepare();

    public abstract void prevClose();

    public abstract void release();

    public abstract void reset();

    public abstract void rotateCamera(float f5, float f10);

    public abstract void seekTo(int i7);

    public abstract void seekTo(int i7, int i9);

    public abstract void setABRStrategy(ABRStrategy aBRStrategy);

    public abstract void setAIBarrageInfo(MaskInfo maskInfo);

    public abstract void setAudioProcessor(AudioProcessor audioProcessor);

    public abstract void setCacheFile(String str, int i7);

    public abstract void setDataSource(IMediaDataSource iMediaDataSource);

    public abstract void setDataSource(String str);

    public abstract void setDataSourceFd(int i7);

    public abstract int setDoubleOption(int i7, double d9);

    public abstract int setFloatOption(int i7, float f5);

    public int setFloatOptionArray(int[] iArr, float[] fArr) {
        return -1;
    }

    public abstract void setFrameMetadataListener(FrameMetadataListener frameMetadataListener);

    public abstract int setIntOption(int i7, int i9);

    public int setIntOptionArray(int[] iArr, int[] iArr2) {
        return -1;
    }

    public abstract void setLoadControl(LoadControl loadControl);

    public abstract int setLongOption(int i7, long j);

    public int setLongOptionArray(int[] iArr, long[] jArr) {
        return -1;
    }

    public abstract void setLooping(int i7);

    public abstract void setMaskInfo(MaskInfo maskInfo);

    public abstract void setMediaTransport(MediaTransport mediaTransport);

    public abstract void setNotifyState(long j);

    public abstract void setOnImageAvailableListener(ImageReader.OnImageAvailableListener onImageAvailableListener, Handler handler);

    public abstract void setOnScreenshotListener(MediaPlayer.OnScreenshotListener onScreenshotListener);

    public abstract void setStrategyParamsTransport(StrategyParamsTransport strategyParamsTransport);

    public abstract int setStringOption(int i7, String str);

    public int setStringOptionArray(int[] iArr, String[] strArr) {
        return -1;
    }

    public abstract void setSubInfo(SubInfo subInfo);

    @Deprecated
    public abstract void setSurface(Surface surface);

    public abstract void setSurfaceTimeOut(Surface surface, int i7);

    public abstract void setTraitObject(int i7, TraitObject traitObject);

    public abstract void setVolume(float f5, float f10);

    public abstract void setupMediaCodec();

    public abstract void start();

    public abstract void stop();

    public abstract void switchStream(int i7, int i9);

    public abstract void takeScreenshot();
}
