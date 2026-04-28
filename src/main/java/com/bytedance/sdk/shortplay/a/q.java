package com.bytedance.sdk.shortplay.a;

import android.text.TextUtils;
import android.util.LruCache;
import androidx.annotation.Nullable;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.utils.Error;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final CopyOnWriteArrayList<i> f18984a = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private static volatile LruCache<String, TTVideoEngine> f18985b;

    private static LruCache<String, TTVideoEngine> a() {
        if (f18985b == null) {
            synchronized (q.class) {
                try {
                    if (f18985b == null) {
                        f18985b = new LruCache<String, TTVideoEngine>(b()) { // from class: com.bytedance.sdk.shortplay.a.q.1
                            @Override // android.util.LruCache
                            public final /* synthetic */ void entryRemoved(boolean z3, String str, TTVideoEngine tTVideoEngine, TTVideoEngine tTVideoEngine2) {
                                TTVideoEngine tTVideoEngine3 = tTVideoEngine;
                                super.entryRemoved(z3, str, tTVideoEngine3, tTVideoEngine2);
                                if (!z3 || tTVideoEngine3 == null) {
                                    return;
                                }
                                tTVideoEngine3.releaseAsync();
                            }
                        };
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f18985b;
    }

    private static int b() {
        int iA = com.bytedance.sdk.shortplay.a.d.a.a("playing_preload_next_count", 1);
        if (iA < 0 || iA > 5) {
            return 1;
        }
        return iA;
    }

    public static TTVideoEngine a(i iVar) {
        return a().remove(iVar.f18879b.vid);
    }

    public static void b(i iVar) {
        int i7;
        int iB;
        CopyOnWriteArrayList<i> copyOnWriteArrayList = f18984a;
        int iIndexOf = copyOnWriteArrayList.indexOf(iVar);
        if (iIndexOf < 0 || (i7 = iIndexOf + 1) < 0 || i7 >= copyOnWriteArrayList.size() || (iB = b()) == 0) {
            return;
        }
        int i9 = 0;
        while (true) {
            CopyOnWriteArrayList<i> copyOnWriteArrayList2 = f18984a;
            if (i7 >= copyOnWriteArrayList2.size() || i9 >= iB) {
                return;
            }
            a(copyOnWriteArrayList2.get(i7), null);
            i7++;
            i9++;
        }
    }

    public static void a(final i iVar, final PSSDK.ActionResultListener actionResultListener) {
        TTVideoEngine tTVideoEngineA;
        if (iVar == null || TextUtils.isEmpty(iVar.f18879b.vid) || a().get(iVar.f18879b.vid) != null || (tTVideoEngineA = s.a(l.a(), iVar, true)) == null) {
            return;
        }
        tTVideoEngineA.setVideoEngineCallback(new VideoEngineCallback() { // from class: com.bytedance.sdk.shortplay.a.q.2
            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onError(Error error) {
                PSSDK.ActionResultListener actionResultListener2 = actionResultListener;
                if (actionResultListener2 != null) {
                    actionResultListener2.onFail(new PSSDK.ErrorInfo(error.code, error.description));
                }
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onPrepare(TTVideoEngine tTVideoEngine) {
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onPrepared(TTVideoEngine tTVideoEngine) {
                PSSDK.ActionResultListener actionResultListener2 = actionResultListener;
                if (actionResultListener2 != null) {
                    actionResultListener2.onSuccess();
                }
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onReadyForDisplay(TTVideoEngine tTVideoEngine) {
            }
        });
        tTVideoEngineA.prepare();
        a().put(iVar.f18879b.vid, tTVideoEngineA);
    }

    public static void a(List<i> list) {
        CopyOnWriteArrayList<i> copyOnWriteArrayList = f18984a;
        copyOnWriteArrayList.clear();
        copyOnWriteArrayList.addAll(list);
    }
}
