package K4;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f4698f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f4699g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4700h;

    public e(JSONObject component) throws JSONException {
        Intrinsics.checkNotNullParameter(component, "component");
        String string = component.getString("class_name");
        Intrinsics.checkNotNullExpressionValue(string, "component.getString(PATH_CLASS_NAME_KEY)");
        this.f4693a = string;
        this.f4694b = component.optInt(TextureRenderKeys.KEY_IS_INDEX, -1);
        this.f4695c = component.optInt("id");
        String strOptString = component.optString(MimeTypes.BASE_TYPE_TEXT);
        Intrinsics.checkNotNullExpressionValue(strOptString, "component.optString(PATH_TEXT_KEY)");
        this.f4696d = strOptString;
        String strOptString2 = component.optString(ITTVideoEngineEventSource.KEY_TAG);
        Intrinsics.checkNotNullExpressionValue(strOptString2, "component.optString(PATH_TAG_KEY)");
        this.f4697e = strOptString2;
        String strOptString3 = component.optString("description");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "component.optString(PATH_DESCRIPTION_KEY)");
        this.f4698f = strOptString3;
        String strOptString4 = component.optString("hint");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "component.optString(PATH_HINT_KEY)");
        this.f4699g = strOptString4;
        this.f4700h = component.optInt("match_bitmask");
    }
}
