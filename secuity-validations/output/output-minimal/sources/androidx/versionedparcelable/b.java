package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
class b extends a {

    /* renamed from: d, reason: collision with root package name */
    private final SparseIntArray f1240d;

    /* renamed from: e, reason: collision with root package name */
    private final Parcel f1241e;

    /* renamed from: f, reason: collision with root package name */
    private final int f1242f;

    /* renamed from: g, reason: collision with root package name */
    private final int f1243g;

    /* renamed from: h, reason: collision with root package name */
    private final String f1244h;

    /* renamed from: i, reason: collision with root package name */
    private int f1245i;

    /* renamed from: j, reason: collision with root package name */
    private int f1246j;

    /* renamed from: k, reason: collision with root package name */
    private int f1247k;

    b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new i.a(), new i.a(), new i.a());
    }

    @Override // androidx.versionedparcelable.a
    public void A(byte[] bArr) {
        if (bArr == null) {
            this.f1241e.writeInt(-1);
        } else {
            this.f1241e.writeInt(bArr.length);
            this.f1241e.writeByteArray(bArr);
        }
    }

    @Override // androidx.versionedparcelable.a
    protected void C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f1241e, 0);
    }

    @Override // androidx.versionedparcelable.a
    public void E(int i5) {
        this.f1241e.writeInt(i5);
    }

    @Override // androidx.versionedparcelable.a
    public void G(Parcelable parcelable) {
        this.f1241e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.a
    public void I(String str) {
        this.f1241e.writeString(str);
    }

    @Override // androidx.versionedparcelable.a
    public void a() {
        int i5 = this.f1245i;
        if (i5 >= 0) {
            int i6 = this.f1240d.get(i5);
            int iDataPosition = this.f1241e.dataPosition();
            this.f1241e.setDataPosition(i6);
            this.f1241e.writeInt(iDataPosition - i6);
            this.f1241e.setDataPosition(iDataPosition);
        }
    }

    @Override // androidx.versionedparcelable.a
    protected a b() {
        Parcel parcel = this.f1241e;
        int iDataPosition = parcel.dataPosition();
        int i5 = this.f1246j;
        if (i5 == this.f1242f) {
            i5 = this.f1243g;
        }
        return new b(parcel, iDataPosition, i5, this.f1244h + "  ", this.f1237a, this.f1238b, this.f1239c);
    }

    @Override // androidx.versionedparcelable.a
    public boolean g() {
        return this.f1241e.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.a
    public byte[] i() {
        int i5 = this.f1241e.readInt();
        if (i5 < 0) {
            return null;
        }
        byte[] bArr = new byte[i5];
        this.f1241e.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.a
    protected CharSequence k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f1241e);
    }

    @Override // androidx.versionedparcelable.a
    public boolean m(int i5) {
        while (this.f1246j < this.f1243g) {
            int i6 = this.f1247k;
            if (i6 == i5) {
                return true;
            }
            if (String.valueOf(i6).compareTo(String.valueOf(i5)) > 0) {
                return false;
            }
            this.f1241e.setDataPosition(this.f1246j);
            int i7 = this.f1241e.readInt();
            this.f1247k = this.f1241e.readInt();
            this.f1246j += i7;
        }
        return this.f1247k == i5;
    }

    @Override // androidx.versionedparcelable.a
    public int o() {
        return this.f1241e.readInt();
    }

    @Override // androidx.versionedparcelable.a
    public Parcelable q() {
        return this.f1241e.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.a
    public String s() {
        return this.f1241e.readString();
    }

    @Override // androidx.versionedparcelable.a
    public void w(int i5) {
        a();
        this.f1245i = i5;
        this.f1240d.put(i5, this.f1241e.dataPosition());
        E(0);
        E(i5);
    }

    @Override // androidx.versionedparcelable.a
    public void y(boolean z4) {
        this.f1241e.writeInt(z4 ? 1 : 0);
    }

    private b(Parcel parcel, int i5, int i6, String str, i.a aVar, i.a aVar2, i.a aVar3) {
        super(aVar, aVar2, aVar3);
        this.f1240d = new SparseIntArray();
        this.f1245i = -1;
        this.f1247k = -1;
        this.f1241e = parcel;
        this.f1242f = i5;
        this.f1243g = i6;
        this.f1246j = i5;
        this.f1244h = str;
    }
}
