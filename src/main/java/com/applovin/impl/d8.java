package com.applovin.impl;

import android.util.Xml;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.TimeUnit;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public class d8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.o f13813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Stack f13814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private StringBuilder f13815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f13816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f13817e;

    public class a implements ContentHandler {
        public a() {
        }

        @Override // org.xml.sax.ContentHandler
        public void characters(char[] cArr, int i7, int i9) {
            String strTrim = new String(Arrays.copyOfRange(cArr, i7, i9)).trim();
            if (StringUtils.isValidString(strTrim)) {
                d8.this.f13815c.append(strTrim);
            }
        }

        @Override // org.xml.sax.ContentHandler
        public void endDocument() {
            long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()) - d8.this.f13816d;
            com.applovin.impl.sdk.o unused = d8.this.f13813a;
            if (com.applovin.impl.sdk.o.a()) {
                d8.this.f13813a.a("XmlParser", N.k(seconds, "Finished parsing in ", " seconds"));
            }
        }

        @Override // org.xml.sax.ContentHandler
        public void endElement(String str, String str2, String str3) {
            d8 d8Var = d8.this;
            d8Var.f13817e = (b) d8Var.f13814b.pop();
            d8.this.f13817e.d(d8.this.f13815c.toString().trim());
            d8.this.f13815c.setLength(0);
        }

        @Override // org.xml.sax.ContentHandler
        public void endPrefixMapping(String str) {
        }

        @Override // org.xml.sax.ContentHandler
        public void ignorableWhitespace(char[] cArr, int i7, int i9) {
        }

        @Override // org.xml.sax.ContentHandler
        public void processingInstruction(String str, String str2) {
        }

        @Override // org.xml.sax.ContentHandler
        public void setDocumentLocator(Locator locator) {
        }

        @Override // org.xml.sax.ContentHandler
        public void skippedEntity(String str) {
        }

        @Override // org.xml.sax.ContentHandler
        public void startDocument() {
            com.applovin.impl.sdk.o unused = d8.this.f13813a;
            if (com.applovin.impl.sdk.o.a()) {
                d8.this.f13813a.a("XmlParser", "Begin parsing...");
            }
            d8.this.f13816d = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
        }

        @Override // org.xml.sax.ContentHandler
        public void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
            try {
                b bVar = !d8.this.f13814b.isEmpty() ? (b) d8.this.f13814b.peek() : null;
                b bVar2 = new b(str2, d8.this.a(attributes), bVar);
                if (bVar != null) {
                    bVar.a(bVar2);
                }
                d8.this.f13814b.push(bVar2);
            } catch (Exception e2) {
                com.applovin.impl.sdk.o unused = d8.this.f13813a;
                if (com.applovin.impl.sdk.o.a()) {
                    d8.this.f13813a.a("XmlParser", AbstractC4549a.g("Unable to process element <", str2, ">"), e2);
                }
                throw new SAXException("Failed to start element", e2);
            }
        }

        @Override // org.xml.sax.ContentHandler
        public void startPrefixMapping(String str, String str2) {
        }
    }

    public static class b extends c8 {
        public b(String str, Map map, c8 c8Var) {
            super(str, map, c8Var);
        }

        public void a(c8 c8Var) {
            if (c8Var == null) {
                throw new IllegalArgumentException("None specified.");
            }
            this.f13767e.add(c8Var);
        }

        public void d(String str) {
            this.f13766d = str;
        }
    }

    public d8(com.applovin.impl.sdk.k kVar) {
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        this.f13813a = kVar.O();
    }

    public static c8 a(String str, com.applovin.impl.sdk.k kVar) {
        return new d8(kVar).a(str);
    }

    public c8 a(String str) throws SAXException {
        if (str != null) {
            this.f13815c = new StringBuilder();
            this.f13814b = new Stack();
            this.f13817e = null;
            Xml.parse(str, new a());
            b bVar = this.f13817e;
            if (bVar != null) {
                return bVar;
            }
            throw new SAXException("Unable to parse XML into node");
        }
        throw new IllegalArgumentException("Unable to parse. No XML specified.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map a(Attributes attributes) {
        if (attributes != null) {
            int length = attributes.getLength();
            HashMap map = new HashMap(length);
            for (int i7 = 0; i7 < length; i7++) {
                map.put(attributes.getQName(i7), attributes.getValue(i7));
            }
            return map;
        }
        return Collections.emptyMap();
    }
}
