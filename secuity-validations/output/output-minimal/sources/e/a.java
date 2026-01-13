package e;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import v3.h;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a implements Parcelable {

    /* renamed from: m, reason: collision with root package name */
    private final int f1898m;

    /* renamed from: n, reason: collision with root package name */
    private final Intent f1899n;

    /* renamed from: o, reason: collision with root package name */
    public static final b f1897o = new b(null);
    public static final Parcelable.Creator<a> CREATOR = new C0031a();

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: e.a$a, reason: collision with other inner class name */
    public static final class C0031a implements Parcelable.Creator {
        C0031a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            n.e(parcel, "parcel");
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i5) {
            return new a[i5];
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b {
        public /* synthetic */ b(h hVar) {
            this();
        }

        public final String a(int i5) {
            return i5 != -1 ? i5 != 0 ? String.valueOf(i5) : "RESULT_CANCELED" : "RESULT_OK";
        }

        private b() {
        }
    }

    public a(int i5, Intent intent) {
        this.f1898m = i5;
        this.f1899n = intent;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "ActivityResult{resultCode=" + f1897o.a(this.f1898m) + ", data=" + this.f1899n + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        n.e(parcel, "dest");
        parcel.writeInt(this.f1898m);
        parcel.writeInt(this.f1899n == null ? 0 : 1);
        Intent intent = this.f1899n;
        if (intent != null) {
            intent.writeToParcel(parcel, i5);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel));
        n.e(parcel, "parcel");
    }
}
