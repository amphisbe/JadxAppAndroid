package com.example.shortsky.modules.drama.custom;

import androidx.core.app.NotificationCompat;
import com.applovin.sdk.AppLovinMediationProvider;
import com.example.shortsky.model.UnlockModel;
import com.ss.texturerender.TextureRenderKeys;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\bH&¢\u0006\u0004\b\r\u0010\u000bJ\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0002H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0017H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0002H&¢\u0006\u0004\b\u001f\u0010\u0007J\u001f\u0010\"\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\bH&¢\u0006\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/example/shortsky/modules/drama/custom/CustomOverlayChangeListener;", "", "", NotificationCompat.CATEGORY_PROGRESS, AppLovinMediationProvider.MAX, "LJ9/A;", "onProgressChanged", "(II)V", "", "resolutionStr", "onResolutionChanged", "(Ljava/lang/String;)V", "speedStr", "onSpeedChanged", "Lcom/example/shortsky/model/UnlockModel;", "unlockModel", "showLockView", "(Lcom/example/shortsky/model/UnlockModel;)V", "hideLockView", "()V", "playbackState", "onVideoPlayStateChanged", "(I)V", "", "isImmersive", "immersiveMode", "(Z)V", "getImmersiveMode", "()Z", TextureRenderKeys.KEY_IS_INDEX, "total", "updateTotalText", "isShow", "errorMsg", "showOrHideErrorView", "(ZLjava/lang/String;)V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface CustomOverlayChangeListener {
    boolean getImmersiveMode();

    void hideLockView();

    void immersiveMode(boolean isImmersive);

    void onProgressChanged(int progress, int max);

    void onResolutionChanged(String resolutionStr);

    void onSpeedChanged(String speedStr);

    void onVideoPlayStateChanged(int playbackState);

    void showLockView(UnlockModel unlockModel);

    void showOrHideErrorView(boolean isShow, String errorMsg);

    void updateTotalText(int index, int total);
}
