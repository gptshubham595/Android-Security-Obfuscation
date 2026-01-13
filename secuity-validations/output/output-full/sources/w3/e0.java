package w3;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class e0 implements Runnable, Comparable, b0 {
    private volatile Object _heap;

    /* renamed from: d, reason: collision with root package name */
    public long f3660d;

    /* renamed from: e, reason: collision with root package name */
    public int f3661e;

    @Override // w3.b0
    public final void a() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                b4.u uVar = u.f3716b;
                if (obj == uVar) {
                    return;
                }
                f0 f0Var = obj instanceof f0 ? (f0) obj : null;
                if (f0Var != null) {
                    synchronized (f0Var) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof b4.w ? (b4.w) obj2 : null) != null) {
                            f0Var.b(this.f3661e);
                        }
                    }
                }
                this._heap = uVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int b(long j4, f0 f0Var, g0 g0Var) {
        synchronized (this) {
            if (this._heap == u.f3716b) {
                return 2;
            }
            synchronized (f0Var) {
                try {
                    e0[] e0VarArr = f0Var.f638a;
                    e0 e0Var = e0VarArr != null ? e0VarArr[0] : null;
                    if (g0.f3671l.get(g0Var) != 0) {
                        return 1;
                    }
                    if (e0Var == null) {
                        f0Var.f3662c = j4;
                    } else {
                        long j5 = e0Var.f3660d;
                        if (j5 - j4 < 0) {
                            j4 = j5;
                        }
                        if (j4 - f0Var.f3662c > 0) {
                            f0Var.f3662c = j4;
                        }
                    }
                    long j6 = this.f3660d;
                    long j7 = f0Var.f3662c;
                    if (j6 - j7 < 0) {
                        this.f3660d = j7;
                    }
                    f0Var.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j4 = this.f3660d - ((e0) obj).f3660d;
        if (j4 > 0) {
            return 1;
        }
        return j4 < 0 ? -1 : 0;
    }

    public final void d(f0 f0Var) {
        if (this._heap == u.f3716b) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this._heap = f0Var;
    }

    public String toString() {
        return "Delayed[nanos=" + this.f3660d + ']';
    }
}
