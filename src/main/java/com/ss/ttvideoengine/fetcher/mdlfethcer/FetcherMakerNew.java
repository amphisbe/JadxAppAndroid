package com.ss.ttvideoengine.fetcher.mdlfethcer;

import Z1.a;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.mediakit.fetcher.AVMDLNewFetcherMakerInterface;
import com.ss.mediakit.fetcher.AVMDLURLFetcherInterface;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class FetcherMakerNew implements AVMDLNewFetcherMakerInterface {
    private static final String TAG = "FetcherMakerNew";
    private static FetcherMakerNew mInst;
    private static final List<WeakReference<MDLFetcherListener>> sFetcherListenerList = new ArrayList();

    private FetcherMakerNew() {
    }

    public static FetcherMakerNew getInstance() {
        if (mInst == null) {
            synchronized (FetcherMakerNew.class) {
                try {
                    if (mInst == null) {
                        mInst = new FetcherMakerNew();
                    }
                } finally {
                }
            }
        }
        return mInst;
    }

    @Nullable
    private static synchronized MDLFetcherListener getMDLFetchListener(String str) {
        Iterator<WeakReference<MDLFetcherListener>> it = sFetcherListenerList.iterator();
        while (it.hasNext()) {
            MDLFetcherListener mDLFetcherListener = it.next().get();
            if (mDLFetcherListener != null && TextUtils.equals(str, mDLFetcherListener.getId())) {
                return mDLFetcherListener;
            }
        }
        return null;
    }

    public static synchronized void removeListener(MDLFetcherListener mDLFetcherListener) {
        if (mDLFetcherListener == null) {
            TTVideoEngineLog.i(TAG, "removeListener fetcherListener is null");
            return;
        }
        TTVideoEngineLog.i(TAG, "removeListener " + mDLFetcherListener);
        Iterator<WeakReference<MDLFetcherListener>> it = sFetcherListenerList.iterator();
        while (it.hasNext()) {
            WeakReference<MDLFetcherListener> next = it.next();
            if (next == null || next.get() == null) {
                it.remove();
            } else if (next.get() == mDLFetcherListener) {
                it.remove();
            }
        }
    }

    public static synchronized void storeListener(MDLFetcherListener mDLFetcherListener) {
        if (mDLFetcherListener == null) {
            TTVideoEngineLog.i(TAG, "storeListener fetcherListener is null");
            return;
        }
        TTVideoEngineLog.i(TAG, "storeListener " + mDLFetcherListener);
        sFetcherListenerList.add(new WeakReference<>(mDLFetcherListener));
    }

    @Override // com.ss.mediakit.fetcher.AVMDLNewFetcherMakerInterface
    public AVMDLURLFetcherInterface getFetcher(String str, String str2, String str3, String str4) {
        e.C(a.q("getFetcher rawKey ", str, ", fileKey ", str2, ", engineId "), str4, TAG);
        MDLFetcherListener mDLFetchListener = getMDLFetchListener(str4);
        if (mDLFetchListener == null) {
            TTVideoEngineLog.e(TAG, "getFetcher MDLFetcherListener is null");
            return null;
        }
        MDLFetcherNew mDLFetcherNew = new MDLFetcherNew(mDLFetchListener);
        TTVideoEngineLog.i(TAG, "return fetcher to mdl " + mDLFetcherNew);
        return mDLFetcherNew;
    }
}
