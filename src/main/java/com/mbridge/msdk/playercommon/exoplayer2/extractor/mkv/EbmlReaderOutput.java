package com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv;

import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes3.dex */
interface EbmlReaderOutput {
    public static final int TYPE_BINARY = 4;
    public static final int TYPE_FLOAT = 5;
    public static final int TYPE_MASTER = 1;
    public static final int TYPE_STRING = 3;
    public static final int TYPE_UNKNOWN = 0;
    public static final int TYPE_UNSIGNED_INT = 2;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ElementType {
    }

    void binaryElement(int i7, int i9, ExtractorInput extractorInput) throws InterruptedException, IOException;

    void endMasterElement(int i7) throws ParserException;

    void floatElement(int i7, double d9) throws ParserException;

    int getElementType(int i7);

    void integerElement(int i7, long j) throws ParserException;

    boolean isLevel1Element(int i7);

    void startMasterElement(int i7, long j, long j9) throws ParserException;

    void stringElement(int i7, String str) throws ParserException;
}
