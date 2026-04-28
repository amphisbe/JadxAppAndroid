package com.bytedance.sdk.component.ys.pc.JXf.ed;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import com.ss.ttm.utils.AVLogger;
import com.ss.ttvideoengine.TTVideoEngineInterface;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    public static final ImageView.ScaleType ZAy = ImageView.ScaleType.CENTER_INSIDE;
    public static final Bitmap.Config ed = Bitmap.Config.ARGB_4444;
    private final ImageView.ScaleType CjQ;
    private final int HFI;
    private final Bitmap.Config JXf;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f18283pc;
    private final int qQ;
    private int ys;
    private final int JEb = TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER;
    private final int cMH = AVLogger.LEVEL_LOG_FATAL;

    public ed(int i7, int i9, ImageView.ScaleType scaleType, Bitmap.Config config, int i10, int i11) {
        this.JXf = config;
        this.f18283pc = i7;
        this.ys = i9;
        this.CjQ = scaleType;
        this.HFI = i10;
        this.qQ = i11;
        ZAy(i7, i9);
    }

    private static int ZAy(int i7, int i9, int i10, int i11) {
        if (i7 == 0 && i9 == 0) {
            return i10;
        }
        if (i7 == 0) {
            return (int) (((double) i10) * (((double) i9) / ((double) i11)));
        }
        if (i9 == 0) {
            return i7;
        }
        double d9 = ((double) i11) / ((double) i10);
        double d10 = i9;
        return ((double) i7) * d9 > d10 ? (int) (d10 / d9) : i7;
    }

    public static int ZAy(int i7, int i9, int i10, int i11, int i12, int i13) {
        double dMin = Math.min(((double) i7) / ((double) i10), ((double) i9) / ((double) i11));
        if (i12 > 0 && i13 > 0) {
            dMin = Math.max(dMin, Math.min(((double) Math.max(i7, i9)) / ((double) Math.max(i12, i13)), ((double) Math.min(i7, i9)) / ((double) Math.min(i12, i13))));
        }
        return Integer.highestOneBit((int) dMin);
    }

    public Bitmap ZAy(byte[] bArr) {
        Bitmap bitmapDecodeByteArray;
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (this.f18283pc == 0 && this.ys == 0) {
            options.inPreferredConfig = this.JXf;
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        } else {
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            int i7 = options.outWidth;
            int i9 = options.outHeight;
            int iZAy = ZAy(this.f18283pc, this.ys, i7, i9);
            int iZAy2 = ZAy(this.ys, this.f18283pc, i9, i7);
            options.inJustDecodeBounds = false;
            options.inSampleSize = ZAy(i7, i9, iZAy, iZAy2, this.HFI, this.qQ);
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            if (bitmapDecodeByteArray != null && (bitmapDecodeByteArray.getWidth() > iZAy || bitmapDecodeByteArray.getHeight() > iZAy2)) {
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeByteArray, iZAy, iZAy2, true);
                if (bitmapCreateScaledBitmap != bitmapDecodeByteArray) {
                    bitmapDecodeByteArray.recycle();
                }
                bitmapDecodeByteArray = bitmapCreateScaledBitmap;
            }
        }
        if (bitmapDecodeByteArray != null && bitmapDecodeByteArray.getByteCount() > 83886080) {
            int width = bitmapDecodeByteArray.getWidth() / 2;
            int height = bitmapDecodeByteArray.getHeight() / 2;
            if (width > 0 && height > 0) {
                Bitmap bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(bitmapDecodeByteArray, width, height, true);
                if (bitmapCreateScaledBitmap2 != bitmapDecodeByteArray) {
                    bitmapDecodeByteArray.recycle();
                }
                return bitmapCreateScaledBitmap2;
            }
        }
        return bitmapDecodeByteArray;
    }

    private void ZAy(int i7, int i9) {
        if (i7 > 1280 && i9 > 1280) {
            if (i7 > i9) {
                this.f18283pc = TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER;
                this.ys = (i9 * TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER) / i7;
                return;
            } else {
                this.f18283pc = (i7 * TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER) / i9;
                this.ys = TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER;
                return;
            }
        }
        if (i7 > 1280) {
            this.f18283pc = TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER;
            this.ys = (i9 * TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER) / i7;
        } else if (i9 > 1280) {
            this.f18283pc = (i7 * TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER) / i9;
            this.ys = TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER;
        }
    }
}
