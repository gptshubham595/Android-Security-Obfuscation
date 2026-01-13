package e2;

import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.text.TextUtils;
import android.util.Log;
import h2.f;
import java.io.IOException;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class p extends o {
    private static Typeface l(String str) {
        Typeface typefaceCreate = Typeface.create(str, 0);
        Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
        if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
            return null;
        }
        return typefaceCreate;
    }

    @Override // e2.o
    protected Font j(f.b bVar) {
        Typeface typefaceL;
        Font fontC;
        String strC = bVar.c();
        if (strC == null || (typefaceL = l(strC)) == null || (fontC = j.c(typefaceL)) == null) {
            return null;
        }
        if (TextUtils.isEmpty(bVar.f())) {
            return fontC;
        }
        try {
            return new Font.Builder(fontC).setFontVariationSettings(bVar.f()).build();
        } catch (IOException unused) {
            Log.e("TypefaceCompatApi31Impl", "Failed to clone Font instance. Fall back to provider font.");
            return null;
        }
    }
}
