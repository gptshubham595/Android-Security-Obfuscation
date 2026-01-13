package v;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e1 extends f0.d0 implements Parcelable, f0.q, n2, y0 {
    public static final Parcelable.Creator<e1> CREATOR = new c1(1);

    /* renamed from: e, reason: collision with root package name */
    public h2 f3187e;

    public e1(int i4) {
        f0.h hVarK = f0.p.k();
        h2 h2Var = new h2(hVarK.g(), i4);
        if (!(hVarK instanceof f0.c)) {
            h2Var.f1161b = new h2(1, i4);
        }
        this.f3187e = h2Var;
    }

    @Override // f0.c0
    public final f0.e0 a() {
        return this.f3187e;
    }

    @Override // f0.c0
    public final f0.e0 b(f0.e0 e0Var, f0.e0 e0Var2, f0.e0 e0Var3) {
        if (((h2) e0Var2).f3228c == ((h2) e0Var3).f3228c) {
            return e0Var2;
        }
        return null;
    }

    @Override // f0.c0
    public final void c(f0.e0 e0Var) {
        p3.g.c(e0Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.f3187e = (h2) e0Var;
    }

    @Override // f0.q
    public final k2 d() {
        return u0.f3368i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int g() {
        return ((h2) f0.p.t(this.f3187e, this)).f3228c;
    }

    @Override // v.n2
    public Object getValue() {
        return Integer.valueOf(g());
    }

    public final void h(int i4) {
        f0.h hVarK;
        h2 h2Var = (h2) f0.p.i(this.f3187e);
        if (h2Var.f3228c != i4) {
            h2 h2Var2 = this.f3187e;
            synchronized (f0.p.f1209c) {
                hVarK = f0.p.k();
                ((h2) f0.p.o(h2Var2, this, hVarK, h2Var)).f3228c = i4;
            }
            f0.p.n(hVarK, this);
        }
    }

    @Override // v.y0
    public void setValue(Object obj) {
        h(((Number) obj).intValue());
    }

    public final String toString() {
        return "MutableIntState(value=" + ((h2) f0.p.i(this.f3187e)).f3228c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(g());
    }
}
