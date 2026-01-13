package p;

import b1.i0;
import b1.m0;
import b1.n;
import b1.x;
import b1.z1;
import h0.l;
import i1.h;
import i1.i;
import i1.r;
import i1.t;
import i1.u;
import java.util.Map;
import l1.g0;
import l1.z;
import n0.j;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class g extends l implements x, n, z1 {
    public f A;
    public e B;

    /* renamed from: r, reason: collision with root package name */
    public String f2483r;

    /* renamed from: s, reason: collision with root package name */
    public g0 f2484s;

    /* renamed from: t, reason: collision with root package name */
    public o1.e f2485t;

    /* renamed from: u, reason: collision with root package name */
    public int f2486u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f2487v;

    /* renamed from: w, reason: collision with root package name */
    public int f2488w;

    /* renamed from: x, reason: collision with root package name */
    public int f2489x;

    /* renamed from: y, reason: collision with root package name */
    public Map f2490y;

    /* renamed from: z, reason: collision with root package name */
    public d f2491z;

    public final d Y() {
        if (this.f2491z == null) {
            this.f2491z = new d(this.f2483r, this.f2484s, this.f2485t, this.f2486u, this.f2487v, this.f2488w, this.f2489x);
        }
        d dVar = this.f2491z;
        p3.g.b(dVar);
        return dVar;
    }

    @Override // b1.n
    public final void e(m0 m0Var) {
        d dVarY;
        if (this.f1367q) {
            e eVar = this.B;
            if (eVar == null || !eVar.f2479c || (dVarY = eVar.f2480d) == null) {
                dVarY = Y();
                dVarY.b(m0Var);
            } else {
                dVarY.b(m0Var);
            }
            l1.a aVar = dVarY.f2470j;
            if (aVar == null) {
                throw new IllegalArgumentException(("no paragraph (layoutCache=" + this.f2491z + ", textSubstitution=" + this.B + ')').toString());
            }
            j jVarP = m0Var.f452d.f2497e.p();
            boolean z4 = dVarY.f2471k;
            if (z4) {
                long j4 = dVarY.f2472l;
                jVarP.b();
                jVarP.h(0.0f, 0.0f, (int) (j4 >> 32), (int) (j4 & 4294967295L), 1);
            }
            try {
                z zVar = this.f2484s.f1977a;
                v1.l lVar = zVar.f2056m;
                if (lVar == null) {
                    lVar = v1.l.f3542b;
                }
                n0.x xVar = zVar.f2057n;
                if (xVar == null) {
                    xVar = n0.x.f2299d;
                }
                p0.c cVar = zVar.f2058o;
                if (cVar == null) {
                    cVar = p0.f.f2502b;
                }
                zVar.f2044a.c();
                long jB = n0.l.f2270f;
                if (jB == 16) {
                    jB = this.f2484s.b() != 16 ? this.f2484s.b() : n0.l.f2266b;
                }
                s1.e eVar2 = aVar.f1924a.f2846g;
                int i4 = eVar2.f2854c;
                eVar2.d(jB);
                eVar2.f(xVar);
                eVar2.g(lVar);
                eVar2.e(cVar);
                eVar2.b(3);
                aVar.d(jVarP);
                eVar2.b(i4);
                if (z4) {
                    jVarP.a();
                }
            } catch (Throwable th) {
                if (z4) {
                    jVarP.a();
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0289  */
    @Override // b1.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final z0.a0 n(b1.r0 r23, z0.y r24, long r25) {
        /*
            Method dump skipped, instructions count: 738
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p.g.n(b1.r0, z0.y, long):z0.a0");
    }

    @Override // b1.z1
    public final void x(i iVar) {
        f fVar = this.A;
        if (fVar == null) {
            fVar = new f(this, 0);
            this.A = fVar;
        }
        l1.e eVar = new l1.e(this.f2483r);
        t3.c[] cVarArr = t.f1731a;
        iVar.d(r.f1727y, r3.a.E(eVar));
        e eVar2 = this.B;
        if (eVar2 != null) {
            boolean z4 = eVar2.f2479c;
            u uVar = r.A;
            t3.c[] cVarArr2 = t.f1731a;
            t3.c cVar = cVarArr2[16];
            iVar.d(uVar, Boolean.valueOf(z4));
            l1.e eVar3 = new l1.e(eVar2.f2478b);
            u uVar2 = r.f1728z;
            t3.c cVar2 = cVarArr2[15];
            iVar.d(uVar2, eVar3);
        }
        iVar.d(h.f1648j, new i1.a(null, new f(this, 1)));
        iVar.d(h.f1649k, new i1.a(null, new f(this, 2)));
        iVar.d(h.f1650l, new i1.a(null, new i0(5, this)));
        iVar.d(h.f1639a, new i1.a(null, fVar));
    }
}
