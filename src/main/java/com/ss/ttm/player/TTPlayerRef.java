package com.ss.ttm.player;

import android.content.Context;
import android.media.ImageReader;
import android.os.Handler;
import android.os.RemoteException;
import android.view.Surface;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttm.utils.AVLogger;

/* JADX INFO: loaded from: classes3.dex */
public class TTPlayerRef extends ITTPlayerRef implements IPlayerNotifyer {
    private static final String TAG = "TTPlayerRef";
    private static String mAppPath = null;
    private static String mLoadErr = null;
    private static boolean mLoadSoSuccess = false;
    private TTPlayerClient mClient;
    private Context mContext;
    private long mId = System.currentTimeMillis();
    private TTPlayer mPlayer;

    public TTPlayerRef(Context context) {
        this.mContext = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0023 A[Catch: all -> 0x0019, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x000d, B:9:0x0013, B:14:0x001d, B:15:0x0023, B:17:0x0027, B:19:0x002b, B:20:0x0063, B:25:0x0080, B:30:0x008f, B:31:0x00a7, B:29:0x008b, B:32:0x00a8, B:33:0x00af, B:26:0x0085, B:21:0x006d), top: B:36:0x0003, inners: #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0027 A[Catch: all -> 0x0019, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x000d, B:9:0x0013, B:14:0x001d, B:15:0x0023, B:17:0x0027, B:19:0x002b, B:20:0x0063, B:25:0x0080, B:30:0x008f, B:31:0x00a7, B:29:0x008b, B:32:0x00a8, B:33:0x00af, B:26:0x0085, B:21:0x006d), top: B:36:0x0003, inners: #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a8 A[Catch: all -> 0x0019, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x000d, B:9:0x0013, B:14:0x001d, B:15:0x0023, B:17:0x0027, B:19:0x002b, B:20:0x0063, B:25:0x0080, B:30:0x008f, B:31:0x00a7, B:29:0x008b, B:32:0x00a8, B:33:0x00af, B:26:0x0085, B:21:0x006d), top: B:36:0x0003, inners: #1, #2, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final synchronized com.ss.ttm.player.TTPlayerRef create(com.ss.ttm.player.TTPlayerClient r8, android.content.Context r9, int r10, int r11) {
        /*
            java.lang.Class<com.ss.ttm.player.TTPlayerRef> r0 = com.ss.ttm.player.TTPlayerRef.class
            monitor-enter(r0)
            java.lang.String r1 = com.ss.ttm.player.TTPlayerRef.mAppPath     // Catch: java.lang.Throwable -> L19
            if (r1 != 0) goto L23
            java.lang.String r1 = com.ss.ttm.player.TTPlayerConfiger.getAppFileCachePath(r9)     // Catch: java.lang.Throwable -> L19
            com.ss.ttm.player.TTPlayerRef.mAppPath = r1     // Catch: java.lang.Throwable -> L19
            java.lang.String r1 = com.ss.ttm.player.TTPlayer.getAppPath()     // Catch: java.lang.Throwable -> L19 java.lang.UnsatisfiedLinkError -> L1c
            if (r1 != 0) goto L23
            java.lang.String r1 = com.ss.ttm.player.TTPlayerRef.mAppPath     // Catch: java.lang.Throwable -> L19 java.lang.UnsatisfiedLinkError -> L1c
            com.ss.ttm.player.TTPlayer.setTempFileDir(r1)     // Catch: java.lang.Throwable -> L19 java.lang.UnsatisfiedLinkError -> L1c
            goto L23
        L19:
            r8 = move-exception
            goto Lb0
        L1c:
            r1 = move-exception
            java.lang.String r1 = r1.getMessage()     // Catch: java.lang.Throwable -> L19
            com.ss.ttm.player.TTPlayerRef.mLoadErr = r1     // Catch: java.lang.Throwable -> L19
        L23:
            java.lang.String r1 = com.ss.ttm.player.TTPlayerRef.mLoadErr     // Catch: java.lang.Throwable -> L19
            if (r1 != 0) goto La8
            boolean r1 = com.ss.ttm.player.TTPlayerRef.mLoadSoSuccess     // Catch: java.lang.Throwable -> L19
            if (r1 != 0) goto L63
            r1 = 31
            r2 = 0
            int r1 = com.ss.ttm.player.TTPlayerConfiger.getValue(r1, r2)     // Catch: java.lang.Throwable -> L19
            r3 = 1015(0x3f7, float:1.422E-42)
            com.ss.ttm.player.TTPlayer.setGlobalIntOptionForKey(r3, r1)     // Catch: java.lang.Throwable -> L19
            r1 = 32
            int r1 = com.ss.ttm.player.TTPlayerConfiger.getValue(r1, r2)     // Catch: java.lang.Throwable -> L19
            r3 = 1016(0x3f8, float:1.424E-42)
            com.ss.ttm.player.TTPlayer.setGlobalIntOptionForKey(r3, r1)     // Catch: java.lang.Throwable -> L19
            r1 = 44
            int r1 = com.ss.ttm.player.TTPlayerConfiger.getValue(r1, r2)     // Catch: java.lang.Throwable -> L19
            r3 = 1356(0x54c, float:1.9E-42)
            com.ss.ttm.player.TTPlayer.setGlobalIntOptionForKey(r3, r1)     // Catch: java.lang.Throwable -> L19
            r1 = 45
            int r1 = com.ss.ttm.player.TTPlayerConfiger.getValue(r1, r2)     // Catch: java.lang.Throwable -> L19
            r3 = 1357(0x54d, float:1.902E-42)
            com.ss.ttm.player.TTPlayer.setGlobalIntOptionForKey(r3, r1)     // Catch: java.lang.Throwable -> L19
            r1 = 46
            int r1 = com.ss.ttm.player.TTPlayerConfiger.getValue(r1, r2)     // Catch: java.lang.Throwable -> L19
            r2 = 1358(0x54e, float:1.903E-42)
            com.ss.ttm.player.TTPlayer.setGlobalIntOptionForKey(r2, r1)     // Catch: java.lang.Throwable -> L19
        L63:
            r1 = 1
            com.ss.ttm.player.TTPlayerRef.mLoadSoSuccess = r1     // Catch: java.lang.Throwable -> L19
            com.ss.ttm.player.TTPlayerRef r1 = new com.ss.ttm.player.TTPlayerRef     // Catch: java.lang.Throwable -> L19
            r1.<init>(r9)     // Catch: java.lang.Throwable -> L19
            r1.mClient = r8     // Catch: java.lang.Throwable -> L19
            com.ss.ttm.player.TTPlayer r8 = new com.ss.ttm.player.TTPlayer     // Catch: java.lang.Throwable -> L7f
            long r4 = r1.mId     // Catch: java.lang.Throwable -> L7f
            r2 = r8
            r3 = r9
            r6 = r10
            r7 = r11
            r2.<init>(r3, r4, r6, r7)     // Catch: java.lang.Throwable -> L7f
            r1.mPlayer = r8     // Catch: java.lang.Throwable -> L7f
            r8.setNotifyer(r1)     // Catch: java.lang.Throwable -> L7f
            monitor-exit(r0)
            return r1
        L7f:
            r8 = move-exception
            java.lang.StringBuffer r9 = new java.lang.StringBuffer     // Catch: java.lang.Throwable -> L19
            r9.<init>()     // Catch: java.lang.Throwable -> L19
            java.lang.String r10 = com.ss.ttm.player.TTPlayerLibraryLoader.getErrorInfo()     // Catch: java.lang.Throwable -> L8a
            goto L8f
        L8a:
            r10 = move-exception
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> L19
        L8f:
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L19
            r9.append(r8)     // Catch: java.lang.Throwable -> L19
            java.lang.String r8 = ",player:"
            r9.append(r8)     // Catch: java.lang.Throwable -> L19
            r9.append(r10)     // Catch: java.lang.Throwable -> L19
            java.lang.RuntimeException r8 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L19
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> L19
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L19
            throw r8     // Catch: java.lang.Throwable -> L19
        La8:
            java.lang.UnsatisfiedLinkError r8 = new java.lang.UnsatisfiedLinkError     // Catch: java.lang.Throwable -> L19
            java.lang.String r9 = com.ss.ttm.player.TTPlayerRef.mLoadErr     // Catch: java.lang.Throwable -> L19
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L19
            throw r8     // Catch: java.lang.Throwable -> L19
        Lb0:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttm.player.TTPlayerRef.create(com.ss.ttm.player.TTPlayerClient, android.content.Context, int, int):com.ss.ttm.player.TTPlayerRef");
    }

    public static void setGlobalIntOptionForKey(int i7, int i9) {
        if (i7 == 1015) {
            TTPlayerConfiger.setValue(31, i9);
        } else if (i7 != 1016) {
            switch (i7) {
                case 1356:
                    TTPlayerConfiger.setValue(44, i9);
                    break;
                case 1357:
                    TTPlayerConfiger.setValue(45, i9);
                    break;
                case 1358:
                    TTPlayerConfiger.setValue(46, i9);
                    break;
                case MediaPlayer.MEDIA_PLAYER_OPTION_GS_AUDIOTRACK_POOL_SIZE /* 1359 */:
                    TTPlayerConfiger.setValue(47, i9);
                    break;
            }
        } else {
            TTPlayerConfiger.setValue(32, i9);
        }
        if (mLoadSoSuccess) {
            TTPlayer.setGlobalIntOptionForKey(i7, i9);
        }
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void close() {
        this.mPlayer.close();
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public Context getContext() {
        return this.mContext;
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public double getDoubleOption(int i7, double d9) {
        return this.mPlayer.getDoubleOption(i7, d9);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public float getFloatOption(int i7, float f5) {
        return this.mPlayer.getFloatOption(i7, f5);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public int getIntOption(int i7, int i9) {
        return this.mPlayer.getIntOption(i7, i9);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public int getLifeId() {
        return this.mPlayer.getIntOption(35, -1);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public long getLongOption(int i7, long j) {
        return this.mPlayer.getLongOption(i7, j);
    }

    public long getNativeObject() {
        return this.mPlayer.getNativePlayer();
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public Object getObjectOption(int i7) {
        return this.mPlayer.getObjectValue(i7);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public String getStringOption(int i7) {
        return this.mPlayer.getStringOption(i7);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public String getSubtitleContent(int i7) {
        return this.mPlayer.getSubtitleContent(i7);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public MediaPlayer.TrackInfo[] getTrackInfo() {
        return this.mPlayer.getTrackInfo();
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public int getType() {
        return 1;
    }

    @Override // com.ss.ttm.player.IPlayerNotifyer
    public void handleErrorNotify(long j, int i7, int i9, String str) {
        this.mClient.onPlayLogInfo(i7, i9, str);
    }

    @Override // com.ss.ttm.player.IPlayerNotifyer
    public void handlePlayerNotify(long j, int i7, int i9, int i10, String str) {
        this.mClient.onPlayerNotify(i7, i9, i10, str);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public boolean isValid() {
        return this.mPlayer != null;
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void mouseEvent(int i7, int i9, int i10) {
        this.mPlayer.mouseEvent(i7, i9, i10);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void pause() {
        this.mPlayer.pause();
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void prepare() {
        this.mPlayer.prepare();
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void prevClose() {
        this.mPlayer.prevClose();
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void release() {
        TTPlayer tTPlayer = this.mPlayer;
        this.mPlayer = null;
        String str = TAG;
        AVLogger.d(str, "release native player start");
        tTPlayer.release();
        AVLogger.d(str, "release native player end");
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void reset() {
        this.mPlayer.reset();
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void rotateCamera(float f5, float f10) {
        this.mPlayer.rotateCamera(f5, f10);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void seekTo(int i7) {
        this.mPlayer.seekTo(i7);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setABRStrategy(ABRStrategy aBRStrategy) {
        this.mPlayer.setABRStrategy(aBRStrategy);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setAIBarrageInfo(MaskInfo maskInfo) {
        this.mPlayer.setAIBarrageInfo(maskInfo);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setAudioProcessor(AudioProcessor audioProcessor) {
        this.mPlayer.setAudioProcessor(audioProcessor);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setCacheFile(String str, int i7) {
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setDataSource(String str) {
        this.mPlayer.setDataSource(str);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setDataSourceFd(int i7) {
        this.mPlayer.setDataSourceFd(i7);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public int setDoubleOption(int i7, double d9) {
        return this.mPlayer.setDoubleOption(i7, d9);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public int setFloatOption(int i7, float f5) {
        return this.mPlayer.setFloatOption(i7, f5);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public int setFloatOptionArray(int[] iArr, float[] fArr) {
        return this.mPlayer.setFloatOptionArray(iArr, fArr);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setFrameMetadataListener(FrameMetadataListener frameMetadataListener) {
        this.mPlayer.setFrameMetadataListener(frameMetadataListener);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public int setIntOption(int i7, int i9) {
        try {
            return this.mPlayer.setIntOption(i7, i9);
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public int setIntOptionArray(int[] iArr, int[] iArr2) {
        return this.mPlayer.setIntOptionArray(iArr, iArr2);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setLoadControl(LoadControl loadControl) {
        this.mPlayer.setLoadControl(loadControl);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public int setLongOption(int i7, long j) {
        return this.mPlayer.setLongOption(i7, j);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public int setLongOptionArray(int[] iArr, long[] jArr) {
        return this.mPlayer.setLongOptionArray(iArr, jArr);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setLooping(int i7) {
        this.mPlayer.setLooping(i7);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setMaskInfo(MaskInfo maskInfo) {
        this.mPlayer.setMaskInfo(maskInfo);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setMediaTransport(MediaTransport mediaTransport) {
        this.mPlayer.setMediaTransport(mediaTransport);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setNotifyState(long j) {
        this.mPlayer.setNotifyerState(j);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setOnImageAvailableListener(ImageReader.OnImageAvailableListener onImageAvailableListener, Handler handler) {
        this.mPlayer.setOnImageAvailableListener(onImageAvailableListener, handler);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setOnScreenshotListener(MediaPlayer.OnScreenshotListener onScreenshotListener) {
        this.mPlayer.setOnScreenshotListener(onScreenshotListener);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setStrategyParamsTransport(StrategyParamsTransport strategyParamsTransport) {
        this.mPlayer.setStrategyParamsTransport(strategyParamsTransport);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public int setStringOption(int i7, String str) {
        return this.mPlayer.setStringOption(i7, str);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public int setStringOptionArray(int[] iArr, String[] strArr) {
        return this.mPlayer.setStringOptionArray(iArr, strArr);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setSubInfo(SubInfo subInfo) {
        this.mPlayer.setSubInfo(subInfo);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setSurface(Surface surface) {
        this.mPlayer.setVideoSurface(surface);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setSurfaceTimeOut(Surface surface, int i7) {
        this.mPlayer.setVideoSurfaceTimeOut(surface, i7);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setTraitObject(int i7, TraitObject traitObject) {
        this.mPlayer.setTraitObject(i7, traitObject);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setVolume(float f5, float f10) {
        this.mPlayer.setVolume(f5, f10);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setupMediaCodec() {
        this.mPlayer.setupMediaCodec();
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void start() {
        this.mPlayer.start();
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void stop() {
        this.mPlayer.stop();
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void switchStream(int i7, int i9) {
        this.mPlayer.switchStream(i7, i9);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void takeScreenshot() {
        this.mPlayer.takeScreenshot();
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void seekTo(int i7, int i9) {
        this.mPlayer.seekTo(i7, i9);
    }

    @Override // com.ss.ttm.player.ITTPlayerRef
    public void setDataSource(IMediaDataSource iMediaDataSource) {
        this.mPlayer.setDataSource(iMediaDataSource);
    }
}
