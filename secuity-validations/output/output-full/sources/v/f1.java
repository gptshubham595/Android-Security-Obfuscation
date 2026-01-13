package v;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class f1 extends f0.d0 implements Parcelable, f0.q, n2, y0 {
    public static final Parcelable.Creator<f1> CREATOR = new c1(2);

    /* renamed from: e, reason: collision with root package name */
    public i2 f3196e;

    public f1(long j4) {
        f0.h hVarK = f0.p.k();
        i2 i2Var = new i2(hVarK.g(), j4);
        if (!(hVarK instanceof f0.c)) {
            i2Var.f1161b = new i2(1, j4);
        }
        this.f3196e = i2Var;
    }

    @Override // f0.c0
    public final f0.e0 a() {
        return this.f3196e;
    }

    @Override // f0.c0
    public final f0.e0 b(f0.e0 e0Var, f0.e0 e0Var2, f0.e0 e0Var3) {
        if (((i2) e0Var2).f3234c == ((i2) e0Var3).f3234c) {
            return e0Var2;
        }
        return null;
    }

    @Override // f0.c0
    public final void c(f0.e0 e0Var) {
        p3.g.c(e0Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        this.f3196e = (i2) e0Var;
    }

    @Override // f0.q
    public final k2 d() {
        return u0.f3368i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void g(long j4) {
        f0.h hVarK;
        i2 i2Var = (i2) f0.p.i(this.f3196e);
        if (i2Var.f3234c != j4) {
            i2 i2Var2 = this.f3196e;
            synchronized (f0.p.f1209c) {
                hVarK = f0.p.k();
                ((i2) f0.p.o(i2Var2, this, hVarK, i2Var)).f3234c = j4;
            }
            f0.p.n(hVarK, this);
        }
    }

    @Override // v.n2
    public Object getValue() {
        return Long.valueOf(((i2) f0.p.t(this.f3196e, this)).f3234c);
    }

    @Override // v.y0
    public void setValue(Object obj) {
        g(((Number) obj).longValue());
    }

    public final String toString() {
        return "MutableLongState(value=" + ((i2) f0.p.i(this.f3196e)).f3234c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeLong(((i2) f0.p.t(this.f3196e, this)).f3234c);
    }
}
