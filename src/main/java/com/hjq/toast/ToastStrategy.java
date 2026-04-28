package com.hjq.toast;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import com.hjq.toast.config.IToast;
import com.hjq.toast.config.IToastStrategy;
import com.hjq.toast.config.IToastStyle;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public class ToastStrategy implements IToastStrategy {
    private static final int DEFAULT_DELAY_TIMEOUT = 200;
    private static final Handler HANDLER = new Handler(Looper.getMainLooper());
    public static final int SHOW_STRATEGY_TYPE_IMMEDIATELY = 0;
    public static final int SHOW_STRATEGY_TYPE_QUEUE = 1;
    private Application mApplication;
    private final Object mCancelMessageToken;
    private volatile long mLastShowToastMillis;
    private final Object mShowMessageToken;
    private final int mShowStrategyType;
    private WeakReference<IToast> mToastReference;

    public class CancelToastRunnable implements Runnable {
        private CancelToastRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IToast iToast = ToastStrategy.this.mToastReference != null ? (IToast) ToastStrategy.this.mToastReference.get() : null;
            if (iToast == null) {
                return;
            }
            iToast.cancel();
        }
    }

    public class ShowToastRunnable implements Runnable {
        private final ToastParams mToastParams;

        @Override // java.lang.Runnable
        public void run() {
            IToast iToast = ToastStrategy.this.mToastReference != null ? (IToast) ToastStrategy.this.mToastReference.get() : null;
            if (iToast != null) {
                iToast.cancel();
            }
            IToast iToastCreateToast = ToastStrategy.this.createToast(this.mToastParams);
            ToastStrategy.this.mToastReference = new WeakReference(iToastCreateToast);
            iToastCreateToast.setDuration(this.mToastParams.duration);
            iToastCreateToast.setText(this.mToastParams.text);
            iToastCreateToast.show();
        }

        private ShowToastRunnable(ToastParams toastParams) {
            this.mToastParams = toastParams;
        }
    }

    public ToastStrategy() {
        this(0);
    }

    @SuppressLint({"PrivateApi"})
    public boolean areNotificationsEnabled(Context context) {
        return ((NotificationManager) context.getSystemService(NotificationManager.class)).areNotificationsEnabled();
    }

    @Override // com.hjq.toast.config.IToastStrategy
    public void cancelToast() {
        Handler handler = HANDLER;
        handler.removeCallbacksAndMessages(this.mCancelMessageToken);
        handler.postAtTime(new CancelToastRunnable(), this.mCancelMessageToken, SystemClock.uptimeMillis());
    }

    @Override // com.hjq.toast.config.IToastStrategy
    public IToast createToast(ToastParams toastParams) {
        Activity foregroundActivity = getForegroundActivity();
        IToast globalToast = Settings.canDrawOverlays(this.mApplication) ? new GlobalToast(this.mApplication) : (toastParams.crossPageShow || !isActivityAvailable(foregroundActivity)) ? (Build.VERSION.SDK_INT >= 29 || areNotificationsEnabled(this.mApplication)) ? new SystemToast(this.mApplication) : new NotificationToast(this.mApplication) : new ActivityToast(foregroundActivity);
        if (isSupportToastStyle(globalToast) || !onlyShowSystemToastStyle()) {
            diyToastStyle(globalToast, toastParams.style);
        }
        return globalToast;
    }

    public void diyToastStyle(IToast iToast, IToastStyle<?> iToastStyle) {
        iToast.setView(iToastStyle.createView(this.mApplication));
        iToast.setGravity(iToastStyle.getGravity(), iToastStyle.getXOffset(), iToastStyle.getYOffset());
        iToast.setMargin(iToastStyle.getHorizontalMargin(), iToastStyle.getVerticalMargin());
    }

    public int generateToastWaitMillis(ToastParams toastParams) {
        int i7 = toastParams.duration;
        if (i7 == 0) {
            return 1000;
        }
        return i7 == 1 ? 1500 : 0;
    }

    public Activity getForegroundActivity() {
        return ActivityStack.getInstance().getForegroundActivity();
    }

    public boolean isActivityAvailable(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return false;
        }
        return !activity.isDestroyed();
    }

    @SuppressLint({"PrivateApi"})
    public boolean isChangeEnabledCompat(long j) {
        if (Build.VERSION.SDK_INT < 30) {
            return true;
        }
        try {
            Method method = Class.forName("android.app.compat.CompatChanges").getMethod("isChangeEnabled", Long.TYPE);
            method.setAccessible(true);
            return Boolean.parseBoolean(String.valueOf(method.invoke(null, Long.valueOf(j))));
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public boolean isSupportToastStyle(IToast iToast) {
        return (iToast instanceof CustomToast) || Build.VERSION.SDK_INT < 30 || this.mApplication.getApplicationInfo().targetSdkVersion < 30;
    }

    public boolean onlyShowSystemToastStyle() {
        return isChangeEnabledCompat(147798919L);
    }

    @Override // com.hjq.toast.config.IToastStrategy
    public void registerStrategy(Application application) {
        this.mApplication = application;
    }

    @Override // com.hjq.toast.config.IToastStrategy
    public void showToast(ToastParams toastParams) {
        int i7 = this.mShowStrategyType;
        if (i7 == 0) {
            Handler handler = HANDLER;
            handler.removeCallbacksAndMessages(this.mShowMessageToken);
            handler.postAtTime(new ShowToastRunnable(toastParams), this.mShowMessageToken, SystemClock.uptimeMillis() + toastParams.delayMillis + ((long) (toastParams.crossPageShow ? 0 : 200)));
        } else {
            if (i7 != 1) {
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis() + toastParams.delayMillis + ((long) (toastParams.crossPageShow ? 0 : 200));
            long jGenerateToastWaitMillis = generateToastWaitMillis(toastParams);
            if (jUptimeMillis < this.mLastShowToastMillis + jGenerateToastWaitMillis) {
                jUptimeMillis = this.mLastShowToastMillis + jGenerateToastWaitMillis;
            }
            HANDLER.postAtTime(new ShowToastRunnable(toastParams), this.mShowMessageToken, jUptimeMillis);
            this.mLastShowToastMillis = jUptimeMillis;
        }
    }

    public ToastStrategy(int i7) {
        this.mShowMessageToken = new Object();
        this.mCancelMessageToken = new Object();
        this.mShowStrategyType = i7;
        if (i7 != 0 && i7 != 1) {
            throw new IllegalArgumentException("Please don't pass non-existent toast show strategy");
        }
    }
}
