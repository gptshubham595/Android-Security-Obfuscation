package f0;

import java.util.concurrent.CancellationException;
import v.s1;
import v.t1;
import v.y1;
import w3.n0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final /* synthetic */ class o implements o3.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1205d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1206e;

    public /* synthetic */ o(int i4, Object obj) {
        this.f1205d = i4;
        this.f1206e = obj;
    }

    @Override // o3.c
    public final Object h(Object obj) {
        switch (this.f1205d) {
            case 0:
                h hVar = (h) ((o3.c) this.f1206e).h((m) obj);
                synchronized (p.f1209c) {
                    p.f1210d = p.f1210d.e(hVar.g());
                }
                return hVar;
            case 1:
                z zVar = (z) this.f1206e;
                synchronized (zVar.f1246g) {
                    y yVar = zVar.f1248i;
                    p3.g.b(yVar);
                    Object obj2 = yVar.f1229b;
                    p3.g.b(obj2);
                    int i4 = yVar.f1231d;
                    i.a0 a0Var = yVar.f1230c;
                    if (a0Var == null) {
                        a0Var = new i.a0();
                        yVar.f1230c = a0Var;
                        yVar.f1233f.l(obj2, a0Var);
                    }
                    yVar.c(obj, i4, obj2, a0Var);
                }
                return d3.n.f1059a;
            case 2:
                o1.r rVar = (o1.r) obj;
                return ((o1.f) this.f1206e).a(new o1.r(null, rVar.f2440b, rVar.f2441c, rVar.f2442d, rVar.f2443e)).f2444d;
            case 3:
                ((v.x) this.f1206e).y(obj);
                return d3.n.f1059a;
            default:
                y1 y1Var = (y1) this.f1206e;
                Throwable th = (Throwable) obj;
                CancellationException cancellationException = new CancellationException("Recomposer effect job completed");
                cancellationException.initCause(th);
                synchronized (y1Var.f3426b) {
                    try {
                        n0 n0Var = y1Var.f3427c;
                        if (n0Var != null) {
                            z3.b0 b0Var = y1Var.f3444t;
                            t1 t1Var = t1.f3358e;
                            b0Var.getClass();
                            b0Var.i(null, t1Var);
                            n0Var.a(cancellationException);
                            y1Var.f3441q = null;
                            n0Var.p(new s1(1, y1Var, th));
                        } else {
                            y1Var.f3428d = cancellationException;
                            z3.b0 b0Var2 = y1Var.f3444t;
                            t1 t1Var2 = t1.f3357d;
                            b0Var2.getClass();
                            b0Var2.i(null, t1Var2);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return d3.n.f1059a;
        }
    }
}
