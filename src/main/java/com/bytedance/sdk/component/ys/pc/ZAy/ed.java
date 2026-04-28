package com.bytedance.sdk.component.ys.pc.ZAy;

import com.ss.ttvideoengine.DataLoaderHelper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    private static final TimeUnit ZAy = TimeUnit.SECONDS;

    public static ExecutorService ZAy() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 2, 30L, ZAy, new LinkedBlockingQueue(), new ZAy(DataLoaderHelper.PRELOAD_DEFAULT_SCENE));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }
}
