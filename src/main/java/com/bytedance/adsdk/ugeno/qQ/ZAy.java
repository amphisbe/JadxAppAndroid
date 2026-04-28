package com.bytedance.adsdk.ugeno.qQ;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.qQ.ZAy$ZAy, reason: collision with other inner class name */
    public static class C0063ZAy {
        public float[] JXf;
        public GradientDrawable.Orientation ZAy;
        public int[] ed;
    }

    public static boolean JXf(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("linear-gradient");
    }

    public static int ZAy(String str) {
        return ZAy(str, -16777216);
    }

    public static C0063ZAy ed(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            String strSubstring = str.substring(str.indexOf("(") + 1, str.lastIndexOf(")"));
            if (TextUtils.isEmpty(strSubstring)) {
                return null;
            }
            int iZAy = ZAy(strSubstring, '%');
            int iIndexOf = strSubstring.indexOf(",");
            String strSubstring2 = strSubstring.substring(0, iIndexOf);
            C0063ZAy c0063ZAy = new C0063ZAy();
            c0063ZAy.ZAy = pc(strSubstring2);
            String strSubstring3 = strSubstring.substring(iIndexOf + 1);
            int[] iArr = new int[iZAy];
            float[] fArr = new float[iZAy];
            for (int i7 = 0; i7 < iZAy; i7++) {
                int iIndexOf2 = strSubstring3.indexOf("%");
                String strTrim = strSubstring3.substring(0, iIndexOf2 + 1).trim();
                int iIndexOf3 = (strTrim.contains("rgba") ? strTrim.indexOf(")") : strTrim.indexOf(" ")) + 1;
                iArr[i7] = ZAy(strTrim.substring(0, iIndexOf3).trim());
                fArr[i7] = JXf.ZAy(strTrim.substring(iIndexOf3, strTrim.indexOf("%")).trim(), 0.0f) / 100.0f;
                int i9 = iIndexOf2 + 2;
                if (strSubstring3.length() <= i9) {
                    break;
                }
                strSubstring3 = strSubstring3.substring(i9);
            }
            if (iZAy < 2) {
                return null;
            }
            c0063ZAy.ed = iArr;
            c0063ZAy.JXf = fArr;
            return c0063ZAy;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static GradientDrawable.Orientation pc(String str) {
        try {
            int i7 = str.contains("deg") ? Integer.parseInt(str.substring(0, str.length() - 3).trim()) : Integer.parseInt(str);
            return i7 == 90 ? GradientDrawable.Orientation.LEFT_RIGHT : i7 == 180 ? GradientDrawable.Orientation.TOP_BOTTOM : i7 == 270 ? GradientDrawable.Orientation.RIGHT_LEFT : i7 == 135 ? GradientDrawable.Orientation.TL_BR : i7 == 45 ? GradientDrawable.Orientation.BL_TR : GradientDrawable.Orientation.BOTTOM_TOP;
        } catch (Exception unused) {
            return GradientDrawable.Orientation.LEFT_RIGHT;
        }
    }

    public static int ZAy(String str, int i7) {
        if (TextUtils.isEmpty(str)) {
            return i7;
        }
        if (str.equals("transparent")) {
            return 0;
        }
        if (str.charAt(0) == '#' && str.length() == 4) {
            StringBuilder sb2 = new StringBuilder("#");
            char[] charArray = str.toCharArray();
            for (int i9 = 1; i9 < charArray.length; i9++) {
                sb2.append(charArray[i9]);
                sb2.append(charArray[i9]);
            }
            return Color.parseColor(sb2.toString());
        }
        if (str.charAt(0) == '#' && str.length() == 7) {
            return Color.parseColor(str);
        }
        if (str.charAt(0) == '#' && str.length() == 9) {
            return Color.parseColor(str);
        }
        if (!str.startsWith("rgba")) {
            return -16777216;
        }
        String[] strArrSplit = str.substring(str.indexOf("(") + 1, str.indexOf(")")).split(",");
        if (strArrSplit == null || strArrSplit.length != 4) {
            return i7;
        }
        return (((int) ((Float.parseFloat(strArrSplit[3]) * 255.0f) + 0.5f)) << 24) | (((int) Float.parseFloat(strArrSplit[0])) << 16) | (((int) Float.parseFloat(strArrSplit[1])) << 8) | ((int) Float.parseFloat(strArrSplit[2]));
    }

    public static int ZAy(String str, char c5) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        int i7 = 0;
        for (int i9 = 0; i9 < str.length(); i9++) {
            if (str.charAt(i9) == c5) {
                i7++;
            }
        }
        return i7;
    }

    public static int ZAy(int i7, int i9) {
        if (i9 < 0 || i9 > 255) {
            Log.e("ColorUtils", "alpha must be between 0 and 255. ");
            i9 = 255;
        }
        return (i7 & 16777215) | (i9 << 24);
    }
}
