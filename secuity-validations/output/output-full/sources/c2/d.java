package c2;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.text.PositionedGlyphs;
import android.graphics.text.TextRunShaper;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import androidx.lifecycle.t0;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final r3.a f978a;

    /* renamed from: b, reason: collision with root package name */
    public static Paint f979b;

    static {
        o1.b.f("TypefaceCompat static init");
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 31) {
            f978a = new j();
        } else if (i4 >= 29) {
            f978a = new i();
        } else if (i4 >= 28) {
            f978a = new h();
        } else if (i4 >= 26) {
            f978a = new g();
        } else {
            Method method = f.f982e;
            if (method == null) {
                Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
            }
            if (method != null) {
                f978a = new f();
            } else {
                f978a = new e();
            }
        }
        new t0(1);
        f979b = null;
        Trace.endSection();
    }

    public static Font a(Typeface typeface) {
        if (f979b == null) {
            f979b = new Paint();
        }
        f979b.setTextSize(10.0f);
        f979b.setTypeface(typeface);
        PositionedGlyphs positionedGlyphsShapeTextRun = TextRunShaper.shapeTextRun((CharSequence) " ", 0, 1, 0, 1, 0.0f, 0.0f, false, f979b);
        if (positionedGlyphsShapeTextRun.glyphCount() == 0) {
            return null;
        }
        return positionedGlyphsShapeTextRun.getFont(0);
    }
}
