package v;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class g1 implements Parcelable.ClassLoaderCreator {
    public static h1 a(Parcel parcel, ClassLoader classLoader) {
        u0 u0Var;
        if (classLoader == null) {
            classLoader = g1.class.getClassLoader();
        }
        Object value = parcel.readValue(classLoader);
        int i4 = parcel.readInt();
        if (i4 == 0) {
            u0Var = u0.f3365f;
        } else if (i4 == 1) {
            u0Var = u0.f3368i;
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("Unsupported MutableState policy " + i4 + " was restored");
            }
            u0Var = u0.f3366g;
        }
        return new h1(value, u0Var);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return a(parcel, classLoader);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i4) {
        return new h1[i4];
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return a(parcel, null);
    }
}
