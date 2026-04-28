package V7;

import a5.AbstractC0702b;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.WindowManager;
import com.ss.texturerender.TextureRenderKeys;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static WindowManager f7954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f7955b = {TextureRenderKeys.KEY_IS_X, TextureRenderKeys.KEY_IS_Y, "width", "height"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static float f7956c = Resources.getSystem().getDisplayMetrics().density;

    public static JSONObject a(int i7, int i9, int i10, int i11) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(TextureRenderKeys.KEY_IS_X, i7 / f7956c);
            jSONObject.put(TextureRenderKeys.KEY_IS_Y, i9 / f7956c);
            jSONObject.put("width", i10 / f7956c);
            jSONObject.put("height", i11 / f7956c);
        } catch (JSONException e2) {
            AbstractC0702b.b("Error with creating viewStateObject", e2);
        }
        return jSONObject;
    }

    public static void b(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (NullPointerException | JSONException e2) {
            AbstractC0702b.b("JSONException during JSONObject.put for name [" + str + "]", e2);
        }
    }

    public static void c(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childViews");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
                jSONObject.put("childViews", jSONArrayOptJSONArray);
            }
            jSONArrayOptJSONArray.put(jSONObject2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public static void d(JSONObject jSONObject) {
        float f5;
        float f10;
        if (f7954a != null) {
            Point point = new Point(0, 0);
            f7954a.getDefaultDisplay().getRealSize(point);
            float f11 = point.x;
            float f12 = f7956c;
            f5 = f11 / f12;
            f10 = point.y / f12;
        } else {
            f5 = 0.0f;
            f10 = 0.0f;
        }
        try {
            jSONObject.put("width", f5);
            jSONObject.put("height", f10);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00cf A[EDGE_INSN: B:58:0x00cf->B:66:0x00ea BREAK  A[LOOP:1: B:60:0x00d2->B:65:0x00e7]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean e(org.json.JSONObject r9, org.json.JSONObject r10) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: V7.b.e(org.json.JSONObject, org.json.JSONObject):boolean");
    }
}
