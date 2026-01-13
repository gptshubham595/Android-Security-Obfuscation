package v0;

import b1.d1;
import b1.j0;
import i.b0;
import i.m0;
import i.y;
import java.util.List;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final z0.m f3453a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f3454b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f3455c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f3456d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f3457e;

    /* renamed from: f, reason: collision with root package name */
    public final b0 f3458f = new b0();

    /* renamed from: g, reason: collision with root package name */
    public final e f3459g = new e();

    /* renamed from: h, reason: collision with root package name */
    public final y f3460h;

    public b(z0.m mVar) {
        this.f3453a = mVar;
        y yVar = new y();
        yVar.f1597a = m0.f1552a;
        yVar.f1598b = i.o.f1555a;
        yVar.f1599c = j.a.f1763c;
        yVar.c(m0.d(10));
        this.f3460h = yVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v3 */
    public final void a(long j4, List list, boolean z4) {
        long j5;
        long j6;
        int i4;
        char c4;
        long j7;
        d dVar;
        d dVar2;
        y yVar = this.f3460h;
        yVar.f1601e = 0;
        long[] jArr = yVar.f1597a;
        char c5 = 7;
        if (jArr != m0.f1552a) {
            e3.l.U(jArr, -9187201950435737472L);
            long[] jArr2 = yVar.f1597a;
            int i5 = yVar.f1600d;
            int i6 = i5 >> 3;
            j5 = -9187201950435737472L;
            long j8 = 255 << ((i5 & 7) << 3);
            j6 = 255;
            jArr2[i6] = ((~j8) & jArr2[i6]) | j8;
        } else {
            j5 = -9187201950435737472L;
            j6 = 255;
        }
        e3.l.T(yVar.f1599c, 0, yVar.f1600d);
        yVar.f1602f = m0.a(yVar.f1600d) - yVar.f1601e;
        int size = list.size();
        e eVar = this.f3459g;
        int i7 = 0;
        boolean z5 = true;
        e eVar2 = eVar;
        while (i7 < size) {
            h0.l lVar = (h0.l) list.get(i7);
            if (lVar.f1367q) {
                lVar.f1366p = new j0(4, this, lVar);
                if (z5) {
                    x.e eVar3 = eVar2.f3475a;
                    ?? r14 = eVar3.f3741d;
                    int i8 = eVar3.f3743f;
                    c4 = c5;
                    int i9 = 0;
                    while (true) {
                        if (i9 >= i8) {
                            j7 = j5;
                            dVar2 = 0;
                            break;
                        }
                        dVar2 = r14[i9];
                        j7 = j5;
                        if (p3.g.a(((d) dVar2).f3467c, lVar)) {
                            break;
                        }
                        i9++;
                        j5 = j7;
                    }
                    dVar = dVar2;
                    if (dVar != null) {
                        dVar.f3473i = true;
                        dVar.f3468d.a(j4);
                        Object objB = yVar.b(j4);
                        Object obj = objB;
                        if (objB == null) {
                            b0 b0Var = new b0();
                            yVar.d(j4, b0Var);
                            obj = b0Var;
                        }
                        ((b0) obj).a(dVar);
                        eVar2 = dVar;
                    } else {
                        z5 = false;
                    }
                } else {
                    c4 = c5;
                    j7 = j5;
                }
                dVar = new d(lVar);
                dVar.f3468d.a(j4);
                Object objB2 = yVar.b(j4);
                Object obj2 = objB2;
                if (objB2 == null) {
                    b0 b0Var2 = new b0();
                    yVar.d(j4, b0Var2);
                    obj2 = b0Var2;
                }
                ((b0) obj2).a(dVar);
                eVar2.f3475a.b(dVar);
                eVar2 = dVar;
            } else {
                c4 = c5;
                j7 = j5;
            }
            i7++;
            c5 = c4;
            j5 = j7;
        }
        char c6 = c5;
        long j9 = j5;
        if (!z4) {
            return;
        }
        long[] jArr3 = yVar.f1598b;
        Object[] objArr = yVar.f1599c;
        long[] jArr4 = yVar.f1597a;
        int length = jArr4.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr4[i10];
            if ((((~j10) << c6) & j10 & j9) != j9) {
                int i11 = 8;
                int i12 = 8 - ((~(i10 - length)) >>> 31);
                int i13 = 0;
                while (i13 < i12) {
                    if ((j10 & j6) < 128) {
                        int i14 = (i10 << 3) + i13;
                        long j11 = jArr3[i14];
                        b0 b0Var3 = (b0) objArr[i14];
                        x.e eVar4 = eVar.f3475a;
                        i4 = i11;
                        Object[] objArr2 = eVar4.f3741d;
                        int i15 = eVar4.f3743f;
                        for (int i16 = 0; i16 < i15; i16++) {
                            ((d) objArr2[i16]).f(j11, b0Var3);
                        }
                    } else {
                        i4 = i11;
                    }
                    j10 >>= i4;
                    i13++;
                    i11 = i4;
                }
                if (i12 != i11) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final boolean b(d1 d1Var, boolean z4) {
        i.p pVar = (i.p) d1Var.f334e;
        z0.m mVar = this.f3453a;
        e eVar = this.f3459g;
        boolean zA = eVar.a(pVar, mVar, d1Var, z4);
        x.e eVar2 = eVar.f3475a;
        if (!zA) {
            return false;
        }
        boolean z5 = true;
        this.f3454b = true;
        Object[] objArr = eVar2.f3741d;
        int i4 = eVar2.f3743f;
        boolean z6 = false;
        for (int i5 = 0; i5 < i4; i5++) {
            z6 = ((d) objArr[i5]).e(d1Var, z4) || z6;
        }
        Object[] objArr2 = eVar2.f3741d;
        int i6 = eVar2.f3743f;
        boolean z7 = false;
        for (int i7 = 0; i7 < i6; i7++) {
            z7 = ((d) objArr2[i7]).d(d1Var) || z7;
        }
        eVar.b(d1Var);
        if (!z7 && !z6) {
            z5 = false;
        }
        this.f3454b = false;
        if (this.f3457e) {
            this.f3457e = false;
            b0 b0Var = this.f3458f;
            int i8 = b0Var.f1471b;
            for (int i9 = 0; i9 < i8; i9++) {
                d((h0.l) b0Var.e(i9));
            }
            b0Var.c();
        }
        if (this.f3455c) {
            this.f3455c = false;
            c();
        }
        if (this.f3456d) {
            this.f3456d = false;
            eVar.f3475a.g();
        }
        return z5;
    }

    public final void c() {
        if (this.f3454b) {
            this.f3455c = true;
            return;
        }
        e eVar = this.f3459g;
        x.e eVar2 = eVar.f3475a;
        Object[] objArr = eVar2.f3741d;
        int i4 = eVar2.f3743f;
        for (int i5 = 0; i5 < i4; i5++) {
            ((d) objArr[i5]).c();
        }
        if (this.f3456d) {
            this.f3456d = true;
        } else {
            eVar.f3475a.g();
        }
    }

    public final void d(h0.l lVar) {
        if (this.f3454b) {
            this.f3457e = true;
            this.f3458f.a(lVar);
            return;
        }
        e eVar = this.f3459g;
        b0 b0Var = eVar.f3476b;
        b0Var.c();
        b0Var.a(eVar);
        while (b0Var.h()) {
            e eVar2 = (e) b0Var.j(b0Var.f1471b - 1);
            int i4 = 0;
            while (true) {
                x.e eVar3 = eVar2.f3475a;
                if (i4 < eVar3.f3743f) {
                    d dVar = (d) eVar3.f3741d[i4];
                    if (p3.g.a(dVar.f3467c, lVar)) {
                        eVar2.f3475a.j(dVar);
                        dVar.c();
                    } else {
                        b0Var.a(dVar);
                        i4++;
                    }
                }
            }
        }
    }
}
