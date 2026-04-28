package com.bytedance.vodsetting;

import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public class MultipartBody {
    static final String BOUNDARY = UUID.randomUUID().toString();
    private static final String ENCODING = "utf-8";
    private static final String END = "\r\n";
    private static final String QUOTATION_MARK = "\"";
    private static final String TWO_HYPHENS = "--";

    public static void writeParamsEnd(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeBytes(TWO_HYPHENS + BOUNDARY + "--\r\n");
        dataOutputStream.writeBytes(END);
    }

    public static void writeStringFormParams(DataOutputStream dataOutputStream, Map<String, Object> map) throws IOException {
        for (String str : map.keySet()) {
            String strValueOf = String.valueOf(map.get(str));
            dataOutputStream.writeBytes(TWO_HYPHENS + BOUNDARY + END);
            dataOutputStream.writeBytes("Content-Disposition: form-data; name=\"" + str + "\"\r\n");
            dataOutputStream.writeBytes("Content-Type: text/plain; charset=utf-8\r\n");
            dataOutputStream.writeBytes(END);
            dataOutputStream.writeBytes(strValueOf.concat(END));
        }
        dataOutputStream.flush();
    }
}
