package androidx.core.graphics.drawable;

import a3.b;
import a3.c;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(b bVar) {
        IconCompat iconCompat = new IconCompat();
        int i4 = iconCompat.f161a;
        if (bVar.e(1)) {
            i4 = ((c) bVar).f47e.readInt();
        }
        iconCompat.f161a = i4;
        byte[] bArr = iconCompat.f163c;
        if (bVar.e(2)) {
            Parcel parcel = ((c) bVar).f47e;
            int i5 = parcel.readInt();
            if (i5 < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i5];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f163c = bArr;
        iconCompat.f164d = bVar.f(iconCompat.f164d, 3);
        int i6 = iconCompat.f165e;
        if (bVar.e(4)) {
            i6 = ((c) bVar).f47e.readInt();
        }
        iconCompat.f165e = i6;
        int i7 = iconCompat.f166f;
        if (bVar.e(5)) {
            i7 = ((c) bVar).f47e.readInt();
        }
        iconCompat.f166f = i7;
        iconCompat.f167g = (ColorStateList) bVar.f(iconCompat.f167g, 6);
        String string = iconCompat.f169i;
        if (bVar.e(7)) {
            string = ((c) bVar).f47e.readString();
        }
        iconCompat.f169i = string;
        String string2 = iconCompat.f170j;
        if (bVar.e(8)) {
            string2 = ((c) bVar).f47e.readString();
        }
        iconCompat.f170j = string2;
        iconCompat.f168h = PorterDuff.Mode.valueOf(iconCompat.f169i);
        switch (iconCompat.f161a) {
            case -1:
                Parcelable parcelable = iconCompat.f164d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f162b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f164d;
                if (parcelable2 != null) {
                    iconCompat.f162b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr3 = iconCompat.f163c;
                iconCompat.f162b = bArr3;
                iconCompat.f161a = 3;
                iconCompat.f165e = 0;
                iconCompat.f166f = bArr3.length;
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.f163c, Charset.forName("UTF-16"));
                iconCompat.f162b = str;
                if (iconCompat.f161a == 2 && iconCompat.f170j == null) {
                    iconCompat.f170j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f162b = iconCompat.f163c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, b bVar) {
        bVar.getClass();
        iconCompat.f169i = iconCompat.f168h.name();
        switch (iconCompat.f161a) {
            case -1:
                iconCompat.f164d = (Parcelable) iconCompat.f162b;
                break;
            case 1:
            case 5:
                iconCompat.f164d = (Parcelable) iconCompat.f162b;
                break;
            case 2:
                iconCompat.f163c = ((String) iconCompat.f162b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f163c = (byte[]) iconCompat.f162b;
                break;
            case 4:
            case 6:
                iconCompat.f163c = iconCompat.f162b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i4 = iconCompat.f161a;
        if (-1 != i4) {
            bVar.h(1);
            ((c) bVar).f47e.writeInt(i4);
        }
        byte[] bArr = iconCompat.f163c;
        if (bArr != null) {
            bVar.h(2);
            Parcel parcel = ((c) bVar).f47e;
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f164d;
        if (parcelable != null) {
            bVar.h(3);
            ((c) bVar).f47e.writeParcelable(parcelable, 0);
        }
        int i5 = iconCompat.f165e;
        if (i5 != 0) {
            bVar.h(4);
            ((c) bVar).f47e.writeInt(i5);
        }
        int i6 = iconCompat.f166f;
        if (i6 != 0) {
            bVar.h(5);
            ((c) bVar).f47e.writeInt(i6);
        }
        ColorStateList colorStateList = iconCompat.f167g;
        if (colorStateList != null) {
            bVar.h(6);
            ((c) bVar).f47e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.f169i;
        if (str != null) {
            bVar.h(7);
            ((c) bVar).f47e.writeString(str);
        }
        String str2 = iconCompat.f170j;
        if (str2 != null) {
            bVar.h(8);
            ((c) bVar).f47e.writeString(str2);
        }
    }
}
