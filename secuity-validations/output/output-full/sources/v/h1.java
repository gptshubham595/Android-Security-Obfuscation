package v;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class h1 extends f0.d0 implements Parcelable, f0.q {
    public static final Parcelable.Creator<h1> CREATOR = new g1();

    /* renamed from: e, reason: collision with root package name */
    public final k2 f3226e;

    /* renamed from: f, reason: collision with root package name */
    public j2 f3227f;

    public h1(Object obj, k2 k2Var) {
        this.f3226e = k2Var;
        f0.h hVarK = f0.p.k();
        j2 j2Var = new j2(hVarK.g(), obj);
        if (!(hVarK instanceof f0.c)) {
            j2Var.f1161b = new j2(1, obj);
        }
        this.f3227f = j2Var;
    }

    @Override // f0.c0
    public final f0.e0 a() {
        return this.f3227f;
    }

    @Override // f0.c0
    public final f0.e0 b(f0.e0 e0Var, f0.e0 e0Var2, f0.e0 e0Var3) {
        if (this.f3226e.a(((j2) e0Var2).f3241c, ((j2) e0Var3).f3241c)) {
            return e0Var2;
        }
        return null;
    }

    @Override // f0.c0
    public final void c(f0.e0 e0Var) {
        p3.g.c(e0Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        this.f3227f = (j2) e0Var;
    }

    @Override // f0.q
    public final k2 d() {
        return this.f3226e;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // v.n2
    public final Object getValue() {
        return ((j2) f0.p.t(this.f3227f, this)).f3241c;
    }

    @Override // v.y0
    public final void setValue(Object obj) {
        f0.h hVarK;
        j2 j2Var = (j2) f0.p.i(this.f3227f);
        if (this.f3226e.a(j2Var.f3241c, obj)) {
            return;
        }
        j2 j2Var2 = this.f3227f;
        synchronized (f0.p.f1209c) {
            hVarK = f0.p.k();
            ((j2) f0.p.o(j2Var2, this, hVarK, j2Var)).f3241c = obj;
        }
        f0.p.n(hVarK, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((j2) f0.p.i(this.f3227f)).f3241c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int i5;
        parcel.writeValue(getValue());
        u0 u0Var = u0.f3365f;
        k2 k2Var = this.f3226e;
        if (p3.g.a(k2Var, u0Var)) {
            i5 = 0;
        } else if (p3.g.a(k2Var, u0.f3368i)) {
            i5 = 1;
        } else {
            if (!p3.g.a(k2Var, u0.f3366g)) {
                throw new IllegalStateException("Only known types of MutableState's SnapshotMutationPolicy are supported");
            }
            i5 = 2;
        }
        parcel.writeInt(i5);
    }
}
