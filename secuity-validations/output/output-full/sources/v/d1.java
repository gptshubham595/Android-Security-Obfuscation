package v;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d1 extends f0.d0 implements Parcelable, f0.q, n2, y0 {
    public static final Parcelable.Creator<d1> CREATOR = new c1(0);

    /* renamed from: e, reason: collision with root package name */
    public g2 f3178e;

    public d1(float f4) {
        f0.h hVarK = f0.p.k();
        g2 g2Var = new g2(hVarK.g(), f4);
        if (!(hVarK instanceof f0.c)) {
            g2Var.f1161b = new g2(1, f4);
        }
        this.f3178e = g2Var;
    }

    @Override // f0.c0
    public final f0.e0 a() {
        return this.f3178e;
    }

    @Override // f0.c0
    public final f0.e0 b(f0.e0 e0Var, f0.e0 e0Var2, f0.e0 e0Var3) {
        if (((g2) e0Var2).f3224c == ((g2) e0Var3).f3224c) {
            return e0Var2;
        }
        return null;
    }

    @Override // f0.c0
    public final void c(f0.e0 e0Var) {
        p3.g.c(e0Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.f3178e = (g2) e0Var;
    }

    @Override // f0.q
    public final k2 d() {
        return u0.f3368i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void g(float f4) {
        f0.h hVarK;
        g2 g2Var = (g2) f0.p.i(this.f3178e);
        if (g2Var.f3224c == f4) {
            return;
        }
        g2 g2Var2 = this.f3178e;
        synchronized (f0.p.f1209c) {
            hVarK = f0.p.k();
            ((g2) f0.p.o(g2Var2, this, hVarK, g2Var)).f3224c = f4;
        }
        f0.p.n(hVarK, this);
    }

    @Override // v.n2
    public Object getValue() {
        return Float.valueOf(((g2) f0.p.t(this.f3178e, this)).f3224c);
    }

    @Override // v.y0
    public void setValue(Object obj) {
        g(((Number) obj).floatValue());
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((g2) f0.p.i(this.f3178e)).f3224c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeFloat(((g2) f0.p.t(this.f3178e, this)).f3224c);
    }
}
