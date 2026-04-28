package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class DataSpec {
    public static final int FLAG_ALLOW_CACHING_UNKNOWN_LENGTH = 2;
    public static final int FLAG_ALLOW_GZIP = 1;
    public final long absoluteStreamPosition;
    public final int flags;

    @Nullable
    public final String key;
    public final long length;
    public final long position;

    @Nullable
    public final byte[] postBody;
    public final Uri uri;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    public DataSpec(Uri uri) {
        this(uri, 0);
    }

    public boolean isFlagSet(int i7) {
        return (this.flags & i7) == i7;
    }

    public DataSpec subrange(long j) {
        long j9 = this.length;
        return subrange(j, j9 != -1 ? j9 - j : -1L);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("DataSpec[");
        sb2.append(this.uri);
        sb2.append(", ");
        sb2.append(Arrays.toString(this.postBody));
        sb2.append(", ");
        sb2.append(this.absoluteStreamPosition);
        sb2.append(", ");
        sb2.append(this.position);
        sb2.append(", ");
        sb2.append(this.length);
        sb2.append(", ");
        sb2.append(this.key);
        sb2.append(", ");
        return AbstractC3879d.p(sb2, this.flags, "]");
    }

    public DataSpec withUri(Uri uri) {
        return new DataSpec(uri, this.postBody, this.absoluteStreamPosition, this.position, this.length, this.key, this.flags);
    }

    public DataSpec(Uri uri, int i7) {
        this(uri, 0L, -1L, null, i7);
    }

    public DataSpec subrange(long j, long j9) {
        return (j == 0 && this.length == j9) ? this : new DataSpec(this.uri, this.postBody, this.absoluteStreamPosition + j, this.position + j, j9, this.key, this.flags);
    }

    public DataSpec(Uri uri, long j, long j9, @Nullable String str) {
        this(uri, j, j, j9, str, 0);
    }

    public DataSpec(Uri uri, long j, long j9, @Nullable String str, int i7) {
        this(uri, j, j, j9, str, i7);
    }

    public DataSpec(Uri uri, long j, long j9, long j10, @Nullable String str, int i7) {
        this(uri, null, j, j9, j10, str, i7);
    }

    public DataSpec(Uri uri, @Nullable byte[] bArr, long j, long j9, long j10, @Nullable String str, int i7) {
        Assertions.checkArgument(j >= 0);
        Assertions.checkArgument(j9 >= 0);
        Assertions.checkArgument(j10 > 0 || j10 == -1);
        this.uri = uri;
        this.postBody = bArr;
        this.absoluteStreamPosition = j;
        this.position = j9;
        this.length = j10;
        this.key = str;
        this.flags = i7;
    }
}
