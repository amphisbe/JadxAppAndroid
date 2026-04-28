package com.vungle.ads.internal.network;

import com.ss.texturerender.TextureRenderKeys;
import java.io.IOException;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0017\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/vungle/ads/internal/network/Call;", "T", "", "Lcom/vungle/ads/internal/network/Response;", "execute", "()Lcom/vungle/ads/internal/network/Response;", "Lcom/vungle/ads/internal/network/Callback;", TextureRenderKeys.KEY_IS_CALLBACK, "LJ9/A;", "enqueue", "(Lcom/vungle/ads/internal/network/Callback;)V", "cancel", "()V", "", "isCanceled", "()Z", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface Call<T> {
    void cancel();

    void enqueue(Callback<T> callback);

    Response<T> execute() throws IOException;

    boolean isCanceled();
}
