package a3;

import android.os.Parcel;
import android.util.SparseIntArray;
import i.f;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c extends b {

    /* renamed from: d, reason: collision with root package name */
    public final SparseIntArray f46d;

    /* renamed from: e, reason: collision with root package name */
    public final Parcel f47e;

    /* renamed from: f, reason: collision with root package name */
    public final int f48f;

    /* renamed from: g, reason: collision with root package name */
    public final int f49g;

    /* renamed from: h, reason: collision with root package name */
    public final String f50h;

    /* renamed from: i, reason: collision with root package name */
    public int f51i;

    /* renamed from: j, reason: collision with root package name */
    public int f52j;

    /* renamed from: k, reason: collision with root package name */
    public int f53k;

    public c(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new f(), new f(), new f());
    }

    @Override // a3.b
    public final c a() {
        Parcel parcel = this.f47e;
        int iDataPosition = parcel.dataPosition();
        int i4 = this.f52j;
        if (i4 == this.f48f) {
            i4 = this.f49g;
        }
        return new c(parcel, iDataPosition, i4, this.f50h + "  ", this.f43a, this.f44b, this.f45c);
    }

    @Override // a3.b
    public final boolean e(int i4) {
        while (this.f52j < this.f49g) {
            int i5 = this.f53k;
            if (i5 == i4) {
                return true;
            }
            if (String.valueOf(i5).compareTo(String.valueOf(i4)) > 0) {
                return false;
            }
            int i6 = this.f52j;
            Parcel parcel = this.f47e;
            parcel.setDataPosition(i6);
            int i7 = parcel.readInt();
            this.f53k = parcel.readInt();
            this.f52j += i7;
        }
        return this.f53k == i4;
    }

    @Override // a3.b
    public final void h(int i4) {
        int i5 = this.f51i;
        SparseIntArray sparseIntArray = this.f46d;
        Parcel parcel = this.f47e;
        if (i5 >= 0) {
            int i6 = sparseIntArray.get(i5);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i6);
            parcel.writeInt(iDataPosition - i6);
            parcel.setDataPosition(iDataPosition);
        }
        this.f51i = i4;
        sparseIntArray.put(i4, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i4);
    }

    public c(Parcel parcel, int i4, int i5, String str, f fVar, f fVar2, f fVar3) {
        super(fVar, fVar2, fVar3);
        this.f46d = new SparseIntArray();
        this.f51i = -1;
        this.f53k = -1;
        this.f47e = parcel;
        this.f48f = i4;
        this.f49g = i5;
        this.f52j = i4;
        this.f50h = str;
    }
}
