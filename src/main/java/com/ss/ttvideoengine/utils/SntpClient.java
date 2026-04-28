package com.ss.ttvideoengine.utils;

import android.os.SystemClock;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Arrays;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes4.dex */
public class SntpClient {
    private static final int NTP_LEAP_NOSYNC = 3;
    private static final int NTP_MODE_BROADCAST = 5;
    private static final int NTP_MODE_CLIENT = 3;
    private static final int NTP_MODE_SERVER = 4;
    private static final int NTP_PACKET_SIZE = 48;
    private static final int NTP_PORT = 123;
    private static final int NTP_STRATUM_DEATH = 0;
    private static final int NTP_STRATUM_MAX = 15;
    private static final int NTP_VERSION = 3;
    private static final long OFFSET_1900_TO_1970 = 2208988800L;
    private static final int ORIGINATE_TIME_OFFSET = 24;
    private static final int RECEIVE_TIME_OFFSET = 32;
    private static final String TAG = "SntpClient";
    private static final int TRANSMIT_TIME_OFFSET = 40;
    private long mNtpTime;
    private long mNtpTimeReference;
    private long mRoundTripTime;

    public static class InvalidServerReplyException extends Exception {
        public InvalidServerReplyException(String str) {
            super(str);
        }
    }

    private static void checkValidServerReply(byte b8, byte b10, int i7, long j) throws InvalidServerReplyException {
        if (b8 == 3) {
            throw new InvalidServerReplyException("unsynchronized server");
        }
        if (b10 != 4 && b10 != 5) {
            throw new InvalidServerReplyException(AbstractC3879d.k(b10, "untrusted mode: "));
        }
        if (i7 == 0 || i7 > 15) {
            throw new InvalidServerReplyException(AbstractC3879d.k(i7, "untrusted stratum: "));
        }
        if (j == 0) {
            throw new InvalidServerReplyException("zero transmitTime");
        }
    }

    private long read32(byte[] bArr, int i7) {
        int i9 = bArr[i7];
        int i10 = bArr[i7 + 1];
        int i11 = bArr[i7 + 2];
        int i12 = bArr[i7 + 3];
        if ((i9 & 128) == 128) {
            i9 = (i9 & 127) + 128;
        }
        if ((i10 & 128) == 128) {
            i10 = (i10 & 127) + 128;
        }
        if ((i11 & 128) == 128) {
            i11 = (i11 & 127) + 128;
        }
        if ((i12 & 128) == 128) {
            i12 = (i12 & 127) + 128;
        }
        return (((long) i9) << 24) + (((long) i10) << 16) + (((long) i11) << 8) + ((long) i12);
    }

    private long readTimeStamp(byte[] bArr, int i7) {
        long j = read32(bArr, i7);
        long j9 = read32(bArr, i7 + 4);
        if (j == 0 && j9 == 0) {
            return 0L;
        }
        return ((j9 * 1000) / 4294967296L) + ((j - OFFSET_1900_TO_1970) * 1000);
    }

    private void writeTimeStamp(byte[] bArr, int i7, long j) {
        if (j == 0) {
            Arrays.fill(bArr, i7, i7 + 8, (byte) 0);
            return;
        }
        long j9 = j / 1000;
        long j10 = j - (j9 * 1000);
        long j11 = j9 + OFFSET_1900_TO_1970;
        bArr[i7] = (byte) (j11 >> 24);
        bArr[i7 + 1] = (byte) (j11 >> 16);
        bArr[i7 + 2] = (byte) (j11 >> 8);
        bArr[i7 + 3] = (byte) j11;
        long j12 = (j10 * 4294967296L) / 1000;
        bArr[i7 + 4] = (byte) (j12 >> 24);
        bArr[i7 + 5] = (byte) (j12 >> 16);
        bArr[i7 + 6] = (byte) (j12 >> 8);
        bArr[i7 + 7] = (byte) (Math.random() * 255.0d);
    }

    public long getNtpTime() {
        return this.mNtpTime;
    }

    public long getNtpTimeReference() {
        return this.mNtpTimeReference;
    }

    public long getRoundTripTime() {
        return this.mRoundTripTime;
    }

    public boolean requestTime(String str, int i7) {
        try {
            return requestTime(InetAddress.getByName(str), 123, i7);
        } catch (Exception e2) {
            TTVideoEngineLog.d(e2);
            return false;
        }
    }

    public boolean requestTime(InetAddress inetAddress, int i7, int i9) throws Throwable {
        DatagramSocket datagramSocket;
        byte[] bArr;
        long jElapsedRealtime;
        long j;
        long j9;
        byte b8;
        byte b10;
        int i10;
        long timeStamp;
        long timeStamp2;
        DatagramSocket datagramSocket2 = null;
        try {
            try {
                DatagramSocket datagramSocket3 = new DatagramSocket();
                try {
                    datagramSocket3.setSoTimeout(i9);
                    bArr = new byte[48];
                    DatagramPacket datagramPacket = new DatagramPacket(bArr, 48, inetAddress, i7);
                    bArr[0] = 27;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    writeTimeStamp(bArr, 40, jCurrentTimeMillis);
                    datagramSocket3.send(datagramPacket);
                    datagramSocket3.receive(new DatagramPacket(bArr, 48));
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    j = jElapsedRealtime - jElapsedRealtime2;
                    j9 = jCurrentTimeMillis + j;
                    byte b11 = bArr[0];
                    b8 = (byte) ((b11 >> 6) & 3);
                    b10 = (byte) (b11 & 7);
                    i10 = bArr[1] & 255;
                    timeStamp = readTimeStamp(bArr, 24);
                    timeStamp2 = readTimeStamp(bArr, 32);
                    datagramSocket = datagramSocket3;
                } catch (Exception e2) {
                    e = e2;
                    datagramSocket = datagramSocket3;
                } catch (Throwable th) {
                    th = th;
                    datagramSocket = datagramSocket3;
                }
                try {
                    long timeStamp3 = readTimeStamp(bArr, 40);
                    checkValidServerReply(b8, b10, i10, timeStamp3);
                    long j10 = j - (timeStamp3 - timeStamp2);
                    long j11 = ((timeStamp3 - j9) + (timeStamp2 - timeStamp)) / 2;
                    TTVideoEngineLog.d(TAG, "requestTime round trip: " + j10 + "ms, clock offset: " + j11 + "ms");
                    this.mNtpTime = j9 + j11;
                    this.mNtpTimeReference = jElapsedRealtime;
                    this.mRoundTripTime = j10;
                    datagramSocket.close();
                    return true;
                } catch (Exception e10) {
                    e = e10;
                    datagramSocket2 = datagramSocket;
                    TTVideoEngineLog.d(e);
                    if (datagramSocket2 == null) {
                        return false;
                    }
                    datagramSocket2.close();
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    datagramSocket2 = datagramSocket;
                    if (datagramSocket2 != null) {
                        datagramSocket2.close();
                    }
                    throw th;
                }
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
