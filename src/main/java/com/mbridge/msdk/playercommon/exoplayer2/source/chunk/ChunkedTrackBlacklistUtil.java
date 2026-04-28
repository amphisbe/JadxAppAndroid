package com.mbridge.msdk.playercommon.exoplayer2.source.chunk;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.HttpDataSource;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class ChunkedTrackBlacklistUtil {
    public static final long DEFAULT_TRACK_BLACKLIST_MS = 60000;
    private static final String TAG = "ChunkedTrackBlacklist";

    private ChunkedTrackBlacklistUtil() {
    }

    public static boolean maybeBlacklistTrack(TrackSelection trackSelection, int i7, Exception exc) {
        return maybeBlacklistTrack(trackSelection, i7, exc, 60000L);
    }

    public static boolean shouldBlacklist(Exception exc) {
        if (!(exc instanceof HttpDataSource.InvalidResponseCodeException)) {
            return false;
        }
        int i7 = ((HttpDataSource.InvalidResponseCodeException) exc).responseCode;
        return i7 == 404 || i7 == 410;
    }

    public static boolean maybeBlacklistTrack(TrackSelection trackSelection, int i7, Exception exc, long j) {
        if (!shouldBlacklist(exc)) {
            return false;
        }
        boolean zBlacklist = trackSelection.blacklist(i7, j);
        int i9 = ((HttpDataSource.InvalidResponseCodeException) exc).responseCode;
        if (zBlacklist) {
            Log.w(TAG, "Blacklisted: duration=" + j + ", responseCode=" + i9 + ", format=" + trackSelection.getFormat(i7));
        } else {
            StringBuilder sbQ = AbstractC3879d.q(i9, "Blacklisting failed (cannot blacklist last enabled track): responseCode=", ", format=");
            sbQ.append(trackSelection.getFormat(i7));
            Log.w(TAG, sbQ.toString());
        }
        return zBlacklist;
    }
}
