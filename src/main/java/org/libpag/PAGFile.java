package org.libpag;

import android.content.res.AssetManager;
import android.text.TextUtils;
import com.just.agentweb.DefaultWebClient;

/* JADX INFO: loaded from: classes4.dex */
public class PAGFile extends PAGComposition {

    public interface LoadListener {
        void onLoad(PAGFile pAGFile);
    }

    static {
        com.bumptech.glide.d.m("pag");
        nativeInit();
    }

    private PAGFile(long j) {
        super(j);
    }

    public static PAGFile Load(String str) throws Throwable {
        if (TextUtils.isEmpty(str) || !(str.startsWith(DefaultWebClient.HTTP_SCHEME) || str.startsWith(DefaultWebClient.HTTPS_SCHEME))) {
            return LoadFromPath(str);
        }
        byte[] bArrA = b.a(str);
        if (bArrA == null) {
            return null;
        }
        return LoadFromBytes(bArrA, bArrA.length, str);
    }

    public static void LoadAsync(String str, LoadListener loadListener) {
        NativeTask.Run(new com.vungle.ads.internal.b(12, str, loadListener));
    }

    private static native PAGFile LoadFromAssets(AssetManager assetManager, String str);

    private static native PAGFile LoadFromBytes(byte[] bArr, int i7, String str);

    private static native PAGFile LoadFromPath(String str);

    public static native int MaxSupportedTagLevel();

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(String str, LoadListener loadListener) throws Throwable {
        PAGFile pAGFileLoad = Load(str);
        if (loadListener != null) {
            loadListener.onLoad(pAGFileLoad);
        }
    }

    private static final native void nativeInit();

    public native PAGFile copyOriginal();

    public native int[] getEditableIndices(int i7);

    public native PAGLayer[] getLayersByEditableIndex(int i7, int i9);

    public native PAGText getTextData(int i7);

    public native void nativeReplaceImage(int i7, long j);

    public native void nativeReplaceImageByName(String str, long j);

    public native int numImages();

    public native int numTexts();

    public native int numVideos();

    public native String path();

    public void replaceImage(int i7, PAGImage pAGImage) {
        if (pAGImage == null) {
            nativeReplaceImage(i7, 0L);
        } else {
            nativeReplaceImage(i7, pAGImage.nativeContext);
        }
    }

    public void replaceImageByName(String str, PAGImage pAGImage) {
        if (pAGImage == null) {
            nativeReplaceImageByName(str, 0L);
        } else {
            nativeReplaceImageByName(str, pAGImage.nativeContext);
        }
    }

    public native void replaceText(int i7, PAGText pAGText);

    public native void setDuration(long j);

    public native void setTimeStretchMode(int i7);

    public native int tagLevel();

    public native int timeStretchMode();

    public static PAGFile Load(byte[] bArr) {
        return LoadFromBytes(bArr, bArr.length, "");
    }

    public static PAGFile Load(AssetManager assetManager, String str) {
        return LoadFromAssets(assetManager, str);
    }
}
