package v;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c1 implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3158a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f3158a) {
            case 0:
                return new d1(parcel.readFloat());
            case 1:
                return new e1(parcel.readInt());
            default:
                return new f1(parcel.readLong());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i4) {
        switch (this.f3158a) {
            case 0:
                return new d1[i4];
            case 1:
                return new e1[i4];
            default:
                return new f1[i4];
        }
    }
}
