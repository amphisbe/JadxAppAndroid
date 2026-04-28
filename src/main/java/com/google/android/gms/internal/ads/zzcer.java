package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.download.Command;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.SequenceInputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
final class zzcer extends zzgc implements zzhe {
    private static final Pattern zza = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");
    private final int zzb;
    private final int zzc;
    private final String zzd;
    private final zzhd zze;
    private zzgo zzf;
    private HttpURLConnection zzg;
    private final Queue zzh;
    private InputStream zzi;
    private boolean zzj;
    private int zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private final long zzq;
    private final long zzr;

    public zzcer(String str, zzhj zzhjVar, int i7, int i9, long j, long j9) {
        super(true);
        zzdd.zzc(str);
        this.zzd = str;
        this.zze = new zzhd();
        this.zzb = i7;
        this.zzc = i9;
        this.zzh = new ArrayDeque();
        this.zzq = j;
        this.zzr = j9;
        if (zzhjVar != null) {
            zzf(zzhjVar);
        }
    }

    private final void zzl() {
        while (true) {
            Queue queue = this.zzh;
            if (queue.isEmpty()) {
                this.zzg = null;
                return;
            }
            try {
                ((HttpURLConnection) queue.remove()).disconnect();
            } catch (Exception e2) {
                int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzh("Unexpected error while disconnecting", e2);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzl
    public final int zza(byte[] bArr, int i7, int i9) throws zzha {
        if (i9 == 0) {
            return 0;
        }
        try {
            long j = this.zzl;
            long j9 = this.zzm;
            if (j - j9 == 0) {
                return -1;
            }
            long j10 = this.zzn + j9;
            long j11 = i9;
            long j12 = j10 + j11 + this.zzr;
            long j13 = this.zzp;
            long j14 = j13 + 1;
            if (j12 > j14) {
                long j15 = this.zzo;
                if (j13 < j15) {
                    long jMin = Math.min(j15, Math.max(((this.zzq + j14) - r3) - 1, (-1) + j14 + j11));
                    zzk(j14, jMin, 2);
                    this.zzp = jMin;
                    j13 = jMin;
                }
            }
            int i10 = this.zzi.read(bArr, i7, (int) Math.min(j11, ((j13 + 1) - this.zzn) - this.zzm));
            if (i10 == -1) {
                throw new EOFException();
            }
            this.zzm += (long) i10;
            zzg(i10);
            return i10;
        } catch (IOException e2) {
            throw new zzha(e2, this.zzf, 2000, 2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgj
    public final long zzb(zzgo zzgoVar) throws zzha {
        this.zzf = zzgoVar;
        this.zzm = 0L;
        long j = zzgoVar.zze;
        long j9 = zzgoVar.zzf;
        long jMin = j9 == -1 ? this.zzq : Math.min(this.zzq, j9);
        this.zzn = j;
        HttpURLConnection httpURLConnectionZzk = zzk(j, (jMin + j) - 1, 1);
        this.zzg = httpURLConnectionZzk;
        String headerField = httpURLConnectionZzk.getHeaderField("Content-Range");
        if (!TextUtils.isEmpty(headerField)) {
            Matcher matcher = zza.matcher(headerField);
            if (matcher.find()) {
                try {
                    Long.parseLong(matcher.group(1));
                    long j10 = Long.parseLong(matcher.group(2));
                    long j11 = Long.parseLong(matcher.group(3));
                    long j12 = zzgoVar.zzf;
                    if (j12 != -1) {
                        this.zzl = j12;
                        this.zzo = Math.max(j10, (this.zzn + j12) - 1);
                    } else {
                        this.zzl = j11 - this.zzn;
                        this.zzo = j11 - 1;
                    }
                    this.zzp = j10;
                    this.zzj = true;
                    zzj(zzgoVar);
                    return this.zzl;
                } catch (NumberFormatException unused) {
                    String strG = AbstractC4549a.g("Unexpected Content-Range [", headerField, "]");
                    int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzg(strG);
                }
            }
        }
        throw new zzcep(headerField, zzgoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgj
    @Nullable
    public final Uri zzc() {
        HttpURLConnection httpURLConnection = this.zzg;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // com.google.android.gms.internal.ads.zzgj
    public final void zzd() throws zzha {
        try {
            InputStream inputStream = this.zzi;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e2) {
                    throw new zzha(e2, this.zzf, 2000, 3);
                }
            }
        } finally {
            this.zzi = null;
            zzl();
            if (this.zzj) {
                this.zzj = false;
                zzh();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgc, com.google.android.gms.internal.ads.zzgj
    @Nullable
    public final Map zze() {
        HttpURLConnection httpURLConnection = this.zzg;
        if (httpURLConnection == null) {
            return null;
        }
        return httpURLConnection.getHeaderFields();
    }

    public final HttpURLConnection zzk(long j, long j9, int i7) throws zzha {
        String string = this.zzf.zza.toString();
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(string).openConnection();
            httpURLConnection.setConnectTimeout(this.zzb);
            httpURLConnection.setReadTimeout(this.zzc);
            for (Map.Entry entry : this.zze.zza().entrySet()) {
                httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            httpURLConnection.setRequestProperty(Command.HTTP_HEADER_RANGE, "bytes=" + j + "-" + j9);
            httpURLConnection.setRequestProperty(Command.HTTP_HEADER_USER_AGENT, this.zzd);
            httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.connect();
            this.zzh.add(httpURLConnection);
            String string2 = this.zzf.zza.toString();
            try {
                int responseCode = httpURLConnection.getResponseCode();
                this.zzk = responseCode;
                if (responseCode < 200 || responseCode > 299) {
                    Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                    zzl();
                    throw new zzceq(this.zzk, headerFields, this.zzf, i7);
                }
                try {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    if (this.zzi != null) {
                        inputStream = new SequenceInputStream(this.zzi, inputStream);
                    }
                    this.zzi = inputStream;
                    return httpURLConnection;
                } catch (IOException e2) {
                    zzl();
                    throw new zzha(e2, this.zzf, 2000, i7);
                }
            } catch (IOException e10) {
                zzl();
                throw new zzha("Unable to connect to ".concat(String.valueOf(string2)), e10, this.zzf, 2000, i7);
            }
        } catch (IOException e11) {
            throw new zzha("Unable to connect to ".concat(String.valueOf(string)), e11, this.zzf, 2000, i7);
        }
    }
}
