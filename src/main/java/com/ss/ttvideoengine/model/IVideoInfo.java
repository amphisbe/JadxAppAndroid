package com.ss.ttvideoengine.model;

import androidx.annotation.Nullable;
import com.ss.ttvideoengine.Resolution;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public interface IVideoInfo {
    int fromMediaInfoJsonObject(JSONObject jSONObject);

    @Nullable
    MediaBitrateFitterInfo getBitrateFitterInfo();

    int getMediatype();

    Resolution getResolution();

    boolean getValueBool(int i7);

    float getValueFloat(int i7);

    int getValueInt(int i7);

    long getValueLong(int i7);

    String getValueStr(int i7);

    String[] getValueStrArr(int i7);

    @Nullable
    JSONObject toBashJsonObject();

    Map<String, Object> toMediaInfo();
}
