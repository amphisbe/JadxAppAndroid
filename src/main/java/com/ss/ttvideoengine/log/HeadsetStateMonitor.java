package com.ss.ttvideoengine.log;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttvideoengine.EngineGlobalConfig;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.ss.ttvideoengine.utils.TTVideoEngineUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class HeadsetStateMonitor {
    private static final int MASK_WIRED = 1;
    private static final int MASK_WIRELESS = 2;
    private static final int STATE_NOTHING_CONNECTED = 0;
    private static final int STATE_UNINITIALIZED = 65280;
    private static final String TAG = "HeadsetStateMonitor";
    private static HeadsetStateMonitor sInstance;
    private final Context mContext;
    private HeadsetReceiver mHeadsetReceiver;
    private volatile boolean mIsStarted;
    private final List<HeadsetStateChangedListener> mChangeListener = new ArrayList();
    private volatile int mHeadsetState = STATE_UNINITIALIZED;
    private final Handler mHandler = new Handler(Looper.getMainLooper());

    public class HeadsetReceiver extends BroadcastReceiver {
        private HeadsetReceiver() {
        }

        private /* synthetic */ void lambda$onReceive$0() {
            HeadsetStateMonitor.this.onConnected(1);
        }

        private /* synthetic */ void lambda$onReceive$1() {
            HeadsetStateMonitor.this.onDisconnected(1);
        }

        private /* synthetic */ void lambda$onReceive$2() {
            HeadsetStateMonitor.this.onConnected(2);
        }

        private /* synthetic */ void lambda$onReceive$3() {
            HeadsetStateMonitor.this.onDisconnected(2);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
        }
    }

    public interface HeadsetStateChangedListener {
        void onHeadsetStateChanged(boolean z3, boolean z7);
    }

    private HeadsetStateMonitor(Context context) {
        this.mContext = context.getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: addListenerInternal, reason: merged with bridge method [inline-methods] */
    public void lambda$addStateChangedListener$1(HeadsetStateChangedListener headsetStateChangedListener) {
        if (headsetStateChangedListener != null && !this.mChangeListener.contains(headsetStateChangedListener)) {
            this.mChangeListener.add(headsetStateChangedListener);
        }
        TTVideoEngineLog.d(TAG, "listener: " + this.mChangeListener.size());
    }

    private int getHeadsetState(Context context) {
        if (TTVideoEngineUtils.isFlagOn(EngineGlobalConfig.getInstance().getEngineOptimizeFlag(), 4L) && !this.mIsStarted) {
            return 1;
        }
        try {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager == null) {
                TTVideoEngineLog.e(TAG, "AudioManager is null");
                return STATE_UNINITIALIZED;
            }
            int i7 = 0;
            for (AudioDeviceInfo audioDeviceInfo : audioManager.getDevices(2)) {
                if (audioDeviceInfo.getType() == 3 || audioDeviceInfo.getType() == 4) {
                    i7 |= 1;
                    TTVideoEngineLog.d(TAG, "wired device: " + ((Object) audioDeviceInfo.getProductName()));
                }
                if (audioDeviceInfo.getType() == 8 || audioDeviceInfo.getType() == 7) {
                    i7 |= 2;
                    TTVideoEngineLog.d(TAG, "bluetooth device: " + ((Object) audioDeviceInfo.getProductName()));
                }
            }
            return i7;
        } catch (Throwable th) {
            th.printStackTrace();
            return STATE_UNINITIALIZED;
        }
    }

    public static HeadsetStateMonitor getInstance(Context context) {
        if (sInstance == null) {
            synchronized (HeadsetStateMonitor.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new HeadsetStateMonitor(context);
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    private /* synthetic */ void lambda$start$0() {
        this.mHeadsetState = getHeadsetState(this.mContext);
    }

    private void notifyStateChanged(boolean z3) {
        if (this.mChangeListener.isEmpty()) {
            return;
        }
        for (int i7 = 0; i7 < this.mChangeListener.size(); i7++) {
            try {
                HeadsetStateChangedListener headsetStateChangedListener = this.mChangeListener.get(i7);
                if (headsetStateChangedListener != null) {
                    headsetStateChangedListener.onHeadsetStateChanged(isWiredConnected() || isWirelessConnected(), z3);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onConnected(int i7) {
        e.p(i7, "onConnected, ", TAG);
        if (this.mHeadsetState == STATE_UNINITIALIZED) {
            this.mHeadsetState = getHeadsetState(this.mContext);
        }
        int i9 = this.mHeadsetState | i7;
        if (i9 == this.mHeadsetState) {
            return;
        }
        this.mHeadsetState = i9;
        notifyStateChanged(i7 == 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDisconnected(int i7) {
        TTVideoEngineLog.d(TAG, "onDisconnected");
        if (this.mHeadsetState == STATE_UNINITIALIZED) {
            this.mHeadsetState = getHeadsetState(this.mContext);
        }
        int i9 = (~i7) & this.mHeadsetState;
        if (i9 == this.mHeadsetState) {
            return;
        }
        this.mHeadsetState = i9;
        notifyStateChanged(isWirelessConnected());
    }

    private void registerBroadcastReceiver(Context context) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: removeListenerInternal, reason: merged with bridge method [inline-methods] */
    public void lambda$removeStateChangedListener$2(HeadsetStateChangedListener headsetStateChangedListener) {
        if (headsetStateChangedListener != null) {
            this.mChangeListener.remove(headsetStateChangedListener);
        }
        TTVideoEngineLog.d(TAG, "listener: " + this.mChangeListener.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void runOnThread(Handler handler, Runnable runnable) {
        if (Looper.myLooper() == handler.getLooper()) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }

    private void unregisterBroadcastReceiver(Context context) {
    }

    public void addStateChangedListener(HeadsetStateChangedListener headsetStateChangedListener) {
    }

    public boolean isWiredConnected() {
        return false;
    }

    public boolean isWirelessConnected() {
        return false;
    }

    public void removeStateChangedListener(HeadsetStateChangedListener headsetStateChangedListener) {
    }

    public void start() {
    }

    public void stop() {
    }
}
