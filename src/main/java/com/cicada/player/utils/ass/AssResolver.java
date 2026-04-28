package com.cicada.player.utils.ass;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.kuaishou.weapon.p0.t;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class AssResolver {
    private static final String TAG = "AssResolver";
    public static final String TEXT_PATTERN = "\\{[^\\{]+\\}";
    public static final Pattern pattern = Pattern.compile(TEXT_PATTERN);
    private AssHeader mAssHeader;
    private TextViewPool mTextViewPool;
    private int videoDisplayWidth = -1;
    private int videoDisplayHeight = -1;

    public static class ContentAttribute {
        public String fontName;
        public double fontSize;
        public int mBackColour;
        public boolean mBold;
        public int mBorderStyle;
        public boolean mItalic;
        public int mOutlineColour;
        public double mOutlineWidth;
        public int mPrimaryColour;
        public int mSecondaryColour;
        public double mShadow;
        public boolean mStrikeOut;
        public boolean mUnderline;
        public String overrideStyle;
        public String text;

        private ContentAttribute() {
        }

        public String toString() {
            return "ContentAttribute{text='" + this.text + "', overrideStyle='" + this.overrideStyle + "', fontName='" + this.fontName + "', fontSize=" + this.fontSize + ", mPrimaryColour=" + this.mPrimaryColour + ", mSecondaryColour=" + this.mSecondaryColour + ", mBold=" + this.mBold + ", mItalic=" + this.mItalic + ", mUnderline=" + this.mUnderline + ", mStrikeOut=" + this.mStrikeOut + ", mOutlineColour=" + this.mOutlineColour + ", mOutlineWidth=" + this.mOutlineWidth + ", mBorderStyle=" + this.mBorderStyle + ", mBackColour=" + this.mBackColour + ", mShadow=" + this.mShadow + '}';
        }
    }

    public static class LocationAttribute {
        public int mAlignment;
        public double mAngle;
        public double mScaleX;
        public double mScaleY;
        public int marginL;
        public int marginR;
        public int marginV;
        public double posX;
        public double posY;

        private LocationAttribute() {
        }
    }

    public AssResolver(Context context) {
        this.mTextViewPool = new TextViewPool(context);
    }

    private String convertRgbColor(String str) {
        StringBuilder sb2;
        String strSubstring;
        if (str.length() == 8) {
            sb2 = new StringBuilder();
            sb2.append(str.substring(6, 8));
            sb2.append(str.substring(4, 6));
            strSubstring = str.substring(2, 4);
        } else {
            sb2 = new StringBuilder();
            sb2.append(str.substring(4, 6));
            sb2.append(str.substring(2, 4));
            strSubstring = str.substring(0, 2);
        }
        sb2.append(strSubstring);
        return sb2.toString();
    }

    private void fillContentAttribute(AssStyle assStyle, LinkedList<ContentAttribute> linkedList, LocationAttribute locationAttribute) {
        Map<String, Object> overrideStyle;
        int size = linkedList.size();
        for (int i7 = 0; i7 < size; i7++) {
            ContentAttribute contentAttribute = linkedList.get(i7);
            contentAttribute.text = contentAttribute.text.replace("\\N", "\n").replace("\\n", "\n");
            contentAttribute.fontName = assStyle.mFontName;
            contentAttribute.fontSize = scaleYSize(assStyle.mFontSize);
            contentAttribute.mBold = assStyle.mBold == 1;
            contentAttribute.mItalic = assStyle.mItalic == 1;
            contentAttribute.mStrikeOut = assStyle.mStrikeOut == 1;
            contentAttribute.mUnderline = assStyle.mUnderline == 1;
            contentAttribute.mBorderStyle = assStyle.mBorderStyle;
            contentAttribute.mOutlineWidth = scaleYSize(assStyle.mOutline);
            contentAttribute.mShadow = scaleYSize(assStyle.mShadow);
            contentAttribute.mBackColour = rgbaToArgb(assStyle.mBackColour);
            contentAttribute.mOutlineColour = rgbaToArgb(assStyle.mOutlineColour);
            contentAttribute.mPrimaryColour = rgbaToArgb(assStyle.mPrimaryColour);
            contentAttribute.mSecondaryColour = rgbaToArgb(assStyle.mSecondaryColour);
            if (!TextUtils.isEmpty(contentAttribute.overrideStyle) && (overrideStyle = parseOverrideStyle(contentAttribute.overrideStyle)) != null) {
                if (overrideStyle.containsKey("primaryColour")) {
                    contentAttribute.mPrimaryColour = ((Integer) overrideStyle.get("primaryColour")).intValue();
                }
                if (overrideStyle.containsKey("strikeOut")) {
                    contentAttribute.mStrikeOut = ((Boolean) overrideStyle.get("strikeOut")).booleanValue();
                }
                if (overrideStyle.containsKey(TtmlNode.UNDERLINE)) {
                    contentAttribute.mUnderline = ((Boolean) overrideStyle.get(TtmlNode.UNDERLINE)).booleanValue();
                }
                if (overrideStyle.containsKey(TtmlNode.ITALIC)) {
                    contentAttribute.mItalic = ((Boolean) overrideStyle.get(TtmlNode.ITALIC)).booleanValue();
                }
                if (overrideStyle.containsKey(TtmlNode.BOLD)) {
                    contentAttribute.mBold = ((Boolean) overrideStyle.get(TtmlNode.BOLD)).booleanValue();
                }
                if (overrideStyle.containsKey(TtmlNode.ATTR_TTS_FONT_SIZE)) {
                    contentAttribute.fontSize = scaleYSize(((Double) overrideStyle.get(TtmlNode.ATTR_TTS_FONT_SIZE)).doubleValue());
                }
                if (overrideStyle.containsKey("fontName")) {
                    contentAttribute.fontName = (String) overrideStyle.get("fontName");
                }
                if (overrideStyle.containsKey("posX")) {
                    locationAttribute.posX = ((Double) overrideStyle.get("posX")).doubleValue();
                }
                if (overrideStyle.containsKey("posY")) {
                    locationAttribute.posY = ((Double) overrideStyle.get("posY")).doubleValue();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bf A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.text.SpannableStringBuilder getFinalStr(java.util.LinkedList<com.cicada.player.utils.ass.AssResolver.ContentAttribute> r10) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cicada.player.utils.ass.AssResolver.getFinalStr(java.util.LinkedList):android.text.SpannableStringBuilder");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:24:0x0070. Please report as an issue. */
    private RelativeLayout.LayoutParams getLayoutParams(LocationAttribute locationAttribute, float f5, float f10) {
        int iScaleXSize;
        int iScaleYSize;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        double d9 = locationAttribute.posX;
        if (d9 > 0.0d || locationAttribute.posY > 0.0d) {
            int i7 = locationAttribute.mAlignment;
            double dScaleXSize = scaleXSize(d9);
            double dScaleYSize = scaleYSize(locationAttribute.posY);
            switch (i7) {
                case 1:
                    layoutParams.leftMargin = (int) dScaleXSize;
                    iScaleYSize = (int) (dScaleYSize - ((double) f10));
                    break;
                case 2:
                default:
                    f5 /= 2.0f;
                    dScaleXSize -= (double) f5;
                    layoutParams.leftMargin = (int) dScaleXSize;
                    iScaleYSize = (int) (dScaleYSize - ((double) f10));
                    break;
                case 3:
                    dScaleXSize -= (double) f5;
                    layoutParams.leftMargin = (int) dScaleXSize;
                    iScaleYSize = (int) (dScaleYSize - ((double) f10));
                    break;
                case 4:
                    layoutParams.leftMargin = (int) dScaleXSize;
                    f10 /= 2.0f;
                    iScaleYSize = (int) (dScaleYSize - ((double) f10));
                    break;
                case 5:
                    f5 /= 2.0f;
                    dScaleXSize -= (double) f5;
                    layoutParams.leftMargin = (int) dScaleXSize;
                    f10 /= 2.0f;
                    iScaleYSize = (int) (dScaleYSize - ((double) f10));
                    break;
                case 6:
                    dScaleXSize -= (double) f5;
                    layoutParams.leftMargin = (int) dScaleXSize;
                    f10 /= 2.0f;
                    iScaleYSize = (int) (dScaleYSize - ((double) f10));
                    break;
                case 7:
                    iScaleXSize = (int) scaleXSize(dScaleXSize);
                    layoutParams.leftMargin = iScaleXSize;
                    iScaleYSize = (int) scaleYSize(dScaleYSize);
                    break;
                case 8:
                    f5 /= 2.0f;
                    iScaleXSize = (int) (dScaleXSize - ((double) f5));
                    layoutParams.leftMargin = iScaleXSize;
                    iScaleYSize = (int) scaleYSize(dScaleYSize);
                    break;
                case 9:
                    iScaleXSize = (int) (dScaleXSize - ((double) f5));
                    layoutParams.leftMargin = iScaleXSize;
                    iScaleYSize = (int) scaleYSize(dScaleYSize);
                    break;
            }
        } else {
            switch (locationAttribute.mAlignment) {
                case 1:
                    layoutParams.addRule(12);
                    layoutParams.addRule(9);
                    break;
                case 2:
                default:
                    layoutParams.addRule(12);
                    layoutParams.addRule(14);
                    break;
                case 3:
                    layoutParams.addRule(12);
                    layoutParams.addRule(11);
                    break;
                case 4:
                    layoutParams.addRule(15);
                    layoutParams.addRule(9);
                    break;
                case 5:
                    layoutParams.addRule(13);
                    break;
                case 6:
                    layoutParams.addRule(15);
                    layoutParams.addRule(11);
                    break;
                case 7:
                    layoutParams.addRule(10);
                    layoutParams.addRule(9);
                    break;
                case 8:
                    layoutParams.addRule(10);
                    layoutParams.addRule(14);
                    break;
                case 9:
                    layoutParams.addRule(10);
                    layoutParams.addRule(11);
                    break;
            }
            layoutParams.leftMargin = locationAttribute.marginL;
            layoutParams.rightMargin = locationAttribute.marginR;
            iScaleYSize = locationAttribute.marginV;
        }
        layoutParams.topMargin = iScaleYSize;
        return layoutParams;
    }

    private LocationAttribute getLocationAttribute(AssDialogue assDialogue, AssStyle assStyle) {
        LocationAttribute locationAttribute = new LocationAttribute();
        locationAttribute.mAlignment = assStyle.mAlignment;
        locationAttribute.marginL = assStyle.mMarginL;
        locationAttribute.marginR = assStyle.mMarginR;
        locationAttribute.marginV = assStyle.mMarginV;
        int i7 = assDialogue.mMarginL;
        if (i7 != 0) {
            locationAttribute.marginL = i7;
        }
        int i9 = assDialogue.mMarginR;
        if (i9 != 0) {
            locationAttribute.marginR = i9;
        }
        int i10 = assDialogue.mMarginV;
        if (i10 != 0) {
            locationAttribute.marginV = i10;
        }
        locationAttribute.mAngle = assStyle.mAngle;
        locationAttribute.mScaleX = assStyle.mScaleX;
        locationAttribute.mScaleY = assStyle.mScaleY;
        return locationAttribute;
    }

    private Map<String, Object> parseOverrideStyle(String str) {
        StringBuilder sb2;
        String strSubstring;
        Object objValueOf;
        String str2;
        String strReplaceAll = str.substring(str.indexOf("{") + 1, str.lastIndexOf("}")).replaceAll("\\\\", "\\$");
        if (!strReplaceAll.contains("$")) {
            return null;
        }
        HashMap map = new HashMap();
        for (String str3 : strReplaceAll.split("\\$")) {
            if (str3.startsWith("fn")) {
                objValueOf = str3.substring(2).trim();
                str2 = "fontName";
            } else {
                if (str3.startsWith("fs")) {
                    try {
                        map.put(TtmlNode.ATTR_TTS_FONT_SIZE, Double.valueOf(str3.substring(2).trim()));
                    } catch (Exception unused) {
                    }
                } else if (str3.startsWith("b")) {
                    objValueOf = Boolean.valueOf(str3.startsWith("b1"));
                    str2 = TtmlNode.BOLD;
                } else if (str3.startsWith(t.f21488e)) {
                    objValueOf = Boolean.valueOf(str3.startsWith("i1"));
                    str2 = TtmlNode.ITALIC;
                } else if (str3.startsWith(t.f21492i)) {
                    objValueOf = Boolean.valueOf(str3.startsWith("u1"));
                    str2 = TtmlNode.UNDERLINE;
                } else if (str3.startsWith(t.f21490g)) {
                    objValueOf = Boolean.valueOf(str3.startsWith("s1"));
                    str2 = "strikeOut";
                } else if (str3.startsWith("c&H") || str3.startsWith("1c&H")) {
                    String strTrim = str3.substring(0, str3.lastIndexOf("&")).trim();
                    if (strTrim.startsWith("c&H")) {
                        sb2 = new StringBuilder("#");
                        strSubstring = strTrim.substring(3);
                    } else {
                        sb2 = new StringBuilder("#");
                        strSubstring = strTrim.substring(4);
                    }
                    sb2.append(convertRgbColor(strSubstring.trim()));
                    objValueOf = Integer.valueOf(Color.parseColor(sb2.toString()));
                    str2 = "primaryColour";
                } else if (str3.startsWith("pos")) {
                    String[] strArrSplit = str3.substring(4, str3.length() - 1).split(",");
                    map.put("posX", Double.valueOf(strArrSplit[0]));
                    objValueOf = Double.valueOf(strArrSplit[1]);
                    str2 = "posY";
                }
            }
            map.put(str2, objValueOf);
        }
        return map;
    }

    private int rgbaToArgb(int i7) {
        return Color.parseColor("#" + String.format("%02x", Integer.valueOf(255 - (i7 & 255))) + String.format("%06x", Integer.valueOf(i7 >>> 8)));
    }

    private double scaleXSize(double d9) {
        int i7;
        int i9 = this.videoDisplayWidth;
        return (i9 <= 0 || (i7 = this.mAssHeader.mPlayResX) <= 0) ? d9 : (d9 * ((double) i9)) / ((double) i7);
    }

    private double scaleYSize(double d9) {
        int i7;
        int i9 = this.videoDisplayHeight;
        return (i9 <= 0 || (i7 = this.mAssHeader.mPlayResY) <= 0) ? d9 : (d9 * ((double) i9)) / ((double) i7);
    }

    private LinkedList<ContentAttribute> splitContent(AssDialogue assDialogue) {
        ContentAttribute contentAttribute;
        LinkedList<ContentAttribute> linkedList = new LinkedList<>();
        Matcher matcher = pattern.matcher(assDialogue.mText);
        if (matcher.find()) {
            String[] strArrSplit = assDialogue.mText.split(TEXT_PATTERN, -1);
            for (int i7 = 0; i7 < strArrSplit.length; i7++) {
                if (TextUtils.isEmpty(strArrSplit[i7])) {
                    contentAttribute = null;
                } else {
                    contentAttribute = new ContentAttribute();
                    contentAttribute.text = strArrSplit[i7];
                }
                if (i7 != 0) {
                    String strGroup = matcher.group();
                    if (contentAttribute != null) {
                        contentAttribute.overrideStyle = strGroup;
                    }
                }
                if (contentAttribute != null) {
                    linkedList.add(contentAttribute);
                }
            }
        } else {
            ContentAttribute contentAttribute2 = new ContentAttribute();
            contentAttribute2.text = assDialogue.mText;
            linkedList.add(contentAttribute2);
        }
        return linkedList;
    }

    public void destroy() {
    }

    public void dismiss(AssTextView assTextView) {
        TextViewPool textViewPool = this.mTextViewPool;
        if (textViewPool != null) {
            textViewPool.recycle(assTextView);
        }
    }

    public AssTextView setAssDialog(String str) {
        AssTextView assTextViewObtain = this.mTextViewPool.obtain();
        assTextViewObtain.setContent(str);
        AssDialogue assDialogue = AssUtils.parseAssDialogue(this.mAssHeader, str);
        AssStyle assStyle = this.mAssHeader.mStyles.get(assDialogue.mStyle.replace("*", ""));
        if (assDialogue.mText.contains("{\\p0}")) {
            return assTextViewObtain;
        }
        LinkedList<ContentAttribute> linkedListSplitContent = splitContent(assDialogue);
        LocationAttribute locationAttribute = getLocationAttribute(assDialogue, assStyle);
        fillContentAttribute(assStyle, linkedListSplitContent, locationAttribute);
        assTextViewObtain.setText(getFinalStr(linkedListSplitContent), TextView.BufferType.SPANNABLE);
        assTextViewObtain.setScaleX((float) locationAttribute.mScaleX);
        assTextViewObtain.setScaleY((float) locationAttribute.mScaleY);
        assTextViewObtain.setRotation((float) locationAttribute.mAngle);
        assTextViewObtain.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        float measuredWidth = assTextViewObtain.getMeasuredWidth();
        float measuredHeight = assTextViewObtain.getMeasuredHeight();
        RelativeLayout.LayoutParams layoutParams = getLayoutParams(locationAttribute, measuredWidth, measuredHeight);
        layoutParams.width = (int) measuredWidth;
        layoutParams.height = (int) measuredHeight;
        assTextViewObtain.setLayoutParams(layoutParams);
        assTextViewObtain.setGravity(17);
        return assTextViewObtain;
    }

    public void setAssHeaders(String str) {
        this.mAssHeader = AssUtils.parseAssHeader(str);
    }

    public void setFontTypeMap(Map<String, Typeface> map) {
    }

    public void setVideoDisplaySize(int i7, int i9) {
        this.videoDisplayWidth = i7;
        this.videoDisplayHeight = i9;
    }
}
