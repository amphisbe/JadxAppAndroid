package com.mbridge.msdk.playercommon.exoplayer2.text.cea;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.UnderlineSpan;
import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;
import com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleDecoderException;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleInputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleOutputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.model.VideoRef;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes3.dex */
public final class Cea608Decoder extends CeaDecoder {
    private static final int CC_FIELD_FLAG = 1;
    private static final byte CC_IMPLICIT_DATA_HEADER = -4;
    private static final int CC_MODE_PAINT_ON = 3;
    private static final int CC_MODE_POP_ON = 2;
    private static final int CC_MODE_ROLL_UP = 1;
    private static final int CC_MODE_UNKNOWN = 0;
    private static final int CC_TYPE_FLAG = 2;
    private static final int CC_VALID_608_ID = 4;
    private static final int CC_VALID_FLAG = 4;
    private static final byte CTRL_BACKSPACE = 33;
    private static final byte CTRL_CARRIAGE_RETURN = 45;
    private static final byte CTRL_DELETE_TO_END_OF_ROW = 36;
    private static final byte CTRL_END_OF_CAPTION = 47;
    private static final byte CTRL_ERASE_DISPLAYED_MEMORY = 44;
    private static final byte CTRL_ERASE_NON_DISPLAYED_MEMORY = 46;
    private static final byte CTRL_RESUME_CAPTION_LOADING = 32;
    private static final byte CTRL_RESUME_DIRECT_CAPTIONING = 41;
    private static final byte CTRL_ROLL_UP_CAPTIONS_2_ROWS = 37;
    private static final byte CTRL_ROLL_UP_CAPTIONS_3_ROWS = 38;
    private static final byte CTRL_ROLL_UP_CAPTIONS_4_ROWS = 39;
    private static final int DEFAULT_CAPTIONS_ROW_COUNT = 4;
    private static final int NTSC_CC_FIELD_1 = 0;
    private static final int NTSC_CC_FIELD_2 = 1;
    private static final int STYLE_ITALICS = 7;
    private static final int STYLE_UNCHANGED = 8;
    private int captionMode;
    private int captionRowCount;
    private List<Cue> cues;
    private List<Cue> lastCues;
    private final int packetLength;
    private byte repeatableControlCc1;
    private byte repeatableControlCc2;
    private boolean repeatableControlSet;
    private final int selectedField;
    private static final int[] ROW_INDICES = {11, 1, 3, 12, 14, 5, 7, 9};
    private static final int[] COLUMN_INDICES = {0, 4, 8, 12, 16, 20, 24, 28};
    private static final int[] STYLE_COLORS = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
    private static final int[] BASIC_CHARACTER_SET = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, VideoRef.VALUE_VIDEO_REF_FIRST_SUB_VID, 93, VideoRef.VALUE_VIDEO_REF_PALLAS_VID_LABELS, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};
    private static final int[] SPECIAL_CHARACTER_SET = {174, 176, 189, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 8482, 162, 163, 9834, 224, 32, VideoRef.VALUE_VIDEO_REF_CATEGORY, 226, VideoRef.VALUE_VIDEO_REF_ORIGINAL_AUDIO_INFO_LIST, 238, 244, 251};
    private static final int[] SPECIAL_ES_FR_CHARACTER_SET = {MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_COUNT, 201, 211, 218, 220, 252, AVMDLDataLoader.KeyIsLoaderFactoryP2PLevel, 161, 42, 39, 8212, 169, 8480, AVMDLDataLoader.KeyIsSpeedEngineSetting, AVMDLDataLoader.KeyIsEnableSpeedPredict, AVMDLDataLoader.KeyIsP2PConfigStr, 192, MediaPlayer.MEDIA_PLAYER_OPTION_JX_CODEC_LOW_LATENCY, 199, 200, 202, 203, VideoRef.VALUE_VIDEO_REF_AI_BARRAGE_URL, 206, 207, VideoRef.VALUE_VIDEO_REF_SUBTITLE_POSITION_X, 212, 217, 249, 219, 171, 187};
    private static final int[] SPECIAL_PT_DE_CHARACTER_SET = {MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO, VideoRef.VALUE_VIDEO_REF_POPULARITY_LEVEL, 205, 204, VideoRef.VALUE_VIDEO_REF_CONST_DEPTH, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, MediaPlayer.MEDIA_PLAYER_OPTION_PRE_DECODE_AUTO_PAUSE, VideoRef.VALUE_VIDEO_REF_CODEC_HAS_h266, 214, 246, 223, 165, 164, 9474, MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY, VideoRef.VALUE_VIDEO_REF_HAS_EMBEDED_SUBTITLE, 216, 248, 9484, 9488, 9492, 9496};
    private final ParsableByteArray ccData = new ParsableByteArray();
    private final ArrayList<CueBuilder> cueBuilders = new ArrayList<>();
    private CueBuilder currentCueBuilder = new CueBuilder(0, 4);

    public static class CueBuilder {
        private static final int BASE_ROW = 15;
        private static final int SCREEN_CHARWIDTH = 32;
        private int captionMode;
        private int captionRowCount;
        private int indent;
        private int row;
        private int tabOffset;
        private final List<CueStyle> cueStyles = new ArrayList();
        private final List<SpannableString> rolledUpCaptions = new ArrayList();
        private final StringBuilder captionStringBuilder = new StringBuilder();

        public static class CueStyle {
            public int start;
            public final int style;
            public final boolean underline;

            public CueStyle(int i7, boolean z3, int i9) {
                this.style = i7;
                this.underline = z3;
                this.start = i9;
            }
        }

        public CueBuilder(int i7, int i9) {
            reset(i7);
            setCaptionRowCount(i9);
        }

        private static void setColorSpan(SpannableStringBuilder spannableStringBuilder, int i7, int i9, int i10) {
            if (i10 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i10), i7, i9, 33);
        }

        private static void setItalicSpan(SpannableStringBuilder spannableStringBuilder, int i7, int i9) {
            e.n(2, i7, i9, 33, spannableStringBuilder);
        }

        private static void setUnderlineSpan(SpannableStringBuilder spannableStringBuilder, int i7, int i9) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i7, i9, 33);
        }

        public void append(char c5) {
            this.captionStringBuilder.append(c5);
        }

        public void backspace() {
            int length = this.captionStringBuilder.length();
            if (length > 0) {
                this.captionStringBuilder.delete(length - 1, length);
                for (int size = this.cueStyles.size() - 1; size >= 0; size--) {
                    CueStyle cueStyle = this.cueStyles.get(size);
                    int i7 = cueStyle.start;
                    if (i7 != length) {
                        return;
                    }
                    cueStyle.start = i7 - 1;
                }
            }
        }

        public Cue build() {
            int i7;
            float f5;
            int i9;
            int i10;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i11 = 0; i11 < this.rolledUpCaptions.size(); i11++) {
                spannableStringBuilder.append((CharSequence) this.rolledUpCaptions.get(i11));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) buildSpannableString());
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int i12 = this.indent + this.tabOffset;
            int length = (32 - i12) - spannableStringBuilder.length();
            int i13 = i12 - length;
            if (this.captionMode == 2 && (Math.abs(i13) < 3 || length < 0)) {
                f5 = 0.5f;
                i7 = 1;
            } else if (this.captionMode != 2 || i13 <= 0) {
                i7 = 0;
                f5 = ((i12 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f5 = (((32 - length) / 32.0f) * 0.8f) + 0.1f;
                i7 = 2;
            }
            if (this.captionMode == 1 || (i9 = this.row) > 7) {
                i9 = this.row - 17;
                i10 = 2;
            } else {
                i10 = 0;
            }
            return new Cue(spannableStringBuilder, Layout.Alignment.ALIGN_NORMAL, i9, 1, i10, f5, i7, Float.MIN_VALUE);
        }

        public SpannableString buildSpannableString() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.captionStringBuilder);
            int length = spannableStringBuilder.length();
            int i7 = -1;
            int i9 = -1;
            int i10 = -1;
            int i11 = -1;
            int i12 = 0;
            int i13 = 0;
            boolean z3 = false;
            while (i12 < this.cueStyles.size()) {
                CueStyle cueStyle = this.cueStyles.get(i12);
                boolean z7 = cueStyle.underline;
                int i14 = cueStyle.style;
                if (i14 != 8) {
                    boolean z10 = i14 == 7;
                    if (i14 != 7) {
                        i11 = Cea608Decoder.STYLE_COLORS[i14];
                    }
                    z3 = z10;
                }
                int i15 = cueStyle.start;
                i12++;
                if (i15 != (i12 < this.cueStyles.size() ? this.cueStyles.get(i12).start : length)) {
                    if (i7 != -1 && !z7) {
                        setUnderlineSpan(spannableStringBuilder, i7, i15);
                        i7 = -1;
                    } else if (i7 == -1 && z7) {
                        i7 = i15;
                    }
                    if (i9 != -1 && !z3) {
                        setItalicSpan(spannableStringBuilder, i9, i15);
                        i9 = -1;
                    } else if (i9 == -1 && z3) {
                        i9 = i15;
                    }
                    if (i11 != i10) {
                        setColorSpan(spannableStringBuilder, i13, i15, i10);
                        i10 = i11;
                        i13 = i15;
                    }
                }
            }
            if (i7 != -1 && i7 != length) {
                setUnderlineSpan(spannableStringBuilder, i7, length);
            }
            if (i9 != -1 && i9 != length) {
                setItalicSpan(spannableStringBuilder, i9, length);
            }
            if (i13 != length) {
                setColorSpan(spannableStringBuilder, i13, length, i10);
            }
            return new SpannableString(spannableStringBuilder);
        }

        public int getRow() {
            return this.row;
        }

        public boolean isEmpty() {
            return this.cueStyles.isEmpty() && this.rolledUpCaptions.isEmpty() && this.captionStringBuilder.length() == 0;
        }

        public void reset(int i7) {
            this.captionMode = i7;
            this.cueStyles.clear();
            this.rolledUpCaptions.clear();
            this.captionStringBuilder.setLength(0);
            this.row = 15;
            this.indent = 0;
            this.tabOffset = 0;
        }

        public void rollUp() {
            this.rolledUpCaptions.add(buildSpannableString());
            this.captionStringBuilder.setLength(0);
            this.cueStyles.clear();
            int iMin = Math.min(this.captionRowCount, this.row);
            while (this.rolledUpCaptions.size() >= iMin) {
                this.rolledUpCaptions.remove(0);
            }
        }

        public void setCaptionRowCount(int i7) {
            this.captionRowCount = i7;
        }

        public void setIndent(int i7) {
            this.indent = i7;
        }

        public void setRow(int i7) {
            this.row = i7;
        }

        public void setStyle(int i7, boolean z3) {
            this.cueStyles.add(new CueStyle(i7, z3, this.captionStringBuilder.length()));
        }

        public void setTab(int i7) {
            this.tabOffset = i7;
        }

        public String toString() {
            return this.captionStringBuilder.toString();
        }
    }

    public Cea608Decoder(String str, int i7) {
        this.packetLength = MimeTypes.APPLICATION_MP4CEA608.equals(str) ? 2 : 3;
        if (i7 == 3 || i7 == 4) {
            this.selectedField = 2;
        } else {
            this.selectedField = 1;
        }
        setCaptionMode(0);
        resetCueBuilders();
    }

    private static char getChar(byte b8) {
        return (char) BASIC_CHARACTER_SET[(b8 & ByteCompanionObject.MAX_VALUE) - 32];
    }

    private List<Cue> getDisplayCues() {
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < this.cueBuilders.size(); i7++) {
            Cue cueBuild = this.cueBuilders.get(i7).build();
            if (cueBuild != null) {
                arrayList.add(cueBuild);
            }
        }
        return arrayList;
    }

    private static char getExtendedEsFrChar(byte b8) {
        return (char) SPECIAL_ES_FR_CHARACTER_SET[b8 & 31];
    }

    private static char getExtendedPtDeChar(byte b8) {
        return (char) SPECIAL_PT_DE_CHARACTER_SET[b8 & 31];
    }

    private static char getSpecialChar(byte b8) {
        return (char) SPECIAL_CHARACTER_SET[b8 & 15];
    }

    private boolean handleCtrl(byte b8, byte b10) {
        boolean zIsRepeatable = isRepeatable(b8);
        if (zIsRepeatable) {
            if (this.repeatableControlSet && this.repeatableControlCc1 == b8 && this.repeatableControlCc2 == b10) {
                this.repeatableControlSet = false;
                return true;
            }
            this.repeatableControlSet = true;
            this.repeatableControlCc1 = b8;
            this.repeatableControlCc2 = b10;
        }
        if (isMidrowCtrlCode(b8, b10)) {
            handleMidrowCtrl(b10);
        } else if (isPreambleAddressCode(b8, b10)) {
            handlePreambleAddressCode(b8, b10);
        } else if (isTabCtrlCode(b8, b10)) {
            this.currentCueBuilder.setTab(b10 - 32);
        } else if (isMiscCode(b8, b10)) {
            handleMiscCode(b10);
        }
        return zIsRepeatable;
    }

    private void handleMidrowCtrl(byte b8) {
        this.currentCueBuilder.append(' ');
        this.currentCueBuilder.setStyle((b8 >> 1) & 7, (b8 & 1) == 1);
    }

    private void handleMiscCode(byte b8) {
        if (b8 == 32) {
            setCaptionMode(2);
            return;
        }
        if (b8 == 41) {
            setCaptionMode(3);
            return;
        }
        switch (b8) {
            case 37:
                setCaptionMode(1);
                setCaptionRowCount(2);
                break;
            case 38:
                setCaptionMode(1);
                setCaptionRowCount(3);
                break;
            case 39:
                setCaptionMode(1);
                setCaptionRowCount(4);
                break;
            default:
                int i7 = this.captionMode;
                if (i7 != 0) {
                    if (b8 != 33) {
                        switch (b8) {
                            case 44:
                                this.cues = null;
                                if (i7 == 1 || i7 == 3) {
                                    resetCueBuilders();
                                }
                                break;
                            case 45:
                                if (i7 == 1 && !this.currentCueBuilder.isEmpty()) {
                                    this.currentCueBuilder.rollUp();
                                    break;
                                }
                                break;
                            case 46:
                                resetCueBuilders();
                                break;
                            case 47:
                                this.cues = getDisplayCues();
                                resetCueBuilders();
                                break;
                        }
                    } else {
                        this.currentCueBuilder.backspace();
                        break;
                    }
                }
                break;
        }
    }

    private void handlePreambleAddressCode(byte b8, byte b10) {
        int i7 = ROW_INDICES[b8 & 7];
        if ((b10 & CTRL_RESUME_CAPTION_LOADING) != 0) {
            i7++;
        }
        if (i7 != this.currentCueBuilder.getRow()) {
            if (this.captionMode != 1 && !this.currentCueBuilder.isEmpty()) {
                CueBuilder cueBuilder = new CueBuilder(this.captionMode, this.captionRowCount);
                this.currentCueBuilder = cueBuilder;
                this.cueBuilders.add(cueBuilder);
            }
            this.currentCueBuilder.setRow(i7);
        }
        boolean z3 = (b10 & 16) == 16;
        boolean z7 = (b10 & 1) == 1;
        int i9 = (b10 >> 1) & 7;
        this.currentCueBuilder.setStyle(z3 ? 8 : i9, z7);
        if (z3) {
            this.currentCueBuilder.setIndent(COLUMN_INDICES[i9]);
        }
    }

    private static boolean isMidrowCtrlCode(byte b8, byte b10) {
        return (b8 & 247) == 17 && (b10 & 240) == 32;
    }

    private static boolean isMiscCode(byte b8, byte b10) {
        return (b8 & 247) == 20 && (b10 & 240) == 32;
    }

    private static boolean isPreambleAddressCode(byte b8, byte b10) {
        return (b8 & 240) == 16 && (b10 & 192) == 64;
    }

    private static boolean isRepeatable(byte b8) {
        return (b8 & 240) == 16;
    }

    private static boolean isTabCtrlCode(byte b8, byte b10) {
        return (b8 & 247) == 23 && b10 >= 33 && b10 <= 35;
    }

    private void resetCueBuilders() {
        this.currentCueBuilder.reset(this.captionMode);
        this.cueBuilders.clear();
        this.cueBuilders.add(this.currentCueBuilder);
    }

    private void setCaptionMode(int i7) {
        int i9 = this.captionMode;
        if (i9 == i7) {
            return;
        }
        this.captionMode = i7;
        resetCueBuilders();
        if (i9 == 3 || i7 == 1 || i7 == 0) {
            this.cues = null;
        }
    }

    private void setCaptionRowCount(int i7) {
        this.captionRowCount = i7;
        this.currentCueBuilder.setCaptionRowCount(i7);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaDecoder
    public Subtitle createSubtitle() {
        List<Cue> list = this.cues;
        this.lastCues = list;
        return new CeaSubtitle(list);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaDecoder
    public void decode(SubtitleInputBuffer subtitleInputBuffer) {
        int i7;
        this.ccData.reset(subtitleInputBuffer.data.array(), subtitleInputBuffer.data.limit());
        boolean z3 = false;
        boolean zHandleCtrl = false;
        while (true) {
            int iBytesLeft = this.ccData.bytesLeft();
            int i9 = this.packetLength;
            if (iBytesLeft < i9) {
                break;
            }
            byte unsignedByte = i9 == 2 ? CC_IMPLICIT_DATA_HEADER : (byte) this.ccData.readUnsignedByte();
            byte unsignedByte2 = (byte) (this.ccData.readUnsignedByte() & 127);
            byte unsignedByte3 = (byte) (this.ccData.readUnsignedByte() & 127);
            if ((unsignedByte & 6) == 4 && ((i7 = this.selectedField) != 1 || (unsignedByte & 1) == 0)) {
                if (i7 != 2 || (unsignedByte & 1) == 1) {
                    if (unsignedByte2 != 0 || unsignedByte3 != 0) {
                        if ((unsignedByte2 & 247) == 17 && (unsignedByte3 & 240) == 48) {
                            this.currentCueBuilder.append(getSpecialChar(unsignedByte3));
                        } else if ((unsignedByte2 & 246) == 18 && (unsignedByte3 & 224) == 32) {
                            this.currentCueBuilder.backspace();
                            if ((unsignedByte2 & 1) == 0) {
                                this.currentCueBuilder.append(getExtendedEsFrChar(unsignedByte3));
                            } else {
                                this.currentCueBuilder.append(getExtendedPtDeChar(unsignedByte3));
                            }
                        } else if ((unsignedByte2 & 224) == 0) {
                            zHandleCtrl = handleCtrl(unsignedByte2, unsignedByte3);
                        } else {
                            this.currentCueBuilder.append(getChar(unsignedByte2));
                            if ((unsignedByte3 & 224) != 0) {
                                this.currentCueBuilder.append(getChar(unsignedByte3));
                            }
                        }
                        z3 = true;
                    }
                }
            }
        }
        if (z3) {
            if (!zHandleCtrl) {
                this.repeatableControlSet = false;
            }
            int i10 = this.captionMode;
            if (i10 == 1 || i10 == 3) {
                this.cues = getDisplayCues();
            }
        }
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaDecoder, com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder
    public /* bridge */ /* synthetic */ SubtitleInputBuffer dequeueInputBuffer() throws SubtitleDecoderException {
        return super.dequeueInputBuffer();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaDecoder, com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder
    public /* bridge */ /* synthetic */ SubtitleOutputBuffer dequeueOutputBuffer() throws SubtitleDecoderException {
        return super.dequeueOutputBuffer();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaDecoder, com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder
    public void flush() {
        super.flush();
        this.cues = null;
        this.lastCues = null;
        setCaptionMode(0);
        setCaptionRowCount(4);
        resetCueBuilders();
        this.repeatableControlSet = false;
        this.repeatableControlCc1 = (byte) 0;
        this.repeatableControlCc2 = (byte) 0;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaDecoder, com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder
    public String getName() {
        return "Cea608Decoder";
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaDecoder
    public boolean isNewSubtitleDataAvailable() {
        return this.cues != this.lastCues;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaDecoder
    public /* bridge */ /* synthetic */ void queueInputBuffer(SubtitleInputBuffer subtitleInputBuffer) throws SubtitleDecoderException {
        super.queueInputBuffer(subtitleInputBuffer);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaDecoder, com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder
    public void release() {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaDecoder, com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleDecoder
    public /* bridge */ /* synthetic */ void setPositionUs(long j) {
        super.setPositionUs(j);
    }
}
