package a4;

import java.util.Arrays;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: d, reason: collision with root package name */
    public d[] f59d;

    /* renamed from: e, reason: collision with root package name */
    public int f60e;

    /* renamed from: f, reason: collision with root package name */
    public int f61f;

    /* renamed from: g, reason: collision with root package name */
    public y f62g;

    public final d d() {
        d dVarE;
        y yVar;
        synchronized (this) {
            try {
                d[] dVarArrF = this.f59d;
                if (dVarArrF == null) {
                    dVarArrF = f();
                    this.f59d = dVarArrF;
                } else if (this.f60e >= dVarArrF.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(dVarArrF, dVarArrF.length * 2);
                    p3.g.d(objArrCopyOf, "copyOf(...)");
                    this.f59d = (d[]) objArrCopyOf;
                    dVarArrF = (d[]) objArrCopyOf;
                }
                int i4 = this.f61f;
                do {
                    dVarE = dVarArrF[i4];
                    if (dVarE == null) {
                        dVarE = e();
                        dVarArrF[i4] = dVarE;
                    }
                    i4++;
                    if (i4 >= dVarArrF.length) {
                        i4 = 0;
                    }
                } while (!dVarE.a(this));
                this.f61f = i4;
                this.f60e++;
                yVar = this.f62g;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (yVar != null) {
            yVar.q(1);
        }
        return dVarE;
    }

    public abstract d e();

    public abstract d[] f();

    public final void g(d dVar) {
        y yVar;
        int i4;
        h3.d[] dVarArrB;
        synchronized (this) {
            try {
                int i5 = this.f60e - 1;
                this.f60e = i5;
                yVar = this.f62g;
                if (i5 == 0) {
                    this.f61f = 0;
                }
                p3.g.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                dVarArrB = dVar.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (h3.d dVar2 : dVarArrB) {
            if (dVar2 != null) {
                dVar2.n(d3.n.f1059a);
            }
        }
        if (yVar != null) {
            yVar.q(-1);
        }
    }

    public final y h() {
        y yVar;
        synchronized (this) {
            yVar = this.f62g;
            if (yVar == null) {
                yVar = new y(this.f60e);
                this.f62g = yVar;
            }
        }
        return yVar;
    }
}
