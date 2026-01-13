package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.versionedparcelable.a;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f972a = aVar.p(iconCompat.f972a, 1);
        iconCompat.f974c = aVar.j(iconCompat.f974c, 2);
        iconCompat.f975d = aVar.r(iconCompat.f975d, 3);
        iconCompat.f976e = aVar.p(iconCompat.f976e, 4);
        iconCompat.f977f = aVar.p(iconCompat.f977f, 5);
        iconCompat.f978g = (ColorStateList) aVar.r(iconCompat.f978g, 6);
        iconCompat.f980i = aVar.t(iconCompat.f980i, 7);
        iconCompat.f981j = aVar.t(iconCompat.f981j, 8);
        iconCompat.b();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.x(true, true);
        iconCompat.c(aVar.f());
        int i5 = iconCompat.f972a;
        if (-1 != i5) {
            aVar.F(i5, 1);
        }
        byte[] bArr = iconCompat.f974c;
        if (bArr != null) {
            aVar.B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f975d;
        if (parcelable != null) {
            aVar.H(parcelable, 3);
        }
        int i6 = iconCompat.f976e;
        if (i6 != 0) {
            aVar.F(i6, 4);
        }
        int i7 = iconCompat.f977f;
        if (i7 != 0) {
            aVar.F(i7, 5);
        }
        ColorStateList colorStateList = iconCompat.f978g;
        if (colorStateList != null) {
            aVar.H(colorStateList, 6);
        }
        String str = iconCompat.f980i;
        if (str != null) {
            aVar.J(str, 7);
        }
        String str2 = iconCompat.f981j;
        if (str2 != null) {
            aVar.J(str2, 8);
        }
    }
}
