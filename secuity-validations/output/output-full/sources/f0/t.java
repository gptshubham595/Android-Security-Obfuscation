package f0;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class t implements Parcelable.ClassLoaderCreator {
    public static u a(Parcel parcel, ClassLoader classLoader) {
        if (classLoader == null) {
            classLoader = t.class.getClassLoader();
        }
        int i4 = parcel.readInt();
        if (i4 == 0) {
            return new u();
        }
        z.e eVarE = z.h.f3843e.e();
        for (int i5 = 0; i5 < i4; i5++) {
            eVarE.add(parcel.readValue(classLoader));
        }
        return new u(eVarE.c());
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return a(parcel, classLoader);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i4) {
        return new u[i4];
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return a(parcel, null);
    }
}
