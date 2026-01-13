package e2;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.text.PositionedGlyphs;
import android.graphics.text.TextRunShaper;
import android.os.Build;
import android.os.CancellationSignal;
import h2.f;
import i.x;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    private static final q f1922a;

    /* renamed from: b, reason: collision with root package name */
    private static final x f1923b;

    /* renamed from: c, reason: collision with root package name */
    private static Paint f1924c;

    static {
        e3.a.a("TypefaceCompat static init");
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 31) {
            f1922a = new p();
        } else if (i5 >= 29) {
            f1922a = new o();
        } else if (i5 >= 28) {
            f1922a = new n();
        } else if (i5 >= 26) {
            f1922a = new m();
        } else if (l.h()) {
            f1922a = new l();
        } else {
            f1922a = new k();
        }
        f1923b = new x(16);
        f1924c = null;
        e3.a.b();
    }

    public static Typeface a(Context context, CancellationSignal cancellationSignal, f.b[] bVarArr, int i5) {
        e3.a.a("TypefaceCompat.createFromFontInfo");
        try {
            return f1922a.a(context, cancellationSignal, bVarArr, i5);
        } finally {
            e3.a.b();
        }
    }

    public static Typeface b(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }

    public static Font c(Typeface typeface) {
        if (f1924c == null) {
            f1924c = new Paint();
        }
        f1924c.setTextSize(10.0f);
        f1924c.setTypeface(typeface);
        PositionedGlyphs positionedGlyphsShapeTextRun = TextRunShaper.shapeTextRun((CharSequence) " ", 0, 1, 0, 1, 0.0f, 0.0f, false, f1924c);
        if (positionedGlyphsShapeTextRun.glyphCount() == 0) {
            return null;
        }
        return positionedGlyphsShapeTextRun.getFont(0);
    }
}
