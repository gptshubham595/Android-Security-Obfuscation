package g4;

import f4.f0;
import i3.p;
import java.util.Arrays;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: m, reason: collision with root package name */
    private d[] f2308m;

    /* renamed from: n, reason: collision with root package name */
    private int f2309n;

    /* renamed from: o, reason: collision with root package name */
    private int f2310o;

    /* renamed from: p, reason: collision with root package name */
    private x f2311p;

    protected final d f() {
        d dVarG;
        x xVar;
        synchronized (this) {
            try {
                d[] dVarArrH = this.f2308m;
                if (dVarArrH == null) {
                    dVarArrH = h(2);
                    this.f2308m = dVarArrH;
                } else if (this.f2309n >= dVarArrH.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(dVarArrH, dVarArrH.length * 2);
                    v3.n.d(objArrCopyOf, "copyOf(...)");
                    this.f2308m = (d[]) objArrCopyOf;
                    dVarArrH = (d[]) objArrCopyOf;
                }
                int i5 = this.f2310o;
                do {
                    dVarG = dVarArrH[i5];
                    if (dVarG == null) {
                        dVarG = g();
                        dVarArrH[i5] = dVarG;
                    }
                    i5++;
                    if (i5 >= dVarArrH.length) {
                        i5 = 0;
                    }
                    v3.n.c(dVarG, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                } while (!dVarG.a(this));
                this.f2310o = i5;
                this.f2309n++;
                xVar = this.f2311p;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (xVar != null) {
            xVar.b0(1);
        }
        return dVarG;
    }

    protected abstract d g();

    protected abstract d[] h(int i5);

    protected final void i(d dVar) {
        x xVar;
        int i5;
        m3.d[] dVarArrB;
        synchronized (this) {
            try {
                int i6 = this.f2309n - 1;
                this.f2309n = i6;
                xVar = this.f2311p;
                if (i6 == 0) {
                    this.f2310o = 0;
                }
                v3.n.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                dVarArrB = dVar.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (m3.d dVar2 : dVarArrB) {
            if (dVar2 != null) {
                p.a aVar = i3.p.f2818m;
                dVar2.v(i3.p.a(i3.x.f2830a));
            }
        }
        if (xVar != null) {
            xVar.b0(-1);
        }
    }

    protected final int m() {
        return this.f2309n;
    }

    public final f0 n() {
        x xVar;
        synchronized (this) {
            xVar = this.f2311p;
            if (xVar == null) {
                xVar = new x(this.f2309n);
                this.f2311p = xVar;
            }
        }
        return xVar;
    }

    protected final d[] o() {
        return this.f2308m;
    }
}
