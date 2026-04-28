package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes.dex */
public final class hjQ {
    private static boolean HFI = false;
    private static Resources JXf = null;
    private static Context ZAy = null;
    private static String ed = null;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private static String f18257pc = null;
    private static boolean ys = false;

    public static int CjQ(Context context, String str) {
        return ZAy(context, str, TtmlNode.ATTR_TTS_COLOR);
    }

    public static int HFI(Context context, String str) {
        return ZAy(context, str, TtmlNode.TAG_STYLE);
    }

    public static int JEb(Context context, String str) {
        return ZAy(context, str, "anim");
    }

    public static Drawable JXf(Context context, String str) {
        try {
            return ed(context).getDrawable(pc(context, str));
        } catch (Exception unused) {
            return null;
        }
    }

    public static void ZAy(Context context) {
        ZAy = context;
    }

    public static int ed(Context context, String str) {
        return ZAy(context, str, "string");
    }

    private static String pc(Context context) {
        if (f18257pc == null) {
            f18257pc = context.getPackageName();
        }
        return f18257pc;
    }

    public static int qQ(Context context, String str) {
        return ed(context).getColor(CjQ(context, str));
    }

    public static int ys(Context context, String str) {
        return ZAy(context, str, "id");
    }

    public static void ZAy(String str) {
        f18257pc = str;
    }

    public static Resources ed(Context context) {
        Resources resources = JXf;
        if (resources == null) {
            resources = null;
        }
        Context context2 = ZAy;
        if (context2 != null) {
            resources = context2.getResources();
        }
        return resources == null ? context.getResources() : resources;
    }

    public static synchronized void JXf(Context context) {
        try {
            if (TextUtils.isEmpty(ed)) {
                return;
            }
            ys = true;
        } catch (Throwable th) {
            Log.e("ResourceHelp", "makePluginResources failed", th);
        }
    }

    private static int ZAy(Context context, String str, String str2) {
        int identifier = ed(context).getIdentifier(str, str2, pc(context));
        if (identifier != 0) {
            return identifier;
        }
        if (!ys) {
            JXf(context);
            return ed(context).getIdentifier(str, str2, pc(context));
        }
        return context.getResources().getIdentifier(str, str2, pc(context));
    }

    public static int pc(Context context, String str) {
        try {
            return ZAy(context, str, "drawable");
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String ZAy(Context context, String str) {
        return ed(context).getString(ed(context, str));
    }
}
