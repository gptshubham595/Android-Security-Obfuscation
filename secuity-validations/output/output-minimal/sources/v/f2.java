package v;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class f2 extends i4 implements Parcelable {

    /* renamed from: p, reason: collision with root package name */
    public static final b f5216p = new b(null);
    public static final Parcelable.Creator<f2> CREATOR = new a();

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements Parcelable.ClassLoaderCreator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public f2 createFromParcel(Parcel parcel) {
            return createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public f2 createFromParcel(Parcel parcel, ClassLoader classLoader) {
            j4 j4VarF;
            if (classLoader == null) {
                classLoader = a.class.getClassLoader();
            }
            Object value = parcel.readValue(classLoader);
            int i5 = parcel.readInt();
            if (i5 == 0) {
                j4VarF = k4.f();
            } else if (i5 == 1) {
                j4VarF = k4.i();
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("Unsupported MutableState policy " + i5 + " was restored");
                }
                j4VarF = k4.g();
            }
            return new f2(value, j4VarF);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public f2[] newArray(int i5) {
            return new f2[i5];
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b {
        public /* synthetic */ b(v3.h hVar) {
            this();
        }

        private b() {
        }
    }

    public f2(Object obj, j4 j4Var) {
        super(obj, j4Var);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int i6;
        parcel.writeValue(getValue());
        j4 j4VarA = a();
        if (v3.n.a(j4VarA, k4.f())) {
            i6 = 0;
        } else if (v3.n.a(j4VarA, k4.i())) {
            i6 = 1;
        } else {
            if (!v3.n.a(j4VarA, k4.g())) {
                throw new IllegalStateException("Only known types of MutableState's SnapshotMutationPolicy are supported");
            }
            i6 = 2;
        }
        parcel.writeInt(i6);
    }
}
