package com.bytedance.bdtracker;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import java.lang.reflect.Method;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class w1 extends l1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f18040e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f18041f;

    public w1(d dVar, Context context) {
        super(true, false);
        this.f18041f = dVar;
        this.f18040e = context;
    }

    @Override // com.bytedance.bdtracker.l1
    public String a() {
        return "Display";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Class, java.lang.Class<android.view.Display>] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    @Override // com.bytedance.bdtracker.l1
    public boolean a(JSONObject jSONObject) throws JSONException {
        String str;
        int iIntValue;
        int iIntValue2 = Display.class;
        int i7 = this.f18040e.getResources().getDisplayMetrics().densityDpi;
        switch (i7) {
            case 120:
                str = "ldpi";
                break;
            case 240:
                str = "hdpi";
                break;
            case 260:
            case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEOCODEC_PIXEL_ALIGN /* 280 */:
            case 300:
            case 320:
                str = "xhdpi";
                break;
            case 340:
            case 360:
            case 400:
            case 420:
            case TTVideoEngineInterface.PLAYER_OPTION_AUDIO_PROCESSOR_ADDR /* 440 */:
            case 480:
                str = "xxhdpi";
                break;
            case 560:
            case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAME_DTS_CHECK /* 640 */:
                str = "xxxhdpi";
                break;
            default:
                str = "mdpi";
                break;
        }
        jSONObject.put("density_dpi", i7);
        jSONObject.put("display_density", str);
        WindowManager windowManager = (WindowManager) this.f18040e.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = windowManager.getDefaultDisplay();
        try {
            try {
            } catch (Throwable th) {
                th = th;
                iIntValue2 = 0;
                this.f18041f.f17455D.error("Get screen pixels failed", th, new Object[0]);
                iIntValue = 0;
                int[] iArr = {iIntValue2, iIntValue};
                jSONObject.put(IVideoEventLogger.LOG_CALLBCK_RESOLUTION, iArr[1] + TextureRenderKeys.KEY_IS_X + iArr[0]);
                return true;
            }
        } catch (Throwable th2) {
            th = th2;
            this.f18041f.f17455D.error("Get screen pixels failed", th, new Object[0]);
            iIntValue = 0;
            int[] iArr2 = {iIntValue2, iIntValue};
            jSONObject.put(IVideoEventLogger.LOG_CALLBCK_RESOLUTION, iArr2[1] + TextureRenderKeys.KEY_IS_X + iArr2[0]);
            return true;
        }
        if (defaultDisplay == null) {
            Method method = iIntValue2.getMethod("getRawHeight", null);
            Method method2 = iIntValue2.getMethod("getRawWidth", null);
            iIntValue2 = method2 != null ? ((Integer) method2.invoke(defaultDisplay, null)).intValue() : 0;
            if (method != null) {
                iIntValue = ((Integer) method.invoke(defaultDisplay, null)).intValue();
                iIntValue2 = iIntValue2;
            }
            iIntValue = 0;
            int[] iArr22 = {iIntValue2, iIntValue};
            jSONObject.put(IVideoEventLogger.LOG_CALLBCK_RESOLUTION, iArr22[1] + TextureRenderKeys.KEY_IS_X + iArr22[0]);
            return true;
        }
        defaultDisplay.getRealMetrics(displayMetrics);
        int i9 = displayMetrics.widthPixels;
        iIntValue = displayMetrics.heightPixels;
        iIntValue2 = i9;
        int[] iArr222 = {iIntValue2, iIntValue};
        jSONObject.put(IVideoEventLogger.LOG_CALLBCK_RESOLUTION, iArr222[1] + TextureRenderKeys.KEY_IS_X + iArr222[0]);
        return true;
    }
}
