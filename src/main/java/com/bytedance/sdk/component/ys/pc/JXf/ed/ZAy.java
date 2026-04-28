package com.bytedance.sdk.component.ys.pc.JXf.ed;

import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.component.utils.qQ;
import com.bytedance.sdk.component.ys.pc.JXf.HFI;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {

    /* JADX INFO: renamed from: com.bytedance.sdk.component.ys.pc.JXf.ed.ZAy$ZAy, reason: collision with other inner class name */
    public interface InterfaceC0093ZAy {
        void ZAy();

        void ZAy(Drawable drawable);

        void ZAy(byte[] bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(byte[] bArr, HFI hfi, InterfaceC0093ZAy interfaceC0093ZAy) {
        File fileZAy;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            boolean zQQ = hfi.qQ();
            fileZAy = qQ.ZAy(hfi.ZAy(), zQQ, zQQ ? "P_GIF_MUTIL_CACHE/" : "/P_GIF_CACHE/", "P_U_GIF_FILE");
            fileOutputStream = new FileOutputStream(fileZAy);
        } catch (Throwable th) {
            th = th;
        }
        try {
            fileOutputStream.write(bArr, 0, bArr.length);
            if (Build.VERSION.SDK_INT < 28) {
                if (interfaceC0093ZAy != null) {
                    interfaceC0093ZAy.ZAy(bArr);
                }
                try {
                    fileOutputStream.close();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            }
            Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(fileZAy));
            if (interfaceC0093ZAy != null) {
                interfaceC0093ZAy.ZAy(drawableDecodeDrawable);
            }
            try {
                fileOutputStream.close();
            } catch (Throwable unused2) {
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            try {
                VN.ZAy("PAGGifDefaultDecoder", "Gif  getSourceByFile fail : ", th);
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (Throwable unused3) {
                    }
                }
                if (interfaceC0093ZAy != null) {
                    interfaceC0093ZAy.ZAy();
                }
            } catch (Throwable th3) {
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (Throwable unused4) {
                    }
                }
                throw th3;
            }
        }
    }

    public void ZAy(byte[] bArr, HFI hfi, InterfaceC0093ZAy interfaceC0093ZAy) {
        if (Build.VERSION.SDK_INT <= 30) {
            ZAy(bArr, interfaceC0093ZAy, hfi);
        } else {
            ZAy(bArr, interfaceC0093ZAy);
        }
    }

    public void ZAy(byte[] bArr, InterfaceC0093ZAy interfaceC0093ZAy) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (Build.VERSION.SDK_INT < 28) {
            if (interfaceC0093ZAy != null) {
                interfaceC0093ZAy.ZAy(bArr);
                return;
            }
            return;
        }
        try {
            Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(byteBufferWrap));
            if (interfaceC0093ZAy != null) {
                interfaceC0093ZAy.ZAy(drawableDecodeDrawable);
            }
        } catch (Throwable th) {
            VN.JXf("PAGGifDefaultDecoder", th.getMessage());
            if (interfaceC0093ZAy != null) {
                interfaceC0093ZAy.ZAy();
            }
        }
    }

    private void ZAy(final byte[] bArr, final InterfaceC0093ZAy interfaceC0093ZAy, final HFI hfi) {
        try {
            hfi.CjQ().submit(new Runnable() { // from class: com.bytedance.sdk.component.ys.pc.JXf.ed.ZAy.1
                @Override // java.lang.Runnable
                public void run() {
                    ZAy.this.ed(bArr, hfi, interfaceC0093ZAy);
                }
            });
        } catch (Throwable th) {
            VN.JXf("PAGGifDefaultDecoder", th.getMessage());
            if (interfaceC0093ZAy != null) {
                interfaceC0093ZAy.ZAy();
            }
        }
    }
}
