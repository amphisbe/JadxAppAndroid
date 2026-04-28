package com.bytedance.sdk.openadsdk.core.cMH;

import R1.j;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageDecoder;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.ZAy;
import com.bytedance.sdk.component.CjQ.CjQ;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.component.utils.qQ;
import com.bytedance.sdk.component.ys.NJ;
import com.bytedance.sdk.component.ys.cMH;
import com.bytedance.sdk.component.ys.par;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.ss.texturerender.TextureRenderKeys;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ZAy implements com.bytedance.adsdk.ugeno.ZAy {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.cMH.ZAy$ZAy, reason: collision with other inner class name */
    public interface InterfaceC0120ZAy {
        void ZAy(Drawable drawable);
    }

    public static class ed implements NJ {
        private final int JXf;
        private final WeakReference<ImageView> ZAy;
        private final ZAy ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private final int f18515pc;

        public ed(ImageView imageView, ZAy zAy, int i7, int i9) {
            this.ZAy = new WeakReference<>(imageView);
            this.ed = zAy;
            this.JXf = i7;
            this.f18515pc = i9;
        }

        @Override // com.bytedance.sdk.component.ys.NJ
        public void ZAy(int i7, String str, Throwable th) {
        }

        @Override // com.bytedance.sdk.component.ys.NJ
        public void ZAy(par parVar) {
            try {
                final ImageView imageView = this.ZAy.get();
                if (imageView == null) {
                    return;
                }
                final Object objEd = parVar.ed();
                if (objEd instanceof Drawable) {
                    Dvk.ZAy((Runnable) new CjQ("load_draw_img") { // from class: com.bytedance.sdk.openadsdk.core.cMH.ZAy.ed.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (Build.VERSION.SDK_INT >= 28 && j.x(objEd)) {
                                j.h(objEd).start();
                            }
                            imageView.setImageDrawable((Drawable) objEd);
                        }
                    });
                    return;
                }
                if (!(objEd instanceof byte[])) {
                    if (objEd instanceof Bitmap) {
                        Dvk.ZAy((Runnable) new CjQ("ug_load_bitmap") { // from class: com.bytedance.sdk.openadsdk.core.cMH.ZAy.ed.3
                            @Override // java.lang.Runnable
                            public void run() {
                                imageView.setImageBitmap((Bitmap) objEd);
                            }
                        });
                    }
                } else {
                    if (parVar.ys()) {
                        if (Build.VERSION.SDK_INT <= 30) {
                            this.ed.ZAy((byte[]) objEd, imageView);
                            return;
                        } else {
                            this.ed.ZAy(imageView, (byte[]) objEd, this.JXf, this.f18515pc);
                            return;
                        }
                    }
                    if (this.ed.ZAy((byte[]) objEd)) {
                        this.ed.ZAy(imageView, (byte[]) objEd, this.JXf, this.f18515pc);
                        return;
                    }
                    final Bitmap bitmapZAy = new com.bytedance.sdk.component.ys.pc.JXf.ed.ed(this.JXf, this.f18515pc, imageView.getScaleType(), Bitmap.Config.RGB_565, this.JXf, this.f18515pc).ZAy((byte[]) objEd);
                    if (bitmapZAy != null) {
                        Dvk.ZAy((Runnable) new CjQ("load_static_img") { // from class: com.bytedance.sdk.openadsdk.core.cMH.ZAy.ed.2
                            @Override // java.lang.Runnable
                            public void run() {
                                imageView.setImageBitmap(bitmapZAy);
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                VN.JXf("ImageLoaderProvider", th.getMessage());
            }
        }
    }

    private void ed(final ImageView imageView, byte[] bArr, int i7, int i9) {
        final Bitmap bitmapZAy = new com.bytedance.sdk.component.ys.pc.JXf.ed.ed(i7, i9, imageView.getScaleType(), Bitmap.Config.ARGB_4444, i7, i9).ZAy(bArr);
        if (bitmapZAy != null) {
            Dvk.ZAy((Runnable) new CjQ("loadStaticImage") { // from class: com.bytedance.sdk.openadsdk.core.cMH.ZAy.2
                @Override // java.lang.Runnable
                public void run() {
                    imageView.setImageBitmap(bitmapZAy);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Drawable ed(byte[] bArr) {
        FileOutputStream fileOutputStream;
        File fileZAy;
        try {
            boolean zJXf = com.bytedance.sdk.openadsdk.multipro.ed.JXf();
            fileZAy = qQ.ZAy(uLe.ZAy(), zJXf, zJXf ? "UGEN_GIF_AD_CACHE/" : "/UGEN_GIF_CACHE/", "TT_UGEN_GIF_FILE");
            fileOutputStream = new FileOutputStream(fileZAy);
        } catch (Throwable th) {
            th = th;
            fileOutputStream = null;
        }
        try {
            fileOutputStream.write(bArr, 0, bArr.length);
            if (Build.VERSION.SDK_INT >= 28) {
                Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(fileZAy));
                try {
                    fileOutputStream.close();
                } catch (Throwable unused) {
                }
                return drawableDecodeDrawable;
            }
            BitmapDrawable bitmapDrawable = new BitmapDrawable(uLe.ZAy().getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
            try {
                fileOutputStream.close();
            } catch (Throwable unused2) {
            }
            return bitmapDrawable;
        } catch (Throwable th2) {
            th = th2;
            try {
                VN.ZAy("ImageLoaderProvider", "GifView  getSourceByFile fail : ", th);
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable unused3) {
                    }
                }
                return null;
            } catch (Throwable th3) {
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable unused4) {
                    }
                }
                throw th3;
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy
    public void ZAy(com.bytedance.adsdk.ugeno.core.par parVar, String str, ImageView imageView, int i7, int i9, ZAy.InterfaceC0058ZAy interfaceC0058ZAy) {
        String strZAy = JXf.ZAy(str);
        cMH cmhJXf = com.bytedance.sdk.openadsdk.JEb.pc.ZAy(strZAy).JXf(1);
        ZAy(parVar, cmhJXf, strZAy);
        cmhJXf.ZAy(new ed(imageView, this, i7, i9), 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(final ImageView imageView, byte[] bArr, int i7, int i9) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                final Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(byteBufferWrap));
                if (drawableDecodeDrawable != null) {
                    Dvk.ZAy((Runnable) new CjQ("loadAnimatedDrawable") { // from class: com.bytedance.sdk.openadsdk.core.cMH.ZAy.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (j.x(drawableDecodeDrawable)) {
                                j.h(drawableDecodeDrawable).start();
                            }
                            imageView.setImageDrawable(drawableDecodeDrawable);
                        }
                    });
                    return;
                }
                return;
            } catch (IOException e2) {
                VN.JXf("ImageLoaderProvider", e2.getMessage());
                return;
            }
        }
        ed(imageView, bArr, i7, i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(byte[] bArr, final ImageView imageView) {
        try {
            ZAy(bArr, new InterfaceC0120ZAy() { // from class: com.bytedance.sdk.openadsdk.core.cMH.ZAy.3
                @Override // com.bytedance.sdk.openadsdk.core.cMH.ZAy.InterfaceC0120ZAy
                public void ZAy(final Drawable drawable) {
                    Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.cMH.ZAy.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (Build.VERSION.SDK_INT >= 28 && j.x(drawable)) {
                                j.h(drawable).start();
                            }
                            imageView.setImageDrawable(drawable);
                        }
                    });
                }
            });
        } catch (Exception e2) {
            VN.JXf("ImageLoaderProvider", e2.getMessage());
        }
    }

    private void ZAy(final byte[] bArr, final InterfaceC0120ZAy interfaceC0120ZAy) {
        Dvk.ed(new CjQ("pag_animation_drawable") { // from class: com.bytedance.sdk.openadsdk.core.cMH.ZAy.4
            @Override // java.lang.Runnable
            public void run() {
                Drawable drawableEd = ZAy.this.ed(bArr);
                InterfaceC0120ZAy interfaceC0120ZAy2 = interfaceC0120ZAy;
                if (interfaceC0120ZAy2 != null) {
                    interfaceC0120ZAy2.ZAy(drawableEd);
                }
            }
        });
    }

    public boolean ZAy(byte[] bArr) {
        return com.bytedance.sdk.component.utils.par.ZAy(bArr, 0);
    }

    public void ed(com.bytedance.adsdk.ugeno.core.par parVar, String str, final ZAy.InterfaceC0058ZAy interfaceC0058ZAy) {
        cMH cmhJXf = com.bytedance.sdk.openadsdk.JEb.pc.ZAy(str).JXf(2);
        ZAy(parVar, cmhJXf, str);
        cmhJXf.ZAy(new NJ() { // from class: com.bytedance.sdk.openadsdk.core.cMH.ZAy.5
            @Override // com.bytedance.sdk.component.ys.NJ
            public void ZAy(par parVar2) {
                if (parVar2 == null) {
                    interfaceC0058ZAy.ZAy(null);
                    return;
                }
                if (interfaceC0058ZAy != null) {
                    Object objEd = parVar2.ed();
                    if (objEd instanceof Bitmap) {
                        interfaceC0058ZAy.ZAy((Bitmap) objEd);
                        return;
                    }
                    if (parVar2.ed() instanceof byte[]) {
                        try {
                            interfaceC0058ZAy.ZAy(BitmapFactory.decodeByteArray((byte[]) parVar2.ed(), 0, ((byte[]) parVar2.ed()).length));
                            return;
                        } catch (Throwable unused) {
                        }
                    }
                    interfaceC0058ZAy.ZAy(null);
                }
            }

            @Override // com.bytedance.sdk.component.ys.NJ
            public void ZAy(int i7, String str2, Throwable th) {
                ZAy.InterfaceC0058ZAy interfaceC0058ZAy2 = interfaceC0058ZAy;
                if (interfaceC0058ZAy2 != null) {
                    interfaceC0058ZAy2.ZAy(null);
                }
            }
        }, 4);
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy
    public void ZAy(com.bytedance.adsdk.ugeno.core.par parVar, String str, ZAy.InterfaceC0058ZAy interfaceC0058ZAy) {
        ed(parVar, JXf.ZAy(str), interfaceC0058ZAy);
    }

    private void ZAy(com.bytedance.adsdk.ugeno.core.par parVar, cMH cmh, String str) {
        Map<String, Object> mapEd;
        if (parVar == null || (mapEd = parVar.ed()) == null) {
            return;
        }
        Object obj = mapEd.get("image_info");
        if (obj instanceof Map) {
            cmh.ZAy((String) ((Map) obj).get(str));
        }
        String str2 = (String) mapEd.get(TextureRenderKeys.KEY_IS_BMF_VQSCORE_CACHE_DIR);
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        cmh.ed(str2);
    }
}
