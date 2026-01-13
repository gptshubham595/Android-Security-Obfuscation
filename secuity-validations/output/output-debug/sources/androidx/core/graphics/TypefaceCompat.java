package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.text.PositionedGlyphs;
import android.graphics.text.TextRunShaper;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.collection.LruCache;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.provider.FontRequest;
import androidx.core.provider.FontsContractCompat;
import androidx.core.util.Preconditions;
import androidx.tracing.Trace;
import java.util.List;

/* loaded from: classes5.dex */
public class TypefaceCompat {
    public static final boolean DOWNLOADABLE_FALLBACK_DEBUG = false;
    public static final boolean DOWNLOADABLE_FONT_TRACING = true;
    private static final String REFERENCE_CHAR_FOR_PRIMARY_FONT = " ";
    private static final String TAG = "TypefaceCompat";
    private static Paint sCachedPaint;
    private static final LruCache<String, Typeface> sTypefaceCache;
    private static final TypefaceCompatBaseImpl sTypefaceCompatImpl;

    static {
        Trace.beginSection("TypefaceCompat static init");
        if (Build.VERSION.SDK_INT >= 31) {
            sTypefaceCompatImpl = new TypefaceCompatApi31Impl();
        } else if (Build.VERSION.SDK_INT >= 29) {
            sTypefaceCompatImpl = new TypefaceCompatApi29Impl();
        } else if (Build.VERSION.SDK_INT >= 28) {
            sTypefaceCompatImpl = new TypefaceCompatApi28Impl();
        } else if (Build.VERSION.SDK_INT >= 26) {
            sTypefaceCompatImpl = new TypefaceCompatApi26Impl();
        } else if (TypefaceCompatApi24Impl.isUsable()) {
            sTypefaceCompatImpl = new TypefaceCompatApi24Impl();
        } else {
            sTypefaceCompatImpl = new TypefaceCompatApi21Impl();
        }
        sTypefaceCache = new LruCache<>(16);
        sCachedPaint = null;
        Trace.endSection();
    }

    private TypefaceCompat() {
    }

    public static Typeface findFromCache(Resources resources, int id, String path, int cookie, int style) {
        return sTypefaceCache.get(createResourceUid(resources, id, path, cookie, style));
    }

    @Deprecated
    public static Typeface findFromCache(Resources resources, int id, int style) {
        return findFromCache(resources, id, null, 0, style);
    }

    private static String createResourceUid(Resources resources, int id, String path, int cookie, int style) {
        return resources.getResourcePackageName(id) + '-' + path + '-' + cookie + '-' + id + '-' + style;
    }

    public static Font guessPrimaryFont(Typeface typeface) {
        if (sCachedPaint == null) {
            sCachedPaint = new Paint();
        }
        sCachedPaint.setTextSize(10.0f);
        sCachedPaint.setTypeface(typeface);
        PositionedGlyphs glyphs = TextRunShaper.shapeTextRun((CharSequence) REFERENCE_CHAR_FOR_PRIMARY_FONT, 0, REFERENCE_CHAR_FOR_PRIMARY_FONT.length(), 0, REFERENCE_CHAR_FOR_PRIMARY_FONT.length(), 0.0f, 0.0f, false, sCachedPaint);
        if (glyphs.glyphCount() == 0) {
            return null;
        }
        return glyphs.getFont(0);
    }

    public static Typeface getSystemFontFamily(String familyName) {
        if (familyName == null || familyName.isEmpty()) {
            return null;
        }
        Typeface typeface = Typeface.create(familyName, 0);
        Typeface defaultTypeface = Typeface.create(Typeface.DEFAULT, 0);
        if (typeface == null || typeface.equals(defaultTypeface)) {
            return null;
        }
        return typeface;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00f1, code lost:
    
        return r2.build();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.graphics.Typeface getSystemFontFamilyWithFallback(androidx.core.content.res.FontResourcesParserCompat.ProviderResourceEntry r12) {
        /*
            java.lang.String r0 = r12.getSystemFontFamilyName()
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L11
            android.graphics.Typeface r1 = getSystemFontFamily(r0)
            if (r1 == 0) goto L11
            return r1
        L11:
            java.util.List r1 = r12.getRequests()
            int r2 = r1.size()
            r3 = 1
            if (r2 != r3) goto L2c
            r2 = 0
            java.lang.Object r2 = r1.get(r2)
            androidx.core.provider.FontRequest r2 = (androidx.core.provider.FontRequest) r2
            java.lang.String r2 = r2.getSystemFont()
            android.graphics.Typeface r2 = getSystemFontFamily(r2)
            return r2
        L2c:
            int r2 = android.os.Build.VERSION.SDK_INT
            r4 = 31
            r5 = 0
            if (r2 >= r4) goto L34
            return r5
        L34:
            r2 = 0
        L35:
            int r4 = r1.size()
            if (r2 >= r4) goto L4f
            java.lang.Object r4 = r1.get(r2)
            androidx.core.provider.FontRequest r4 = (androidx.core.provider.FontRequest) r4
            java.lang.String r4 = r4.getSystemFont()
            android.graphics.Typeface r4 = getSystemFontFamily(r4)
            if (r4 != 0) goto L4c
            return r5
        L4c:
            int r2 = r2 + 1
            goto L35
        L4f:
            r2 = 0
            r4 = 0
        L51:
            int r6 = r1.size()
            if (r4 >= r6) goto Led
            java.lang.Object r6 = r1.get(r4)
            androidx.core.provider.FontRequest r6 = (androidx.core.provider.FontRequest) r6
            int r7 = r1.size()
            int r7 = r7 - r3
            if (r4 != r7) goto L77
            java.lang.String r7 = r6.getVariationSettings()
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            if (r7 == 0) goto L77
            java.lang.String r3 = r6.getSystemFont()
            r2.setSystemFallback(r3)
            goto Led
        L77:
            java.lang.String r7 = r6.getSystemFont()
            android.graphics.Typeface r7 = getSystemFontFamily(r7)
            android.graphics.fonts.Font r7 = guessPrimaryFont(r7)
            java.lang.String r8 = "TypefaceCompat"
            if (r7 != 0) goto La8
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r9 = "Unable identify the primary font for "
            java.lang.StringBuilder r3 = r3.append(r9)
            java.lang.String r9 = r6.getSystemFont()
            java.lang.StringBuilder r3 = r3.append(r9)
            java.lang.String r9 = ". Falling back to provider font."
            java.lang.StringBuilder r3 = r3.append(r9)
            java.lang.String r3 = r3.toString()
            android.util.Log.w(r8, r3)
            return r5
        La8:
            java.lang.String r9 = r6.getVariationSettings()
            boolean r9 = android.text.TextUtils.isEmpty(r9)
            if (r9 == 0) goto Ld4
            android.graphics.fonts.FontFamily$Builder r9 = new android.graphics.fonts.FontFamily$Builder     // Catch: java.io.IOException -> Lcd
            android.graphics.fonts.Font$Builder r10 = new android.graphics.fonts.Font$Builder     // Catch: java.io.IOException -> Lcd
            r10.<init>(r7)     // Catch: java.io.IOException -> Lcd
            java.lang.String r11 = r6.getVariationSettings()     // Catch: java.io.IOException -> Lcd
            android.graphics.fonts.Font$Builder r10 = r10.setFontVariationSettings(r11)     // Catch: java.io.IOException -> Lcd
            android.graphics.fonts.Font r10 = r10.build()     // Catch: java.io.IOException -> Lcd
            r9.<init>(r10)     // Catch: java.io.IOException -> Lcd
            android.graphics.fonts.FontFamily r8 = r9.build()     // Catch: java.io.IOException -> Lcd
            goto Ldd
        Lcd:
            r3 = move-exception
            java.lang.String r9 = "Failed to clone Font instance. Fall back to provider font."
            android.util.Log.e(r8, r9)
            return r5
        Ld4:
            android.graphics.fonts.FontFamily$Builder r8 = new android.graphics.fonts.FontFamily$Builder
            r8.<init>(r7)
            android.graphics.fonts.FontFamily r8 = r8.build()
        Ldd:
            if (r2 != 0) goto Le6
            android.graphics.Typeface$CustomFallbackBuilder r9 = new android.graphics.Typeface$CustomFallbackBuilder
            r9.<init>(r8)
            r2 = r9
            goto Le9
        Le6:
            r2.addCustomFallback(r8)
        Le9:
            int r4 = r4 + 1
            goto L51
        Led:
            android.graphics.Typeface r3 = r2.build()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompat.getSystemFontFamilyWithFallback(androidx.core.content.res.FontResourcesParserCompat$ProviderResourceEntry):android.graphics.Typeface");
    }

    public static Typeface createFromResourcesFamilyXml(Context context, FontResourcesParserCompat.FamilyResourceEntry entry, Resources resources, int id, String path, int cookie, int style, ResourcesCompat.FontCallback fontCallback, Handler handler, boolean isRequestFromLayoutInflator) throws NoSuchFieldException {
        Typeface typeface;
        if (entry instanceof FontResourcesParserCompat.ProviderResourceEntry) {
            FontResourcesParserCompat.ProviderResourceEntry providerEntry = (FontResourcesParserCompat.ProviderResourceEntry) entry;
            Typeface fontFamilyTypeface = getSystemFontFamilyWithFallback(providerEntry);
            if (fontFamilyTypeface != null) {
                if (fontCallback != null) {
                    fontCallback.callbackSuccessAsync(fontFamilyTypeface, handler);
                }
                sTypefaceCache.put(createResourceUid(resources, id, path, cookie, style), fontFamilyTypeface);
                return fontFamilyTypeface;
            }
            boolean z = true;
            if (isRequestFromLayoutInflator) {
                if (providerEntry.getFetchStrategy() != 0) {
                    z = false;
                }
            } else if (fontCallback != null) {
                z = false;
            }
            boolean isBlocking = z;
            int timeout = isRequestFromLayoutInflator ? providerEntry.getTimeout() : -1;
            Handler newHandler = ResourcesCompat.FontCallback.getHandler(handler);
            ResourcesCallbackAdapter newCallback = new ResourcesCallbackAdapter(fontCallback);
            List<FontRequest> requests = providerEntry.getRequests();
            typeface = FontsContractCompat.requestFont(context, requests, style, isBlocking, timeout, newHandler, newCallback);
        } else {
            typeface = sTypefaceCompatImpl.createFromFontFamilyFilesResourceEntry(context, (FontResourcesParserCompat.FontFamilyFilesResourceEntry) entry, resources, style);
            if (fontCallback != null) {
                if (typeface == null) {
                    fontCallback.callbackFailAsync(-3, handler);
                } else {
                    fontCallback.callbackSuccessAsync(typeface, handler);
                }
            }
        }
        if (typeface != null) {
            sTypefaceCache.put(createResourceUid(resources, id, path, cookie, style), typeface);
        }
        return typeface;
    }

    @Deprecated
    public static Typeface createFromResourcesFamilyXml(Context context, FontResourcesParserCompat.FamilyResourceEntry entry, Resources resources, int id, int style, ResourcesCompat.FontCallback fontCallback, Handler handler, boolean isRequestFromLayoutInflator) {
        return createFromResourcesFamilyXml(context, entry, resources, id, null, 0, style, fontCallback, handler, isRequestFromLayoutInflator);
    }

    public static Typeface createFromResourcesFontFile(Context context, Resources resources, int id, String path, int cookie, int style) {
        Typeface typeface = sTypefaceCompatImpl.createFromResourcesFontFile(context, resources, id, path, style);
        if (typeface != null) {
            String resourceUid = createResourceUid(resources, id, path, cookie, style);
            sTypefaceCache.put(resourceUid, typeface);
        }
        return typeface;
    }

    @Deprecated
    public static Typeface createFromResourcesFontFile(Context context, Resources resources, int id, String path, int style) {
        return createFromResourcesFontFile(context, resources, id, path, 0, style);
    }

    public static Typeface createFromFontInfo(Context context, CancellationSignal cancellationSignal, FontsContractCompat.FontInfo[] fonts, int style) {
        Trace.beginSection("TypefaceCompat.createFromFontInfo");
        try {
            return sTypefaceCompatImpl.createFromFontInfo(context, cancellationSignal, fonts, style);
        } finally {
            Trace.endSection();
        }
    }

    public static Typeface createFromFontInfoWithFallback(Context context, CancellationSignal cancellationSignal, List<FontsContractCompat.FontInfo[]> fonts, int style) {
        Trace.beginSection("TypefaceCompat.createFromFontInfoWithFallback");
        try {
            return sTypefaceCompatImpl.createFromFontInfoWithFallback(context, cancellationSignal, fonts, style);
        } finally {
            Trace.endSection();
        }
    }

    private static Typeface getBestFontFromFamily(Context context, Typeface typeface, int style) throws NoSuchFieldException {
        FontResourcesParserCompat.FontFamilyFilesResourceEntry families = sTypefaceCompatImpl.getFontFamily(typeface);
        if (families == null) {
            return null;
        }
        return sTypefaceCompatImpl.createFromFontFamilyFilesResourceEntry(context, families, context.getResources(), style);
    }

    public static Typeface create(Context context, Typeface family, int style) {
        if (context == null) {
            throw new IllegalArgumentException("Context cannot be null");
        }
        return Typeface.create(family, style);
    }

    public static Typeface create(Context context, Typeface family, int weight, boolean italic) {
        if (context == null) {
            throw new IllegalArgumentException("Context cannot be null");
        }
        Preconditions.checkArgumentInRange(weight, 1, 1000, "weight");
        if (family == null) {
            family = Typeface.DEFAULT;
        }
        return sTypefaceCompatImpl.createWeightStyle(context, family, weight, italic);
    }

    public static void clearCache() {
        sTypefaceCache.evictAll();
    }

    public static class ResourcesCallbackAdapter extends FontsContractCompat.FontRequestCallback {
        private ResourcesCompat.FontCallback mFontCallback;

        public ResourcesCallbackAdapter(ResourcesCompat.FontCallback fontCallback) {
            this.mFontCallback = fontCallback;
        }

        @Override // androidx.core.provider.FontsContractCompat.FontRequestCallback
        public void onTypefaceRetrieved(Typeface typeface) {
            if (this.mFontCallback != null) {
                this.mFontCallback.m7062x46c88379(typeface);
            }
        }

        @Override // androidx.core.provider.FontsContractCompat.FontRequestCallback
        public void onTypefaceRequestFailed(int reason) {
            if (this.mFontCallback != null) {
                this.mFontCallback.m7061xb24343b7(reason);
            }
        }
    }
}
