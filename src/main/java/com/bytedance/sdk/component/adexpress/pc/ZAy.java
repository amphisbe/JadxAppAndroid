package com.bytedance.sdk.component.adexpress.pc;

import M.G0;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.HardwareRenderer;
import android.graphics.Paint;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.hardware.HardwareBuffer;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    public static Bitmap ZAy(Context context, Bitmap bitmap, int i7) {
        try {
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, Math.round(bitmap.getWidth() * 0.2f), Math.round(bitmap.getHeight() * 0.2f), false);
            return com.bytedance.sdk.component.adexpress.pc.pc() == 0 ? ed(context, bitmapCreateScaledBitmap, i7) : com.bytedance.sdk.component.adexpress.pc.pc() == 1 ? ZAy(bitmapCreateScaledBitmap, i7) : ed(bitmapCreateScaledBitmap, i7);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.renderscript.BaseObj] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.renderscript.BaseObj, android.renderscript.ScriptIntrinsicBlur] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.renderscript.Allocation] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [android.renderscript.Allocation] */
    public static Bitmap ed(Context context, Bitmap bitmap, int i7) {
        RenderScript renderScriptCreate;
        Allocation allocationCreateFromBitmap;
        ?? Create;
        ?? CreateFromBitmap;
        com.bytedance.sdk.component.adexpress.ZAy.ZAy.JXf JXf;
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap);
            renderScriptCreate = RenderScript.create(context);
            if (renderScriptCreate == null) {
                try {
                    com.bytedance.sdk.component.adexpress.ZAy.ZAy.JXf JXf2 = com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf();
                    if (JXf2 != null && JXf2.uLe() && renderScriptCreate != null) {
                        RenderScript.releaseAllContexts();
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
                return null;
            }
            try {
                Create = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                try {
                    allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmap);
                    try {
                        CreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap);
                    } catch (Throwable th2) {
                        th = th2;
                        CreateFromBitmap = 0;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    allocationCreateFromBitmap = null;
                    CreateFromBitmap = 0;
                }
                try {
                    Create.setRadius(i7);
                    Create.setInput(allocationCreateFromBitmap);
                    Create.forEach(CreateFromBitmap);
                    CreateFromBitmap.copyTo(bitmapCreateBitmap);
                    try {
                        com.bytedance.sdk.component.adexpress.ZAy.ZAy.JXf JXf3 = com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf();
                        if (JXf3 != null && JXf3.uLe()) {
                            RenderScript.releaseAllContexts();
                            if (allocationCreateFromBitmap != null) {
                                allocationCreateFromBitmap.destroy();
                            }
                            CreateFromBitmap.destroy();
                            Create.destroy();
                        }
                    } catch (Throwable th4) {
                        th4.getMessage();
                    }
                    return bitmapCreateBitmap;
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        th.getMessage();
                        try {
                            JXf = com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf();
                            return JXf == null ? null : null;
                        } catch (Throwable th6) {
                            th6.getMessage();
                            return null;
                        }
                    } catch (Throwable th7) {
                        try {
                            com.bytedance.sdk.component.adexpress.ZAy.ZAy.JXf JXf4 = com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf();
                            if (JXf4 != null && JXf4.uLe()) {
                                if (renderScriptCreate != null) {
                                    RenderScript.releaseAllContexts();
                                }
                                if (allocationCreateFromBitmap != null) {
                                    allocationCreateFromBitmap.destroy();
                                }
                                if (CreateFromBitmap != 0) {
                                    CreateFromBitmap.destroy();
                                }
                                if (Create != 0) {
                                    Create.destroy();
                                }
                            }
                        } catch (Throwable th8) {
                            th8.getMessage();
                        }
                        throw th7;
                    }
                }
            } catch (Throwable th9) {
                th = th9;
                allocationCreateFromBitmap = null;
                Create = allocationCreateFromBitmap;
                CreateFromBitmap = Create;
                th.getMessage();
                JXf = com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf();
                if (JXf == null && JXf.uLe()) {
                    if (renderScriptCreate != null) {
                        RenderScript.releaseAllContexts();
                    }
                    if (allocationCreateFromBitmap != null) {
                        allocationCreateFromBitmap.destroy();
                    }
                    if (CreateFromBitmap != 0) {
                        CreateFromBitmap.destroy();
                    }
                    if (Create == 0) {
                        return null;
                    }
                    Create.destroy();
                    return null;
                }
            }
        } catch (Throwable th10) {
            th = th10;
            renderScriptCreate = null;
            allocationCreateFromBitmap = null;
        }
    }

    public static Bitmap ZAy(Bitmap bitmap, int i7) {
        int[] iArr;
        int i9 = i7;
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int i10 = width * height;
            int[] iArr2 = new int[i10];
            bitmap.getPixels(iArr2, 0, width, 0, 0, width, height);
            int i11 = width - 1;
            int i12 = height - 1;
            int i13 = i9 + i9;
            int i14 = i13 + 1;
            int i15 = (i13 + 2) >> 1;
            int i16 = i15 * i15;
            int[] iArr3 = new int[Math.max(width, height)];
            int i17 = i16 * 256;
            int[] iArr4 = new int[i17];
            int[] iArr5 = new int[i10];
            int[] iArr6 = new int[i10];
            int[] iArr7 = new int[i10];
            for (int i18 = 0; i18 < i17; i18++) {
                iArr4[i18] = i18 / i16;
            }
            int[][] iArr8 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i14, 3);
            int i19 = i9 + 1;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            while (i20 < height) {
                int i23 = -i9;
                int i24 = 0;
                int i25 = 0;
                int i26 = 0;
                int i27 = 0;
                int i28 = 0;
                int i29 = 0;
                int i30 = 0;
                int i31 = 0;
                int i32 = 0;
                while (i23 <= i9) {
                    int i33 = i12;
                    int i34 = height;
                    int i35 = iArr2[i21 + Math.min(i11, Math.max(i23, 0))];
                    int[] iArr9 = iArr8[i23 + i9];
                    iArr9[0] = (i35 & 16711680) >> 16;
                    iArr9[1] = (i35 & 65280) >> 8;
                    iArr9[2] = i35 & 255;
                    int iAbs = i19 - Math.abs(i23);
                    int i36 = iArr9[0];
                    i24 = (i36 * iAbs) + i24;
                    int i37 = iArr9[1];
                    i25 = (i37 * iAbs) + i25;
                    int i38 = iArr9[2];
                    i26 = (iAbs * i38) + i26;
                    if (i23 <= 0) {
                        i28 += i36;
                        i30 += i37;
                        i32 += i38;
                    } else {
                        i27 += i36;
                        i29 += i37;
                        i31 += i38;
                    }
                    i23++;
                    height = i34;
                    i12 = i33;
                }
                int i39 = i12;
                int i40 = height;
                int i41 = i9;
                int i42 = 0;
                while (i42 < width) {
                    iArr5[i21] = iArr4[i24];
                    iArr6[i21] = iArr4[i25];
                    iArr7[i21] = iArr4[i26];
                    int[] iArr10 = iArr8[((i41 - i9) + i14) % i14];
                    int i43 = i24 - i28;
                    int i44 = i25 - i30;
                    int i45 = i26 - i32;
                    int i46 = i28 - iArr10[0];
                    int i47 = i30 - iArr10[1];
                    int i48 = i32 - iArr10[2];
                    if (i20 == 0) {
                        iArr = iArr4;
                        iArr3[i42] = Math.min(i42 + i9 + 1, i11);
                    } else {
                        iArr = iArr4;
                    }
                    int i49 = iArr2[i22 + iArr3[i42]];
                    int i50 = (i49 & 16711680) >> 16;
                    iArr10[0] = i50;
                    int i51 = (i49 & 65280) >> 8;
                    iArr10[1] = i51;
                    int i52 = i49 & 255;
                    iArr10[2] = i52;
                    int i53 = i27 + i50;
                    int i54 = i29 + i51;
                    int i55 = i31 + i52;
                    i41 = (i41 + 1) % i14;
                    int[] iArr11 = iArr8[i41 % i14];
                    i24 = i43 + i53;
                    i25 = i44 + i54;
                    i26 = i45 + i55;
                    int i56 = iArr11[0];
                    i27 = i53 - i56;
                    int i57 = iArr11[1];
                    i29 = i54 - i57;
                    int i58 = iArr11[2];
                    i31 = i55 - i58;
                    i28 = i46 + i56;
                    i30 = i47 + i57;
                    i32 = i48 + i58;
                    i21++;
                    i42++;
                    iArr4 = iArr;
                }
                i22 += width;
                i20++;
                height = i40;
                i12 = i39;
            }
            int i59 = i12;
            int i60 = height;
            int[] iArr12 = iArr4;
            int i61 = 0;
            while (i61 < width) {
                int i62 = -i9;
                int i63 = i62 * width;
                int i64 = 0;
                int i65 = 0;
                int i66 = 0;
                int i67 = 0;
                int i68 = 0;
                int i69 = 0;
                int i70 = 0;
                int i71 = 0;
                int i72 = 0;
                while (i62 <= i9) {
                    int[] iArr13 = iArr8[i62 + i9];
                    int[] iArr14 = iArr3;
                    int iMax = Math.max(0, i63) + i61;
                    int iAbs2 = i19 - Math.abs(i62);
                    int i73 = iArr5[iMax];
                    i64 = (i73 * iAbs2) + i64;
                    i65 = (iArr6[iMax] * iAbs2) + i65;
                    i66 = (iArr7[iMax] * iAbs2) + i66;
                    iArr13[0] = i73;
                    int i74 = iArr6[iMax];
                    iArr13[1] = i74;
                    int i75 = iArr7[iMax];
                    iArr13[2] = i75;
                    if (i62 <= 0) {
                        i68 += i73;
                        i70 += i74;
                        i72 += i75;
                    } else {
                        i67 += i73;
                        i69 += i74;
                        i71 += i75;
                    }
                    int i76 = i59;
                    if (i62 < i76) {
                        i63 += width;
                    }
                    i62++;
                    i59 = i76;
                    iArr3 = iArr14;
                }
                int[] iArr15 = iArr3;
                int i77 = i59;
                int i78 = i9;
                int i79 = i61;
                int i80 = i60;
                int i81 = 0;
                while (i81 < i80) {
                    iArr2[i79] = (iArr2[i79] & (-16777216)) | (iArr12[i64] << 16) | (iArr12[i65] << 8) | iArr12[i66];
                    int[] iArr16 = iArr8[((i78 - i9) + i14) % i14];
                    int i82 = i64 - i68;
                    int i83 = i65 - i70;
                    int i84 = i66 - i72;
                    int i85 = i68 - iArr16[0];
                    int i86 = i70 - iArr16[1];
                    int i87 = i72 - iArr16[2];
                    if (i61 == 0) {
                        iArr15[i81] = Math.min(i81 + i19, i77) * width;
                    }
                    int i88 = iArr15[i81] + i61;
                    int i89 = iArr5[i88];
                    iArr16[0] = i89;
                    int i90 = iArr6[i88];
                    iArr16[1] = i90;
                    int i91 = iArr7[i88];
                    iArr16[2] = i91;
                    int i92 = i67 + i89;
                    int i93 = i69 + i90;
                    int i94 = i71 + i91;
                    i64 = i82 + i92;
                    i65 = i83 + i93;
                    i66 = i84 + i94;
                    i78 = (i78 + 1) % i14;
                    int[] iArr17 = iArr8[i78];
                    int i95 = iArr17[0];
                    i67 = i92 - i95;
                    int i96 = iArr17[1];
                    i69 = i93 - i96;
                    int i97 = iArr17[2];
                    i71 = i94 - i97;
                    i68 = i85 + i95;
                    i70 = i86 + i96;
                    i72 = i87 + i97;
                    i79 += width;
                    i81++;
                    i9 = i7;
                }
                i61++;
                i9 = i7;
                i60 = i80;
                i59 = i77;
                iArr3 = iArr15;
            }
            bitmap.setPixels(iArr2, 0, width, 0, 0, width, i60);
            return bitmap;
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    public static Bitmap ed(Bitmap bitmap, int i7) {
        try {
            if (Build.VERSION.SDK_INT < 31) {
                return ZAy(bitmap, i7);
            }
            ImageReader imageReaderNewInstance = ImageReader.newInstance(bitmap.getWidth(), bitmap.getHeight(), 1, 1, 768L);
            G0.n();
            RenderNode renderNodeJ = G0.j();
            G0.z();
            HardwareRenderer hardwareRendererG = G0.g();
            hardwareRendererG.setSurface(imageReaderNewInstance.getSurface());
            hardwareRendererG.setContentRoot(renderNodeJ);
            renderNodeJ.setPosition(0, 0, imageReaderNewInstance.getWidth(), imageReaderNewInstance.getHeight());
            float f5 = i7;
            renderNodeJ.setRenderEffect(RenderEffect.createBlurEffect(f5, f5, Shader.TileMode.MIRROR));
            renderNodeJ.beginRecording().drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            renderNodeJ.endRecording();
            hardwareRendererG.createRenderRequest().setWaitForPresent(true).syncAndDraw();
            Image imageAcquireNextImage = imageReaderNewInstance.acquireNextImage();
            HardwareBuffer hardwareBuffer = imageAcquireNextImage.getHardwareBuffer();
            Bitmap bitmapWrapHardwareBuffer = Bitmap.wrapHardwareBuffer(hardwareBuffer, null);
            hardwareBuffer.close();
            imageAcquireNextImage.close();
            imageReaderNewInstance.close();
            renderNodeJ.discardDisplayList();
            hardwareRendererG.destroy();
            return bitmapWrapHardwareBuffer;
        } catch (Throwable th) {
            th.getMessage();
            return ZAy(bitmap, i7);
        }
    }
}
