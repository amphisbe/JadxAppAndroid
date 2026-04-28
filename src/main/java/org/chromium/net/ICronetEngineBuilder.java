package org.chromium.net;

import java.util.Date;
import java.util.Set;
import org.chromium.net.CronetEngine;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ICronetEngineBuilder {
    public abstract ICronetEngineBuilder addPublicKeyPins(String str, Set<byte[]> set, boolean z3, Date date);

    public abstract ICronetEngineBuilder addQuicHint(String str, int i7, int i9);

    public abstract ExperimentalCronetEngine build();

    public ICronetEngineBuilder enableBrotli(boolean z3) {
        return this;
    }

    public abstract ICronetEngineBuilder enableHttp2(boolean z3);

    public abstract ICronetEngineBuilder enableHttpCache(int i7, long j);

    public ICronetEngineBuilder enableNetworkQualityEstimator(boolean z3) {
        return this;
    }

    public abstract ICronetEngineBuilder enablePublicKeyPinningBypassForLocalTrustAnchors(boolean z3);

    public abstract ICronetEngineBuilder enableQuic(boolean z3);

    public abstract ICronetEngineBuilder enableSdch(boolean z3);

    public abstract String getDefaultUserAgent();

    public abstract ICronetEngineBuilder setExperimentalOptions(String str);

    public abstract ICronetEngineBuilder setLibraryLoader(CronetEngine.Builder.LibraryLoader libraryLoader);

    public abstract ICronetEngineBuilder setStoragePath(String str);

    public ICronetEngineBuilder setThreadPriority(int i7) {
        return this;
    }

    public abstract ICronetEngineBuilder setUserAgent(String str);
}
