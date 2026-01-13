package f0;

import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e extends d {

    /* renamed from: o, reason: collision with root package name */
    public final d f1158o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f1159p;

    public e(long j4, m mVar, o3.c cVar, o3.c cVar2, d dVar) {
        super(j4, mVar, cVar, cVar2);
        this.f1158o = dVar;
        dVar.k();
    }

    @Override // f0.d, f0.h
    public final void c() {
        if (this.f1178c) {
            return;
        }
        super.c();
        if (this.f1159p) {
            return;
        }
        this.f1159p = true;
        this.f1158o.l();
    }

    @Override // f0.d
    public final v w() throws Throwable {
        e eVar;
        d dVar = this.f1158o;
        if (dVar.f1156m || dVar.f1178c) {
            return new i();
        }
        i.g0 g0Var = this.f1151h;
        long j4 = this.f1177b;
        HashMap mapC = g0Var != null ? p.c(dVar.g(), this, this.f1158o.d()) : null;
        Object obj = p.f1209c;
        synchronized (obj) {
            try {
                p.d(this);
            } catch (Throwable th) {
                th = th;
            }
            try {
                if (g0Var == null || g0Var.f1511d == 0) {
                    eVar = this;
                    a();
                } else {
                    eVar = this;
                    v vVarZ = eVar.z(this.f1158o.g(), g0Var, mapC, this.f1158o.d());
                    if (!vVarZ.equals(j.f1185b)) {
                        return vVarZ;
                    }
                    i.g0 g0VarX = eVar.f1158o.x();
                    if (g0VarX != null) {
                        g0VarX.i(g0Var);
                    } else {
                        eVar.f1158o.B(g0Var);
                        eVar.f1151h = null;
                    }
                }
                if (p3.g.g(eVar.f1158o.g(), j4) < 0) {
                    eVar.f1158o.v();
                }
                d dVar2 = eVar.f1158o;
                dVar2.r(dVar2.d().b(j4).a(eVar.f1153j));
                eVar.f1158o.A(j4);
                d dVar3 = eVar.f1158o;
                int i4 = eVar.f1179d;
                eVar.f1179d = -1;
                if (i4 >= 0) {
                    int[] iArr = dVar3.f1154k;
                    p3.g.e(iArr, "<this>");
                    int length = iArr.length;
                    int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
                    iArrCopyOf[length] = i4;
                    dVar3.f1154k = iArrCopyOf;
                } else {
                    dVar3.getClass();
                }
                d dVar4 = eVar.f1158o;
                m mVar = eVar.f1153j;
                dVar4.getClass();
                synchronized (obj) {
                    dVar4.f1153j = dVar4.f1153j.d(mVar);
                    d dVar5 = eVar.f1158o;
                    int[] iArr2 = eVar.f1154k;
                    dVar5.getClass();
                    if (iArr2.length != 0) {
                        int[] iArr3 = dVar5.f1154k;
                        if (iArr3.length != 0) {
                            int length2 = iArr3.length;
                            int length3 = iArr2.length;
                            int[] iArrCopyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                            System.arraycopy(iArr2, 0, iArrCopyOf2, length2, length3);
                            p3.g.b(iArrCopyOf2);
                            iArr2 = iArrCopyOf2;
                        }
                        dVar5.f1154k = iArr2;
                    }
                }
                eVar.f1156m = true;
                if (!eVar.f1159p) {
                    eVar.f1159p = true;
                    eVar.f1158o.l();
                }
                return j.f1185b;
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }
}
